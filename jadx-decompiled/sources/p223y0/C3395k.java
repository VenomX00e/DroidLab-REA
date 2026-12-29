package p223y0;

import p005B.AbstractC0025a;
import p026F0.C0449d;

/* JADX INFO: renamed from: y0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3395k {

    /* JADX INFO: renamed from: a */
    public final C0449d f11484a;

    /* JADX INFO: renamed from: b */
    public final int f11485b;

    /* JADX INFO: renamed from: c */
    public final int f11486c;

    public C3395k(C0449d c0449d, int i4, int i5) {
        this.f11484a = c0449d;
        this.f11485b = i4;
        this.f11486c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3395k)) {
            return false;
        }
        C3395k c3395k = (C3395k) obj;
        return this.f11484a.equals(c3395k.f11484a) && this.f11485b == c3395k.f11485b && this.f11486c == c3395k.f11486c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11486c) + AbstractC0025a.m40b(this.f11485b, this.f11484a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.f11484a + ", startIndex=" + this.f11485b + ", endIndex=" + this.f11486c + ')';
    }
}
