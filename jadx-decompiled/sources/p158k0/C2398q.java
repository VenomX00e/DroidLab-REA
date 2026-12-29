package p158k0;

/* JADX INFO: renamed from: k0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2398q {

    /* JADX INFO: renamed from: a */
    public final int f8336a;

    public final boolean equals(Object obj) {
        if (obj instanceof C2398q) {
            return this.f8336a == ((C2398q) obj).f8336a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8336a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f8336a + ')';
    }
}
