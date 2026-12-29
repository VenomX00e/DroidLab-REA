package p150i1;

import java.util.List;
import p080R0.AbstractC1312d;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2193d extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7571m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f7572n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ List f7573o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193d(List list, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7573o = list;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2193d) mo584k((C2207k) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2193d c2193d = new C2193d(this.f7573o, interfaceC2542c);
        c2193d.f7572n = obj;
        return c2193d;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f7571m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2207k c2207k = (C2207k) this.f7572n;
            this.f7571m = 1;
            Object objM2378f = AbstractC1312d.m2378f(this.f7573o, c2207k, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM2378f == enumC2577a) {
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
