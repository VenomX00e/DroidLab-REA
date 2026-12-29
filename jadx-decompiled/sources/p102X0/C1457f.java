package p102X0;

import android.os.Process;

/* JADX INFO: renamed from: X0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1457f extends Thread {

    /* JADX INFO: renamed from: i */
    public final int f5111i;

    public C1457f(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f5111i = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f5111i);
        super.run();
    }
}
