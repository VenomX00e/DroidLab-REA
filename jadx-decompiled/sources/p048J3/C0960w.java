package p048J3;

import p038H3.InterfaceC0785r;
import p038H3.InterfaceC0787t;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;

/* JADX INFO: renamed from: J3.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0960w implements InterfaceC0880h {

    /* JADX INFO: renamed from: i */
    public final InterfaceC0787t f3705i;

    public C0960w(InterfaceC0785r interfaceC0785r) {
        this.f3705i = interfaceC0785r;
    }

    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        Object objMo1546k = this.f3705i.mo1546k(obj, interfaceC2542c);
        return objMo1546k == EnumC2577a.f8847i ? objMo1546k : C2246m.f7694a;
    }
}
