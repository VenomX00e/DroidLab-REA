package p190r;

import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2856e extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f9764m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f9765n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2852c f9766o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0717e0 f9767p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC0717e0 f9768q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2856e(Object obj, C2852c c2852c, InterfaceC0717e0 interfaceC0717e0, InterfaceC0717e0 interfaceC0717e1, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9765n = obj;
        this.f9766o = c2852c;
        this.f9767p = interfaceC0717e0;
        this.f9768q = interfaceC0717e1;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2856e) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2856e(this.f9765n, this.f9766o, this.f9767p, this.f9768q, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f9764m;
        C2852c c2852c = this.f9766o;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            Object value = c2852c.f9735e.getValue();
            Object obj2 = this.f9765n;
            if (!AbstractC3284h.m5894a(obj2, value)) {
                C2838P c2838p = AbstractC2860g.f9780a;
                InterfaceC2870l interfaceC2870l = (InterfaceC2870l) this.f9767p.getValue();
                this.f9764m = 1;
                Object objM5468b = C2852c.m5468b(c2852c, obj2, interfaceC2870l, this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM5468b == enumC2577a) {
                    return enumC2577a;
                }
            }
            return C2246m.f7694a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC3457a.m6026U(obj);
        C2838P c2838p2 = AbstractC2860g.f9780a;
        InterfaceC3204c interfaceC3204c = (InterfaceC3204c) this.f9768q.getValue();
        if (interfaceC3204c != null) {
            interfaceC3204c.mo64h(c2852c.m5469c());
        }
        return C2246m.f7694a;
    }
}
