package p018D2;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: D2.P2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0220P2 {

    /* JADX INFO: renamed from: a */
    public final int f786a;

    /* JADX INFO: renamed from: b */
    public final int f787b;

    /* JADX INFO: renamed from: c */
    public final boolean f788c;

    public C0220P2(int i4, int i5, boolean z4) {
        this.f786a = i4;
        this.f787b = i5;
        this.f788c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0220P2)) {
            return false;
        }
        C0220P2 c0220p2 = (C0220P2) obj;
        return this.f786a == c0220p2.f786a && this.f787b == c0220p2.f787b && this.f788c == c0220p2.f788c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f788c) + AbstractC0025a.m40b(this.f787b, Integer.hashCode(this.f786a) * 31, 31);
    }

    public final String toString() {
        return "ProgressSnapshot(progress=" + this.f786a + ", max=" + this.f787b + ", indeterminate=" + this.f788c + ")";
    }
}
