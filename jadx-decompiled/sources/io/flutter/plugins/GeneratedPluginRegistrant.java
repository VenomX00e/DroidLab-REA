package io.flutter.plugins;

import android.util.Log;
import com.github.dart_lang.jni.JniPlugin;
import com.github.dart_lang.jni_flutter.JniFlutterPlugin;
import p070O3.C1190a;
import p074P2.C1234c;
import p133e3.C2062h;
import p137f3.C2095J;

/* JADX INFO: loaded from: classes.dex */
public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(C1234c c1234c) {
        try {
            c1234c.f4513d.m2042a(new C1190a());
        } catch (Exception e2) {
            Log.e(TAG, "Error registering plugin flutter_native_splash, net.jonhanson.flutter_native_splash.FlutterNativeSplashPlugin", e2);
        }
        try {
            c1234c.f4513d.m2042a(new C2062h());
        } catch (Exception e4) {
            Log.e(TAG, "Error registering plugin in_app_purchase_android, io.flutter.plugins.inapppurchase.InAppPurchasePlugin", e4);
        }
        try {
            c1234c.f4513d.m2042a(new JniPlugin());
        } catch (Exception e5) {
            Log.e(TAG, "Error registering plugin jni, com.github.dart_lang.jni.JniPlugin", e5);
        }
        try {
            c1234c.f4513d.m2042a(new JniFlutterPlugin());
        } catch (Exception e6) {
            Log.e(TAG, "Error registering plugin jni_flutter, com.github.dart_lang.jni_flutter.JniFlutterPlugin", e6);
        }
        try {
            c1234c.f4513d.m2042a(new C2095J());
        } catch (Exception e7) {
            Log.e(TAG, "Error registering plugin shared_preferences_android, io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", e7);
        }
    }
}
