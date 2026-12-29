package p195s;

import p029F3.AbstractC0624y;
import p107Z.C1506c;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p199t.C3083O;
import p207v.C3182g;
import p211v3.InterfaceC3207f;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.u */
/* JADX INFO: loaded from: classes.dex */
public final class C3054u extends AbstractC2672i implements InterfaceC3207f {

    /* JADX INFO: renamed from: m */
    public int f10480m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ C3083O f10481n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f10482o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3055v f10483p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3054u(C3055v c3055v, InterfaceC2542c interfaceC2542c) {
        super(3, interfaceC2542c);
        this.f10483p = c3055v;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        long j4 = ((C1506c) obj2).f5254a;
        C3054u c3054u = new C3054u(this.f10483p, (InterfaceC2542c) obj3);
        c3054u.f10481n = (C3083O) obj;
        c3054u.f10482o = j4;
        return c3054u.mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Object objM1203f;
        int i4 = this.f10480m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        C3083O c3083o = this.f10481n;
        long j4 = this.f10482o;
        C3055v c3055v = this.f10483p;
        if (c3055v.f10498z) {
            this.f10480m = 1;
            C3182g c3182g = c3055v.f10496x;
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (c3182g == null || (objM1203f = AbstractC0624y.m1203f(new C3037d(c3083o, j4, c3182g, c3055v, null), this)) != enumC2577a) {
                objM1203f = c2246m;
            }
            if (objM1203f == enumC2577a) {
                return enumC2577a;
            }
        }
        return c2246m;
    }
}
