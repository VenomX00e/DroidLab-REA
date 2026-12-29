package p028F2;

import p013C2.C0128o;
import p029F3.InterfaceC0620v;
import p035H.C0713d;
import p035H.C0728j0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0537s extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2455m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0728j0 f2456n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0537s(C0728j0 c0728j0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2456n = c0728j0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((C0537s) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0537s(this.f2456n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Object objMo1285g;
        EnumC2577a enumC2577a;
        int i4 = this.f2455m;
        if (i4 != 0 && i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC3457a.m6026U(obj);
        do {
            C0128o c0128o = new C0128o(7, this.f2456n);
            this.f2455m = 1;
            InterfaceC2547h interfaceC2547h = this.f9069j;
            AbstractC3284h.m5895b(interfaceC2547h);
            objMo1285g = C0713d.m1364B(interfaceC2547h).mo1285g(c0128o, this);
            enumC2577a = EnumC2577a.f8847i;
        } while (objMo1285g != enumC2577a);
        return enumC2577a;
    }
}
