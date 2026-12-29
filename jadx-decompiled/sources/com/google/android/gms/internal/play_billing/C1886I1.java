package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.I1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1886I1 implements InterfaceFutureC1913W {

    /* JADX INFO: renamed from: i */
    public final WeakReference f6557i;

    /* JADX INFO: renamed from: j */
    public final C1883H1 f6558j = new C1883H1(this);

    public C1886I1(C1880G1 c1880g1) {
        this.f6557i = new WeakReference(c1880g1);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1913W
    /* JADX INFO: renamed from: a */
    public final void mo3824a(Runnable runnable, Executor executor) {
        this.f6558j.mo3824a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        C1880G1 c1880g1 = (C1880G1) this.f6557i.get();
        boolean zCancel = this.f6558j.cancel(z4);
        if (!zCancel || c1880g1 == null) {
            return zCancel;
        }
        c1880g1.f6545a = null;
        c1880g1.f6546b = null;
        c1880g1.f6547c.m3835h(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f6558j.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6558j.f6537i instanceof C1955l0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6558j.isDone();
    }

    public final String toString() {
        return this.f6558j.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) {
        return this.f6558j.get(j4, timeUnit);
    }
}
