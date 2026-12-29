package p185q;

import p029F3.InterfaceC0620v;
import p045J0.C0913i;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.C2852c;
import p190r.C2866j;
import p190r.C2869k0;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.O */
/* JADX INFO: loaded from: classes.dex */
public final class C2703O extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f9192m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2702N f9193n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f9194o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2705Q f9195p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2703O(C2702N c2702n, long j4, C2705Q c2705q, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9193n = c2702n;
        this.f9194o = j4;
        this.f9195p = c2705q;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2703O) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2703O(this.f9193n, this.f9194o, this.f9195p, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f9192m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2852c c2852c = this.f9193n.f9190a;
            C0913i c0913i = new C0913i(this.f9194o);
            C2869k0 c2869k0 = this.f9195p.f9201v;
            this.f9192m = 1;
            obj = C2852c.m5468b(c2852c, c0913i, c2869k0, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (obj == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        int i5 = ((C2866j) obj).f9815b;
        return C2246m.f7694a;
    }
}
