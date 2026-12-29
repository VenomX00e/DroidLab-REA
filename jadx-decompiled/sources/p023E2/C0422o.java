package p023E2;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0422o {

    /* JADX INFO: renamed from: a */
    public final boolean f2080a;

    /* JADX INFO: renamed from: b */
    public final EnumC0430w f2081b;

    /* JADX INFO: renamed from: c */
    public final String f2082c;

    /* JADX INFO: renamed from: d */
    public final String f2083d;

    /* JADX INFO: renamed from: e */
    public final String f2084e;

    /* JADX INFO: renamed from: f */
    public final float f2085f;

    public C0422o(boolean z4, EnumC0430w enumC0430w, String str, String str2, String str3, float f) {
        AbstractC3284h.m5898e(enumC0430w, "parameter");
        AbstractC3284h.m5898e(str2, "valueText");
        AbstractC3284h.m5898e(str3, "modeText");
        this.f2080a = z4;
        this.f2081b = enumC0430w;
        this.f2082c = str;
        this.f2083d = str2;
        this.f2084e = str3;
        this.f2085f = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0422o)) {
            return false;
        }
        C0422o c0422o = (C0422o) obj;
        return this.f2080a == c0422o.f2080a && this.f2081b == c0422o.f2081b && AbstractC3284h.m5894a(this.f2082c, c0422o.f2082c) && AbstractC3284h.m5894a(this.f2083d, c0422o.f2083d) && AbstractC3284h.m5894a(this.f2084e, c0422o.f2084e) && Float.compare(this.f2085f, c0422o.f2085f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2085f) + AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c((this.f2081b.hashCode() + (Boolean.hashCode(this.f2080a) * 31)) * 31, 31, this.f2082c), 31, this.f2083d), 31, this.f2084e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HudState(visible=");
        sb.append(this.f2080a);
        sb.append(", parameter=");
        sb.append(this.f2081b);
        sb.append(", title=");
        AbstractC0025a.m57s(sb, this.f2082c, ", valueText=", this.f2083d, ", modeText=");
        sb.append(this.f2084e);
        sb.append(", normalized=");
        sb.append(this.f2085f);
        sb.append(")");
        return sb.toString();
    }
}
