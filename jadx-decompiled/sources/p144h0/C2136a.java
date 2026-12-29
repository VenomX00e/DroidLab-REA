package p144h0;

/* JADX INFO: renamed from: h0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2136a {

    /* JADX INFO: renamed from: a */
    public final int f7395a;

    public final boolean equals(Object obj) {
        if (obj instanceof C2136a) {
            return this.f7395a == ((C2136a) obj).f7395a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7395a);
    }

    public final String toString() {
        int i4 = this.f7395a;
        if (i4 == 1) {
            return "Touch";
        }
        return i4 == 2 ? "Keyboard" : "Error";
    }
}
