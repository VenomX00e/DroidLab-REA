package p087T;

/* JADX INFO: renamed from: T.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1355c {

    /* JADX INFO: renamed from: a */
    public final float f4893a;

    public C1355c(float f) {
        this.f4893a = f;
    }

    /* JADX INFO: renamed from: a */
    public final int m2411a(int i4, int i5) {
        return Math.round((1 + this.f4893a) * ((i5 - i4) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1355c) && Float.compare(this.f4893a, ((C1355c) obj).f4893a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4893a);
    }

    public final String toString() {
        return "Vertical(bias=" + this.f4893a + ')';
    }
}
