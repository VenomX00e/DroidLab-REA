package p040I0;

/* JADX INFO: renamed from: I0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0832m {

    /* JADX INFO: renamed from: c */
    public static final C0832m f3251c = new C0832m(2, false);

    /* JADX INFO: renamed from: d */
    public static final C0832m f3252d = new C0832m(1, true);

    /* JADX INFO: renamed from: a */
    public final int f3253a;

    /* JADX INFO: renamed from: b */
    public final boolean f3254b;

    public C0832m(int i4, boolean z4) {
        this.f3253a = i4;
        this.f3254b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0832m)) {
            return false;
        }
        C0832m c0832m = (C0832m) obj;
        return this.f3253a == c0832m.f3253a && this.f3254b == c0832m.f3254b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3254b) + (Integer.hashCode(this.f3253a) * 31);
    }

    public final String toString() {
        if (equals(f3251c)) {
            return "TextMotion.Static";
        }
        return equals(f3252d) ? "TextMotion.Animated" : "Invalid";
    }
}
