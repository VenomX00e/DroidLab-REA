package p150i1;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3207f;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2213q extends AbstractC2672i implements InterfaceC3207f {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f7626m = 1;

    /* JADX INFO: renamed from: n */
    public int f7627n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f7628o;

    public /* synthetic */ C2213q(int i4, InterfaceC2542c interfaceC2542c) {
        super(i4, interfaceC2542c);
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        switch (this.f7626m) {
            case 0:
                return new C2213q((C2173L) this.f7628o, (InterfaceC2542c) obj3).mo585n(C2246m.f7694a);
            default:
                ((Boolean) obj2).getClass();
                C2213q c2213q = new C2213q(3, (InterfaceC2542c) obj3);
                c2213q.f7628o = (C2175N) obj;
                return c2213q.mo585n(C2246m.f7694a);
        }
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        switch (this.f7626m) {
            case 0:
                int i4 = this.f7627n;
                if (i4 == 0) {
                    AbstractC3457a.m6026U(obj);
                    C2173L c2173l = (C2173L) this.f7628o;
                    this.f7627n = 1;
                    Object objM4377a = C2173L.m4377a(c2173l, this);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objM4377a == enumC2577a) {
                        return enumC2577a;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj);
                }
                return C2246m.f7694a;
            default:
                int i5 = this.f7627n;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj);
                    return obj;
                }
                AbstractC3457a.m6026U(obj);
                C2175N c2175n = (C2175N) this.f7628o;
                this.f7627n = 1;
                c2175n.getClass();
                Object objM4388a = C2175N.m4388a(c2175n, this);
                EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
                return objM4388a == enumC2577a2 ? enumC2577a2 : objM4388a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2213q(C2173L c2173l, InterfaceC2542c interfaceC2542c) {
        super(3, interfaceC2542c);
        this.f7628o = c2173l;
    }
}
