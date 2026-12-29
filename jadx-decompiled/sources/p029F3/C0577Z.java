package p029F3;

import p044J.C0902d;
import p152i3.C2246m;
import p191r0.C2974r;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3282f;

/* JADX INFO: renamed from: F3.Z */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0577Z extends AbstractC3282f implements InterfaceC3204c {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f2540q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0577Z(int i4, Object obj, Class cls, String str, String str2, int i5, int i6, int i7) {
        super(i4, obj, cls, str, str2, i5, i6);
        this.f2540q = i7;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f2540q) {
            case 0:
                ((AbstractC0579a0) this.f11147j).mo1094l((Throwable) obj);
                break;
            default:
                InterfaceC3202a interfaceC3202a = (InterfaceC3202a) obj;
                C0902d c0902d = ((C2974r) this.f11147j).f10248w0;
                if (!c0902d.m1681i(interfaceC3202a)) {
                    c0902d.m1675c(interfaceC3202a);
                }
                break;
        }
        return C2246m.f7694a;
    }
}
