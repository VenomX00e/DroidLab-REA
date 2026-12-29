package p013C2;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: C2.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0113g0 {

    /* JADX INFO: renamed from: a */
    public final int f330a;

    /* JADX INFO: renamed from: b */
    public final int f331b;

    /* JADX INFO: renamed from: c */
    public int f332c = 1;

    public C0113g0(int i4, int i5) {
        this.f330a = i4;
        this.f331b = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0113g0)) {
            return false;
        }
        C0113g0 c0113g0 = (C0113g0) obj;
        return this.f330a == c0113g0.f330a && this.f331b == c0113g0.f331b && this.f332c == c0113g0.f332c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f332c) + AbstractC0025a.m40b(this.f331b, Integer.hashCode(this.f330a) * 31, 31);
    }

    public final String toString() {
        int i4 = this.f332c;
        StringBuilder sb = new StringBuilder("RepeatState(startIndex=");
        sb.append(this.f330a);
        sb.append(", totalCount=");
        sb.append(this.f331b);
        sb.append(", currentIteration=");
        return AbstractC0025a.m50l(sb, i4, ")");
    }
}
