package p023E2;

import java.util.Set;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p156j3.C2359v;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0420m {

    /* JADX INFO: renamed from: a */
    public final boolean f2062a;

    /* JADX INFO: renamed from: b */
    public final EnumC0426s f2063b;

    /* JADX INFO: renamed from: c */
    public final float f2064c;

    /* JADX INFO: renamed from: d */
    public final float f2065d;

    /* JADX INFO: renamed from: e */
    public final float f2066e;

    /* JADX INFO: renamed from: f */
    public final boolean f2067f;

    /* JADX INFO: renamed from: g */
    public final int f2068g;

    /* JADX INFO: renamed from: h */
    public final float f2069h;

    /* JADX INFO: renamed from: i */
    public final long f2070i;

    /* JADX INFO: renamed from: j */
    public final boolean f2071j;

    /* JADX INFO: renamed from: k */
    public final float f2072k;

    /* JADX INFO: renamed from: l */
    public final boolean f2073l;

    /* JADX INFO: renamed from: m */
    public final boolean f2074m;

    /* JADX INFO: renamed from: n */
    public final Set f2075n;

    /* JADX INFO: renamed from: o */
    public final Set f2076o;

    public C0420m(boolean z4, EnumC0426s enumC0426s, float f, float f4, float f5, boolean z5, int i4, float f6, long j4, boolean z6, float f7, boolean z7, boolean z8, int i5) {
        boolean z9 = (i5 & 1) != 0 ? true : z4;
        EnumC0426s enumC0426s2 = (i5 & 2) != 0 ? EnumC0426s.f2104j : enumC0426s;
        float f8 = (i5 & 4) != 0 ? 0.45f : f;
        float f9 = (i5 & 8) != 0 ? 1.0f : f4;
        float f10 = (i5 & 16) != 0 ? 0.82f : f5;
        boolean z10 = (i5 & 64) != 0 ? false : z5;
        int i6 = (i5 & 128) != 0 ? 2 : i4;
        float f11 = (i5 & 256) != 0 ? 1.0f : f6;
        long j5 = (i5 & 512) != 0 ? 2000L : j4;
        boolean z11 = (i5 & 1024) != 0 ? false : z6;
        float f12 = (i5 & 2048) == 0 ? f7 : 1.0f;
        boolean z12 = (i5 & 4096) != 0 ? true : z7;
        boolean z13 = (i5 & 8192) == 0 ? z8 : false;
        this.f2062a = z9;
        this.f2063b = enumC0426s2;
        this.f2064c = f8;
        this.f2065d = f9;
        this.f2066e = f10;
        this.f2067f = z10;
        this.f2068g = i6;
        this.f2069h = f11;
        this.f2070i = j5;
        this.f2071j = z11;
        this.f2072k = f12;
        this.f2073l = z12;
        this.f2074m = z13;
        C2359v c2359v = C2359v.f8138i;
        this.f2075n = c2359v;
        this.f2076o = c2359v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0420m)) {
            return false;
        }
        C0420m c0420m = (C0420m) obj;
        return this.f2062a == c0420m.f2062a && this.f2063b == c0420m.f2063b && Float.compare(this.f2064c, c0420m.f2064c) == 0 && Float.compare(this.f2065d, c0420m.f2065d) == 0 && Float.compare(this.f2066e, c0420m.f2066e) == 0 && this.f2067f == c0420m.f2067f && this.f2068g == c0420m.f2068g && Float.compare(this.f2069h, c0420m.f2069h) == 0 && this.f2070i == c0420m.f2070i && this.f2071j == c0420m.f2071j && Float.compare(this.f2072k, c0420m.f2072k) == 0 && this.f2073l == c0420m.f2073l && this.f2074m == c0420m.f2074m && AbstractC3284h.m5894a(this.f2075n, c0420m.f2075n) && AbstractC3284h.m5894a(this.f2076o, c0420m.f2076o);
    }

    public final int hashCode() {
        return this.f2076o.hashCode() + ((this.f2075n.hashCode() + AbstractC1489d.m2662l(AbstractC1489d.m2662l(AbstractC1489d.m2662l(AbstractC1489d.m2658h(this.f2072k, AbstractC1489d.m2662l(AbstractC1489d.m2663m(this.f2070i, AbstractC1489d.m2658h(this.f2069h, AbstractC0025a.m40b(this.f2068g, AbstractC1489d.m2662l(AbstractC0025a.m40b(0, AbstractC1489d.m2658h(this.f2066e, AbstractC1489d.m2658h(this.f2065d, AbstractC1489d.m2658h(this.f2064c, (this.f2063b.hashCode() + (Boolean.hashCode(this.f2062a) * 31)) * 31, 31), 31), 31), 31), 31, this.f2067f), 31), 31), 31), 31, this.f2071j), 31), 31, this.f2073l), 31, this.f2074m), 31, false)) * 31);
    }

    public final String toString() {
        return "OverlaySettings(enabled=" + this.f2062a + ", physicalEdge=" + this.f2063b + ", edgeBias=" + this.f2064c + ", sizeScale=" + this.f2065d + ", opacity=" + this.f2066e + ", tint=0, blurEnabled=" + this.f2067f + ", hapticIntensity=" + this.f2068g + ", animationSpeed=" + this.f2069h + ", hudTimeoutMs=" + this.f2070i + ", leftHanded=" + this.f2071j + ", gestureSensitivity=" + this.f2072k + ", inertialFling=" + this.f2073l + ", debugOverlay=" + this.f2074m + ", developerMode=false, extraPackages=" + this.f2075n + ", disabledPackages=" + this.f2076o + ")";
    }
}
