package p028F2;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: F2.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0542u0 {

    /* JADX INFO: renamed from: a */
    public final int f2474a;

    /* JADX INFO: renamed from: b */
    public final int f2475b;

    /* JADX INFO: renamed from: c */
    public final int f2476c;

    public C0542u0(int i4, int i5, int i6) {
        this.f2474a = i4;
        this.f2475b = i5;
        this.f2476c = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0542u0)) {
            return false;
        }
        C0542u0 c0542u0 = (C0542u0) obj;
        return this.f2474a == c0542u0.f2474a && this.f2475b == c0542u0.f2475b && this.f2476c == c0542u0.f2476c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2476c) + AbstractC0025a.m40b(this.f2475b, Integer.hashCode(this.f2474a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("W(r=");
        sb.append(this.f2474a);
        sb.append(", c=");
        sb.append(this.f2475b);
        sb.append(", len=");
        return AbstractC0025a.m50l(sb, this.f2476c, ")");
    }
}
