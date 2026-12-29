package p150i1;

import p011C0.C0072s;
import p029F3.AbstractC0624y;
import p043I3.C0870Q;
import p043I3.C0872T;
import p043I3.C0885m;
import p043I3.InterfaceC0880h;
import p106Y2.C1496k;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.s */
/* JADX INFO: loaded from: classes.dex */
public final class C2215s extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C2191c f7632m;

    /* JADX INFO: renamed from: n */
    public int f7633n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f7634o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2173L f7635p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2215s(C2173L c2173l, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7635p = c2173l;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2215s) mo584k((InterfaceC0880h) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2215s c2215s = new C2215s(this.f7635p, interfaceC2542c);
        c2215s.f7634o = obj;
        return c2215s;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca  */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        InterfaceC0880h interfaceC0880h;
        AbstractC2198f0 abstractC2198f0;
        C0885m c0885m;
        Object objMo27q;
        int i4 = this.f7633n;
        C2246m c2246m = C2246m.f7694a;
        C2173L c2173l = this.f7635p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC0880h interfaceC0880h2 = (InterfaceC0880h) this.f7634o;
            this.f7634o = interfaceC0880h2;
            this.f7633n = 1;
            Object objM1196A = AbstractC0624y.m1196A(c2173l.f7500k.mo1127h(), new C2167F(c2173l, null), this);
            if (objM1196A != enumC2577a) {
                interfaceC0880h = interfaceC0880h2;
                obj = objM1196A;
            }
            return enumC2577a;
        }
        if (i4 == 1) {
            InterfaceC0880h interfaceC0880h3 = (InterfaceC0880h) this.f7634o;
            AbstractC3457a.m6026U(obj);
            interfaceC0880h = interfaceC0880h3;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC3457a.m6026U(obj);
                return c2246m;
            }
            abstractC2198f0 = this.f7632m;
            interfaceC0880h = (InterfaceC0880h) this.f7634o;
            AbstractC3457a.m6026U(obj);
        }
        int i5 = 8;
        c0885m = new C0885m(new C1496k(22, new C0072s(new C0072s(new C0072s(new C2210n(c2173l, null), 6, (C0870Q) c2173l.f7505p.f5212j), i5, new C2211o(2, null)), new C2212p(abstractC2198f0, null))), new C2213q(c2173l, (InterfaceC2542c) null));
        this.f7634o = null;
        this.f7632m = null;
        this.f7633n = 3;
        if (!(interfaceC0880h instanceof C0872T)) {
            throw ((C0872T) interfaceC0880h).f3421i;
        }
        objMo27q = c0885m.mo27q(interfaceC0880h, this);
        if (objMo27q != enumC2577a) {
            objMo27q = c2246m;
        }
        if (objMo27q == enumC2577a) {
            return enumC2577a;
        }
        return c2246m;
        abstractC2198f0 = (AbstractC2198f0) obj;
        if (abstractC2198f0 instanceof C2191c) {
            Object obj2 = ((C2191c) abstractC2198f0).f7564b;
            this.f7634o = interfaceC0880h;
            this.f7632m = (C2191c) abstractC2198f0;
            this.f7633n = 2;
            if (interfaceC0880h.mo1227i(obj2, this) != enumC2577a) {
            }
            return enumC2577a;
        }
        if (abstractC2198f0 instanceof C2200g0) {
            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
        }
        if (abstractC2198f0 instanceof C2185Y) {
            throw ((C2185Y) abstractC2198f0).f7550b;
        }
        if (!(abstractC2198f0 instanceof C2183W)) {
        }
        return c2246m;
        int i6 = 8;
        c0885m = new C0885m(new C1496k(22, new C0072s(new C0072s(new C0072s(new C2210n(c2173l, null), 6, (C0870Q) c2173l.f7505p.f5212j), i6, new C2211o(2, null)), new C2212p(abstractC2198f0, null))), new C2213q(c2173l, (InterfaceC2542c) null));
        this.f7634o = null;
        this.f7632m = null;
        this.f7633n = 3;
        if (!(interfaceC0880h instanceof C0872T)) {
            throw ((C0872T) interfaceC0880h).f3421i;
        }
        objMo27q = c0885m.mo27q(interfaceC0880h, this);
        if (objMo27q != enumC2577a) {
            objMo27q = c2246m;
        }
        if (objMo27q == enumC2577a) {
            return enumC2577a;
        }
        return c2246m;
    }
}
