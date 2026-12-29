package p173n1;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: n1.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC2556a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f8799a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f8799a);
        thread.setPriority(10);
        return thread;
    }
}
