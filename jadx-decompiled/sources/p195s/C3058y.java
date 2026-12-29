package p195s;

import p029F3.InterfaceC0620v;
import p043I3.C0859F;
import p048J3.C0950m;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.y */
/* JADX INFO: loaded from: classes.dex */
public final class C3058y extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10503m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3059z f10504n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3058y(C3059z c3059z, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10504n = c3059z;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3058y) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3058y(this.f10504n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f10503m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return C2246m.f7694a;
        }
        AbstractC3457a.m6026U(obj);
        C3293q c3293q = new C3293q();
        C3293q c3293q2 = new C3293q();
        C3293q c3293q3 = new C3293q();
        C3059z c3059z = this.f10504n;
        C0859F c0859f = c3059z.f10505v.f10868a;
        C0950m c0950m = new C0950m(c3293q, c3293q2, c3293q3, c3059z, 1);
        this.f10503m = 1;
        c0859f.getClass();
        C0859F.m1643h(c0859f, c0950m, this);
        return EnumC2577a.f8847i;
    }
}
