cmake_minimum_required(VERSION 3.15)
project(FreewbNext CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

add_library(FreewbNext SHARED
    src/dllmain.cpp
    src/textservice.cpp
    src/dict.cpp
    src/candwin.cpp
    src/FreewbNext.def
)
target_compile_definitions(FreewbNext PRIVATE
    UNICODE _UNICODE WIN32_LEAN_AND_MEAN NOMINMAX _CRT_SECURE_NO_WARNINGS _WIN32_WINNT=0x0A00)
target_compile_options(FreewbNext PRIVATE /W3 /utf-8)
target_link_libraries(FreewbNext PRIVATE ole32 oleaut32 uuid user32 gdi32 advapi32)

# 词库放到 DLL 同目录
add_custom_command(TARGET FreewbNext POST_BUILD
    COMMAND ${CMAKE_COMMAND} -E copy_if_different
        "${CMAKE_SOURCE_DIR}/src/freewb86.tsv"
        "$<TARGET_FILE_DIR:FreewbNext>/freewb86.tsv"
)

add_executable(install installer/install.cpp)
target_compile_definitions(install PRIVATE
    UNICODE _UNICODE WIN32_LEAN_AND_MEAN NOMINMAX _CRT_SECURE_NO_WARNINGS _WIN32_WINNT=0x0A00)
target_compile_options(install PRIVATE /W3 /utf-8)
target_link_libraries(install PRIVATE ole32 uuid advapi32)
