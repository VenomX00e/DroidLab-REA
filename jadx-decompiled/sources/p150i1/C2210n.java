package p150i1;

import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2210n extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7621m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2173L f7622n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2210n(C2173L c2173l, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7622n = c2173l;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2210n) mo584k((InterfaceC0880h) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2210n(this.f7622n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f7621m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            this.f7621m = 1;
            Object objM4379c = C2173L.m4379c(this.f7622n, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM4379c == enumC2577a) {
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
