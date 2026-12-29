package p137f3;

import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p159k1.C2412i;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;

/* JADX INFO: renamed from: f3.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2113n implements InterfaceC0879g {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f7310i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC0879g f7311j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2521d f7312k;

    public /* synthetic */ C2113n(InterfaceC0879g interfaceC0879g, C2521d c2521d, int i4) {
        this.f7310i = i4;
        this.f7311j = interfaceC0879g;
        this.f7312k = c2521d;
    }

    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public final Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        switch (this.f7310i) {
            case 0:
                Object objMo27q = this.f7311j.mo27q(new C2112m(interfaceC0880h, this.f7312k, 0), interfaceC2542c);
                return objMo27q == EnumC2577a.f8847i ? objMo27q : C2246m.f7694a;
            case 1:
                Object objMo27q2 = this.f7311j.mo27q(new C2112m(interfaceC0880h, this.f7312k, 1), interfaceC2542c);
                return objMo27q2 == EnumC2577a.f8847i ? objMo27q2 : C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Object objMo27q3 = this.f7311j.mo27q(new C2112m(interfaceC0880h, this.f7312k, 2), interfaceC2542c);
                return objMo27q3 == EnumC2577a.f8847i ? objMo27q3 : C2246m.f7694a;
            default:
                Object objMo27q4 = this.f7311j.mo27q(new C2112m(interfaceC0880h, this.f7312k, 3), interfaceC2542c);
                return objMo27q4 == EnumC2577a.f8847i ? objMo27q4 : C2246m.f7694a;
        }
    }
}
