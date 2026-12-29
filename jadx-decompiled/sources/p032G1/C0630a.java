package p032G1;

import p043I3.InterfaceC0880h;
import p048J3.C0938a;
import p108Z0.InterfaceC1510a;
import p150i1.C2173L;
import p150i1.C2183W;
import p152i3.C2246m;
import p159k1.C2412i;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p191r0.C2965m0;
import p216w3.C3295s;

/* JADX INFO: renamed from: G1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0630a implements InterfaceC0880h {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2620i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2621j;

    public /* synthetic */ C0630a(int i4, Object obj) {
        this.f2620i = i4;
        this.f2621j = obj;
    }

    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        Object objM4380d;
        switch (this.f2620i) {
            case 0:
                ((InterfaceC1510a) this.f2621j).accept(obj);
                return C2246m.f7694a;
            case 1:
                ((C3295s) this.f2621j).f11164i = obj;
                throw new C0938a(this);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C2173L c2173l = (C2173L) this.f2621j;
                return ((c2173l.f7505p.m2700t() instanceof C2183W) || (objM4380d = C2173L.m4380d(c2173l, true, interfaceC2542c)) != EnumC2577a.f8847i) ? C2246m.f7694a : objM4380d;
            default:
                ((C2965m0) this.f2621j).f10154i.m1411h(((Number) obj).floatValue());
                return C2246m.f7694a;
        }
    }
}
