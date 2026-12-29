package p150i1;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.G */
/* JADX INFO: loaded from: classes.dex */
public final class C2168G extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7477m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC2672i f7478n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2191c f7479o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2168G(InterfaceC3206e interfaceC3206e, C2191c c2191c, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7478n = (AbstractC2672i) interfaceC3206e;
        this.f7479o = c2191c;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2168G) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2168G(this.f7478n, this.f7479o, interfaceC2542c);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f7477m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        AbstractC3457a.m6026U(obj);
        Object obj2 = this.f7479o.f7564b;
        this.f7477m = 1;
        Object objMo63f = this.f7478n.mo63f(obj2, this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        return objMo63f == enumC2577a ? enumC2577a : objMo63f;
    }
}
