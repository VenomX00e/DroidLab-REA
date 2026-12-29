package p190r;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2851b0 implements InterfaceC2849a0 {

    /* JADX INFO: renamed from: a */
    public final Object f9729a;

    /* JADX INFO: renamed from: b */
    public final Object f9730b;

    public C2851b0(Object obj, Object obj2) {
        this.f9729a = obj;
        this.f9730b = obj2;
    }

    @Override // p190r.InterfaceC2849a0
    /* JADX INFO: renamed from: b */
    public final Object mo5220b() {
        return this.f9729a;
    }

    @Override // p190r.InterfaceC2849a0
    /* JADX INFO: renamed from: c */
    public final Object mo5221c() {
        return this.f9730b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC2849a0)) {
            return false;
        }
        InterfaceC2849a0 interfaceC2849a0 = (InterfaceC2849a0) obj;
        return AbstractC3284h.m5894a(this.f9729a, interfaceC2849a0.mo5220b()) && AbstractC3284h.m5894a(this.f9730b, interfaceC2849a0.mo5221c());
    }

    public final int hashCode() {
        Object obj = this.f9729a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f9730b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
