package p190r;

import java.util.concurrent.CancellationException;
import p075Q.C1251h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p216w3.C3291o;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2848a extends AbstractC2672i implements InterfaceC3204c {

    /* JADX INFO: renamed from: m */
    public C2872m f9720m;

    /* JADX INFO: renamed from: n */
    public C3291o f9721n;

    /* JADX INFO: renamed from: o */
    public int f9722o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2852c f9723p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f9724q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C2845X f9725r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f9726s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2848a(C2852c c2852c, Object obj, C2845X c2845x, long j4, InterfaceC2542c interfaceC2542c) {
        super(1, interfaceC2542c);
        this.f9723p = c2852c;
        this.f9724q = obj;
        this.f9725r = c2845x;
        this.f9726s = j4;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C2845X c2845x = this.f9725r;
        long j4 = this.f9726s;
        return new C2848a(this.f9723p, this.f9724q, c2845x, j4, (InterfaceC2542c) obj).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C2872m c2872m;
        C3291o c3291o;
        C2845X c2845x = this.f9725r;
        int i4 = this.f9722o;
        int i5 = 1;
        C2852c c2852c = this.f9723p;
        try {
            if (i4 == 0) {
                AbstractC3457a.m6026U(obj);
                c2852c.f9733c.f9833k = (AbstractC2882r) c2852c.f9731a.f9829a.mo64h(this.f9724q);
                c2852c.f9735e.setValue(c2845x.f9706c);
                c2852c.f9734d.setValue(Boolean.TRUE);
                C2872m c2872m2 = c2852c.f9733c;
                C2872m c2872m3 = new C2872m(c2872m2.f9831i, c2872m2.f9832j.getValue(), AbstractC2854d.m5480g(c2872m2.f9833k), c2872m2.f9834l, Long.MIN_VALUE, c2872m2.f9836n);
                C3291o c3291o2 = new C3291o();
                long j4 = this.f9726s;
                C1251h c1251h = new C1251h(c2852c, c2872m3, c3291o2, 6);
                this.f9720m = c2872m3;
                this.f9721n = c3291o2;
                this.f9722o = 1;
                Object objM5476c = AbstractC2854d.m5476c(c2872m3, c2845x, j4, c1251h, this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM5476c == enumC2577a) {
                    return enumC2577a;
                }
                c2872m = c2872m3;
                c3291o = c3291o2;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3291o = this.f9721n;
                c2872m = this.f9720m;
                AbstractC3457a.m6026U(obj);
            }
            if (!c3291o.f11160i) {
                i5 = 2;
            }
            C2872m c2872m4 = c2852c.f9733c;
            c2872m4.f9833k.mo5514d();
            c2872m4.f9834l = Long.MIN_VALUE;
            c2852c.f9734d.setValue(Boolean.FALSE);
            return new C2866j(c2872m, i5);
        } catch (CancellationException e2) {
            C2872m c2872m5 = c2852c.f9733c;
            c2872m5.f9833k.mo5514d();
            c2872m5.f9834l = Long.MIN_VALUE;
            c2852c.f9734d.setValue(Boolean.FALSE);
            throw e2;
        }
    }
}
