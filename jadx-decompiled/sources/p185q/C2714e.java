package p185q;

import p010C.C0052h;
import p035H.C0721g;
import p045J0.C0905a;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2660z;
import p190r.C2861g0;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2714e extends AbstractC3285i implements InterfaceC3207f {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9232j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9233k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2714e(int i4, Object obj) {
        super(3);
        this.f9232j = i4;
        this.f9233k = obj;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        long jM6040e;
        switch (this.f9232j) {
            case 0:
                AbstractC2624G abstractC2624GMo5123d = ((InterfaceC2657w) obj2).mo5123d(((C0905a) obj3).f3531a);
                return ((InterfaceC2660z) obj).mo5110p0(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j, C2358u.f8137i, new C0721g(abstractC2624GMo5123d, 8, (C2731v) this.f9233k));
            default:
                InterfaceC2660z interfaceC2660z = (InterfaceC2660z) obj;
                AbstractC2624G abstractC2624GMo5123d2 = ((InterfaceC2657w) obj2).mo5123d(((C0905a) obj3).f3531a);
                if (interfaceC2660z.mo5109o()) {
                    Boolean bool = (Boolean) ((C2861g0) this.f9233k).f9784d.getValue();
                    bool.booleanValue();
                    if (bool.booleanValue()) {
                        jM6040e = AbstractC3457a.m6040e(abstractC2624GMo5123d2.f8985i, abstractC2624GMo5123d2.f8986j);
                    } else {
                        jM6040e = 0;
                    }
                } else {
                    jM6040e = AbstractC3457a.m6040e(abstractC2624GMo5123d2.f8985i, abstractC2624GMo5123d2.f8986j);
                }
                return interfaceC2660z.mo5110p0((int) (jM6040e >> 32), (int) (jM6040e & 4294967295L), C2358u.f8137i, new C0052h(abstractC2624GMo5123d2, 4));
        }
    }
}
