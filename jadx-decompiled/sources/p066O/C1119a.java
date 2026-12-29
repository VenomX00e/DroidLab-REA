package p066O;

/* JADX INFO: renamed from: O.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1119a {

    /* JADX INFO: renamed from: a */
    public int f4134a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1119a) && this.f4134a == ((C1119a) obj).f4134a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4134a);
    }

    public final String toString() {
        return "DeltaCounter(count=" + this.f4134a + ')';
    }
}
