package p216w3;

/* JADX INFO: renamed from: w3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3288l implements InterfaceC3279c {

    /* JADX INFO: renamed from: a */
    public final Class f11158a;

    public C3288l(Class cls) {
        this.f11158a = cls;
    }

    @Override // p216w3.InterfaceC3279c
    /* JADX INFO: renamed from: a */
    public final Class mo5889a() {
        return this.f11158a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3288l) {
            return AbstractC3284h.m5894a(this.f11158a, ((C3288l) obj).f11158a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11158a.hashCode();
    }

    public final String toString() {
        return this.f11158a.toString() + " (Kotlin reflection is not available)";
    }
}
