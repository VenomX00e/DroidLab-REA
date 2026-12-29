package p123c0;

import android.graphics.Paint;
import android.graphics.Shader;
import p002A1.C0017c;
import p008B2.C0039g;
import p045J0.EnumC0914j;
import p068O1.C1122A;
import p107Z.AbstractC1504a;
import p107Z.C1506c;
import p107Z.C1509f;
import p112a0.AbstractC1550I;
import p112a0.AbstractC1570n;
import p112a0.C1567k;
import p112a0.C1574r;
import p112a0.InterfaceC1546E;
import p112a0.InterfaceC1571o;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: c0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1848b implements InterfaceC1850d {

    /* JADX INFO: renamed from: i */
    public final C1847a f6421i;

    /* JADX INFO: renamed from: j */
    public final C0039g f6422j;

    /* JADX INFO: renamed from: k */
    public C1122A f6423k;

    /* JADX INFO: renamed from: l */
    public C1122A f6424l;

    public C1848b() {
        C1851e c1851e = new C1851e();
        C1847a c1847a = new C1847a();
        c1847a.f6417a = AbstractC1849c.f6425a;
        c1847a.f6418b = EnumC0914j.f3546i;
        c1847a.f6419c = c1851e;
        c1847a.f6420d = 0L;
        this.f6421i = c1847a;
        this.f6422j = new C0039g(this);
    }

    /* JADX INFO: renamed from: b */
    public static C1122A m3741b(C1848b c1848b, long j4, AbstractC1849c abstractC1849c, int i4) {
        C1122A c1122aM3750e = c1848b.m3750e(abstractC1849c);
        if (!C1574r.m2987c(((long) ((Paint) c1122aM3750e.f4139b).getColor()) << 32, j4)) {
            c1122aM3750e.m2008e(j4);
        }
        if (((Shader) c1122aM3750e.f4140c) != null) {
            c1122aM3750e.m2010g(null);
        }
        if (!AbstractC3284h.m5894a((C1567k) c1122aM3750e.f4141d, null)) {
            c1122aM3750e.m2009f(null);
        }
        if (c1122aM3750e.f4138a != i4) {
            c1122aM3750e.m2007d(i4);
        }
        if (((Paint) c1122aM3750e.f4139b).isFilterBitmap()) {
            return c1122aM3750e;
        }
        ((Paint) c1122aM3750e.f4139b).setFilterBitmap(true);
        return c1122aM3750e;
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: F */
    public final void mo3742F(long j4, long j5, long j6) {
        this.f6421i.f6419c.mo2934e(C1506c.m2722d(j5), C1506c.m2723e(j5), C1509f.m2739d(j6) + C1506c.m2722d(j5), C1509f.m2737b(j6) + C1506c.m2723e(j5), m3741b(this, j4, C1852f.f6426b, 3));
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: I */
    public final void mo3743I(AbstractC1550I abstractC1550I, float f, long j4, float f4) {
        this.f6421i.f6419c.mo2937i(f, j4, m3749d(abstractC1550I, C1852f.f6426b, f4, null, 3, 1));
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: J */
    public final void mo3744J(long j4, float f, float f4, long j5, long j6, C1853g c1853g) {
        this.f6421i.f6419c.mo2942n(C1506c.m2722d(j5), C1506c.m2723e(j5), C1509f.m2739d(j6) + C1506c.m2722d(j5), C1509f.m2737b(j6) + C1506c.m2723e(j5), f, f4, m3741b(this, j4, c1853g, 3));
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: L */
    public final void mo3745L(long j4, long j5, long j6, long j7, AbstractC1849c abstractC1849c) {
        this.f6421i.f6419c.mo2944p(C1506c.m2722d(j5), C1506c.m2723e(j5), C1509f.m2739d(j6) + C1506c.m2722d(j5), C1509f.m2737b(j6) + C1506c.m2723e(j5), AbstractC1504a.m2714b(j7), AbstractC1504a.m2715c(j7), m3741b(this, j4, abstractC1849c, 3));
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: N */
    public final void mo3746N(long j4, long j5, long j6, float f, int i4) {
        InterfaceC1571o interfaceC1571o = this.f6421i.f6419c;
        C1122A c1122aM2963c = this.f6424l;
        if (c1122aM2963c == null) {
            c1122aM2963c = AbstractC1570n.m2963c();
            c1122aM2963c.m2013j(1);
            this.f6424l = c1122aM2963c;
        }
        Paint paint = (Paint) c1122aM2963c.f4139b;
        if (!C1574r.m2987c(((long) paint.getColor()) << 32, j4)) {
            c1122aM2963c.m2008e(j4);
        }
        if (((Shader) c1122aM2963c.f4140c) != null) {
            c1122aM2963c.m2010g(null);
        }
        if (!AbstractC3284h.m5894a((C1567k) c1122aM2963c.f4141d, null)) {
            c1122aM2963c.m2009f(null);
        }
        if (c1122aM2963c.f4138a != 3) {
            c1122aM2963c.m2007d(3);
        }
        if (paint.getStrokeWidth() != f) {
            ((Paint) c1122aM2963c.f4139b).setStrokeWidth(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) c1122aM2963c.f4139b).setStrokeMiter(4.0f);
        }
        if (c1122aM2963c.m2004a() != i4) {
            c1122aM2963c.m2011h(i4);
        }
        if (c1122aM2963c.m2005b() != 0) {
            c1122aM2963c.m2012i();
        }
        if (!paint.isFilterBitmap()) {
            ((Paint) c1122aM2963c.f4139b).setFilterBitmap(true);
        }
        interfaceC1571o.mo2947s(j5, j6, c1122aM2963c);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: R */
    public final void mo3747R(AbstractC1570n abstractC1570n, long j4, long j5, long j6, float f, AbstractC1849c abstractC1849c) {
        this.f6421i.f6419c.mo2944p(C1506c.m2722d(j4), C1506c.m2723e(j4), C1509f.m2739d(j5) + C1506c.m2722d(j4), C1509f.m2737b(j5) + C1506c.m2723e(j4), AbstractC1504a.m2714b(j6), AbstractC1504a.m2715c(j6), m3749d(abstractC1570n, abstractC1849c, f, null, 3, 1));
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: Y */
    public final void mo3748Y(long j4, long j5, long j6, AbstractC1849c abstractC1849c, int i4) {
        this.f6421i.f6419c.mo2930a(C1506c.m2722d(j5), C1506c.m2723e(j5), C1509f.m2739d(j6) + C1506c.m2722d(j5), C1509f.m2737b(j6) + C1506c.m2723e(j5), m3741b(this, j4, abstractC1849c, i4));
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f6421i.f6417a.mo1705a();
    }

    /* JADX INFO: renamed from: d */
    public final C1122A m3749d(AbstractC1570n abstractC1570n, AbstractC1849c abstractC1849c, float f, C1567k c1567k, int i4, int i5) {
        C1122A c1122aM3750e = m3750e(abstractC1849c);
        if (abstractC1570n != null) {
            abstractC1570n.mo2864g(f, mo3767c(), c1122aM3750e);
        } else {
            if (((Shader) c1122aM3750e.f4140c) != null) {
                c1122aM3750e.m2010g(null);
            }
            long color = ((long) ((Paint) c1122aM3750e.f4139b).getColor()) << 32;
            long j4 = C1574r.f5398b;
            if (!C1574r.m2987c(color, j4)) {
                c1122aM3750e.m2008e(j4);
            }
            if (((Paint) c1122aM3750e.f4139b).getAlpha() / 255.0f != f) {
                c1122aM3750e.m2006c(f);
            }
        }
        if (!AbstractC3284h.m5894a((C1567k) c1122aM3750e.f4141d, c1567k)) {
            c1122aM3750e.m2009f(c1567k);
        }
        if (c1122aM3750e.f4138a != i4) {
            c1122aM3750e.m2007d(i4);
        }
        if (((Paint) c1122aM3750e.f4139b).isFilterBitmap() == i5) {
            return c1122aM3750e;
        }
        ((Paint) c1122aM3750e.f4139b).setFilterBitmap(true ^ (i5 == 0));
        return c1122aM3750e;
    }

    /* JADX INFO: renamed from: e */
    public final C1122A m3750e(AbstractC1849c abstractC1849c) {
        if (AbstractC3284h.m5894a(abstractC1849c, C1852f.f6426b)) {
            C1122A c1122a = this.f6423k;
            if (c1122a != null) {
                return c1122a;
            }
            C1122A c1122aM2963c = AbstractC1570n.m2963c();
            c1122aM2963c.m2013j(0);
            this.f6423k = c1122aM2963c;
            return c1122aM2963c;
        }
        if (!(abstractC1849c instanceof C1853g)) {
            throw new C0017c();
        }
        C1122A c1122aM2963c2 = this.f6424l;
        if (c1122aM2963c2 == null) {
            c1122aM2963c2 = AbstractC1570n.m2963c();
            c1122aM2963c2.m2013j(1);
            this.f6424l = c1122aM2963c2;
        }
        Paint paint = (Paint) c1122aM2963c2.f4139b;
        float strokeWidth = paint.getStrokeWidth();
        C1853g c1853g = (C1853g) abstractC1849c;
        float f = c1853g.f6427b;
        if (strokeWidth != f) {
            ((Paint) c1122aM2963c2.f4139b).setStrokeWidth(f);
        }
        int iM2004a = c1122aM2963c2.m2004a();
        int i4 = c1853g.f6428c;
        if (iM2004a != i4) {
            c1122aM2963c2.m2011h(i4);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) c1122aM2963c2.f4139b).setStrokeMiter(4.0f);
        }
        if (c1122aM2963c2.m2005b() == 0) {
            return c1122aM2963c2;
        }
        c1122aM2963c2.m2012i();
        return c1122aM2963c2;
    }

    @Override // p123c0.InterfaceC1850d
    public final EnumC0914j getLayoutDirection() {
        return this.f6421i.f6418b;
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: h0 */
    public final void mo3751h0(AbstractC1570n abstractC1570n, long j4, long j5, float f, AbstractC1849c abstractC1849c) {
        this.f6421i.f6419c.mo2930a(C1506c.m2722d(j4), C1506c.m2723e(j4), C1509f.m2739d(j5) + C1506c.m2722d(j4), C1509f.m2737b(j5) + C1506c.m2723e(j4), m3749d(abstractC1570n, abstractC1849c, f, null, 3, 1));
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f6421i.f6417a.mo1707k();
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: q */
    public final void mo3752q(InterfaceC1546E interfaceC1546E, AbstractC1570n abstractC1570n, float f, AbstractC1849c abstractC1849c, int i4) {
        this.f6421i.f6419c.mo2931b(interfaceC1546E, m3749d(abstractC1570n, abstractC1849c, f, null, i4, 1));
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: t */
    public final void mo3753t(long j4, float f, long j5, AbstractC1849c abstractC1849c) {
        this.f6421i.f6419c.mo2937i(f, j5, m3741b(this, j4, abstractC1849c, 3));
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: y */
    public final C0039g mo3754y() {
        return this.f6422j;
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: z */
    public final void mo3755z(InterfaceC1546E interfaceC1546E, long j4, AbstractC1849c abstractC1849c) {
        this.f6421i.f6419c.mo2931b(interfaceC1546E, m3741b(this, j4, abstractC1849c, 3));
    }
}
