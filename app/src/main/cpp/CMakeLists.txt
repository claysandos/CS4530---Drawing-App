cmake_minimum_required(VERSION 3.22.1)

project("drawingapp")

add_library(native-lib SHARED
    # List C/C++ source files with relative paths to this CMakeLists.txt.
        native-lib.cpp)

find_library(log-lib         log)
find_library(jnigraphics-lib jnigraphics)
find_library(android-lib     android)

target_link_libraries(native-lib
        ${jnigraphics-lib}
        ${android-lib}
        ${log-lib}
)
