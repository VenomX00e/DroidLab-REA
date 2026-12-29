package p035H;

import p044J.C0902d;
import p079R.AbstractC1278A;
import p079R.AbstractC1290h;
import p079R.AbstractC1298p;
import p079R.InterfaceC1307y;
import p176o.AbstractC2586E;
import p176o.C2615x;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.G */
/* JADX INFO: loaded from: classes.dex */
public final class C0665G extends AbstractC1278A {

    /* JADX INFO: renamed from: h */
    public static final Object f2777h = new Object();

    /* JADX INFO: renamed from: c */
    public int f2778c;

    /* JADX INFO: renamed from: d */
    public int f2779d;

    /* JADX INFO: renamed from: e */
    public C2615x f2780e;

    /* JADX INFO: renamed from: f */
    public Object f2781f;

    /* JADX INFO: renamed from: g */
    public int f2782g;

    public C0665G() {
        C2615x c2615x = AbstractC2586E.f8882a;
        AbstractC3284h.m5896c(c2615x, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f2780e = c2615x;
        this.f2781f = f2777h;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: a */
    public final void mo1286a(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        C0665G c0665g = (C0665G) abstractC1278A;
        this.f2780e = c0665g.f2780e;
        this.f2781f = c0665g.f2781f;
        this.f2782g = c0665g.f2782g;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1287b() {
        return new C0665G();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1288c(C0669I c0669i, AbstractC1290h abstractC1290h) {
        boolean z4;
        boolean z5;
        Object obj = AbstractC1298p.f4705b;
        synchronized (obj) {
            z4 = true;
            z5 = (this.f2778c == abstractC1290h.mo2268d() && this.f2779d == abstractC1290h.mo2272h()) ? false : true;
        }
        if (this.f2781f == f2777h || (z5 && this.f2782g != m1289d(c0669i, abstractC1290h))) {
            z4 = false;
        }
        if (!z4 || !z5) {
            return z4;
        }
        synchronized (obj) {
            this.f2778c = abstractC1290h.mo2268d();
            this.f2779d = abstractC1290h.mo2272h();
        }
        return z4;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [v3.a, w3.i] */
    /* JADX INFO: renamed from: d */
    public final int m1289d(C0669I c0669i, AbstractC1290h abstractC1290h) throws Throwable {
        C2615x c2615x;
        int i4;
        int i5;
        Object[] objArr;
        int i6;
        int i7;
        int iIdentityHashCode;
        int i8;
        Object[] objArr2;
        int i9;
        int i10;
        int i11;
        AbstractC1278A abstractC1278AM2311j;
        synchronized (AbstractC1298p.f4705b) {
            c2615x = this.f2780e;
        }
        int i12 = 7;
        if (c2615x.f8970e == 0) {
            return 7;
        }
        C0902d c0902dM1406z = C0713d.m1406z();
        int i13 = c0902dM1406z.f3519k;
        int i14 = 1;
        if (i13 > 0) {
            Object[] objArr3 = c0902dM1406z.f3517i;
            int i15 = 0;
            do {
                ((C0739p) objArr3[i15]).m1427b();
                i15++;
            } while (i15 < i13);
        }
        try {
            Object[] objArr4 = c2615x.f8967b;
            int[] iArr = c2615x.f8968c;
            long[] jArr = c2615x.f8966a;
            int length = jArr.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i16 = 0;
                while (true) {
                    long j4 = jArr[i16];
                    if ((((~j4) << i12) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i17 = 8;
                        int i18 = 8 - ((~(i16 - length)) >>> 31);
                        int i19 = 0;
                        while (i19 < i18) {
                            if ((j4 & 255) < 128) {
                                int i20 = (i16 << 3) + i19;
                                i11 = i17;
                                InterfaceC1307y interfaceC1307y = (InterfaceC1307y) objArr4[i20];
                                if (iArr[i20] == i14) {
                                    if (interfaceC1307y instanceof C0669I) {
                                        C0669I c0669i2 = (C0669I) interfaceC1307y;
                                        try {
                                            i4 = 0;
                                            try {
                                                abstractC1278AM2311j = c0669i2.m1292g((C0665G) AbstractC1298p.m2311j(c0669i2.f2794l, abstractC1290h), abstractC1290h, false, c0669i2.f2792j);
                                            } catch (Throwable th) {
                                                th = th;
                                                i5 = c0902dM1406z.f3519k;
                                                if (i5 > 0) {
                                                    objArr = c0902dM1406z.f3517i;
                                                    i6 = i4;
                                                    do {
                                                        ((C0739p) objArr[i6]).m1426a();
                                                        i6++;
                                                    } while (i6 < i5);
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i4 = 0;
                                            i5 = c0902dM1406z.f3519k;
                                            if (i5 > 0) {
                                                objArr = c0902dM1406z.f3517i;
                                                i6 = i4;
                                                do {
                                                    ((C0739p) objArr[i6]).m1426a();
                                                    i6++;
                                                } while (i6 < i5);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        abstractC1278AM2311j = AbstractC1298p.m2311j(interfaceC1307y.mo1290b(), abstractC1290h);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(abstractC1278AM2311j)) * 31) + abstractC1278AM2311j.f4639a;
                                }
                                j4 >>= i11;
                                i19++;
                                i14 = i14;
                                i17 = i11;
                            } else {
                                i11 = i17;
                            }
                            j4 >>= i11;
                            i19++;
                            i14 = i14;
                            i17 = i11;
                        }
                        i10 = i14;
                        i7 = 0;
                        if (i18 != i17) {
                            break;
                        }
                    } else {
                        i10 = i14;
                        i7 = 0;
                    }
                    if (i16 != length) {
                        i16++;
                        i12 = i12;
                        i14 = i10;
                    } else {
                        i12 = iIdentityHashCode;
                    }
                }
                i8 = c0902dM1406z.f3519k;
                if (i8 > 0) {
                    objArr2 = c0902dM1406z.f3517i;
                    i9 = i7;
                    do {
                        ((C0739p) objArr2[i9]).m1426a();
                        i9++;
                    } while (i9 < i8);
                }
                return iIdentityHashCode;
            }
            i7 = 0;
            iIdentityHashCode = i12;
            i8 = c0902dM1406z.f3519k;
            if (i8 > 0) {
                objArr2 = c0902dM1406z.f3517i;
                i9 = i7;
                do {
                    ((C0739p) objArr2[i9]).m1426a();
                    i9++;
                } while (i9 < i8);
            }
            return iIdentityHashCode;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
