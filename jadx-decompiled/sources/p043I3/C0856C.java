package p043I3;

import p038H3.EnumC0768a;
import p048J3.C0947j;
import p048J3.InterfaceC0954q;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;

/* JADX INFO: renamed from: I3.C */
/* JADX INFO: loaded from: classes.dex */
public final class C0856C implements InterfaceC0868O, InterfaceC0879g, InterfaceC0954q {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0870Q f3373i;

    public C0856C(C0870Q c0870q) {
        this.f3373i = c0870q;
    }

    @Override // p043I3.InterfaceC0868O
    public final Object getValue() {
        return this.f3373i.getValue();
    }

    @Override // p048J3.InterfaceC0954q
    /* JADX INFO: renamed from: j */
    public final InterfaceC0879g mo1642j(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        return ((((i4 < 0 || i4 >= 2) && i4 != -2) || enumC0768a != EnumC0768a.f3120j) && !((i4 == 0 || i4 == -3) && enumC0768a == EnumC0768a.f3119i)) ? new C0947j(this, interfaceC2547h, i4, enumC0768a) : this;
    }

    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public final Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        this.f3373i.mo27q(interfaceC0880h, interfaceC2542c);
        return EnumC2577a.f8847i;
    }
}
