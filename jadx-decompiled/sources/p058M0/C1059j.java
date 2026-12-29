package p058M0;

import android.os.Handler;
import android.os.Looper;
import p018D2.RunnableC0270c;
import p045J0.C0913i;
import p152i3.C2246m;
import p177o0.InterfaceC2644j;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: M0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1059j extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3944j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1071v f3945k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1059j(C1071v c1071v, int i4) {
        super(1);
        this.f3944j = i4;
        this.f3945k = c1071v;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f3944j) {
            case 0:
                InterfaceC2644j interfaceC2644jMo5107h = ((InterfaceC2644j) obj).mo5107h();
                AbstractC3284h.m5895b(interfaceC2644jMo5107h);
                this.f3945k.m1945k(interfaceC2644jMo5107h);
                break;
            case 1:
                C0913i c0913i = new C0913i(((C0913i) obj).f3545a);
                C1071v c1071v = this.f3945k;
                c1071v.m6127setPopupContentSizefhxjrPA(c0913i);
                c1071v.m1946l();
                break;
            default:
                InterfaceC3202a interfaceC3202a = (InterfaceC3202a) obj;
                C1071v c1071v2 = this.f3945k;
                Handler handler = c1071v2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC3202a.mo135a();
                } else {
                    Handler handler2 = c1071v2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0270c(1, interfaceC3202a));
                    }
                }
                break;
        }
        return C2246m.f7694a;
    }
}
