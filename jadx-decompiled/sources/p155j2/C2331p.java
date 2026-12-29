package p155j2;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC1859a;
import p090T2.C1395b;
import p146h2.C2142a;
import p151i2.C2226d;
import p151i2.InterfaceC2225c;
import p160k2.C2418c;
import p160k2.C2421f;
import p160k2.C2422g;
import p160k2.C2423h;
import p160k2.C2439x;
import p197s2.HandlerC3065d;
import p220x2.InterfaceC3336a;

/* JADX INFO: renamed from: j2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2331p implements InterfaceC3336a {

    /* JADX INFO: renamed from: i */
    public final C2319d f8097i;

    /* JADX INFO: renamed from: j */
    public final int f8098j;

    /* JADX INFO: renamed from: k */
    public final C2317b f8099k;

    /* JADX INFO: renamed from: l */
    public final long f8100l;

    /* JADX INFO: renamed from: m */
    public final long f8101m;

    public C2331p(C2319d c2319d, int i4, C2317b c2317b, long j4, long j5) {
        this.f8097i = c2319d;
        this.f8098j = i4;
        this.f8099k = c2317b;
        this.f8100l = j4;
        this.f8101m = j5;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static C2418c m4522a(C2326k c2326k, AbstractC1859a abstractC1859a, int i4) {
        C2439x c2439x = abstractC1859a.f6493u;
        C2418c c2418c = c2439x == null ? null : c2439x.f8450l;
        if (c2418c != null && c2418c.f8374j) {
            int[] iArr = c2418c.f8376l;
            int i5 = 0;
            if (iArr == null) {
                int[] iArr2 = c2418c.f8378n;
                if (iArr2 != null) {
                    while (i5 < iArr2.length) {
                        if (iArr2[i5] != i4) {
                            i5++;
                        }
                    }
                    if (c2326k.f8090l < c2418c.f8377m) {
                        return c2418c;
                    }
                } else if (c2326k.f8090l < c2418c.f8377m) {
                    return c2418c;
                }
            } else {
                while (i5 < iArr.length) {
                    if (iArr[i5] != i4) {
                        i5++;
                    } else if (c2326k.f8090l < c2418c.f8377m) {
                        return c2418c;
                    }
                }
            }
        }
        return null;
    }

    @Override // p220x2.InterfaceC3336a
    /* JADX INFO: renamed from: j */
    public final void mo2758j(C1395b c1395b) {
        int i4;
        int i5;
        int i6;
        Exception exc;
        int i7;
        long j4;
        long j5;
        long j6 = this.f8100l;
        C2319d c2319d = this.f8097i;
        if (c2319d.m4497a()) {
            C2423h c2423h = (C2423h) C2422g.m4761b().f8406a;
            if (c2423h == null || c2423h.f8408j) {
                C2326k c2326k = (C2326k) c2319d.f8073j.get(this.f8099k);
                if (c2326k != null) {
                    InterfaceC2225c interfaceC2225c = c2326k.f8080b;
                    if (interfaceC2225c instanceof AbstractC1859a) {
                        AbstractC1859a abstractC1859a = (AbstractC1859a) interfaceC2225c;
                        int i8 = 0;
                        boolean z4 = j6 > 0;
                        int i9 = abstractC1859a.f6488p;
                        if (c2423h != null) {
                            z4 &= c2423h.f8409k;
                            i4 = c2423h.f8410l;
                            i5 = c2423h.f8411m;
                            i6 = c2423h.f8407i;
                            if (abstractC1859a.f6493u != null && !abstractC1859a.mo3788e()) {
                                C2418c c2418cM4522a = m4522a(c2326k, abstractC1859a, this.f8098j);
                                if (c2418cM4522a == null) {
                                    return;
                                }
                                boolean z5 = c2418cM4522a.f8375k && j6 > 0;
                                i5 = c2418cM4522a.f8377m;
                                z4 = z5;
                            }
                        } else {
                            i4 = 5000;
                            i5 = 100;
                            i6 = 0;
                        }
                        int i10 = i4;
                        int iElapsedRealtime = -1;
                        if (c1395b.m2463b()) {
                            i7 = 0;
                        } else {
                            synchronized (c1395b.f4991b) {
                                exc = (Exception) c1395b.f4994e;
                            }
                            if (exc instanceof C2226d) {
                                Status status = ((C2226d) exc).f7668i;
                                i8 = status.f6468i;
                                C2142a c2142a = status.f6471l;
                                if (c2142a != null) {
                                    i7 = c2142a.f7402j;
                                }
                            } else {
                                i8 = 101;
                            }
                            i7 = -1;
                        }
                        if (z4) {
                            long j7 = this.f8101m;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j7);
                            j4 = j6;
                            j5 = jCurrentTimeMillis;
                        } else {
                            j4 = 0;
                            j5 = 0;
                        }
                        C2332q c2332q = new C2332q(new C2421f(this.f8098j, i8, i7, j4, j5, null, null, i9, iElapsedRealtime), i6, i10, i5);
                        HandlerC3065d handlerC3065d = c2319d.f8076m;
                        handlerC3065d.sendMessage(handlerC3065d.obtainMessage(18, c2332q));
                    }
                }
            }
        }
    }
}
