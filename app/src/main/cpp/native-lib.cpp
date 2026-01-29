#include <jni.h>
#include <android/log.h>

#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, "Pyatnashki", __VA_ARGS__)

// Глобальный флаг игры
bool g_gameStarted = false;

//extern "C"
//JNIEXPORT void JNICALL
//Java_com_pyatnashki_game_MainActivity_nativeStartGame(JNIEnv*, jobject) {
//    LOGI("Start button pressed");
//    g_gameStarted = true;
//}


extern "C"
JNIEXPORT void JNICALL
Java_com_friend_pyatnashki_MainActivity_nativeStartGame(JNIEnv *env, jobject thiz) {
    // TODO: implement nativeStartGame()
    LOGI("Start button pressed");
    g_gameStarted = true;
}