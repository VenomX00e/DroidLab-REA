package androidx.lifecycle;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1784x {

    /* JADX INFO: renamed from: a */
    public EnumC1775o f6135a;

    /* JADX INFO: renamed from: b */
    public InterfaceC1781u f6136b;

    /* JADX INFO: renamed from: a */
    public final void m3599a(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
        EnumC1775o enumC1775oM3596a = enumC1774n.m3596a();
        EnumC1775o enumC1775o = this.f6135a;
        AbstractC3284h.m5898e(enumC1775o, "state1");
        if (enumC1775oM3596a.compareTo(enumC1775o) < 0) {
            enumC1775o = enumC1775oM3596a;
        }
        this.f6135a = enumC1775o;
        this.f6136b.mo3574b(interfaceC1783w, enumC1774n);
        this.f6135a = enumC1775oM3596a;
    }
}
