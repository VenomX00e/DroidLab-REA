package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.X */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1915X implements Runnable {

    /* JADX INFO: renamed from: i */
    public C1919Z f6626i;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC1913W interfaceFutureC1913W;
        C1878G c1878g;
        C1919Z c1919z = this.f6626i;
        if (c1919z == null || (interfaceFutureC1913W = c1919z.f6627p) == null) {
            return;
        }
        this.f6626i = null;
        if (interfaceFutureC1913W.isDone()) {
            Object obj = c1919z.f6591i;
            if (obj == null) {
                if (interfaceFutureC1913W.isDone()) {
                    if (AbstractC1896N.f6590o.mo2850h0(c1919z, null, C1919Z.m3918g(interfaceFutureC1913W))) {
                        C1919Z.m3919i(c1919z);
                        return;
                    }
                    return;
                }
                RunnableC1872E runnableC1872E = new RunnableC1872E(c1919z, interfaceFutureC1913W);
                if (AbstractC1896N.f6590o.mo2850h0(c1919z, null, runnableC1872E)) {
                    try {
                        interfaceFutureC1913W.mo3824a(runnableC1872E, EnumC1905S.f6606i);
                        return;
                    } catch (Throwable th) {
                        try {
                            c1878g = new C1878G(th);
                        } catch (Error | Exception unused) {
                            c1878g = C1878G.f6540b;
                        }
                        AbstractC1896N.f6590o.mo2850h0(c1919z, runnableC1872E, c1878g);
                        return;
                    }
                }
                obj = c1919z.f6591i;
            }
            if (obj instanceof C1869D) {
                interfaceFutureC1913W.cancel(((C1869D) obj).f6512a);
                return;
            }
            return;
        }
        try {
            ScheduledFuture scheduledFuture = c1919z.f6628q;
            c1919z.f6628q = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th2) {
                    if (AbstractC1896N.f6590o.mo2850h0(c1919z, null, new C1878G(new C1917Y(str)))) {
                        C1919Z.m3919i(c1919z);
                    }
                    throw th2;
                }
            }
            if (AbstractC1896N.f6590o.mo2850h0(c1919z, null, new C1878G(new C1917Y(str + ": " + interfaceFutureC1913W.toString())))) {
                C1919Z.m3919i(c1919z);
            }
            interfaceFutureC1913W.cancel(true);
        } catch (Throwable th3) {
            interfaceFutureC1913W.cancel(true);
            throw th3;
        }
    }
}
