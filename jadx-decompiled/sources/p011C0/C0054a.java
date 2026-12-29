package p011C0;

/* JADX INFO: renamed from: C0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0054a implements InterfaceC0069p {

    /* JADX INFO: renamed from: i */
    public final int f164i;

    public C0054a(int i4) {
        this.f164i = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0054a) && this.f164i == ((C0054a) obj).f164i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f164i);
    }

    public final String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.f164i + ')';
    }
}
