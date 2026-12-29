package p043I3;

import p029F3.AbstractC0624y;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3207f;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.L */
/* JADX INFO: loaded from: classes.dex */
public final class C0865L extends AbstractC2672i implements InterfaceC3207f {

    /* JADX INFO: renamed from: m */
    public int f3405m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ InterfaceC0880h f3406n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f3407o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0867N f3408p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0865L(C0867N c0867n, InterfaceC2542c interfaceC2542c) {
        super(3, interfaceC2542c);
        this.f3408p = c0867n;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        C0865L c0865l = new C0865L(this.f3408p, (InterfaceC2542c) obj3);
        c0865l.f3406n = (InterfaceC0880h) obj;
        c0865l.f3407o = iIntValue;
        return c0865l.mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[PHI: r0
      0x0062: PHI (r0v3 I3.h) = (r0v2 I3.h), (r0v6 I3.h) binds: [B:25:0x005f, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r0.mo1227i(p043I3.EnumC0862I.f3398i, r7) == r6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r0.mo1227i(p043I3.EnumC0862I.f3400k, r7) == r6) goto L32;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        InterfaceC0880h interfaceC0880h;
        int i4 = this.f3405m;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            interfaceC0880h = this.f3406n;
            if (this.f3407o > 0) {
                this.f3405m = 1;
            } else {
                this.f3406n = interfaceC0880h;
                this.f3405m = 2;
                if (AbstractC0624y.m1204g(0L, this) != enumC2577a) {
                    this.f3406n = interfaceC0880h;
                    this.f3405m = 3;
                    if (interfaceC0880h.mo1227i(EnumC0862I.f3399j, this) != enumC2577a) {
                        this.f3406n = interfaceC0880h;
                        this.f3405m = 4;
                        if (AbstractC0624y.m1204g(Long.MAX_VALUE, this) != enumC2577a) {
                            this.f3406n = null;
                            this.f3405m = 5;
                        }
                    }
                }
            }
            return enumC2577a;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                interfaceC0880h = this.f3406n;
                AbstractC3457a.m6026U(obj);
                this.f3406n = interfaceC0880h;
                this.f3405m = 3;
                if (interfaceC0880h.mo1227i(EnumC0862I.f3399j, this) != enumC2577a) {
                    this.f3406n = interfaceC0880h;
                    this.f3405m = 4;
                    if (AbstractC0624y.m1204g(Long.MAX_VALUE, this) != enumC2577a) {
                    }
                }
                return enumC2577a;
            }
            if (i4 == 3) {
                interfaceC0880h = this.f3406n;
                AbstractC3457a.m6026U(obj);
                this.f3406n = interfaceC0880h;
                this.f3405m = 4;
                if (AbstractC0624y.m1204g(Long.MAX_VALUE, this) != enumC2577a) {
                }
                return enumC2577a;
            }
            if (i4 == 4) {
                interfaceC0880h = this.f3406n;
                AbstractC3457a.m6026U(obj);
            } else if (i4 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f3406n = null;
            this.f3405m = 5;
        }
        AbstractC3457a.m6026U(obj);
        return C2246m.f7694a;
    }
}
