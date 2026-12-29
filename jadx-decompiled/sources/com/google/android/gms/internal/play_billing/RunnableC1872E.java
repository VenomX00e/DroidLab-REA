package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.E */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1872E implements Runnable {

    /* JADX INFO: renamed from: i */
    public final C1919Z f6525i;

    /* JADX INFO: renamed from: j */
    public final InterfaceFutureC1913W f6526j;

    public RunnableC1872E(C1919Z c1919z, InterfaceFutureC1913W interfaceFutureC1913W) {
        this.f6525i = c1919z;
        this.f6526j = interfaceFutureC1913W;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6525i.f6591i != this) {
            return;
        }
        InterfaceFutureC1913W interfaceFutureC1913W = this.f6526j;
        if (AbstractC1896N.f6590o.mo2850h0(this.f6525i, this, C1919Z.m3918g(interfaceFutureC1913W))) {
            C1919Z.m3919i(this.f6525i);
        }
    }
}
