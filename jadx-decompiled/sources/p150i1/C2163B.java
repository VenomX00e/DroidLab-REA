package p150i1;

import p152i3.C2239f;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.B */
/* JADX INFO: loaded from: classes.dex */
public final class C2163B extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public Throwable f7450m;

    /* JADX INFO: renamed from: n */
    public int f7451n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f7452o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2173L f7453p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f7454q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2163B(C2173L c2173l, int i4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7453p = c2173l;
        this.f7454q = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C2163B) mo584k(bool, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2163B c2163b = new C2163B(this.f7453p, this.f7454q, interfaceC2542c);
        c2163b.f7452o = ((Boolean) obj).booleanValue();
        return c2163b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Throwable th;
        int iIntValue;
        AbstractC2198f0 c2185y;
        boolean z4;
        ?? r4;
        ?? r5;
        boolean z5 = this.f7451n;
        C2173L c2173l = this.f7453p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (z5 == 0) {
                AbstractC3457a.m6026U(obj);
                boolean z6 = this.f7452o;
                this.f7452o = z6;
                this.f7451n = 1;
                obj = C2173L.m4381e(c2173l, z6, this);
                z5 = z6;
                if (obj == enumC2577a) {
                    return enumC2577a;
                }
            } else {
                if (z5 != 1) {
                    if (z5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z7 = this.f7452o;
                    th = this.f7450m;
                    AbstractC3457a.m6026U(obj);
                    r5 = z7;
                    iIntValue = ((Number) obj).intValue();
                    r4 = r5;
                    c2185y = new C2185Y(th, iIntValue);
                    z4 = r4;
                    return new C2239f(c2185y, Boolean.valueOf(z4));
                }
                boolean z8 = this.f7452o;
                AbstractC3457a.m6026U(obj);
                z5 = z8;
            }
            c2185y = (AbstractC2198f0) obj;
            z4 = z5;
        } catch (Throwable th2) {
            if (z5 != 0) {
                C2196e0 c2196e0M4382f = c2173l.m4382f();
                this.f7450m = th2;
                this.f7452o = z5;
                this.f7451n = 2;
                Integer numM4392a = c2196e0M4382f.m4392a();
                if (numM4392a != enumC2577a) {
                    th = th2;
                    obj = numM4392a;
                    r5 = z5;
                }
                return enumC2577a;
            }
            th = th2;
            iIntValue = this.f7454q;
            r4 = z5;
        }
        return new C2239f(c2185y, Boolean.valueOf(z4));
    }
}
