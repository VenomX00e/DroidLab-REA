package p040I0;

/* JADX INFO: renamed from: I0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0820a {

    /* JADX INFO: renamed from: a */
    public final float f3229a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0820a) {
            return Float.compare(this.f3229a, ((C0820a) obj).f3229a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3229a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f3229a + ')';
    }
}
