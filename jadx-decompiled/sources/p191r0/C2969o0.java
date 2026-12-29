package p191r0;

import android.graphics.Outline;
import android.os.Build;
import p080R0.AbstractC1312d;
import p107Z.AbstractC1504a;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1508e;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1545D;
import p112a0.AbstractC1570n;
import p112a0.C1542A;
import p112a0.C1543B;
import p112a0.C1544C;
import p112a0.C1565i;
import p112a0.InterfaceC1546E;
import p112a0.InterfaceC1571o;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r0.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2969o0 {

    /* JADX INFO: renamed from: a */
    public boolean f10156a = true;

    /* JADX INFO: renamed from: b */
    public final Outline f10157b;

    /* JADX INFO: renamed from: c */
    public AbstractC1545D f10158c;

    /* JADX INFO: renamed from: d */
    public C1565i f10159d;

    /* JADX INFO: renamed from: e */
    public InterfaceC1546E f10160e;

    /* JADX INFO: renamed from: f */
    public boolean f10161f;

    /* JADX INFO: renamed from: g */
    public boolean f10162g;

    /* JADX INFO: renamed from: h */
    public InterfaceC1546E f10163h;

    /* JADX INFO: renamed from: i */
    public C1508e f10164i;

    /* JADX INFO: renamed from: j */
    public float f10165j;

    /* JADX INFO: renamed from: k */
    public long f10166k;

    /* JADX INFO: renamed from: l */
    public long f10167l;

    /* JADX INFO: renamed from: m */
    public boolean f10168m;

    public C2969o0() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f10157b = outline;
        this.f10166k = 0L;
        this.f10167l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX INFO: renamed from: a */
    public final void m5646a(InterfaceC1571o interfaceC1571o) {
        m5649d();
        InterfaceC1546E interfaceC1546E = this.f10160e;
        if (interfaceC1546E != null) {
            interfaceC1571o.mo2935f(interfaceC1546E);
            return;
        }
        float f = this.f10165j;
        if (f <= 0.0f) {
            interfaceC1571o.mo2936h(C1506c.m2722d(this.f10166k), C1506c.m2723e(this.f10166k), C1506c.m2722d(this.f10166k) + C1509f.m2739d(this.f10167l), C1506c.m2723e(this.f10166k) + C1509f.m2737b(this.f10167l), 1);
            return;
        }
        InterfaceC1546E interfaceC1546EM2964d = this.f10163h;
        C1508e c1508e = this.f10164i;
        if (interfaceC1546EM2964d != null) {
            long j4 = this.f10166k;
            long j5 = this.f10167l;
            if (c1508e != null && AbstractC1312d.m2392y(c1508e) && c1508e.f5260a == C1506c.m2722d(j4) && c1508e.f5261b == C1506c.m2723e(j4)) {
                if (c1508e.f5262c == C1509f.m2739d(j5) + C1506c.m2722d(j4)) {
                    if (c1508e.f5263d != C1509f.m2737b(j5) + C1506c.m2723e(j4) || AbstractC1504a.m2714b(c1508e.f5264e) != f) {
                        float fM2722d = C1506c.m2722d(this.f10166k);
                        float fM2723e = C1506c.m2723e(this.f10166k);
                        float fM2739d = C1509f.m2739d(this.f10167l) + C1506c.m2722d(this.f10166k);
                        float fM2737b = C1509f.m2737b(this.f10167l) + C1506c.m2723e(this.f10166k);
                        float f4 = this.f10165j;
                        long jM2825f = AbstractC1541a.m2825f(f4, f4);
                        long jM2825f2 = AbstractC1541a.m2825f(AbstractC1504a.m2714b(jM2825f), AbstractC1504a.m2715c(jM2825f));
                        C1508e c1508e2 = new C1508e(fM2722d, fM2723e, fM2739d, fM2737b, jM2825f2, jM2825f2, jM2825f2, jM2825f2);
                        if (interfaceC1546EM2964d == null) {
                            interfaceC1546EM2964d = AbstractC1570n.m2964d();
                        } else {
                            ((C1565i) interfaceC1546EM2964d).m2956h();
                        }
                        InterfaceC1546E.m2856b(interfaceC1546EM2964d, c1508e2);
                        this.f10164i = c1508e2;
                        this.f10163h = interfaceC1546EM2964d;
                    }
                } else {
                    float fM2722d2 = C1506c.m2722d(this.f10166k);
                    float fM2723e2 = C1506c.m2723e(this.f10166k);
                    float fM2739d2 = C1509f.m2739d(this.f10167l) + C1506c.m2722d(this.f10166k);
                    float fM2737b2 = C1509f.m2737b(this.f10167l) + C1506c.m2723e(this.f10166k);
                    float f5 = this.f10165j;
                    long jM2825f3 = AbstractC1541a.m2825f(f5, f5);
                    long jM2825f4 = AbstractC1541a.m2825f(AbstractC1504a.m2714b(jM2825f3), AbstractC1504a.m2715c(jM2825f3));
                    C1508e c1508e3 = new C1508e(fM2722d2, fM2723e2, fM2739d2, fM2737b2, jM2825f4, jM2825f4, jM2825f4, jM2825f4);
                    if (interfaceC1546EM2964d == null) {
                        interfaceC1546EM2964d = AbstractC1570n.m2964d();
                    } else {
                        ((C1565i) interfaceC1546EM2964d).m2956h();
                    }
                    InterfaceC1546E.m2856b(interfaceC1546EM2964d, c1508e3);
                    this.f10164i = c1508e3;
                    this.f10163h = interfaceC1546EM2964d;
                }
            } else {
                float fM2722d3 = C1506c.m2722d(this.f10166k);
                float fM2723e3 = C1506c.m2723e(this.f10166k);
                float fM2739d3 = C1509f.m2739d(this.f10167l) + C1506c.m2722d(this.f10166k);
                float fM2737b3 = C1509f.m2737b(this.f10167l) + C1506c.m2723e(this.f10166k);
                float f6 = this.f10165j;
                long jM2825f5 = AbstractC1541a.m2825f(f6, f6);
                long jM2825f6 = AbstractC1541a.m2825f(AbstractC1504a.m2714b(jM2825f5), AbstractC1504a.m2715c(jM2825f5));
                C1508e c1508e4 = new C1508e(fM2722d3, fM2723e3, fM2739d3, fM2737b3, jM2825f6, jM2825f6, jM2825f6, jM2825f6);
                if (interfaceC1546EM2964d == null) {
                    interfaceC1546EM2964d = AbstractC1570n.m2964d();
                } else {
                    ((C1565i) interfaceC1546EM2964d).m2956h();
                }
                InterfaceC1546E.m2856b(interfaceC1546EM2964d, c1508e4);
                this.f10164i = c1508e4;
                this.f10163h = interfaceC1546EM2964d;
            }
        } else {
            float fM2722d4 = C1506c.m2722d(this.f10166k);
            float fM2723e4 = C1506c.m2723e(this.f10166k);
            float fM2739d4 = C1509f.m2739d(this.f10167l) + C1506c.m2722d(this.f10166k);
            float fM2737b4 = C1509f.m2737b(this.f10167l) + C1506c.m2723e(this.f10166k);
            float f7 = this.f10165j;
            long jM2825f7 = AbstractC1541a.m2825f(f7, f7);
            long jM2825f8 = AbstractC1541a.m2825f(AbstractC1504a.m2714b(jM2825f7), AbstractC1504a.m2715c(jM2825f7));
            C1508e c1508e5 = new C1508e(fM2722d4, fM2723e4, fM2739d4, fM2737b4, jM2825f8, jM2825f8, jM2825f8, jM2825f8);
            if (interfaceC1546EM2964d == null) {
                interfaceC1546EM2964d = AbstractC1570n.m2964d();
            } else {
                ((C1565i) interfaceC1546EM2964d).m2956h();
            }
            InterfaceC1546E.m2856b(interfaceC1546EM2964d, c1508e5);
            this.f10164i = c1508e5;
            this.f10163h = interfaceC1546EM2964d;
        }
        interfaceC1571o.mo2935f(interfaceC1546EM2964d);
    }

    /* JADX INFO: renamed from: b */
    public final Outline m5647b() {
        m5649d();
        if (this.f10168m && this.f10156a) {
            return this.f10157b;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5648c(AbstractC1545D abstractC1545D, float f, boolean z4, long j4) {
        this.f10157b.setAlpha(f);
        boolean zM5894a = AbstractC3284h.m5894a(this.f10158c, abstractC1545D);
        boolean z5 = !zM5894a;
        if (!zM5894a) {
            this.f10158c = abstractC1545D;
            this.f10161f = true;
        }
        this.f10167l = j4;
        boolean z6 = abstractC1545D != null && z4;
        if (this.f10168m != z6) {
            this.f10168m = z6;
            this.f10161f = true;
        }
        return z5;
    }

    /* JADX INFO: renamed from: d */
    public final void m5649d() {
        if (this.f10161f) {
            this.f10166k = 0L;
            this.f10165j = 0.0f;
            this.f10160e = null;
            this.f10161f = false;
            this.f10162g = false;
            AbstractC1545D abstractC1545D = this.f10158c;
            Outline outline = this.f10157b;
            if (abstractC1545D == null || !this.f10168m || C1509f.m2739d(this.f10167l) <= 0.0f || C1509f.m2737b(this.f10167l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.f10156a = true;
            if (abstractC1545D instanceof C1543B) {
                C1507d c1507d = ((C1543B) abstractC1545D).f5334a;
                float f = c1507d.f5256a;
                float f4 = c1507d.f5257b;
                this.f10166k = AbstractC2686a.m5193e(f, f4);
                this.f10167l = AbstractC1541a.m2831k(c1507d.m2731c(), c1507d.m2730b());
                outline.setRect(Math.round(f), Math.round(f4), Math.round(c1507d.f5258c), Math.round(c1507d.f5259d));
                return;
            }
            if (!(abstractC1545D instanceof C1544C)) {
                if (abstractC1545D instanceof C1542A) {
                    m5650e(((C1542A) abstractC1545D).f5333a);
                    return;
                }
                return;
            }
            C1508e c1508e = ((C1544C) abstractC1545D).f5335a;
            float fM2714b = AbstractC1504a.m2714b(c1508e.f5264e);
            float f5 = c1508e.f5260a;
            float f6 = c1508e.f5261b;
            this.f10166k = AbstractC2686a.m5193e(f5, f6);
            this.f10167l = AbstractC1541a.m2831k(c1508e.m2735b(), c1508e.m2734a());
            if (AbstractC1312d.m2392y(c1508e)) {
                this.f10157b.setRoundRect(Math.round(f5), Math.round(f6), Math.round(c1508e.f5262c), Math.round(c1508e.f5263d), fM2714b);
                this.f10165j = fM2714b;
                return;
            }
            C1565i c1565iM2964d = this.f10159d;
            if (c1565iM2964d == null) {
                c1565iM2964d = AbstractC1570n.m2964d();
                this.f10159d = c1565iM2964d;
            }
            c1565iM2964d.m2956h();
            InterfaceC1546E.m2856b(c1565iM2964d, c1508e);
            m5650e(c1565iM2964d);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5650e(InterfaceC1546E interfaceC1546E) {
        int i4 = Build.VERSION.SDK_INT;
        Outline outline = this.f10157b;
        if (i4 <= 28 && !((C1565i) interfaceC1546E).f5384a.isConvex()) {
            this.f10156a = false;
            outline.setEmpty();
            this.f10162g = true;
        } else {
            if (!(interfaceC1546E instanceof C1565i)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((C1565i) interfaceC1546E).f5384a);
            this.f10162g = !outline.canClip();
        }
        this.f10160e = interfaceC1546E;
    }
}
