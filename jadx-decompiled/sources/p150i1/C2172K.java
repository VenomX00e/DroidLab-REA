package p150i1;

import java.util.concurrent.atomic.AtomicInteger;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.K */
/* JADX INFO: loaded from: classes.dex */
public final class C2172K extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3293q f7491m;

    /* JADX INFO: renamed from: n */
    public int f7492n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f7493o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3293q f7494p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C2173L f7495q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f7496r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f7497s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2172K(C3293q c3293q, C2173L c2173l, Object obj, boolean z4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7494p = c3293q;
        this.f7495q = c2173l;
        this.f7496r = obj;
        this.f7497s = z4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2172K) mo584k((C2182V) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2172K c2172k = new C2172K(this.f7494p, this.f7495q, this.f7496r, this.f7497s, interfaceC2542c);
        c2172k.f7493o = obj;
        return c2172k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        if (r5.m4391b(r1, r7) == r6) goto L16;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        C2182V c2182v;
        C3293q c3293q;
        int i4 = this.f7492n;
        Object obj2 = this.f7496r;
        C2173L c2173l = this.f7495q;
        C3293q c3293q2 = this.f7494p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 != 0) {
            if (i4 == 1) {
                c3293q = this.f7491m;
                c2182v = (C2182V) this.f7493o;
                AbstractC3457a.m6026U(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC3457a.m6026U(obj);
            }
            if (this.f7497s) {
                c2173l.f7505p.m2691E(new C2191c(obj2 != null ? obj2.hashCode() : 0, c3293q2.f11162i, obj2));
            }
            return C2246m.f7694a;
        }
        AbstractC3457a.m6026U(obj);
        C2182V c2182v2 = (C2182V) this.f7493o;
        C2196e0 c2196e0M4382f = c2173l.m4382f();
        this.f7493o = c2182v2;
        this.f7491m = c3293q2;
        this.f7492n = 1;
        Integer num = new Integer(((AtomicInteger) c2196e0M4382f.f7579b.f5212j).incrementAndGet());
        if (num != enumC2577a) {
            c2182v = c2182v2;
            obj = num;
            c3293q = c3293q2;
        }
        return enumC2577a;
        c3293q.f11162i = ((Number) obj).intValue();
        this.f7493o = null;
        this.f7491m = null;
        this.f7492n = 2;
    }
}
