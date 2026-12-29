package p181p0;

import p010C.C0051g;
import p044J.C0902d;
import p087T.AbstractC1363k;
import p156j3.AbstractC2350m;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2763b;
import p191r0.C2974r;

/* JADX INFO: renamed from: p0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2676c {

    /* JADX INFO: renamed from: a */
    public final C2974r f9080a;

    /* JADX INFO: renamed from: b */
    public final C0902d f9081b = new C0902d(new C2763b[16]);

    /* JADX INFO: renamed from: c */
    public final C0902d f9082c = new C0902d(new C2678e[16]);

    /* JADX INFO: renamed from: d */
    public final C0902d f9083d = new C0902d(new C2736A[16]);

    /* JADX INFO: renamed from: e */
    public final C0902d f9084e = new C0902d(new C2678e[16]);

    /* JADX INFO: renamed from: f */
    public boolean f9085f;

    public C2676c(C2974r c2974r) {
        this.f9080a = c2974r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX INFO: renamed from: b */
    public static void m5135b(AbstractC1363k abstractC1363k, C2678e c2678e) {
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4902i;
        if (!abstractC1363k2.f4914u) {
            AbstractC2350m.m4566D("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C0902d c0902d = new C0902d(new AbstractC1363k[16]);
        AbstractC1363k abstractC1363k3 = abstractC1363k2.f4907n;
        if (abstractC1363k3 == null) {
            AbstractC2739D.m5278b(c0902d, abstractC1363k2);
        } else {
            c0902d.m1675c(abstractC1363k3);
        }
        while (c0902d.m1685m()) {
            AbstractC1363k abstractC1363k4 = (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
            if ((abstractC1363k4.f4905l & 32) != 0) {
                AbstractC1363k abstractC1363k5 = abstractC1363k4;
                while (true) {
                    if (abstractC1363k5 != null) {
                        if ((abstractC1363k5.f4904k & 32) != 0) {
                            ?? c0902d2 = 0;
                            ?? M5282f = abstractC1363k5;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC2677d) {
                                    InterfaceC2677d interfaceC2677d = (InterfaceC2677d) M5282f;
                                    if (interfaceC2677d instanceof C2763b) {
                                    }
                                    if (interfaceC2677d.mo5137f().mo4640g(c2678e)) {
                                        break;
                                    }
                                } else if ((M5282f.f4904k & 32) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k6 = ((AbstractC2779j) M5282f).f9542w;
                                    int i4 = 0;
                                    M5282f = M5282f;
                                    c0902d2 = c0902d2;
                                    while (abstractC1363k6 != null) {
                                        if ((abstractC1363k6.f4904k & 32) != 0) {
                                            i4++;
                                            c0902d2 = c0902d2;
                                            if (i4 == 1) {
                                                M5282f = abstractC1363k6;
                                            } else {
                                                if (c0902d2 == 0) {
                                                    c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (M5282f != 0) {
                                                    c0902d2.m1675c(M5282f);
                                                    M5282f = 0;
                                                }
                                                c0902d2.m1675c(abstractC1363k6);
                                            }
                                        }
                                        abstractC1363k6 = abstractC1363k6.f4907n;
                                        M5282f = M5282f;
                                        c0902d2 = c0902d2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                M5282f = AbstractC2739D.m5282f(c0902d2);
                            }
                        }
                        abstractC1363k5 = abstractC1363k5.f4907n;
                    }
                }
            }
            AbstractC2739D.m5278b(c0902d, abstractC1363k4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5136a() {
        if (this.f9085f) {
            return;
        }
        this.f9085f = true;
        C0051g c0051g = new C0051g(18, this);
        C0902d c0902d = this.f9080a.f10248w0;
        if (c0902d.m1681i(c0051g)) {
            return;
        }
        c0902d.m1675c(c0051g);
    }
}
