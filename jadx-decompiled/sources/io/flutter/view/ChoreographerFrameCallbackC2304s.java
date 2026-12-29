package io.flutter.view;

import android.view.Choreographer;

/* JADX INFO: renamed from: io.flutter.view.s */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC2304s implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: i */
    public long f7980i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2305t f7981j;

    public ChoreographerFrameCallbackC2304s(C2305t c2305t, long j4) {
        this.f7981j = c2305t;
        this.f7980i = j4;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        long jNanoTime = System.nanoTime() - j4;
        long j5 = jNanoTime < 0 ? 0L : jNanoTime;
        C2305t c2305t = this.f7981j;
        c2305t.f7985b.onVsync(j5, c2305t.f7984a, this.f7980i);
        c2305t.f7986c = this;
    }
}
