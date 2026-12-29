package p199t;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3095a0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f10609m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ long f10610n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3095a0(long j4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10610n = j4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C3095a0 c3095a0 = (C3095a0) mo584k((C3115k0) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c3095a0.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3095a0 c3095a0 = new C3095a0(this.f10610n, interfaceC2542c);
        c3095a0.f10609m = obj;
        return c3095a0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        C3121n0 c3121n0 = ((C3115k0) this.f10609m).f10693a;
        C3121n0.m5764a(c3121n0, c3121n0.f10722g, this.f10610n, 1);
        return C2246m.f7694a;
    }
}
