package p043I3;

import p048J3.C0957t;
import p106Y2.C1496k;
import p150i1.C2213q;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0885m implements InterfaceC0879g {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C1496k f3455i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2213q f3456j;

    public C0885m(C1496k c1496k, C2213q c2213q) {
        this.f3455i = c1496k;
        this.f3456j = c2213q;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public final Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) throws Throwable {
        C0884l c0884l;
        C0885m c0885m;
        C0872T c0872t;
        C2213q c2213q;
        C0957t c0957t;
        Throwable th;
        C0957t c0957t2;
        C2213q c2213q2;
        if (interfaceC2542c instanceof C0884l) {
            c0884l = (C0884l) interfaceC2542c;
            int i4 = c0884l.f3451m;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0884l.f3451m = i4 - Integer.MIN_VALUE;
            } else {
                c0884l = new C0884l(this, interfaceC2542c);
            }
        } else {
            c0884l = new C0884l(this, interfaceC2542c);
        }
        Object obj = c0884l.f3450l;
        int i5 = c0884l.f3451m;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            try {
                C1496k c1496k = this.f3455i;
                c0884l.f3453o = this;
                c0884l.f3454p = interfaceC0880h;
                c0884l.f3451m = 1;
                if (c1496k.mo27q(interfaceC0880h, c0884l) != enumC2577a) {
                    c0885m = this;
                    InterfaceC2547h interfaceC2547h = c0884l.f9069j;
                    AbstractC3284h.m5895b(interfaceC2547h);
                    c0957t = new C0957t(interfaceC0880h, interfaceC2547h);
                    c2213q2 = c0885m.f3456j;
                    c0884l.f3453o = c0957t;
                    c0884l.f3454p = null;
                    c0884l.f3451m = 3;
                    if (c2213q2.mo955c(c0957t, null, c0884l) != enumC2577a) {
                        c0957t2 = c0957t;
                        c0957t2.mo5125o();
                        return C2246m.f7694a;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                c0885m = this;
                c0872t = new C0872T(th);
                c2213q = c0885m.f3456j;
                c0884l.f3453o = th;
                c0884l.f3454p = null;
                c0884l.f3451m = 2;
                if (AbstractC0860G.m1660b(c0872t, c2213q, th, c0884l) == enumC2577a) {
                    throw th;
                }
            }
            return enumC2577a;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                Throwable th3 = (Throwable) c0884l.f3453o;
                AbstractC3457a.m6026U(obj);
                throw th3;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0957t2 = (C0957t) c0884l.f3453o;
            try {
                AbstractC3457a.m6026U(obj);
                c0957t2.mo5125o();
                return C2246m.f7694a;
            } catch (Throwable th4) {
                th = th4;
                c0957t2.mo5125o();
                throw th;
            }
        }
        interfaceC0880h = c0884l.f3454p;
        c0885m = (C0885m) c0884l.f3453o;
        try {
            AbstractC3457a.m6026U(obj);
            InterfaceC2547h interfaceC2547h2 = c0884l.f9069j;
            AbstractC3284h.m5895b(interfaceC2547h2);
            c0957t = new C0957t(interfaceC0880h, interfaceC2547h2);
            try {
                c2213q2 = c0885m.f3456j;
                c0884l.f3453o = c0957t;
                c0884l.f3454p = null;
                c0884l.f3451m = 3;
                if (c2213q2.mo955c(c0957t, null, c0884l) != enumC2577a) {
                    c0957t2 = c0957t;
                    c0957t2.mo5125o();
                    return C2246m.f7694a;
                }
            } catch (Throwable th5) {
                th = th5;
                c0957t2 = c0957t;
                c0957t2.mo5125o();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            c0872t = new C0872T(th);
            c2213q = c0885m.f3456j;
            c0884l.f3453o = th;
            c0884l.f3454p = null;
            c0884l.f3451m = 2;
            if (AbstractC0860G.m1660b(c0872t, c2213q, th, c0884l) == enumC2577a) {
                throw th;
            }
        }
        return enumC2577a;
    }
}
