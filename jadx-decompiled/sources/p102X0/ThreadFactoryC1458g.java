package p102X0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: X0.g */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1458g implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new C1457f(runnable);
    }
}
