package p199t;

import java.util.concurrent.CancellationException;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p031G0.C0629b;
import p035H.C0721g;
import p038H3.C0770c;
import p058M0.C1062m;
import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p158k0.C2403v;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.A */
/* JADX INFO: loaded from: classes.dex */
public final class C3067A extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10516m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10517n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3107g0 f10518o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2403v f10519p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C0629b f10520q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C0721g f10521r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3069B f10522s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C3069B f10523t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ C1062m f10524u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3067A(C3107g0 c3107g0, C2403v c2403v, C0629b c0629b, C0721g c0721g, C3069B c3069b, C3069B c3069b2, C1062m c1062m, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10518o = c3107g0;
        this.f10519p = c2403v;
        this.f10520q = c0629b;
        this.f10521r = c0721g;
        this.f10522s = c3069b;
        this.f10523t = c3069b2;
        this.f10524u = c1062m;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3067A) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3067A c3067a = new C3067A(this.f10518o, this.f10519p, this.f10520q, this.f10521r, this.f10522s, this.f10523t, this.f10524u, interfaceC2542c);
        c3067a.f10517n = obj;
        return c3067a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        InterfaceC0620v interfaceC0620v;
        CancellationException cancellationException;
        C0770c c0770c;
        int i4 = this.f10516m;
        C2246m c2246m = C2246m.f7694a;
        C3107g0 c3107g0 = this.f10518o;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC0620v interfaceC0620v2 = (InterfaceC0620v) this.f10517n;
            try {
                EnumC3080L enumC3080L = c3107g0.f10654x;
                C2403v c2403v = this.f10519p;
                C0629b c0629b = this.f10520q;
                C0721g c0721g = this.f10521r;
                C3069B c3069b = this.f10522s;
                C3069B c3069b2 = this.f10523t;
                C1062m c1062m = this.f10524u;
                this.f10517n = interfaceC0620v2;
                this.f10516m = 1;
                float f = AbstractC3144z.f10805a;
                Object objM4604c = AbstractC2360w.m4604c(c2403v, new C3136v(c3069b2, new C3294r(), enumC3080L, c0629b, c1062m, c3069b, c0721g, null), this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM4604c != enumC2577a) {
                    objM4604c = c2246m;
                }
                return objM4604c == enumC2577a ? enumC2577a : c2246m;
            } catch (CancellationException e2) {
                e = e2;
                interfaceC0620v = interfaceC0620v2;
                cancellationException = e;
                c0770c = c3107g0.f10639B;
                if (c0770c != null) {
                    c0770c.mo1552q(C3124p.f10726a);
                }
                if (!AbstractC0624y.m1213p(interfaceC0620v)) {
                    throw cancellationException;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0620v = (InterfaceC0620v) this.f10517n;
            try {
                AbstractC3457a.m6026U(obj);
                return c2246m;
            } catch (CancellationException e4) {
                e = e4;
            }
        }
        cancellationException = e;
        c0770c = c3107g0.f10639B;
        if (c0770c != null) {
            c0770c.mo1552q(C3124p.f10726a);
        }
        if (!AbstractC0624y.m1213p(interfaceC0620v)) {
            throw cancellationException;
        }
    }
}
