package p043I3;

import p048J3.AbstractC0940c;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p216w3.C3295s;

/* JADX INFO: renamed from: I3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0878f implements InterfaceC0879g {

    /* JADX INFO: renamed from: i */
    public final InterfaceC0879g f3438i;

    public C0878f(InterfaceC0879g interfaceC0879g) {
        this.f3438i = interfaceC0879g;
    }

    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public final Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        C3295s c3295s = new C3295s();
        c3295s.f11164i = AbstractC0940c.f3660b;
        Object objMo27q = this.f3438i.mo27q(new C0877e(this, c3295s, interfaceC0880h), interfaceC2542c);
        return objMo27q == EnumC2577a.f8847i ? objMo27q : C2246m.f7694a;
    }
}
