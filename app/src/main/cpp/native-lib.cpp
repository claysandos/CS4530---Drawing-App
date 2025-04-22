#include <jni.h>
#include <time.h>
#include <android/log.h>
#include <android/bitmap.h>
#include <stdio.h>
#include <stdlib.h>
#include <math.h>

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: April 22, 2025
 *
 * JNI integration to provide canvas wide image effects (invert colors, greyscale)
 */

/**
 * Helper method to clamp RGB values (failsafe)
 * @param value RGB int value to clamp
 * @return clamped RGB value (in case it is out of range)
 */
static int rgbClamp(int value) {
    if (value > 255) return 255;
    if (value < 0)   return 0;
    return value;
}

/**
 * Method to turn bitmap values to greyscale
 * @param info bitmap info
 * @param pixels derived from bitmap
 */
static void toGreyscale(AndroidBitmapInfo* info, void* pixels) {
    for (int y = 0; y < info->height; y++) {
        uint32_t* line = (uint32_t*)pixels;
        for (int x = 0; x < info->width; x++) {
            int red   = (line[x] >> 16) & 0xFF;
            int green = (line[x] >>  8) & 0xFF;
            int blue  =  line[x]        & 0xFF;

            // Calculate luminance found via NTSC formula: Y = 0.299R + 0.587G + 0.114B
            int luminance = (int)(0.299f * red + 0.587f * green + 0.114f * blue);

            luminance = rgbClamp(luminance);
            line[x] = (line[x] & 0xFF000000) | (luminance << 16) | (luminance << 8) | luminance;
        }
        pixels = (char*)pixels + info->stride;
    }
}

/**
 * Method to invert bitmap pixel colors, won't invert white or black pixels though
 * @param info bitmap info
 * @param pixels derived from bitmap
 */
static void invertColors(AndroidBitmapInfo* info, void* pixels) {
    for (int y = 0; y < info->height; y++) {
        uint32_t* line = (uint32_t*)pixels;
        for (int x = 0; x < info->width; x++) {
            int red   = (line[x] >> 16) & 0xFF;
            int green = (line[x] >>  8) & 0xFF;
            int blue  =  line[x]        & 0xFF;

            if(red != 255 && green != 255 && blue != 255) // workaround to stop eraser from being inverted since it is being drawn as white
            {
                int r = rgbClamp(255 - red);
                int g = rgbClamp(255 - green);
                int b = rgbClamp(255 - blue);
                line[x] = (line[x] & 0xFF000000) | (r << 16) | (g << 8) | b;
            }
        }
        pixels = (char*)pixels + info->stride;
    }
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_drawingapp_DrawingCanvasView_toGreyscale(
        JNIEnv* env, jobject /* this */, jobject bitmap) {
    AndroidBitmapInfo info;
    void* pixels;
    int ret;

    if ((ret = AndroidBitmap_getInfo(env, bitmap, &info)) < 0) {
        return;
    }
    if (info.format != ANDROID_BITMAP_FORMAT_RGBA_8888) {
        return;
    }
    if ((ret = AndroidBitmap_lockPixels(env, bitmap, &pixels)) < 0) {
        return;
    }

    toGreyscale(&info, pixels);
    AndroidBitmap_unlockPixels(env, bitmap);
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_drawingapp_DrawingCanvasView_invertColors(
        JNIEnv* env, jobject /* this */, jobject bitmap) {
    AndroidBitmapInfo info;
    void* pixels;
    int ret;

    if ((ret = AndroidBitmap_getInfo(env, bitmap, &info)) < 0) {
        return;
    }
    if (info.format != ANDROID_BITMAP_FORMAT_RGBA_8888) {
        return;
    }
    if ((ret = AndroidBitmap_lockPixels(env, bitmap, &pixels)) < 0) {
        return;
    }

    invertColors(&info, pixels);
    AndroidBitmap_unlockPixels(env, bitmap);
}
