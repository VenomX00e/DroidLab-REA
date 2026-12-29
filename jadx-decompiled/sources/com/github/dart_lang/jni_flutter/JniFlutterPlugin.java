package com.github.dart_lang.jni_flutter;

import android.app.Activity;
import android.content.Context;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p074P2.C1235d;
import p096V2.C1422a;
import p096V2.InterfaceC1423b;
import p100W2.InterfaceC1443a;
import p100W2.InterfaceC1444b;

/* JADX INFO: loaded from: classes.dex */
public class JniFlutterPlugin implements InterfaceC1423b, InterfaceC1443a {
    private static Context context;
    private static final ConcurrentHashMap<Long, JniFlutterPlugin> pluginMap = new ConcurrentHashMap<>();
    private volatile Activity activity;
    private long engineId;

    public static Activity getActivity(long j4) {
        JniFlutterPlugin jniFlutterPlugin = pluginMap.get(Long.valueOf(j4));
        Objects.requireNonNull(jniFlutterPlugin);
        return jniFlutterPlugin.activity;
    }

    public static Context getApplicationContext() {
        return context;
    }

    private void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Override // p100W2.InterfaceC1443a
    public void onAttachedToActivity(InterfaceC1444b interfaceC1444b) {
        setActivity((Activity) ((C1235d) interfaceC1444b).f4534a);
    }

    @Override // p096V2.InterfaceC1423b
    public void onAttachedToEngine(C1422a c1422a) {
        long j4 = c1422a.f5050b.f4532w;
        this.engineId = j4;
        context = c1422a.f5049a;
        pluginMap.put(Long.valueOf(j4), this);
    }

    @Override // p100W2.InterfaceC1443a
    public void onDetachedFromActivity() {
        setActivity(null);
    }

    @Override // p100W2.InterfaceC1443a
    public void onDetachedFromActivityForConfigChanges() {
        setActivity(null);
    }

    @Override // p096V2.InterfaceC1423b
    public void onDetachedFromEngine(C1422a c1422a) {
        this.activity = null;
        pluginMap.remove(Long.valueOf(this.engineId));
    }

    @Override // p100W2.InterfaceC1443a
    public void onReattachedToActivityForConfigChanges(InterfaceC1444b interfaceC1444b) {
        setActivity((Activity) ((C1235d) interfaceC1444b).f4534a);
    }
}
