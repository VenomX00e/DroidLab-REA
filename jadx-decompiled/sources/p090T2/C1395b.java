package p090T2;

import p002A1.C0017c;
import p008B2.C0039g;
import p038H3.C0780m;
import p044J.C0902d;
import p103Y.C1476r;
import p107Z.C1506c;
import p110Z2.C1522a;
import p158k0.AbstractC2400s;
import p158k0.C2386e;
import p158k0.C2387f;
import p158k0.C2394m;
import p158k0.C2396o;
import p176o.C2604m;
import p186q0.C2736A;
import p186q0.C2789o;
import p191r0.C2974r;

/* JADX INFO: renamed from: T2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1395b {

    /* JADX INFO: renamed from: a */
    public boolean f4990a;

    /* JADX INFO: renamed from: b */
    public Object f4991b;

    /* JADX INFO: renamed from: c */
    public Object f4992c;

    /* JADX INFO: renamed from: d */
    public Object f4993d;

    /* JADX INFO: renamed from: e */
    public Object f4994e;

    /* JADX INFO: renamed from: a */
    public Object m2462a() {
        Object obj;
        synchronized (this.f4991b) {
            try {
                if (!this.f4990a) {
                    throw new IllegalStateException("Task is not yet complete");
                }
                Exception exc = (Exception) this.f4994e;
                if (exc != null) {
                    throw new C0017c(exc);
                }
                obj = this.f4993d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public boolean m2463b() {
        boolean z4;
        synchronized (this.f4991b) {
            z4 = false;
            if (this.f4990a && ((Exception) this.f4994e) == null) {
                z4 = true;
            }
        }
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public int m2464c(C1522a c1522a, C2974r c2974r, boolean z4) {
        int i4;
        Object[] objArr;
        int i5;
        C0039g c0039g = (C0039g) this.f4992c;
        C2789o c2789o = (C2789o) this.f4994e;
        if (this.f4990a) {
            return 0;
        }
        try {
            this.f4990a = true;
            C1522a c1522aM4716n = ((C2396o) this.f4993d).m4716n(c1522a, c2974r);
            C2604m c2604m = (C2604m) c1522aM4716n.f5312j;
            int iM5023e = c2604m.m5023e();
            while (true) {
                if (i4 >= iM5023e) {
                    objArr = true;
                    break;
                }
                C2394m c2394m = (C2394m) c2604m.m5024f(i4);
                i4 = (c2394m.f8310d || c2394m.f8314h) ? 0 : i4 + 1;
                objArr = false;
                break;
            }
            int iM5023e2 = c2604m.m5023e();
            for (int i6 = 0; i6 < iM5023e2; i6++) {
                C2394m c2394m2 = (C2394m) c2604m.m5024f(i6);
                if (objArr != false || AbstractC2400s.m4718a(c2394m2)) {
                    ((C2736A) this.f4991b).m5262v(c2394m2.f8309c, (C2789o) this.f4994e, c2394m2.f8315i == 1, true);
                    if (!c2789o.isEmpty()) {
                        c0039g.m121u(c2394m2.f8307a, c2789o, AbstractC2400s.m4718a(c2394m2));
                        c2789o.clear();
                    }
                }
            }
            ((C2387f) c0039g.f99k).m4707d();
            boolean zM124x = c0039g.m124x(c1522aM4716n, z4);
            int iM5023e3 = c2604m.m5023e();
            for (int i7 = 0; i7 < iM5023e3; i7++) {
                C2394m c2394m3 = (C2394m) c2604m.m5024f(i7);
                if (!C1506c.m2720b(AbstractC2400s.m4722e(c2394m3, true), 0L) && c2394m3.m4712b()) {
                    i5 = 2;
                    return (zM124x ? 1 : 0) | i5;
                }
            }
            i5 = 0;
            return (zM124x ? 1 : 0) | i5;
        } finally {
            this.f4990a = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m2465d() {
        if (this.f4990a) {
            return;
        }
        ((C2604m) ((C2396o) this.f4993d).f8324j).m5019a();
        C0039g c0039g = (C0039g) this.f4992c;
        C0902d c0902d = ((C2387f) c0039g.f99k).f8297a;
        int i4 = c0902d.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902d.f3517i;
            int i5 = 0;
            do {
                ((C2386e) objArr[i5]).m4702f();
                i5++;
            } while (i5 < i4);
        }
        ((C2387f) c0039g.f99k).f8297a.m1680h();
    }

    /* JADX INFO: renamed from: e */
    public void m2466e() {
        boolean z4;
        Exception exc;
        String strConcat;
        if (this.f4990a) {
            int i4 = C0780m.f3163i;
            synchronized (this.f4991b) {
                z4 = this.f4990a;
            }
            if (!z4) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            synchronized (this.f4991b) {
                exc = (Exception) this.f4994e;
            }
            if (exc == null) {
                strConcat = m2463b() ? "result ".concat(String.valueOf(m2462a())) : "unknown issue";
            } else {
                strConcat = "failure";
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2467f() {
        synchronized (this.f4991b) {
            try {
                if (this.f4990a) {
                    ((C1476r) this.f4992c).m2611g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
