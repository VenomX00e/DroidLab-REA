package p035H;

import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;

/* JADX INFO: renamed from: H.V0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0695V0 implements InterfaceC0880h {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2888i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0744r0 f2889j;

    public /* synthetic */ C0695V0(C0744r0 c0744r0, int i4) {
        this.f2888i = i4;
        this.f2889j = c0744r0;
    }

    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        switch (this.f2888i) {
            case 0:
                this.f2889j.setValue(obj);
                break;
            default:
                this.f2889j.setValue(obj);
                break;
        }
        return C2246m.f7694a;
    }
}
