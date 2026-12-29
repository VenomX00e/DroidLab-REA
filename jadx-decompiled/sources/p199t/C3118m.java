package p199t;

import p035H.C0732l0;
import p074P2.C1235d;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3118m extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10704m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10705n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C1235d f10706o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC3206e f10707p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3118m(C1235d c1235d, InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10706o = c1235d;
        this.f10707p = interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3118m) mo584k((InterfaceC3084P) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3118m c3118m = new C3118m(this.f10706o, this.f10707p, interfaceC2542c);
        c3118m.f10705n = obj;
        return c3118m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C0732l0 c0732l0 = (C0732l0) this.f10706o.f4537d;
        int i4 = this.f10704m;
        try {
            if (i4 == 0) {
                AbstractC3457a.m6026U(obj);
                InterfaceC3084P interfaceC3084P = (InterfaceC3084P) this.f10705n;
                c0732l0.setValue(Boolean.TRUE);
                InterfaceC3206e interfaceC3206e = this.f10707p;
                this.f10704m = 1;
                Object objMo63f = interfaceC3206e.mo63f(interfaceC3084P, this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objMo63f == enumC2577a) {
                    return enumC2577a;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC3457a.m6026U(obj);
            }
            c0732l0.setValue(Boolean.FALSE);
            return C2246m.f7694a;
        } catch (Throwable th) {
            c0732l0.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
