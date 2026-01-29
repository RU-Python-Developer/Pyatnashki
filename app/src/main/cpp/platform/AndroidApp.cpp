//#include <jni.h>
//#include <android/native_window_jni.h>
//#include "renderer/Renderer.h"
//
//static Renderer* gRenderer = nullptr;
//
//extern "C"
//JNIEXPORT void JNICALL
//Java_com_friend_pyatnashki_MainActivity_nativeOnSurfaceCreated(
//        JNIEnv* env,
//        jobject /* this */,
//        jobject surface) {
//
//    ANativeWindow* window = ANativeWindow_fromSurface(env, surface);
//
//    if (!gRenderer) {
//        gRenderer = new Renderer();
//    }
//
//    gRenderer->SetWindow(window);
//}
//
//extern "C"
//JNIEXPORT void JNICALL
//Java_com_friend_pyatnashki_MainActivity_nativeOnStartGame(
//        JNIEnv*,
//        jobject) {
//
//    if (gRenderer) {
//        gRenderer->Start();
//    }
//}
