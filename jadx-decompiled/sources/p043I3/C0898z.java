package p043I3;

import p011C0.C0072s;
import p029F3.InterfaceC0620v;
import p038H3.EnumC0768a;
import p048J3.C0952o;
import p048J3.C0956s;
import p048J3.C0962y;
import p152i3.C2246m;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0898z extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3506m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0867N f3507n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC0879g f3508o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0870Q f3509p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Float f3510q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0898z(C0867N c0867n, InterfaceC0879g interfaceC0879g, C0870Q c0870q, Float f, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3507n = c0867n;
        this.f3508o = interfaceC0879g;
        this.f3509p = c0870q;
        this.f3510q = f;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0898z) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0898z(this.f3507n, this.f3508o, this.f3509p, this.f3510q, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc A[RETURN] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3506m;
        C2246m c2246m = C2246m.f7694a;
        InterfaceC0879g interfaceC0879g = this.f3508o;
        C0870Q c0870q = this.f3509p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0864K c0864k = C0863J.f3402a;
            C0867N c0867n = this.f3507n;
            if (c0867n == c0864k) {
                this.f3506m = 1;
                if (interfaceC0879g.mo27q(c0870q, this) == enumC2577a) {
                    return enumC2577a;
                }
                return c2246m;
            }
            if (c0867n == C0863J.f3403b) {
                C0962y c0962yM1758e = c0870q.m1758e();
                C0896x c0896x = new C0896x(2, null);
                this.f3506m = 2;
                if (AbstractC0860G.m1665g(c0962yM1758e, c0896x, this) != enumC2577a) {
                }
            } else {
                C0962y c0962yM1758e2 = c0870q.m1758e();
                C0865L c0865l = new C0865L(c0867n, null);
                int i5 = AbstractC0892t.f3485a;
                C2548i c2548i = C2548i.f8781i;
                EnumC0768a enumC0768a = EnumC0768a.f3119i;
                InterfaceC0879g interfaceC0879gM1663e = AbstractC0860G.m1663e(AbstractC0860G.m1663e(new C0072s(new C0952o(c0865l, c0962yM1758e2, c2548i, -2, enumC0768a), new C0866M(2, null))));
                C0897y c0897y = new C0897y(interfaceC0879g, c0870q, this.f3510q, null);
                this.f3506m = 4;
                Object objMo27q = AbstractC0860G.m1662d(new C0952o(new C0891s(c0897y, null), interfaceC0879gM1663e, c2548i, -2, enumC0768a), 0).mo27q(C0956s.f3697i, this);
                if (objMo27q != enumC2577a) {
                    objMo27q = c2246m;
                }
                if (objMo27q != enumC2577a) {
                    objMo27q = c2246m;
                }
                if (objMo27q != enumC2577a) {
                    return c2246m;
                }
            }
            return enumC2577a;
        }
        if (i4 == 1) {
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        if (i4 != 2) {
            if (i4 == 3) {
                AbstractC3457a.m6026U(obj);
                return c2246m;
            }
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        this.f3506m = 3;
        if (interfaceC0879g.mo27q(c0870q, this) == enumC2577a) {
            return enumC2577a;
        }
        return c2246m;
    }
}
