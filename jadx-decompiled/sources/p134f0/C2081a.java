package p134f0;

import android.graphics.Bitmap;
import p045J0.C0911g;
import p045J0.C0913i;
import p045J0.EnumC0914j;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p107Z.C1509f;
import p112a0.C1563g;
import p123c0.C1848b;
import p123c0.InterfaceC1850d;
import p186q0.C2738C;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2081a {

    /* JADX INFO: renamed from: a */
    public float f7213a;

    /* JADX INFO: renamed from: b */
    public EnumC0914j f7214b;

    /* JADX INFO: renamed from: c */
    public final C1563g f7215c;

    /* JADX INFO: renamed from: d */
    public final long f7216d;

    /* JADX INFO: renamed from: e */
    public final long f7217e;

    /* JADX INFO: renamed from: f */
    public float f7218f;

    public C2081a(C1563g c1563g, long j4) {
        int i4;
        int i5;
        Bitmap bitmap = c1563g.f5381a;
        this.f7213a = 1.0f;
        this.f7214b = EnumC0914j.f3546i;
        this.f7215c = c1563g;
        this.f7216d = j4;
        if (((int) 0) < 0 || ((int) 0) < 0 || (i4 = (int) (j4 >> 32)) < 0 || (i5 = (int) (4294967295L & j4)) < 0 || i4 > bitmap.getWidth() || i5 > bitmap.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f7217e = j4;
        this.f7218f = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m4304a(C2738C c2738c, long j4, float f) {
        C1848b c1848b = c2738c.f9346i;
        if (this.f7213a != f) {
            this.f7218f = f;
            this.f7213a = f;
        }
        EnumC0914j layoutDirection = c2738c.getLayoutDirection();
        if (this.f7214b != layoutDirection) {
            this.f7214b = layoutDirection;
        }
        float fM2739d = C1509f.m2739d(c1848b.mo3767c()) - C1509f.m2739d(j4);
        float fM2737b = C1509f.m2737b(c1848b.mo3767c()) - C1509f.m2737b(j4);
        ((C1496k) c1848b.f6422j.f98j).m2703w(0.0f, 0.0f, fM2739d, fM2737b);
        if (f > 0.0f) {
            try {
                if (C1509f.m2739d(j4) > 0.0f && C1509f.m2737b(j4) > 0.0f) {
                    InterfaceC1850d.m3760V(c2738c, this.f7215c, this.f7216d, AbstractC3457a.m6040e(Math.round(C1509f.m2739d(c1848b.mo3767c())), Math.round(C1509f.m2737b(c1848b.mo3767c()))), this.f7218f, null, 328);
                }
            } finally {
                ((C1496k) c1848b.f6422j.f98j).m2703w(-0.0f, -0.0f, -fM2739d, -fM2737b);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2081a)) {
            return false;
        }
        C2081a c2081a = (C2081a) obj;
        return this.f7215c.equals(c2081a.f7215c) && C0911g.m1714a(0L, 0L) && C0913i.m1718a(this.f7216d, c2081a.f7216d);
    }

    public final int hashCode() {
        return Integer.hashCode(1) + AbstractC1489d.m2663m(this.f7216d, AbstractC1489d.m2663m(0L, this.f7215c.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "BitmapPainter(image=" + this.f7215c + ", srcOffset=" + ((Object) C0911g.m1717d(0L)) + ", srcSize=" + ((Object) C0913i.m1719b(this.f7216d)) + ", filterQuality=" + ((Object) "Low") + ')';
    }
}
