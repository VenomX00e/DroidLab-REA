package p035H;

import p008B2.C0039g;
import p044J.C0902d;
import p071P.C1193c;
import p079R.AbstractC1278A;
import p079R.AbstractC1290h;
import p079R.AbstractC1298p;
import p079R.AbstractC1302t;
import p079R.AbstractC1308z;
import p079R.InterfaceC1307y;
import p176o.C2615x;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: H.I */
/* JADX INFO: loaded from: classes.dex */
public final class C0669I extends AbstractC1308z implements InterfaceC0706a1 {

    /* JADX INFO: renamed from: j */
    public final AbstractC3285i f2792j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC0687R0 f2793k;

    /* JADX INFO: renamed from: l */
    public C0665G f2794l = new C0665G();

    /* JADX WARN: Multi-variable type inference failed */
    public C0669I(InterfaceC3202a interfaceC3202a, InterfaceC0687R0 interfaceC0687R0) {
        this.f2792j = (AbstractC3285i) interfaceC3202a;
        this.f2793k = interfaceC0687R0;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1290b() {
        return this.f2794l;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: c */
    public final void mo1291c(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f2794l = (C0665G) abstractC1278A;
    }

    /* JADX INFO: renamed from: g */
    public final C0665G m1292g(C0665G c0665g, AbstractC1290h abstractC1290h, boolean z4, InterfaceC3202a interfaceC3202a) throws Throwable {
        InterfaceC0687R0 interfaceC0687R0;
        boolean z5;
        boolean z6;
        int i4;
        C0665G c0665g2 = c0665g;
        boolean z7 = true;
        if (!c0665g2.m1288c(this, abstractC1290h)) {
            C2615x c2615x = new C2615x();
            C0039g c0039g = AbstractC0689S0.f2868a;
            C1193c c1193c = (C1193c) c0039g.get();
            if (c1193c == null) {
                c1193c = new C1193c();
                c0039g.m96O(c1193c);
            }
            int i5 = c1193c.f4442a;
            C0902d c0902dM1406z = C0713d.m1406z();
            int i6 = c0902dM1406z.f3519k;
            if (i6 > 0) {
                Object[] objArr = c0902dM1406z.f3517i;
                int i7 = 0;
                do {
                    ((C0739p) objArr[i7]).m1427b();
                    i7++;
                } while (i7 < i6);
            }
            try {
                c1193c.f4442a = i5 + 1;
                Object objM2332e = AbstractC1302t.m2332e(new C0667H(this, c1193c, c2615x, i5), interfaceC3202a);
                c1193c.f4442a = i5;
                int i8 = c0902dM1406z.f3519k;
                if (i8 > 0) {
                    Object[] objArr2 = c0902dM1406z.f3517i;
                    int i9 = 0;
                    do {
                        ((C0739p) objArr2[i9]).m1426a();
                        i9++;
                    } while (i9 < i8);
                }
                Object obj = AbstractC1298p.f4705b;
                synchronized (obj) {
                    try {
                        AbstractC1290h abstractC1290hM2312k = AbstractC1298p.m2312k();
                        Object obj2 = c0665g2.f2781f;
                        if (obj2 == C0665G.f2777h || (interfaceC0687R0 = this.f2793k) == null || !interfaceC0687R0.mo1360a(objM2332e, obj2)) {
                            C0665G c0665g3 = this.f2794l;
                            synchronized (obj) {
                                AbstractC1278A abstractC1278AM2314m = AbstractC1298p.m2314m(c0665g3, this);
                                abstractC1278AM2314m.mo1286a(c0665g3);
                                abstractC1278AM2314m.f4639a = abstractC1290hM2312k.mo2268d();
                                c0665g2 = (C0665G) abstractC1278AM2314m;
                                c0665g2.f2780e = c2615x;
                                c0665g2.f2782g = c0665g2.m1289d(this, abstractC1290hM2312k);
                                c0665g2.f2781f = objM2332e;
                            }
                            return c0665g2;
                        }
                        c0665g2.f2780e = c2615x;
                        c0665g2.f2782g = c0665g2.m1289d(this, abstractC1290hM2312k);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C1193c c1193c2 = (C1193c) AbstractC0689S0.f2868a.get();
                if (c1193c2 == null || c1193c2.f4442a != 0) {
                    return c0665g2;
                }
                AbstractC1298p.m2312k().mo2276m();
                synchronized (obj) {
                    AbstractC1290h abstractC1290hM2312k2 = AbstractC1298p.m2312k();
                    c0665g2.f2778c = abstractC1290hM2312k2.mo2268d();
                    c0665g2.f2779d = abstractC1290hM2312k2.mo2272h();
                    return c0665g2;
                }
            } catch (Throwable th2) {
                int i10 = c0902dM1406z.f3519k;
                if (i10 > 0) {
                    Object[] objArr3 = c0902dM1406z.f3517i;
                    int i11 = 0;
                    do {
                        ((C0739p) objArr3[i11]).m1426a();
                        i11++;
                    } while (i11 < i10);
                }
                throw th2;
            }
        }
        if (z4) {
            C0902d c0902dM1406z2 = C0713d.m1406z();
            int i12 = c0902dM1406z2.f3519k;
            if (i12 > 0) {
                Object[] objArr4 = c0902dM1406z2.f3517i;
                int i13 = 0;
                do {
                    ((C0739p) objArr4[i13]).m1427b();
                    i13++;
                } while (i13 < i12);
            }
            try {
                C2615x c2615x2 = c0665g2.f2780e;
                C0039g c0039g2 = AbstractC0689S0.f2868a;
                C1193c c1193c3 = (C1193c) c0039g2.get();
                if (c1193c3 == null) {
                    c1193c3 = new C1193c();
                    c0039g2.m96O(c1193c3);
                }
                int i14 = c1193c3.f4442a;
                Object[] objArr5 = c2615x2.f8967b;
                int[] iArr = c2615x2.f8968c;
                long[] jArr = c2615x2.f8966a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j4 = jArr[i15];
                        long[] jArr2 = jArr;
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8;
                            int i17 = 8 - ((~(i15 - length)) >>> 31);
                            int i18 = 0;
                            while (i18 < i17) {
                                if ((j4 & 255) < 128) {
                                    int i19 = (i15 << 3) + i18;
                                    z6 = z7;
                                    try {
                                        InterfaceC1307y interfaceC1307y = (InterfaceC1307y) objArr5[i19];
                                        i4 = i16;
                                        c1193c3.f4442a = i14 + iArr[i19];
                                        InterfaceC3204c interfaceC3204cMo2270f = abstractC1290h.mo2270f();
                                        if (interfaceC3204cMo2270f != null) {
                                            interfaceC3204cMo2270f.mo64h(interfaceC1307y);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        int i20 = c0902dM1406z2.f3519k;
                                        if (i20 > 0) {
                                            Object[] objArr6 = c0902dM1406z2.f3517i;
                                            int i21 = 0;
                                            do {
                                                ((C0739p) objArr6[i21]).m1426a();
                                                i21++;
                                            } while (i21 < i20);
                                        }
                                        throw th;
                                    }
                                } else {
                                    z6 = z7;
                                    i4 = i16;
                                }
                                j4 >>= i4;
                                i18++;
                                i16 = i4;
                                z7 = z6;
                            }
                            z5 = z7;
                            if (i17 != i16) {
                                break;
                            }
                        } else {
                            z5 = z7;
                        }
                        if (i15 == length) {
                            break;
                        }
                        i15++;
                        jArr = jArr2;
                        z7 = z5;
                    }
                }
                c1193c3.f4442a = i14;
                int i22 = c0902dM1406z2.f3519k;
                if (i22 > 0) {
                    Object[] objArr7 = c0902dM1406z2.f3517i;
                    int i23 = 0;
                    do {
                        ((C0739p) objArr7[i23]).m1426a();
                        i23++;
                    } while (i23 < i22);
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return c0665g2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [v3.a, w3.i] */
    @Override // p035H.InterfaceC0706a1
    public final Object getValue() {
        InterfaceC3204c interfaceC3204cMo2270f = AbstractC1298p.m2312k().mo2270f();
        if (interfaceC3204cMo2270f != null) {
            interfaceC3204cMo2270f.mo64h(this);
        }
        AbstractC1290h abstractC1290hM2312k = AbstractC1298p.m2312k();
        return m1292g((C0665G) AbstractC1298p.m2311j(this.f2794l, abstractC1290hM2312k), abstractC1290hM2312k, true, this.f2792j).f2781f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [v3.a, w3.i] */
    /* JADX INFO: renamed from: h */
    public final C0665G m1293h() {
        AbstractC1290h abstractC1290hM2312k = AbstractC1298p.m2312k();
        return m1292g((C0665G) AbstractC1298p.m2311j(this.f2794l, abstractC1290hM2312k), abstractC1290hM2312k, false, this.f2792j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        C0665G c0665g = (C0665G) AbstractC1298p.m2310i(this.f2794l);
        sb.append(c0665g.m1288c(this, AbstractC1298p.m2312k()) ? String.valueOf(c0665g.f2781f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
