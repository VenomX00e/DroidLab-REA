package p013C2;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0125m0 {

    /* JADX INFO: renamed from: a */
    public final String f369a;

    /* JADX INFO: renamed from: b */
    public final int f370b;

    /* JADX INFO: renamed from: c */
    public final int f371c;

    public C0125m0(int i4, int i5, String str) {
        AbstractC3284h.m5898e(str, "text");
        this.f369a = str;
        this.f370b = i4;
        this.f371c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0125m0)) {
            return false;
        }
        C0125m0 c0125m0 = (C0125m0) obj;
        return AbstractC3284h.m5894a(this.f369a, c0125m0.f369a) && this.f370b == c0125m0.f370b && this.f371c == c0125m0.f371c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f371c) + AbstractC0025a.m40b(this.f370b, this.f369a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextState(text=");
        sb.append(this.f369a);
        sb.append(", selStart=");
        sb.append(this.f370b);
        sb.append(", selEnd=");
        return AbstractC0025a.m50l(sb, this.f371c, ")");
    }
}
