package p150i1;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.D */
/* JADX INFO: loaded from: classes.dex */
public final class C2165D extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public Object f7464m;

    /* JADX INFO: renamed from: n */
    public int f7465n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f7466o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2173L f7467p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f7468q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2165D(C2173L c2173l, int i4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7467p = c2173l;
        this.f7468q = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C2165D) mo584k(bool, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2165D c2165d = new C2165D(this.f7467p, this.f7468q, interfaceC2542c);
        c2165d.f7466o = ((Boolean) obj).booleanValue();
        return c2165d;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        boolean z4;
        Object obj2;
        int iIntValue;
        int iHashCode;
        int i4 = this.f7465n;
        C2173L c2173l = this.f7467p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            z4 = this.f7466o;
            this.f7466o = z4;
            this.f7465n = 1;
            obj = c2173l.m4384h(this);
            if (obj != enumC2577a) {
            }
            return enumC2577a;
        }
        if (i4 == 1) {
            z4 = this.f7466o;
            AbstractC3457a.m6026U(obj);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f7464m;
            AbstractC3457a.m6026U(obj);
        }
        iIntValue = ((Number) obj).intValue();
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C2191c(iHashCode, iIntValue, obj2);
        if (z4) {
            C2196e0 c2196e0M4382f = c2173l.m4382f();
            this.f7464m = obj;
            this.f7465n = 2;
            Integer numM4392a = c2196e0M4382f.m4392a();
            if (numM4392a != enumC2577a) {
                obj2 = obj;
                obj = numM4392a;
                iIntValue = ((Number) obj).intValue();
            }
            return enumC2577a;
        }
        obj2 = obj;
        iIntValue = this.f7468q;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C2191c(iHashCode, iIntValue, obj2);
    }
}
