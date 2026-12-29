package p048J3;

import p029F3.AbstractC0624y;
import p038H3.EnumC0768a;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3207f;

/* JADX INFO: renamed from: J3.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0952o extends AbstractC0946i {

    /* JADX INFO: renamed from: m */
    public final AbstractC2672i f3693m;

    /* JADX WARN: Multi-variable type inference failed */
    public C0952o(InterfaceC3207f interfaceC3207f, InterfaceC0879g interfaceC0879g, InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        super(interfaceC0879g, interfaceC2547h, i4, enumC0768a);
        this.f3693m = (AbstractC2672i) interfaceC3207f;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [o3.i, v3.f] */
    @Override // p048J3.AbstractC0944g
    /* JADX INFO: renamed from: b */
    public final AbstractC0944g mo1673b(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        return new C0952o(this.f3693m, this.f3674l, interfaceC2547h, i4, enumC0768a);
    }

    @Override // p048J3.AbstractC0946i
    /* JADX INFO: renamed from: d */
    public final Object mo1762d(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        Object objM1203f = AbstractC0624y.m1203f(new C0951n(this, interfaceC0880h, null), interfaceC2542c);
        return objM1203f == EnumC2577a.f8847i ? objM1203f : C2246m.f7694a;
    }
}
