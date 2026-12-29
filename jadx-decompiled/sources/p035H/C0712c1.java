package p035H;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0712c1 implements InterfaceC0715d1 {

    /* JADX INFO: renamed from: a */
    public final Object f2925a;

    public C0712c1(Object obj) {
        this.f2925a = obj;
    }

    @Override // p035H.InterfaceC0715d1
    /* JADX INFO: renamed from: a */
    public final Object mo1260a(InterfaceC0740p0 interfaceC0740p0) {
        return this.f2925a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0712c1) && AbstractC3284h.m5894a(this.f2925a, ((C0712c1) obj).f2925a);
    }

    public final int hashCode() {
        Object obj = this.f2925a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f2925a + ')';
    }
}
