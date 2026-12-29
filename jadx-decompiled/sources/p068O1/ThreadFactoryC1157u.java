package p068O1;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: O1.u */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1157u implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final ThreadFactory f4319a = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f4320b = new AtomicInteger(1);

    public ThreadFactoryC1157u(C1139c c1139c) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f4319a.newThread(runnable);
        threadNewThread.setName("PlayBillingLibrary-" + this.f4320b.getAndIncrement());
        return threadNewThread;
    }
}
