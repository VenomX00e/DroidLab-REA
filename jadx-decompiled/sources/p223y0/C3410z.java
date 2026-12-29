package p223y0;

import p156j3.AbstractC2350m;

/* JADX INFO: renamed from: y0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C3410z {

    /* JADX INFO: renamed from: b */
    public static final long f11606b = AbstractC2350m.m4574c(0, 0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f11607c = 0;

    /* JADX INFO: renamed from: a */
    public final long f11608a;

    /* JADX INFO: renamed from: a */
    public static String m5974a(long j4) {
        return "TextRange(" + ((int) (j4 >> 32)) + ", " + ((int) (j4 & 4294967295L)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3410z) {
            return this.f11608a == ((C3410z) obj).f11608a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11608a);
    }

    public final String toString() {
        return m5974a(this.f11608a);
    }
}
