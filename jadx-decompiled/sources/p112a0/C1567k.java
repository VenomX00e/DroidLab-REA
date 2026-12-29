package p112a0;

import android.graphics.ColorFilter;
import p195s.AbstractC3030Y;

/* JADX INFO: renamed from: a0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1567k {

    /* JADX INFO: renamed from: a */
    public final ColorFilter f5387a;

    /* JADX INFO: renamed from: b */
    public final long f5388b;

    /* JADX INFO: renamed from: c */
    public final int f5389c;

    public C1567k(long j4, int i4, ColorFilter colorFilter) {
        this.f5387a = colorFilter;
        this.f5388b = j4;
        this.f5389c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1567k)) {
            return false;
        }
        C1567k c1567k = (C1567k) obj;
        return C1574r.m2987c(this.f5388b, c1567k.f5388b) && this.f5389c == c1567k.f5389c;
    }

    public final int hashCode() {
        int i4 = C1574r.f5404h;
        return Integer.hashCode(this.f5389c) + (Long.hashCode(this.f5388b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        AbstractC3030Y.m5731b(this.f5388b, sb, ", blendMode=");
        int i4 = this.f5389c;
        if (i4 == 0) {
            str = "Clear";
        } else if (i4 == 1) {
            str = "Src";
        } else if (i4 == 2) {
            str = "Dst";
        } else if (i4 == 3) {
            str = "SrcOver";
        } else if (i4 == 4) {
            str = "DstOver";
        } else if (i4 == 5) {
            str = "SrcIn";
        } else if (i4 == 6) {
            str = "DstIn";
        } else if (i4 == 7) {
            str = "SrcOut";
        } else if (i4 == 8) {
            str = "DstOut";
        } else if (i4 == 9) {
            str = "SrcAtop";
        } else if (i4 == 10) {
            str = "DstAtop";
        } else if (i4 == 11) {
            str = "Xor";
        } else if (i4 == 12) {
            str = "Plus";
        } else if (i4 == 13) {
            str = "Modulate";
        } else if (i4 == 14) {
            str = "Screen";
        } else if (i4 == 15) {
            str = "Overlay";
        } else if (i4 == 16) {
            str = "Darken";
        } else if (i4 == 17) {
            str = "Lighten";
        } else if (i4 == 18) {
            str = "ColorDodge";
        } else if (i4 == 19) {
            str = "ColorBurn";
        } else if (i4 == 20) {
            str = "HardLight";
        } else if (i4 == 21) {
            str = "Softlight";
        } else if (i4 == 22) {
            str = "Difference";
        } else if (i4 == 23) {
            str = "Exclusion";
        } else if (i4 == 24) {
            str = "Multiply";
        } else if (i4 == 25) {
            str = "Hue";
        } else if (i4 == 26) {
            str = "Saturation";
        } else if (i4 == 27) {
            str = "Color";
        } else {
            str = i4 == 28 ? "Luminosity" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
