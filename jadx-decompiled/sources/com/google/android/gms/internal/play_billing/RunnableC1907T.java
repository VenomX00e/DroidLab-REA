package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import p008B2.C0039g;
import p019D3.AbstractC0388i;
import p068O1.AbstractC1131J;
import p068O1.C1122A;
import p068O1.C1128G;
import p068O1.C1144h;
import p108Z0.InterfaceC1510a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.T */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1907T implements Runnable {

    /* JADX INFO: renamed from: i */
    public final InterfaceFutureC1913W f6609i;

    /* JADX INFO: renamed from: j */
    public final C1122A f6610j;

    public RunnableC1907T(InterfaceFutureC1913W interfaceFutureC1913W, C1122A c1122a) {
        this.f6609i = interfaceFutureC1913W;
        this.f6610j = c1122a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thMo3921b;
        InterfaceFutureC1913W interfaceFutureC1913W = this.f6609i;
        boolean z4 = interfaceFutureC1913W instanceof AbstractC1922a0;
        C1122A c1122a = this.f6610j;
        if (z4 && (thMo3921b = ((AbstractC1922a0) interfaceFutureC1913W).mo3921b()) != null) {
            c1122a.m2014k(thMo3921b);
            return;
        }
        try {
            if (!interfaceFutureC1913W.isDone()) {
                throw new IllegalStateException(AbstractC0388i.m925X("Future was expected to be done: %s", interfaceFutureC1913W));
            }
            boolean z5 = false;
            InterfaceFutureC1913W interfaceFutureC1913W2 = interfaceFutureC1913W;
            while (true) {
                try {
                    obj = interfaceFutureC1913W2.get();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                    interfaceFutureC1913W2 = interfaceFutureC1913W2;
                } catch (Throwable th) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
            Integer num = (Integer) obj;
            int iIntValue = num.intValue();
            C1128G c1128g = (C1128G) c1122a.f4141d;
            if (iIntValue <= 0) {
                ((Runnable) c1122a.f4140c).run();
                return;
            }
            int i4 = c1122a.f4138a;
            int iIntValue2 = num.intValue();
            c1128g.getClass();
            C1144h c1144hM2037a = AbstractC1131J.m2037a(iIntValue2, "Billing override value was set by a license tester.");
            c1128g.m2024P(93, i4, c1144hM2037a);
            ((InterfaceC1510a) c1122a.f4139b).accept(c1144hM2037a);
        } catch (ExecutionException e2) {
            c1122a.m2014k(e2.getCause());
        } catch (Throwable th2) {
            c1122a.m2014k(th2);
        }
    }

    public final String toString() {
        C0039g c0039g = new C0039g(RunnableC1907T.class.getSimpleName());
        C1957m c1957m = new C1957m();
        ((C1957m) c0039g.f100l).f6676b = c1957m;
        c0039g.f100l = c1957m;
        c1957m.f6675a = this.f6610j;
        return c0039g.toString();
    }
}
