package p048J3;

import p038H3.EnumC0768a;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;

/* JADX INFO: renamed from: J3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0947j extends AbstractC0946i {
    @Override // p048J3.AbstractC0944g
    /* JADX INFO: renamed from: b */
    public final AbstractC0944g mo1673b(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        return new C0947j(this.f3674l, interfaceC2547h, i4, enumC0768a);
    }

    @Override // p048J3.AbstractC0944g
    /* JADX INFO: renamed from: c */
    public final InterfaceC0879g mo1761c() {
        return this.f3674l;
    }

    @Override // p048J3.AbstractC0946i
    /* JADX INFO: renamed from: d */
    public final Object mo1762d(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        Object objMo27q = this.f3674l.mo27q(interfaceC0880h, interfaceC2542c);
        return objMo27q == EnumC2577a.f8847i ? objMo27q : C2246m.f7694a;
    }
}
