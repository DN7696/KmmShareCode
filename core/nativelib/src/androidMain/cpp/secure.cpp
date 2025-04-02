#include <jni.h>
#include <string>
#include "secure.h"

extern "C" JNIEXPORT jstring JNICALL
Java_com_datnguyen_a76_mealideal_core_nativelib_Secure_getWeatherKey(
        JNIEnv* env,
        jobject /* this */) {
    std::string key = API_KEY_PRODUCTION;
    return env->NewStringUTF(key.c_str());
}