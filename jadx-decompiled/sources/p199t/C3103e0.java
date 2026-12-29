package p199t;

import androidx.compose.foundation.gestures.AbstractC1653a;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3103e0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10628m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3107g0 f10629n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f10630o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f10631p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3103e0(C3107g0 c3107g0, float f, float f4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10629n = c3107g0;
        this.f10630o = f;
        this.f10631p = f4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3103e0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3103e0(this.f10629n, this.f10630o, this.f10631p, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10628m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3121n0 c3121n0 = this.f10629n.f10648K;
            long jM5193e = AbstractC2686a.m5193e(this.f10630o, this.f10631p);
            this.f10628m = 1;
            Object objM3277a = AbstractC1653a.m3277a(c3121n0, jM5193e, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM3277a == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return C2246m.f7694a;
    }
}
