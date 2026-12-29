package p064N2;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: N2.a */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1109a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public int f4114a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        StringBuilder sb = new StringBuilder("flutter-worker-");
        int i4 = this.f4114a;
        this.f4114a = i4 + 1;
        sb.append(i4);
        thread.setName(sb.toString());
        return thread;
    }
}
