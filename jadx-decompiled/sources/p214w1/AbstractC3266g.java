package p214w1;

import android.view.Choreographer;

/* JADX INFO: renamed from: w1.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3266g {
    /* JADX INFO: renamed from: a */
    public static void m5880a(final Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: w1.f
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j4) {
                runnable.run();
            }
        });
    }
}
