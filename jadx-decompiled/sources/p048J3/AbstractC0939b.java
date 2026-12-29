package p048J3;

import java.util.Arrays;
import p038H3.EnumC0768a;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J3.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0939b {

    /* JADX INFO: renamed from: i */
    public AbstractC0941d[] f3655i;

    /* JADX INFO: renamed from: j */
    public int f3656j;

    /* JADX INFO: renamed from: k */
    public int f3657k;

    /* JADX INFO: renamed from: l */
    public C0962y f3658l;

    /* JADX INFO: renamed from: a */
    public final AbstractC0941d m1756a() {
        AbstractC0941d abstractC0941dMo1644b;
        C0962y c0962y;
        synchronized (this) {
            try {
                AbstractC0941d[] abstractC0941dArrMo1645c = this.f3655i;
                if (abstractC0941dArrMo1645c == null) {
                    abstractC0941dArrMo1645c = mo1645c();
                    this.f3655i = abstractC0941dArrMo1645c;
                } else if (this.f3656j >= abstractC0941dArrMo1645c.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC0941dArrMo1645c, abstractC0941dArrMo1645c.length * 2);
                    AbstractC3284h.m5897d(objArrCopyOf, "copyOf(...)");
                    this.f3655i = (AbstractC0941d[]) objArrCopyOf;
                    abstractC0941dArrMo1645c = (AbstractC0941d[]) objArrCopyOf;
                }
                int i4 = this.f3657k;
                do {
                    abstractC0941dMo1644b = abstractC0941dArrMo1645c[i4];
                    if (abstractC0941dMo1644b == null) {
                        abstractC0941dMo1644b = mo1644b();
                        abstractC0941dArrMo1645c[i4] = abstractC0941dMo1644b;
                    }
                    i4++;
                    if (i4 >= abstractC0941dArrMo1645c.length) {
                        i4 = 0;
                    }
                } while (!abstractC0941dMo1644b.mo1668a(this));
                this.f3657k = i4;
                this.f3656j++;
                c0962y = this.f3658l;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0962y != null) {
            c0962y.m1765w(1);
        }
        return abstractC0941dMo1644b;
    }

    /* JADX INFO: renamed from: b */
    public abstract AbstractC0941d mo1644b();

    /* JADX INFO: renamed from: c */
    public abstract AbstractC0941d[] mo1645c();

    /* JADX INFO: renamed from: d */
    public final void m1757d(AbstractC0941d abstractC0941d) {
        C0962y c0962y;
        int i4;
        InterfaceC2542c[] interfaceC2542cArrMo1669b;
        synchronized (this) {
            try {
                int i5 = this.f3656j - 1;
                this.f3656j = i5;
                c0962y = this.f3658l;
                if (i5 == 0) {
                    this.f3657k = 0;
                }
                AbstractC3284h.m5896c(abstractC0941d, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                interfaceC2542cArrMo1669b = abstractC0941d.mo1669b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC2542c interfaceC2542c : interfaceC2542cArrMo1669b) {
            if (interfaceC2542c != null) {
                interfaceC2542c.resumeWith(C2246m.f7694a);
            }
        }
        if (c0962y != null) {
            c0962y.m1765w(-1);
        }
    }

    /* JADX INFO: renamed from: e */
    public final C0962y m1758e() {
        C0962y c0962y;
        synchronized (this) {
            c0962y = this.f3658l;
            if (c0962y == null) {
                int i4 = this.f3656j;
                c0962y = new C0962y(1, Integer.MAX_VALUE, EnumC0768a.f3120j);
                c0962y.m1653p(Integer.valueOf(i4));
                this.f3658l = c0962y;
            }
        }
        return c0962y;
    }
}
