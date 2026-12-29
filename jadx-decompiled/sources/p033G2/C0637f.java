package p033G2;

import java.util.Map;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p156j3.C2358u;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: G2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0637f {

    /* JADX INFO: renamed from: a */
    public final long f2650a;

    /* JADX INFO: renamed from: b */
    public final String f2651b;

    /* JADX INFO: renamed from: c */
    public final String f2652c;

    /* JADX INFO: renamed from: d */
    public final float f2653d;

    /* JADX INFO: renamed from: e */
    public final String f2654e;

    /* JADX INFO: renamed from: f */
    public final float f2655f;

    /* JADX INFO: renamed from: g */
    public final float f2656g;

    /* JADX INFO: renamed from: h */
    public final float f2657h;

    /* JADX INFO: renamed from: i */
    public final float f2658i;

    /* JADX INFO: renamed from: j */
    public final float f2659j;

    /* JADX INFO: renamed from: k */
    public final Map f2660k;

    public C0637f(long j4, String str, String str2, float f, String str3, float f4, float f5, float f6, float f7, float f8, Map map) {
        AbstractC3284h.m5898e(str, "focusPoint");
        AbstractC3284h.m5898e(str2, "sound");
        AbstractC3284h.m5898e(str3, "haptic");
        this.f2650a = j4;
        this.f2651b = str;
        this.f2652c = str2;
        this.f2653d = f;
        this.f2654e = str3;
        this.f2655f = f4;
        this.f2656g = f5;
        this.f2657h = f6;
        this.f2658i = f7;
        this.f2659j = f8;
        this.f2660k = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0637f)) {
            return false;
        }
        C0637f c0637f = (C0637f) obj;
        return this.f2650a == c0637f.f2650a && AbstractC3284h.m5894a(this.f2651b, c0637f.f2651b) && AbstractC3284h.m5894a(this.f2652c, c0637f.f2652c) && Float.compare(this.f2653d, c0637f.f2653d) == 0 && AbstractC3284h.m5894a(this.f2654e, c0637f.f2654e) && Float.compare(this.f2655f, c0637f.f2655f) == 0 && Float.compare(this.f2656g, c0637f.f2656g) == 0 && Float.compare(this.f2657h, c0637f.f2657h) == 0 && Float.compare(this.f2658i, c0637f.f2658i) == 0 && Float.compare(this.f2659j, c0637f.f2659j) == 0 && AbstractC3284h.m5894a(this.f2660k, c0637f.f2660k);
    }

    public final int hashCode() {
        return this.f2660k.hashCode() + AbstractC1489d.m2658h(this.f2659j, AbstractC1489d.m2658h(this.f2658i, AbstractC1489d.m2658h(this.f2657h, AbstractC1489d.m2658h(this.f2656g, AbstractC1489d.m2658h(this.f2655f, AbstractC0025a.m41c(AbstractC1489d.m2658h(this.f2653d, AbstractC0025a.m41c(AbstractC0025a.m41c(Long.hashCode(this.f2650a) * 31, 31, this.f2651b), 31, this.f2652c), 31), 31, this.f2654e), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "FxParameters(durationMs=" + this.f2650a + ", focusPoint=" + this.f2651b + ", sound=" + this.f2652c + ", soundVolume=" + this.f2653d + ", haptic=" + this.f2654e + ", glowIntensity=" + this.f2655f + ", beamThickness=" + this.f2656g + ", pixelSize=" + this.f2657h + ", gravityStrength=" + this.f2658i + ", density=" + this.f2659j + ", customParams=" + this.f2660k + ")";
    }

    public /* synthetic */ C0637f(long j4, String str, String str2, float f, String str3, float f4, float f5, float f6, float f7, float f8, int i4) {
        this((i4 & 1) != 0 ? 350L : j4, (i4 & 2) != 0 ? "center" : str, (i4 & 4) != 0 ? "crt_power_down" : str2, (i4 & 8) != 0 ? 0.6f : f, (i4 & 16) != 0 ? "subtle" : str3, (i4 & 32) != 0 ? 1.0f : f4, (i4 & 64) != 0 ? 1.0f : f5, (i4 & 128) != 0 ? 16.0f : f6, (i4 & 256) != 0 ? 1.0f : f7, (i4 & 512) != 0 ? 1.0f : f8, C2358u.f8137i);
    }
}
