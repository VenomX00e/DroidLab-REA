package p177o0;

import p035H.C0751v;
import p044J.C0899a;
import p044J.C0902d;
import p087T.AbstractC1363k;
import p156j3.AbstractC2350m;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.EnumC2790o0;
import p186q0.InterfaceC2792p0;
import p191r0.C2974r;
import p213w0.C3257r;

/* JADX INFO: renamed from: o0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C2653s implements InterfaceC2629L {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2654t f9043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9044b;

    public C2653s(C2654t c2654t, Object obj) {
        this.f9043a = c2654t;
        this.f9044b = obj;
    }

    @Override // p177o0.InterfaceC2629L
    /* JADX INFO: renamed from: a */
    public final void mo5089a() throws NoSuchMethodException, ClassNotFoundException {
        C2654t c2654t = this.f9043a;
        C2736A c2736a = c2654t.f9045i;
        c2654t.m5117e();
        C2736A c2736a2 = (C2736A) c2654t.f9054r.remove(this.f9044b);
        if (c2736a2 != null) {
            if (c2654t.f9059w <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            int iM1683k = ((C0899a) c2736a.m5255o()).f3511i.m1683k(c2736a2);
            int i4 = ((C0899a) c2736a.m5255o()).f3511i.f3519k;
            int i5 = c2654t.f9059w;
            if (iM1683k < i4 - i5) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            c2654t.f9058v++;
            c2654t.f9059w = i5 - 1;
            int i6 = (((C0899a) c2736a.m5255o()).f3511i.f3519k - c2654t.f9059w) - c2654t.f9058v;
            c2736a.f9330s = true;
            c2736a.m5231G(iM1683k, i6, 1);
            c2736a.f9330s = false;
            c2654t.m5116d(i6);
        }
    }

    @Override // p177o0.InterfaceC2629L
    /* JADX INFO: renamed from: b */
    public final int mo5090b() {
        C2736A c2736a = (C2736A) this.f9043a.f9054r.get(this.f9044b);
        if (c2736a != null) {
            return ((C0899a) c2736a.m5253m()).f3511i.f3519k;
        }
        return 0;
    }

    @Override // p177o0.InterfaceC2629L
    /* JADX INFO: renamed from: c */
    public final void mo5091c(long j4, int i4) {
        C2654t c2654t = this.f9043a;
        C2736A c2736a = (C2736A) c2654t.f9054r.get(this.f9044b);
        if (c2736a == null || !c2736a.m5227C()) {
            return;
        }
        int i5 = ((C0899a) c2736a.m5253m()).f3511i.f3519k;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException("Index (" + i4 + ") is out of bound of [0, " + i5 + ')');
        }
        if (c2736a.m5228D()) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed");
        }
        C2736A c2736a2 = c2654t.f9045i;
        c2736a2.f9330s = true;
        ((C2974r) AbstractC2739D.m5298v(c2736a)).m5674t((C2736A) ((C0899a) c2736a.m5253m()).get(i4), j4);
        c2736a2.f9330s = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [w0.r] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [T.k] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // p177o0.InterfaceC2629L
    /* JADX INFO: renamed from: d */
    public final void mo5092d(C3257r c3257r) {
        C0751v c0751v;
        AbstractC1363k abstractC1363k;
        EnumC2790o0 enumC2790o0;
        C2736A c2736a = (C2736A) this.f9043a.f9054r.get(this.f9044b);
        if (c2736a == null || (c0751v = c2736a.f9309C) == null || (abstractC1363k = (AbstractC1363k) c0751v.f3046f) == null) {
            return;
        }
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
            if ((abstractC1363k4.f4905l & 262144) != 0) {
                AbstractC1363k abstractC1363k5 = abstractC1363k4;
                while (true) {
                    if (abstractC1363k5 != null) {
                        if ((abstractC1363k5.f4904k & 262144) != 0) {
                            ?? c0902d2 = 0;
                            ?? M5282f = abstractC1363k5;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC2792p0) {
                                    InterfaceC2792p0 interfaceC2792p0 = (InterfaceC2792p0) M5282f;
                                    boolean zEquals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(interfaceC2792p0.mo2529l());
                                    EnumC2790o0 enumC2790o1 = EnumC2790o0.f9558j;
                                    if (zEquals) {
                                        c3257r.mo64h(interfaceC2792p0);
                                        enumC2790o0 = enumC2790o1;
                                    } else {
                                        enumC2790o0 = EnumC2790o0.f9557i;
                                    }
                                    if (enumC2790o0 != EnumC2790o0.f9559k) {
                                        if (enumC2790o0 == enumC2790o1) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M5282f.f4904k & 262144) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k6 = ((AbstractC2779j) M5282f).f9542w;
                                    int i4 = 0;
                                    M5282f = M5282f;
                                    c0902d2 = c0902d2;
                                    while (abstractC1363k6 != null) {
                                        if ((abstractC1363k6.f4904k & 262144) != 0) {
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
}
