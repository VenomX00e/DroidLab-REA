package p199t;

import p029F3.InterfaceC0574W;
import p075Q.C1251h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p186q0.C2740E;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3110i extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10663m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10664n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3070B0 f10665o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3114k f10666p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC3100d f10667q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ InterfaceC0574W f10668r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3110i(C3070B0 c3070b0, C3114k c3114k, InterfaceC3100d interfaceC3100d, InterfaceC0574W interfaceC0574W, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10665o = c3070b0;
        this.f10666p = c3114k;
        this.f10667q = interfaceC3100d;
        this.f10668r = interfaceC0574W;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3110i) mo584k((C3115k0) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3110i c3110i = new C3110i(this.f10665o, this.f10666p, this.f10667q, this.f10668r, interfaceC2542c);
        c3110i.f10664n = obj;
        return c3110i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f10663m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3115k0 c3115k0 = (C3115k0) this.f10664n;
            C3114k c3114k = this.f10666p;
            InterfaceC3100d interfaceC3100d = this.f10667q;
            float fM5759C0 = C3114k.m5759C0(c3114k, interfaceC3100d);
            C3070B0 c3070b0 = this.f10665o;
            c3070b0.f10535e = fM5759C0;
            C1251h c1251h = new C1251h(c3114k, this.f10668r, c3115k0, 7);
            C2740E c2740e = new C2740E(c3114k, c3070b0, interfaceC3100d, 4);
            this.f10663m = 1;
            Object objM5748a = c3070b0.m5748a(c1251h, c2740e, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5748a == enumC2577a) {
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
