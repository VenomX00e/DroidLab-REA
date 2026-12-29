package p228z0;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: z0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3474j {

    /* JADX INFO: renamed from: a */
    public final int f11762a;

    /* JADX INFO: renamed from: b */
    public final int f11763b;

    /* JADX INFO: renamed from: c */
    public final boolean f11764c;

    public C3474j(int i4, int i5, boolean z4) {
        this.f11762a = i4;
        this.f11763b = i5;
        this.f11764c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3474j)) {
            return false;
        }
        C3474j c3474j = (C3474j) obj;
        return this.f11762a == c3474j.f11762a && this.f11763b == c3474j.f11763b && this.f11764c == c3474j.f11764c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f11764c) + AbstractC0025a.m40b(this.f11763b, Integer.hashCode(this.f11762a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f11762a + ", end=" + this.f11763b + ", isRtl=" + this.f11764c + ')';
    }
}
