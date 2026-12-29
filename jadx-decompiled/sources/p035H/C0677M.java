package p035H;

/* JADX INFO: renamed from: H.M */
/* JADX INFO: loaded from: classes.dex */
public final class C0677M implements InterfaceC0715d1 {

    /* JADX INFO: renamed from: a */
    public final C0732l0 f2825a;

    public C0677M(C0732l0 c0732l0) {
        this.f2825a = c0732l0;
    }

    @Override // p035H.InterfaceC0715d1
    /* JADX INFO: renamed from: a */
    public final Object mo1260a(InterfaceC0740p0 interfaceC0740p0) {
        return this.f2825a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0677M) && this.f2825a.equals(((C0677M) obj).f2825a);
    }

    public final int hashCode() {
        return this.f2825a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f2825a + ')';
    }
}
