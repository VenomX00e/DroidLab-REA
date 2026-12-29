package p018D2;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.O2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0216O2 {

    /* JADX INFO: renamed from: a */
    public final String f757a;

    /* JADX INFO: renamed from: b */
    public final String f758b;

    /* JADX INFO: renamed from: c */
    public final String f759c;

    /* JADX INFO: renamed from: d */
    public final String f760d;

    /* JADX INFO: renamed from: e */
    public final String f761e;

    /* JADX INFO: renamed from: f */
    public final float f762f;

    /* JADX INFO: renamed from: g */
    public final float f763g;

    /* JADX INFO: renamed from: h */
    public final float f764h;

    /* JADX INFO: renamed from: i */
    public final float f765i;

    /* JADX INFO: renamed from: j */
    public final float f766j;

    /* JADX INFO: renamed from: k */
    public final boolean f767k;

    /* JADX INFO: renamed from: l */
    public final boolean f768l;

    /* JADX INFO: renamed from: m */
    public final boolean f769m;

    /* JADX INFO: renamed from: n */
    public final String f770n;

    /* JADX INFO: renamed from: o */
    public final float f771o;

    /* JADX INFO: renamed from: p */
    public final boolean f772p;

    /* JADX INFO: renamed from: q */
    public final boolean f773q;

    public C0216O2(String str, String str2, String str3, String str4, String str5, float f, float f4, float f5, float f6, float f7, boolean z4, boolean z5, boolean z6, String str6, float f8, boolean z7, boolean z8) {
        this.f757a = str;
        this.f758b = str2;
        this.f759c = str3;
        this.f760d = str4;
        this.f761e = str5;
        this.f762f = f;
        this.f763g = f4;
        this.f764h = f5;
        this.f765i = f6;
        this.f766j = f7;
        this.f767k = z4;
        this.f768l = z5;
        this.f769m = z6;
        this.f770n = str6;
        this.f771o = f8;
        this.f772p = z7;
        this.f773q = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0216O2)) {
            return false;
        }
        C0216O2 c0216o2 = (C0216O2) obj;
        return AbstractC3284h.m5894a(this.f757a, c0216o2.f757a) && AbstractC3284h.m5894a(this.f758b, c0216o2.f758b) && AbstractC3284h.m5894a(this.f759c, c0216o2.f759c) && AbstractC3284h.m5894a(this.f760d, c0216o2.f760d) && AbstractC3284h.m5894a(this.f761e, c0216o2.f761e) && Float.compare(this.f762f, c0216o2.f762f) == 0 && Float.compare(this.f763g, c0216o2.f763g) == 0 && Float.compare(this.f764h, c0216o2.f764h) == 0 && Float.compare(this.f765i, c0216o2.f765i) == 0 && Float.compare(this.f766j, c0216o2.f766j) == 0 && this.f767k == c0216o2.f767k && this.f768l == c0216o2.f768l && this.f769m == c0216o2.f769m && AbstractC3284h.m5894a(this.f770n, c0216o2.f770n) && Float.compare(this.f771o, c0216o2.f771o) == 0 && this.f772p == c0216o2.f772p && this.f773q == c0216o2.f773q;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f773q) + AbstractC1489d.m2662l(AbstractC1489d.m2658h(this.f771o, AbstractC0025a.m41c(AbstractC1489d.m2662l(AbstractC1489d.m2662l(AbstractC1489d.m2662l(AbstractC1489d.m2658h(this.f766j, AbstractC1489d.m2658h(this.f765i, AbstractC1489d.m2658h(this.f764h, AbstractC1489d.m2658h(this.f763g, AbstractC1489d.m2658h(this.f762f, AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c(this.f757a.hashCode() * 31, 31, this.f758b), 31, this.f759c), 31, this.f760d), 31, this.f761e), 31), 31), 31), 31), 31), 31, this.f767k), 31, this.f768l), 31, this.f769m), 31, this.f770n), 31), 31, this.f772p);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("Config(mode=", this.f757a, ", style=", this.f758b, ", theme=");
        AbstractC0025a.m57s(sbM52n, this.f759c, ", orientation=", this.f760d, ", position=");
        sbM52n.append(this.f761e);
        sbM52n.append(", thicknessDp=");
        sbM52n.append(this.f762f);
        sbM52n.append(", lengthPercent=");
        sbM52n.append(this.f763g);
        sbM52n.append(", radiusDp=");
        sbM52n.append(this.f764h);
        sbM52n.append(", edgeBiasDp=");
        sbM52n.append(this.f765i);
        sbM52n.append(", radialOffsetX=");
        sbM52n.append(this.f766j);
        sbM52n.append(", showPercentage=");
        sbM52n.append(this.f767k);
        sbM52n.append(", showTrack=");
        sbM52n.append(this.f768l);
        sbM52n.append(", useAppColor=");
        sbM52n.append(this.f769m);
        sbM52n.append(", percentagePosition=");
        sbM52n.append(this.f770n);
        sbM52n.append(", percentageEdgeBiasDp=");
        sbM52n.append(this.f771o);
        sbM52n.append(", hideInFullscreen=");
        sbM52n.append(this.f772p);
        sbM52n.append(", hideOnComplete=");
        sbM52n.append(this.f773q);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
