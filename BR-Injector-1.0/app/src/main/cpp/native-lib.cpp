#include <jni.h>
#include <string>
extern "C" JNIEXPORT jstring JNICALL
Java_com_brinjector_NativeBridge_status(JNIEnv* env, jobject) {
    std::string s = "JNI native module online";
    return env->NewStringUTF(s.c_str());
}
