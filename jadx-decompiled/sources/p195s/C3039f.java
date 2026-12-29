package p195s;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p207v.C3182g;
import p207v.C3184i;
import p207v.C3185j;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3039f extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10420m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3055v f10421n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3184i f10422o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3039f(C3055v c3055v, C3184i c3184i, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10421n = c3055v;
        this.f10422o = c3184i;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3039f) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3039f(this.f10421n, this.f10422o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f10420m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3182g c3182g = this.f10421n.f10496x;
            if (c3182g != null) {
                C3185j c3185j = new C3185j();
                this.f10420m = 1;
                Object objM5808a = c3182g.m5808a(c3185j, this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM5808a == enumC2577a) {
                    return enumC2577a;
                }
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
