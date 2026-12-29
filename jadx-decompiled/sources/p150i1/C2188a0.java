package p150i1;

import java.util.concurrent.atomic.AtomicInteger;
import p023E2.C0417j;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p038H3.C0770c;
import p106Y2.C1496k;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2188a0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C2170I f7556m;

    /* JADX INFO: renamed from: n */
    public int f7557n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0417j f7558o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2188a0(C0417j c0417j, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7558o = c0417j;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2188a0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2188a0(this.f7558o, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0050 A[PHI: r0 r7
      0x0050: PHI (r0v2 i1.I) = (r0v4 i1.I), (r0v5 i1.I) binds: [B:13:0x004d, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0050: PHI (r7v7 java.lang.Object) = (r7v15 java.lang.Object), (r7v0 java.lang.Object) binds: [B:13:0x004d, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r0.mo63f(r7, r6) == r4) goto L17;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0059 -> B:18:0x005c). Please report as a decompilation issue!!! */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) throws Throwable {
        C2170I c2170i;
        int i4 = this.f7557n;
        C0417j c0417j = this.f7558o;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            if (((AtomicInteger) ((C1496k) c0417j.f2046l).f5212j).get() <= 0) {
                throw new IllegalStateException("Check failed.");
            }
            AbstractC0624y.m1205h(((InterfaceC0620v) c0417j.f2043i).mo1127h());
            c2170i = (C2170I) c0417j.f2044j;
            C0770c c0770c = (C0770c) c0417j.f2045k;
            this.f7556m = c2170i;
            this.f7557n = 1;
            obj = c0770c.mo1553r(this);
            if (obj != enumC2577a) {
                this.f7556m = null;
                this.f7557n = 2;
            }
            return enumC2577a;
        }
        if (i4 == 1) {
            c2170i = this.f7556m;
            AbstractC3457a.m6026U(obj);
            this.f7556m = null;
            this.f7557n = 2;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        if (((AtomicInteger) ((C1496k) c0417j.f2046l).f5212j).decrementAndGet() == 0) {
            return C2246m.f7694a;
        }
        AbstractC0624y.m1205h(((InterfaceC0620v) c0417j.f2043i).mo1127h());
        c2170i = (C2170I) c0417j.f2044j;
        C0770c c0770c2 = (C0770c) c0417j.f2045k;
        this.f7556m = c2170i;
        this.f7557n = 1;
        obj = c0770c2.mo1553r(this);
        if (obj != enumC2577a) {
            this.f7556m = null;
            this.f7557n = 2;
        }
        return enumC2577a;
    }
}
