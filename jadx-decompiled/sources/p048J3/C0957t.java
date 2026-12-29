package p048J3;

import p018D2.C0200K2;
import p024E3.AbstractC0438h;
import p029F3.AbstractC0624y;
import p029F3.C0608p;
import p043I3.InterfaceC0880h;
import p152i3.C2242i;
import p152i3.C2246m;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p179o3.InterfaceC2667d;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J3.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0957t extends AbstractC2666c implements InterfaceC0880h {

    /* JADX INFO: renamed from: l */
    public final InterfaceC0880h f3698l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2547h f3699m;

    /* JADX INFO: renamed from: n */
    public final int f3700n;

    /* JADX INFO: renamed from: o */
    public InterfaceC2547h f3701o;

    /* JADX INFO: renamed from: p */
    public InterfaceC2542c f3702p;

    public C0957t(InterfaceC0880h interfaceC0880h, InterfaceC2547h interfaceC2547h) {
        super(C0955r.f3696i, C2548i.f8781i);
        this.f3698l = interfaceC0880h;
        this.f3699m = interfaceC2547h;
        this.f3700n = ((Number) interfaceC2547h.mo1161i(0, new C0608p(3))).intValue();
    }

    @Override // p179o3.AbstractC2664a, p179o3.InterfaceC2667d
    /* JADX INFO: renamed from: d */
    public final InterfaceC2667d mo1174d() {
        InterfaceC2542c interfaceC2542c = this.f3702p;
        if (interfaceC2542c instanceof InterfaceC2667d) {
            return (InterfaceC2667d) interfaceC2542c;
        }
        return null;
    }

    @Override // p179o3.AbstractC2666c, p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        InterfaceC2547h interfaceC2547h = this.f3701o;
        return interfaceC2547h == null ? C2548i.f8781i : interfaceC2547h;
    }

    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        try {
            Object objM1764p = m1764p(interfaceC2542c, obj);
            return objM1764p == EnumC2577a.f8847i ? objM1764p : C2246m.f7694a;
        } catch (Throwable th) {
            this.f3701o = new C0953p(th, interfaceC2542c.getContext());
            throw th;
        }
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: m */
    public final StackTraceElement mo1763m() {
        return null;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Throwable thM4403a = C2242i.m4403a(obj);
        if (thM4403a != null) {
            this.f3701o = new C0953p(thM4403a, getContext());
        }
        InterfaceC2542c interfaceC2542c = this.f3702p;
        if (interfaceC2542c != null) {
            interfaceC2542c.resumeWith(obj);
        }
        return EnumC2577a.f8847i;
    }

    /* JADX INFO: renamed from: p */
    public final Object m1764p(InterfaceC2542c interfaceC2542c, Object obj) {
        InterfaceC2547h context = interfaceC2542c.getContext();
        AbstractC0624y.m1205h(context);
        InterfaceC2547h interfaceC2547h = this.f3701o;
        if (interfaceC2547h != context) {
            if (interfaceC2547h instanceof C0953p) {
                throw new IllegalStateException(AbstractC0438h.m1028V("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((C0953p) interfaceC2547h).f3695j + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.mo1161i(0, new C0200K2(4, this))).intValue() != this.f3700n) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f3699m + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f3701o = context;
        }
        this.f3702p = interfaceC2542c;
        InterfaceC3207f interfaceC3207f = AbstractC0959v.f3704a;
        InterfaceC0880h interfaceC0880h = this.f3698l;
        AbstractC3284h.m5896c(interfaceC0880h, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objMo955c = interfaceC3207f.mo955c(interfaceC0880h, obj, this);
        if (!AbstractC3284h.m5894a(objMo955c, EnumC2577a.f8847i)) {
            this.f3702p = null;
        }
        return objMo955c;
    }
}
