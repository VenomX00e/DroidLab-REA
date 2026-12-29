package com.github.dart_lang.jni;

import p029F3.AbstractC0557E;
import p061M3.C1090e;
import p061M3.ExecutorC1089d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;

/* JADX INFO: loaded from: classes.dex */
public class PortContinuation<T> implements InterfaceC2542c {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j4) {
        this.port = j4;
    }

    private native void _resumeWith(long j4, Object obj);

    @Override // p171m3.InterfaceC2542c
    public InterfaceC2547h getContext() {
        C1090e c1090e = AbstractC0557E.f2515a;
        return ExecutorC1089d.f4068k;
    }

    @Override // p171m3.InterfaceC2542c
    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}
