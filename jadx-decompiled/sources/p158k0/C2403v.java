package p158k0;

import java.util.ArrayList;
import p011C0.C0058e;
import p029F3.AbstractC0624y;
import p029F3.C0590g;
import p029F3.C0601l0;
import p035H.C0700Y;
import p044J.C0902d;
import p045J0.InterfaceC0906b;
import p087T.AbstractC1363k;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.C2549j;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p186q0.AbstractC2739D;
import p186q0.InterfaceC2782k0;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: k0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2403v extends AbstractC1363k implements InterfaceC0906b, InterfaceC2782k0 {

    /* JADX INFO: renamed from: C */
    public C2388g f8348C;

    /* JADX INFO: renamed from: v */
    public Object f8350v;

    /* JADX INFO: renamed from: w */
    public Object f8351w;

    /* JADX INFO: renamed from: x */
    public InterfaceC3206e f8352x;

    /* JADX INFO: renamed from: y */
    public C0601l0 f8353y;

    /* JADX INFO: renamed from: z */
    public C2388g f8354z = AbstractC2399r.f8337a;

    /* JADX INFO: renamed from: A */
    public final C0902d f8346A = new C0902d(new C2401t[16]);

    /* JADX INFO: renamed from: B */
    public final C0902d f8347B = new C0902d(new C2401t[16]);

    /* JADX INFO: renamed from: D */
    public long f8349D = 0;

    public C2403v(Object obj, Object obj2, InterfaceC3206e interfaceC3206e) {
        this.f8350v = obj;
        this.f8351w = obj2;
        this.f8352x = interfaceC3206e;
    }

    /* JADX INFO: renamed from: C0 */
    public final Object m4724C0(InterfaceC3206e interfaceC3206e, AbstractC2672i abstractC2672i) {
        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(abstractC2672i));
        c0590g.m1181r();
        C2401t c2401t = new C2401t(this, c0590g);
        synchronized (this.f8346A) {
            this.f8346A.m1675c(c2401t);
            new C2549j(AbstractC2350m.m4589r(AbstractC2350m.m4580i(c2401t, c2401t, interfaceC3206e)), EnumC2577a.f8847i).resumeWith(C2246m.f7694a);
        }
        c0590g.m1183t(new C0058e(12, c2401t));
        return c0590g.m1180q();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX INFO: renamed from: D0 */
    public final void m4725D0(C2388g c2388g, EnumC2389h enumC2389h) {
        C0902d c0902d;
        int i4;
        Object[] objArr;
        int i5;
        C2401t c2401t;
        C0590g c0590g;
        C0590g c0590g2;
        synchronized (this.f8346A) {
            C0902d c0902d2 = this.f8347B;
            c0902d2.m1676d(c0902d2.f3519k, this.f8346A);
        }
        try {
            int iOrdinal = enumC2389h.ordinal();
            if (iOrdinal == 0) {
                c0902d = this.f8347B;
                i4 = c0902d.f3519k;
                if (i4 > 0) {
                    objArr = c0902d.f3517i;
                    i5 = 0;
                    do {
                        c2401t = (C2401t) objArr[i5];
                        if (enumC2389h == c2401t.f8342l && (c0590g = c2401t.f8341k) != null) {
                            c2401t.f8341k = null;
                            c0590g.resumeWith(c2388g);
                        }
                        i5++;
                    } while (i5 < i4);
                }
            } else if (iOrdinal == 1) {
                C0902d c0902d3 = this.f8347B;
                int i6 = c0902d3.f3519k;
                if (i6 > 0) {
                    int i7 = i6 - 1;
                    Object[] objArr2 = c0902d3.f3517i;
                    do {
                        C2401t c2401t2 = (C2401t) objArr2[i7];
                        if (enumC2389h == c2401t2.f8342l && (c0590g2 = c2401t2.f8341k) != null) {
                            c2401t2.f8341k = null;
                            c0590g2.resumeWith(c2388g);
                        }
                        i7--;
                    } while (i7 >= 0);
                }
            } else if (iOrdinal == 2) {
                c0902d = this.f8347B;
                i4 = c0902d.f3519k;
                if (i4 > 0) {
                    objArr = c0902d.f3517i;
                    i5 = 0;
                    do {
                        c2401t = (C2401t) objArr[i5];
                        if (enumC2389h == c2401t.f8342l) {
                            c2401t.f8341k = null;
                            c0590g.resumeWith(c2388g);
                        }
                        i5++;
                    } while (i5 < i4);
                }
            }
        } finally {
            this.f8347B.m1680h();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m4726E0() {
        C0601l0 c0601l0 = this.f8353y;
        if (c0601l0 != null) {
            c0601l0.mo1137A(new C0700Y(3, "Pointer input was reset"));
            this.f8353y = null;
        }
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: X */
    public final void mo4727X() {
        m4726E0();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return AbstractC2739D.m5296t(this).f9335x.mo1705a();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: a0 */
    public final void mo4728a0() {
        C2388g c2388g = this.f8348C;
        if (c2388g == null) {
            return;
        }
        ?? r4 = c2388g.f8298a;
        int size = r4.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((C2394m) r4.get(i4)).f8310d) {
                ArrayList arrayList = new ArrayList(r4.size());
                int size2 = r4.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    C2394m c2394m = (C2394m) r4.get(i5);
                    long j4 = c2394m.f8307a;
                    long j5 = c2394m.f8309c;
                    long j6 = c2394m.f8308b;
                    float f = c2394m.f8311e;
                    boolean z4 = c2394m.f8310d;
                    arrayList.add(new C2394m(j4, j6, j5, false, f, j6, j5, z4, z4, 1, 0L));
                }
                C2388g c2388g2 = new C2388g(arrayList, null);
                this.f8354z = c2388g2;
                m4725D0(c2388g2, EnumC2389h.f8300i);
                m4725D0(c2388g2, EnumC2389h.f8301j);
                m4725D0(c2388g2, EnumC2389h.f8302k);
                this.f8348C = null;
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: e0 */
    public final void mo4729e0(C2388g c2388g, EnumC2389h enumC2389h, long j4) {
        this.f8349D = j4;
        if (enumC2389h == EnumC2389h.f8300i) {
            this.f8354z = c2388g;
        }
        if (this.f8353y == null) {
            this.f8353y = AbstractC0624y.m1215r(m2418q0(), null, new C2402u(this, null), 1);
        }
        m4725D0(c2388g, enumC2389h);
        ?? r4 = c2388g.f8298a;
        int size = r4.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (!AbstractC2400s.m4720c((C2394m) r4.get(i4))) {
                this.f8348C = c2388g;
            }
        }
        c2388g = null;
        this.f8348C = c2388g;
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: h */
    public final void mo4730h() {
        m4726E0();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return AbstractC2739D.m5296t(this).f9335x.mo1707k();
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: v0 */
    public final void mo2423v0() {
        m4726E0();
    }
}
