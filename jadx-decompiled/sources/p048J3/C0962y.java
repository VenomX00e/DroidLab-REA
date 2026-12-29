package p048J3;

import p043I3.C0859F;
import p043I3.InterfaceC0868O;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J3.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0962y extends C0859F implements InterfaceC0868O {
    @Override // p043I3.InterfaceC0868O
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f3388p;
            AbstractC3284h.m5895b(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f3389q + ((long) ((int) ((m1651n() + ((long) this.f3391s)) - this.f3389q)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    /* JADX INFO: renamed from: w */
    public final void m1765w(int i4) {
        synchronized (this) {
            Object[] objArr = this.f3388p;
            AbstractC3284h.m5895b(objArr);
            m1653p(Integer.valueOf(((Number) objArr[((int) ((this.f3389q + ((long) ((int) ((m1651n() + ((long) this.f3391s)) - this.f3389q)))) - 1)) & (objArr.length - 1)]).intValue() + i4));
        }
    }
}
