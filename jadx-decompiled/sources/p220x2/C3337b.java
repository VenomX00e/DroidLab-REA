package p220x2;

import p090T2.C1395b;
import p103Y.C1476r;
import p160k2.AbstractC2433r;

/* JADX INFO: renamed from: x2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3337b {

    /* JADX INFO: renamed from: a */
    public final C1395b f11266a;

    public C3337b() {
        C1395b c1395b = new C1395b();
        c1395b.f4991b = new Object();
        c1395b.f4992c = new C1476r(2);
        this.f11266a = c1395b;
    }

    /* JADX INFO: renamed from: a */
    public final void m5928a(Object obj) {
        C1395b c1395b = this.f11266a;
        synchronized (c1395b.f4991b) {
            c1395b.m2466e();
            c1395b.f4990a = true;
            c1395b.f4993d = obj;
        }
        ((C1476r) c1395b.f4992c).m2611g(c1395b);
    }

    /* JADX INFO: renamed from: b */
    public final void m5929b(Exception exc) {
        C1395b c1395b = this.f11266a;
        c1395b.getClass();
        AbstractC2433r.m4774c(exc, "Exception must not be null");
        synchronized (c1395b.f4991b) {
            try {
                if (c1395b.f4990a) {
                    return;
                }
                c1395b.f4990a = true;
                c1395b.f4994e = exc;
                ((C1476r) c1395b.f4992c).m2611g(c1395b);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
