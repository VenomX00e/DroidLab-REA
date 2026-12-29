package p195s;

import p014C3.InterfaceC0144e;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p211v3.InterfaceC3204c;
import p213w0.AbstractC3258s;
import p213w0.C3248i;
import p213w0.C3255p;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: s.O */
/* JADX INFO: loaded from: classes.dex */
public final class C3021O extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10370j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f10371k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3021O(int i4, String str) {
        super(1);
        this.f10370j = i4;
        this.f10371k = str;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        int i4 = this.f10370j;
        C2246m c2246m = C2246m.f7694a;
        String str = this.f10371k;
        switch (i4) {
            case 0:
                C3248i c3248i = (C3248i) obj;
                InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
                c3248i.m5836d(C3255p.f11062a, AbstractC2350m.m4591t(str));
                AbstractC3258s.m5855c(c3248i);
                break;
            default:
                InterfaceC0144e[] interfaceC0144eArr2 = AbstractC3258s.f11091a;
                ((C3248i) obj).m5836d(C3255p.f11062a, AbstractC2350m.m4591t(str));
                break;
        }
        return c2246m;
    }
}
