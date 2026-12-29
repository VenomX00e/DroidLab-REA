package p041I1;

import android.app.Activity;
import p035H.C0758y0;
import p038H3.AbstractC0777j;
import p038H3.InterfaceC0785r;
import p046J1.InterfaceC0919a;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p214w1.ExecutorC3262c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0842j extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3280m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3281n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0834b f3282o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Activity f3283p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0842j(C0834b c0834b, Activity activity, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3282o = c0834b;
        this.f3283p = activity;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0842j) mo584k((InterfaceC0785r) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0842j c0842j = new C0842j(this.f3282o, this.f3283p, interfaceC2542c);
        c0842j.f3281n = obj;
        return c0842j;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3280m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC0785r interfaceC0785r = (InterfaceC0785r) this.f3281n;
            C0841i c0841i = new C0841i(0, interfaceC0785r);
            C0834b c0834b = this.f3282o;
            ((InterfaceC0919a) c0834b.f3264j).mo1733a(this.f3283p, new ExecutorC3262c(), c0841i);
            C0758y0 c0758y0 = new C0758y0(c0834b, 1, c0841i);
            this.f3280m = 1;
            Object objM1562b = AbstractC0777j.m1562b(interfaceC0785r, c0758y0, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1562b == enumC2577a) {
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
