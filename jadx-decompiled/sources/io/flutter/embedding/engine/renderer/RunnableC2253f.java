package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.f */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2253f implements Runnable {

    /* JADX INFO: renamed from: i */
    public final long f7711i;

    /* JADX INFO: renamed from: j */
    public final FlutterJNI f7712j;

    public RunnableC2253f(long j4, FlutterJNI flutterJNI) {
        this.f7711i = j4;
        this.f7712j = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f7712j;
        if (flutterJNI.isAttached()) {
            flutterJNI.unregisterTexture(this.f7711i);
        }
    }
}
