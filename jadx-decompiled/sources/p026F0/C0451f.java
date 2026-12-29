package p026F0;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p008B2.C0039g;
import p019D3.AbstractC0388i;
import p035H.AbstractC0689S0;
import p035H.C0669I;
import p040I0.C0826g;
import p068O1.C1122A;
import p107Z.C1506c;
import p107Z.C1509f;
import p112a0.AbstractC1550I;
import p112a0.AbstractC1570n;
import p112a0.C1551J;
import p112a0.C1554M;
import p123c0.AbstractC1849c;
import p123c0.C1852f;
import p123c0.C1853g;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0451f extends TextPaint {

    /* JADX INFO: renamed from: a */
    public C1122A f2157a;

    /* JADX INFO: renamed from: b */
    public C0826g f2158b;

    /* JADX INFO: renamed from: c */
    public int f2159c;

    /* JADX INFO: renamed from: d */
    public C1551J f2160d;

    /* JADX INFO: renamed from: e */
    public AbstractC1570n f2161e;

    /* JADX INFO: renamed from: f */
    public C0669I f2162f;

    /* JADX INFO: renamed from: g */
    public C1509f f2163g;

    /* JADX INFO: renamed from: h */
    public AbstractC1849c f2164h;

    /* JADX INFO: renamed from: a */
    public final C1122A m1042a() {
        C1122A c1122a = this.f2157a;
        if (c1122a != null) {
            return c1122a;
        }
        C1122A c1122a2 = new C1122A(this);
        this.f2157a = c1122a2;
        return c1122a2;
    }

    /* JADX INFO: renamed from: b */
    public final void m1043b(int i4) {
        if (i4 == this.f2159c) {
            return;
        }
        m1042a().m2007d(i4);
        this.f2159c = i4;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX INFO: renamed from: c */
    public final void m1044c(AbstractC1570n abstractC1570n, long j4, float f) {
        boolean z4;
        if (abstractC1570n == null) {
            this.f2162f = null;
            this.f2161e = null;
            this.f2163g = null;
            setShader(null);
            return;
        }
        if (abstractC1570n instanceof C1554M) {
            m1045d(AbstractC0388i.m911J(f, ((C1554M) abstractC1570n).f5371e));
            return;
        }
        if (abstractC1570n instanceof AbstractC1550I) {
            int i4 = 0;
            if (AbstractC3284h.m5894a(this.f2161e, abstractC1570n)) {
                C1509f c1509f = this.f2163g;
                if (!(c1509f == null ? false : C1509f.m2736a(c1509f.f5268a, j4))) {
                    if (j4 != 9205357640488583168L) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        this.f2161e = abstractC1570n;
                        this.f2163g = new C1509f(j4);
                        C0450e c0450e = new C0450e(abstractC1570n, j4, i4);
                        C0039g c0039g = AbstractC0689S0.f2868a;
                        this.f2162f = new C0669I(c0450e, null);
                    }
                }
            } else {
                if (j4 != 9205357640488583168L) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    this.f2161e = abstractC1570n;
                    this.f2163g = new C1509f(j4);
                    C0450e c0450e2 = new C0450e(abstractC1570n, j4, i4);
                    C0039g c0039g2 = AbstractC0689S0.f2868a;
                    this.f2162f = new C0669I(c0450e2, null);
                }
            }
            C1122A c1122aM1042a = m1042a();
            C0669I c0669i = this.f2162f;
            c1122aM1042a.m2010g(c0669i != null ? (Shader) c0669i.getValue() : null);
            AbstractC0456k.m1049a(this, f);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1045d(long j4) {
        if (j4 != 16) {
            setColor(AbstractC1570n.m2977r(j4));
            this.f2162f = null;
            this.f2161e = null;
            this.f2163g = null;
            setShader(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1046e(AbstractC1849c abstractC1849c) {
        if (abstractC1849c == null || AbstractC3284h.m5894a(this.f2164h, abstractC1849c)) {
            return;
        }
        this.f2164h = abstractC1849c;
        if (abstractC1849c.equals(C1852f.f6426b)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (abstractC1849c instanceof C1853g) {
            m1042a().m2013j(1);
            C1122A c1122aM1042a = m1042a();
            C1853g c1853g = (C1853g) abstractC1849c;
            ((Paint) c1122aM1042a.f4139b).setStrokeWidth(c1853g.f6427b);
            ((Paint) m1042a().f4139b).setStrokeMiter(4.0f);
            m1042a().m2012i();
            m1042a().m2011h(c1853g.f6428c);
            ((Paint) m1042a().f4139b).setPathEffect(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1047f(C1551J c1551j) {
        if (c1551j == null || AbstractC3284h.m5894a(this.f2160d, c1551j)) {
            return;
        }
        this.f2160d = c1551j;
        if (c1551j.equals(C1551J.f5357d)) {
            clearShadowLayer();
            return;
        }
        C1551J c1551j2 = this.f2160d;
        float f = c1551j2.f5360c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, C1506c.m2722d(c1551j2.f5359b), C1506c.m2723e(this.f2160d.f5359b), AbstractC1570n.m2977r(this.f2160d.f5358a));
    }

    /* JADX INFO: renamed from: g */
    public final void m1048g(C0826g c0826g) {
        if (c0826g == null || AbstractC3284h.m5894a(this.f2158b, c0826g)) {
            return;
        }
        this.f2158b = c0826g;
        int i4 = c0826g.f3242a;
        setUnderlineText((i4 | 1) == i4);
        int i5 = this.f2158b.f3242a;
        setStrikeThruText((i5 | 2) == i5);
    }
}
