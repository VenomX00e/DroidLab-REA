package p213w0;

import p009B3.C0041a;

/* JADX INFO: renamed from: w0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3244e {

    /* JADX INFO: renamed from: c */
    public static final C3244e f11000c = new C3244e(0.0f, new C0041a(0.0f, 0.0f));

    /* JADX INFO: renamed from: a */
    public final float f11001a;

    /* JADX INFO: renamed from: b */
    public final C0041a f11002b;

    public C3244e(float f, C0041a c0041a) {
        this.f11001a = f;
        this.f11002b = c0041a;
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    /* JADX INFO: renamed from: a */
    public final C0041a m5833a() {
        return this.f11002b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3244e)) {
            return false;
        }
        C3244e c3244e = (C3244e) obj;
        return this.f11001a == c3244e.f11001a && this.f11002b.equals(c3244e.f11002b);
    }

    public final int hashCode() {
        return (this.f11002b.hashCode() + (Float.hashCode(this.f11001a) * 31)) * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=" + this.f11001a + ", range=" + this.f11002b + ", steps=0)";
    }
}
