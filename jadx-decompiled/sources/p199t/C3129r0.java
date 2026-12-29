package p199t;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p158k0.C2394m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p195s.C3054u;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3129r0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10736m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3054u f10737n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3083O f10738o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2394m f10739p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3129r0(C3054u c3054u, C3083O c3083o, C2394m c2394m, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10737n = c3054u;
        this.f10738o = c3083o;
        this.f10739p = c2394m;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3129r0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3129r0(this.f10737n, this.f10738o, this.f10739p, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10736m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            long j4 = this.f10739p.f8309c;
            this.f10736m = 1;
            C3054u c3054u = new C3054u(this.f10737n.f10483p, this);
            c3054u.f10481n = this.f10738o;
            c3054u.f10482o = j4;
            Object objMo585n = c3054u.mo585n(c2246m);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo585n == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return c2246m;
    }
}
