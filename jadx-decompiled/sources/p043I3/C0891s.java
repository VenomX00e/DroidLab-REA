package p043I3;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3207f;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0891s extends AbstractC2672i implements InterfaceC3207f {

    /* JADX INFO: renamed from: m */
    public int f3481m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ InterfaceC0880h f3482n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f3483o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0897y f3484p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0891s(C0897y c0897y, InterfaceC2542c interfaceC2542c) {
        super(3, interfaceC2542c);
        this.f3484p = c0897y;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        C0891s c0891s = new C0891s(this.f3484p, (InterfaceC2542c) obj3);
        c0891s.f3482n = (InterfaceC0880h) obj;
        c0891s.f3483o = obj2;
        return c0891s.mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r0.mo1227i(r5, r4) == r3) goto L15;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        InterfaceC0880h interfaceC0880h;
        int i4 = this.f3481m;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 != 0) {
            if (i4 == 1) {
                interfaceC0880h = this.f3482n;
                AbstractC3457a.m6026U(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC3457a.m6026U(obj);
            }
            return C2246m.f7694a;
        }
        AbstractC3457a.m6026U(obj);
        interfaceC0880h = this.f3482n;
        Object obj2 = this.f3483o;
        this.f3482n = interfaceC0880h;
        this.f3481m = 1;
        obj = this.f3484p.mo63f(obj2, this);
        if (obj != enumC2577a) {
        }
        return enumC2577a;
        this.f3482n = null;
        this.f3481m = 2;
    }
}
