package p199t;

import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p074P2.C1235d;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p195s.C3027V;
import p195s.C3028W;
import p195s.EnumC3025T;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.n */
/* JADX INFO: loaded from: classes.dex */
public final class C3120n extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10712m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C1235d f10713n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ EnumC3025T f10714o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC3206e f10715p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3120n(C1235d c1235d, EnumC3025T enumC3025T, InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10713n = c1235d;
        this.f10714o = enumC3025T;
        this.f10715p = interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3120n) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3120n(this.f10713n, this.f10714o, this.f10715p, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10712m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C1235d c1235d = this.f10713n;
            C3028W c3028w = (C3028W) c1235d.f4536c;
            C3122o c3122o = (C3122o) c1235d.f4535b;
            C3118m c3118m = new C3118m(c1235d, this.f10715p, null);
            this.f10712m = 1;
            c3028w.getClass();
            Object objM1203f = AbstractC0624y.m1203f(new C3027V(this.f10714o, c3028w, c3118m, c3122o, null), this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1203f == enumC2577a) {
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
