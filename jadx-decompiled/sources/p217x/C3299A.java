package p217x;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p195s.EnumC3025T;
import p211v3.InterfaceC3206e;
import p222y.C3347C;
import p222y.C3359d;
import p222y.C3365j;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: x.A */
/* JADX INFO: loaded from: classes.dex */
public final class C3299A extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f11166m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3300B f11167n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f11168o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3299A(C3300B c3300b, int i4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f11167n = c3300b;
        this.f11168o = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3299A) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3299A(this.f11167n, this.f11168o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f11166m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        C3365j c3365j = this.f11167n.f11171w;
        this.f11166m = 1;
        C3359d c3359d = c3365j.f11365a;
        Object objM5946o = c3359d.m5946o(EnumC3025T.f10377i, new C3347C(c3359d, this.f11168o, null), this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (objM5946o != enumC2577a) {
            objM5946o = c2246m;
        }
        if (objM5946o != enumC2577a) {
            objM5946o = c2246m;
        }
        return objM5946o == enumC2577a ? enumC2577a : c2246m;
    }
}
