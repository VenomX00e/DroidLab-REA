package p048J3;

import p029F3.InterfaceC0620v;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: J3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0948k extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3675m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0952o f3676n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC0880h f3677o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f3678p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0948k(C0952o c0952o, InterfaceC0880h interfaceC0880h, Object obj, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3676n = c0952o;
        this.f3677o = interfaceC0880h;
        this.f3678p = obj;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0948k) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0948k(this.f3676n, this.f3677o, this.f3678p, interfaceC2542c);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [o3.i, v3.f] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3675m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            ?? r4 = this.f3676n.f3693m;
            this.f3675m = 1;
            Object objMo955c = r4.mo955c(this.f3677o, this.f3678p, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo955c == enumC2577a) {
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
