package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.U */
/* JADX INFO: loaded from: classes.dex */
public final class C1909U implements InterfaceFutureC1913W {

    /* JADX INFO: renamed from: j */
    public static final C1911V f6615j = new C1911V(C1909U.class);

    /* JADX INFO: renamed from: i */
    public final Object f6616i;

    public C1909U(Object obj) {
        this.f6616i = obj;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1913W
    /* JADX INFO: renamed from: a */
    public final void mo3824a(Runnable runnable, Executor executor) {
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            f6615j.m3903a().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + runnable.toString() + " with executor " + String.valueOf(executor), (Throwable) e2);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f6616i;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f6616i.toString() + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f6616i;
    }
}
