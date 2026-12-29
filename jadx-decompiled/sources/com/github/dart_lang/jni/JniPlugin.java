package com.github.dart_lang.jni;

import p096V2.C1422a;
import p096V2.InterfaceC1423b;

/* JADX INFO: loaded from: classes.dex */
public class JniPlugin implements InterfaceC1423b {
    static {
        System.loadLibrary("dartjni");
        setClassLoader(JniPlugin.class.getClassLoader());
    }

    public static native void setClassLoader(ClassLoader classLoader);

    @Override // p096V2.InterfaceC1423b
    public void onAttachedToEngine(C1422a c1422a) {
    }

    @Override // p096V2.InterfaceC1423b
    public void onDetachedFromEngine(C1422a c1422a) {
    }
}
