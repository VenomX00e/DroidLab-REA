package p217x;

import android.os.Trace;
import java.util.List;
import p045J0.C0905a;
import p069O2.C1187x;
import p079R.C1293k;
import p156j3.C2357t;
import p162l.C2488j0;
import p177o0.C2631N;
import p177o0.InterfaceC2629L;
import p213w0.C3257r;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p222y.C3376u;

/* JADX INFO: renamed from: x.F */
/* JADX INFO: loaded from: classes.dex */
public final class C3304F implements InterfaceC3329v {

    /* JADX INFO: renamed from: i */
    public final int f11181i;

    /* JADX INFO: renamed from: j */
    public final long f11182j;

    /* JADX INFO: renamed from: k */
    public final C1187x f11183k;

    /* JADX INFO: renamed from: l */
    public InterfaceC2629L f11184l;

    /* JADX INFO: renamed from: m */
    public boolean f11185m;

    /* JADX INFO: renamed from: n */
    public boolean f11186n;

    /* JADX INFO: renamed from: o */
    public boolean f11187o;

    /* JADX INFO: renamed from: p */
    public C1293k f11188p;

    /* JADX INFO: renamed from: q */
    public boolean f11189q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C2488j0 f11190r;

    public C3304F(C2488j0 c2488j0, int i4, long j4, C1187x c1187x) {
        this.f11190r = c2488j0;
        this.f11181i = i4;
        this.f11182j = j4;
        this.f11183k = c1187x;
    }

