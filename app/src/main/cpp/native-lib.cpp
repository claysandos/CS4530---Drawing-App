// Write C++ code here.
//
// Do not forget to dynamically load the C++ library into your application.
//
// For instance,
//
// In MainActivity.java:
//    static {
//       System.loadLibrary("drawingapp");
//    }
//
// Or, in MainActivity.kt:
//    companion object {
//      init {
//         System.loadLibrary("drawingapp")
//      }
//    }
/**
 * Image effects
 * Implemented methods to change the image to a greyscale version of itself,
 * and to invert the color of the pixels.
 *
 */

#include <jni.h>
#include <time.h>
#include <android/log.h>
#include <android/bitmap.h>

#include <stdio.h>
#include <stdlib.h>
#include <math.h>

static int rgbClamp(int value) {
    if(value > 255) {
        return 255;
    }
    if(value < 0) {
        return 0;
    }
    return value;
}

static void toGreyscale(AndroidBitmapInfo* info, void* pixels){
    int pixX, pixY, red, green, blue;
    uint32_t* line;

    for(pixY = 0; pixY < info -> height; pixY++){
        line = (uint32_t*) pixels;

        // get rgb values from the pixel
        for(pixX = 0; pixX < info -> width; pixX++){
            red = (int) ((line[pixX] & 0x00FF0000) >> 16);
            green = (int)((line[pixX] & 0x0000FF00) >> 8);
            blue = (int) (line[pixX] & 0x00000FF );
        }

        // convert RGB to greyscale, done by using the NTSC formula:
        int luminance = (int)(red * 0.299 + green * 0.587 + blue * 0.114);
        // just in case the values are outside of 0 to 225, clamp to proper value
        luminance = rgbClamp(luminance);

        line[pixX] = ((luminance << 16) & 0x00FF0000) | ((luminance << 8) & 0x0000FF00) | (luminance & 0x000000FF);
        pixels = (char*)pixels + info->stride;
    }
}

static void invertColors(AndroidBitmapInfo* info, void* pixels){
    int pixX, pixY, red, green, blue;
    uint32_t* line;

    for(pixY = 0; pixY < info -> height; pixY++){
        line = (uint32_t*) pixels;

        // get rgb values from the pixel
        for(pixX = 0; pixX < info -> width; pixX++){
            red = (int) ((line[pixX] & 0x00FF0000) >> 16);
            green = (int)((line[pixX] & 0x0000FF00) >> 8);
            blue = (int) (line[pixX] & 0x00000FF );
        }

        // convert RGB to greyscale, done by using the NTSC formula:
        int newRed = 225 - red;
        int newGreen = 225 - green;
        int newBlue = 225 - blue;

        // just in case the values are outside of 0 to 225, clamp to proper value
        newRed = rgbClamp(newRed);
        newGreen = rgbClamp(newGreen);
        newBlue = rgbClamp(newBlue);

        // assign new RGB value to the pixels
        line[pixX] = ((newRed << 16) & 0x00FF0000) | ((newGreen << 8) & 0x0000FF00) | (newBlue & 0x000000FF);
        pixels = (char*)pixels + info->stride;
    }
}

extern "C" {
    JNIEXPORT void JNICALL Java_com_example_drawingapp_DrawingFragment_toGreyscale(JNIEnv* env, jobject obj, jobject bitmap)
    {
        AndroidBitmapInfo  info;
        int ret;
        void* pixels;

        if ((ret = AndroidBitmap_getInfo(env, bitmap, &info)) < 0) {
            // LOGE("AndroidBitmap_getInfo() failed ! error=%d", ret);
            return;
        }
        if (info.format != ANDROID_BITMAP_FORMAT_RGBA_8888) {
            // LOGE("Bitmap format is not RGBA_8888 !");
            return;
        }

        if ((ret = AndroidBitmap_lockPixels(env, bitmap, &pixels)) < 0) {
            // LOGE("AndroidBitmap_lockPixels() failed ! error=%d", ret);
        }

        toGreyscale(&info,pixels);

        AndroidBitmap_unlockPixels(env, bitmap);
    }
}

extern "C" {
    JNIEXPORT void JNICALL Java_com_example_drawingapp_DrawingFragment_invertColors(JNIEnv* env, jobject obj, jobject bitmap)
    {
        AndroidBitmapInfo  info;
        int ret;
        void* pixels;

        if ((ret = AndroidBitmap_getInfo(env, bitmap, &info)) < 0) {
            // LOGE("AndroidBitmap_getInfo() failed ! error=%d", ret);
            return;
        }
        if (info.format != ANDROID_BITMAP_FORMAT_RGBA_8888) {
            // LOGE("Bitmap format is not RGBA_8888 !");
            return;
        }

        if ((ret = AndroidBitmap_lockPixels(env, bitmap, &pixels)) < 0) {
            // LOGE("AndroidBitmap_lockPixels() failed ! error=%d", ret);
        }

        invertColors(&info,pixels);

        AndroidBitmap_unlockPixels(env, bitmap);
    }
}