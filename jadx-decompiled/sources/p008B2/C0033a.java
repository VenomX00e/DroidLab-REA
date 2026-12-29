package p008B2;

/* JADX INFO: renamed from: B2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0033a implements InterfaceC0036d {

    /* JADX INFO: renamed from: a */
    public final int f81a;

    public C0033a(int i4) {
        this.f81a = i4;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC0036d.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC0036d)) {
            return false;
        }
        C0033a c0033a = (C0033a) ((InterfaceC0036d) obj);
        if (this.f81a != c0033a.f81a) {
            return false;
        }
        c0033a.getClass();
        Object obj2 = EnumC0035c.f83i;
        return obj2.equals(obj2);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.f81a) + (EnumC0035c.f83i.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f81a + "intEncoding=" + EnumC0035c.f83i + ')';
    }
}