    @Override // p217x.InterfaceC3329v
    /* JADX INFO: renamed from: a */
    public final void mo5914a() {
        this.f11189q = true;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0159  */
    /* JADX INFO: renamed from: b */
    public final boolean m5915b(C3308a c3308a) {
        C1293k c1293k;
        if (m5916c()) {
            ((C3376u) ((C3321n) this.f11190r.f8627b).f11226b.mo135a()).getClass();
            InterfaceC2629L interfaceC2629L = this.f11184l;
            long j4 = 0;
            C1187x c1187x = this.f11183k;
            if (interfaceC2629L != null) {
                j4 = 0;
            } else {
                long j5 = c1187x.f4425a;
                long jM5920a = c3308a.m5920a();
                if ((!this.f11189q || jM5920a <= 0) && j5 >= jM5920a) {
                    return true;
                }
                long jNanoTime = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:compose");
                try {
                    m5917d();
                    Trace.endSection();
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    long j6 = c1187x.f4425a;
                    if (j6 != 0) {
                        long j7 = 4;
                        jNanoTime2 = (jNanoTime2 / j7) + ((j6 / j7) * ((long) 3));
                    }
                    c1187x.f4425a = jNanoTime2;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            if (!this.f11189q) {
                if (!this.f11187o) {
                    if (c3308a.m5920a() <= j4) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        InterfaceC2629L interfaceC2629L2 = this.f11184l;
                        if (interfaceC2629L2 == null) {
                            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
                        }
                        C3295s c3295s = new C3295s();
                        interfaceC2629L2.mo5092d(new C3257r(3, c3295s));
                        List list = (List) c3295s.f11164i;
                        if (list != null) {
                            c1293k = new C1293k();
                            c1293k.f4687e = this;
                            c1293k.f4685c = list;
                            c1293k.f4686d = new List[list.size()];
                            if (list.isEmpty()) {
                                throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                            }
                        } else {
                            c1293k = null;
                        }
                        this.f11188p = c1293k;
                        this.f11187o = true;
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                C1293k c1293k2 = this.f11188p;
                if (c1293k2 != null) {
                    List[] listArr = (List[]) c1293k2.f4686d;
                    int i4 = c1293k2.f4683a;
                    List list2 = (List) c1293k2.f4685c;
                    if (i4 < list2.size()) {
                        if (((C3304F) c1293k2.f4687e).f11186n) {
                            throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:nested");
                        while (c1293k2.f4683a < list2.size()) {
                            try {
                                if (listArr[c1293k2.f4683a] == null) {
                                    if (c3308a.m5920a() <= j4) {
                                        Trace.endSection();
                                        return true;
                                    }
                                    int i5 = c1293k2.f4683a;
                                    ((C3330w) list2.get(i5)).getClass();
                                    listArr[i5] = C2357t.f8136i;
                                }
                                List list3 = listArr[c1293k2.f4683a];
                                AbstractC3284h.m5895b(list3);
                                while (c1293k2.f4684b < list3.size()) {
                                    if (((C3304F) list3.get(c1293k2.f4684b)).m5915b(c3308a)) {
                                        Trace.endSection();
                                        return true;
                                    }
                                    c1293k2.f4684b++;
                                }
                                c1293k2.f4684b = 0;
                                c1293k2.f4683a++;
                            } catch (Throwable th3) {
                                Trace.endSection();
                                throw th3;
                            }
                        }
                        Trace.endSection();
                    }
                }
            }
            if (!this.f11185m) {
                long j8 = this.f11182j;
                int i6 = (int) (3 & j8);
                int i7 = (((i6 & 2) >> 1) * 3) + ((i6 & 1) << 1);
                if ((((int) (j8 >> 33)) & ((1 << (i7 + 13)) - 1)) - 1 != 0) {
                    if ((((1 << (18 - i7)) - 1) & ((int) (j8 >> (i7 + 46)))) - 1 != 0) {
                        long j9 = c1187x.f4426b;
                        long jM5920a2 = c3308a.m5920a();
                        if ((!this.f11189q || jM5920a2 <= j4) && j9 >= jM5920a2) {
                            return true;
                        }
                        long jNanoTime3 = System.nanoTime();
                        Trace.beginSection("compose:lazy:prefetch:measure");
                        try {
                            m5918e(j8);
                            Trace.endSection();
                            long jNanoTime4 = System.nanoTime() - jNanoTime3;
                            long j10 = c1187x.f4426b;
                            if (j10 != j4) {
                                long j11 = 4;
                                jNanoTime4 = (jNanoTime4 / j11) + ((j10 / j11) * ((long) 3));
                            }
                            c1187x.f4426b = jNanoTime4;
                            return false;
                        } catch (Throwable th4) {
                            Trace.endSection();
                            throw th4;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5916c() {
        if (this.f11186n) {
            return false;
        }
        int iM5952c = ((C3376u) ((C3321n) this.f11190r.f8627b).f11226b.mo135a()).m5952c();
        int i4 = this.f11181i;
        return i4 >= 0 && i4 < iM5952c;
    }

    @Override // p217x.InterfaceC3329v
    public final void cancel() {
        if (this.f11186n) {
            return;
        }
        this.f11186n = true;
        InterfaceC2629L interfaceC2629L = this.f11184l;
        if (interfaceC2629L != null) {
            interfaceC2629L.mo5089a();
        }
        this.f11184l = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m5917d() {
        if (!m5916c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
        }
        if (this.f11184l != null) {
            throw new IllegalArgumentException("Request was already composed!");
        }
        C2488j0 c2488j0 = this.f11190r;
        C3376u c3376u = (C3376u) ((C3321n) c2488j0.f8627b).f11226b.mo135a();
        int i4 = this.f11181i;
        Object objM5953d = c3376u.m5953d(i4);
        this.f11184l = ((C2631N) c2488j0.f8628c).m5093a().m5119g(objM5953d, ((C3321n) c2488j0.f8627b).m5924a(i4, objM5953d));
    }

    /* JADX INFO: renamed from: e */
    public final void m5918e(long j4) {
        if (this.f11186n) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.f11185m) {
            throw new IllegalArgumentException("Request was already measured!");
        }
        this.f11185m = true;
        InterfaceC2629L interfaceC2629L = this.f11184l;
        if (interfaceC2629L == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
        }
        int iMo5090b = interfaceC2629L.mo5090b();
        for (int i4 = 0; i4 < iMo5090b; i4++) {
            interfaceC2629L.mo5091c(j4, i4);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.f11181i);
        sb.append(", constraints = ");
        sb.append((Object) C0905a.m1700k(this.f11182j));
        sb.append(", isComposed = ");
        sb.append(this.f11184l != null);
        sb.append(", isMeasured = ");
        sb.append(this.f11185m);
        sb.append(", isCanceled = ");
        sb.append(this.f11186n);
        sb.append(" }");
        return sb.toString();
    }
}
