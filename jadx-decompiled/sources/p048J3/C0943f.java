package p048J3;

import p038H3.InterfaceC0785r;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: J3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0943f extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3665m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3666n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC0944g f3667o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0943f(AbstractC0944g abstractC0944g, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3667o = abstractC0944g;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0943f) mo584k((InterfaceC0785r) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0943f c0943f = new C0943f(this.f3667o, interfaceC2542c);
        c0943f.f3666n = obj;
        return c0943f;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3665m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC0785r interfaceC0785r = (InterfaceC0785r) this.f3666n;
            this.f3665m = 1;
            Object objMo1672a = this.f3667o.mo1672a(interfaceC0785r, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo1672a == enumC2577a) {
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
