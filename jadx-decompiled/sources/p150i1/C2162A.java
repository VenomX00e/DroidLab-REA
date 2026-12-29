package p150i1;

import p152i3.C2239f;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.A */
/* JADX INFO: loaded from: classes.dex */
public final class C2162A extends AbstractC2672i implements InterfaceC3204c {

    /* JADX INFO: renamed from: m */
    public Throwable f7447m;

    /* JADX INFO: renamed from: n */
    public int f7448n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2173L f7449o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2162A(C2173L c2173l, InterfaceC2542c interfaceC2542c) {
        super(1, interfaceC2542c);
        this.f7449o = c2173l;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        return new C2162A(this.f7449o, (InterfaceC2542c) obj).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r6 == r4) goto L21;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        Throwable th;
        AbstractC2198f0 c2185y;
        int i4 = this.f7448n;
        C2173L c2173l = this.f7449o;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (i4 == 0) {
                AbstractC3457a.m6026U(obj);
                this.f7448n = 1;
                obj = C2173L.m4381e(c2173l, true, this);
                if (obj == enumC2577a) {
                    return enumC2577a;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = this.f7447m;
                    AbstractC3457a.m6026U(obj);
                    c2185y = new C2185Y(th, ((Number) obj).intValue());
                    return new C2239f(c2185y, Boolean.TRUE);
                }
                AbstractC3457a.m6026U(obj);
            }
            c2185y = (AbstractC2198f0) obj;
        } catch (Throwable th2) {
            th = th2;
            C2196e0 c2196e0M4382f = c2173l.m4382f();
            this.f7447m = th;
            this.f7448n = 2;
            obj = c2196e0M4382f.m4392a();
        }
        return new C2239f(c2185y, Boolean.TRUE);
    }
}
