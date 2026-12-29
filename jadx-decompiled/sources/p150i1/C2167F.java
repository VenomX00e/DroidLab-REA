package p150i1;

import p029F3.InterfaceC0620v;
import p106Y2.C1496k;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.F */
/* JADX INFO: loaded from: classes.dex */
public final class C2167F extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7475m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2173L f7476n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2167F(C2173L c2173l, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7476n = c2173l;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2167F) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2167F(this.f7476n, interfaceC2542c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r7 == r5) goto L22;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) throws Throwable {
        C2173L c2173l = this.f7476n;
        C1496k c1496k = c2173l.f7505p;
        int i4 = this.f7475m;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    AbstractC3457a.m6026U(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj);
                }
                return (AbstractC2198f0) obj;
            }
            AbstractC3457a.m6026U(obj);
            if (c1496k.m2700t() instanceof C2183W) {
                return c1496k.m2700t();
            }
            this.f7475m = 1;
            if (c2173l.m4383g(this) != enumC2577a) {
            }
            return enumC2577a;
            this.f7475m = 2;
            obj = C2173L.m4380d(c2173l, false, this);
        } catch (Throwable th) {
            return new C2185Y(th, -1);
        }
    }
}
