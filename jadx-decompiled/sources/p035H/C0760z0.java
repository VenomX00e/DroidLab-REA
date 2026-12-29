package p035H;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0760z0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3093m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3094n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0660D0 f3095o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0705a0 f3096p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0760z0(C0660D0 c0660d0, InterfaceC0705a0 interfaceC0705a0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3095o = c0660d0;
        this.f3096p = interfaceC0705a0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0760z0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0760z0 c0760z0 = new C0760z0(this.f3095o, this.f3096p, interfaceC2542c);
        c0760z0.f3094n = obj;
        return c0760z0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3093m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return C2246m.f7694a;
        }
        AbstractC3457a.m6026U(obj);
        InterfaceC0620v interfaceC0620v = (InterfaceC0620v) this.f3094n;
        this.f3093m = 1;
        this.f3095o.mo955c(interfaceC0620v, this.f3096p, this);
        return EnumC2577a.f8847i;
    }
}
