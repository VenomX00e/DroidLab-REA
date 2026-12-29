package p227z;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.C2740E;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: z.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3461d extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f11741m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3463f f11742n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2740E f11743o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3461d(C3463f c3463f, C2740E c2740e, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f11742n = c3463f;
        this.f11743o = c2740e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3461d) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3461d(this.f11742n, this.f11743o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        InterfaceC3458a c3464g;
        int i4 = this.f11741m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3463f c3463f = this.f11742n;
            if (c3463f.f4914u) {
                if (c3463f.f4902i.f4914u) {
                    c3464g = (InterfaceC3458a) AbstractC2739D.m5286j(c3463f, C3463f.f11749x);
                    if (c3464g == null) {
                        c3464g = new C3464g(c3463f);
                    }
                } else {
                    c3464g = null;
                }
                if (c3464g != null) {
                    AbstractC2760Z abstractC2760ZM5295s = AbstractC2739D.m5295s(c3463f);
                    this.f11741m = 1;
                    Object objMo6068e = c3464g.mo6068e(abstractC2760ZM5295s, this.f11743o, this);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objMo6068e == enumC2577a) {
                        return enumC2577a;
                    }
                }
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
