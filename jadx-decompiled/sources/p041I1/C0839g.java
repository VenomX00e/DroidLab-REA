package p041I1;

import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import p027F1.C0465h;
import p046J1.InterfaceC0919a;
import p055L1.AbstractC1023i;
import p055L1.C1025k;
import p055L1.C1027m;
import p152i3.C2243j;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3296t;

/* JADX INFO: renamed from: I1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0839g {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C0839g f3274a = new C0839g();

    /* JADX INFO: renamed from: b */
    public static final C2243j f3275b;

    /* JADX INFO: renamed from: c */
    public static final C0833a f3276c;

    static {
        AbstractC3296t.m5905a(InterfaceC0840h.class).m5890b();
        f3275b = AbstractC2686a.m5179I(C0838f.f3273j);
        f3276c = C0833a.f3255a;
    }

    /* JADX INFO: renamed from: a */
    public static C0834b m1622a(Context context) {
        AbstractC3284h.m5898e(context, "context");
        InterfaceC0919a interfaceC0919a = (InterfaceC0919a) f3275b.getValue();
        if (interfaceC0919a == null) {
            C1027m c1027m = C1027m.f3861c;
            if (C1027m.f3861c == null) {
                ReentrantLock reentrantLock = C1027m.f3862d;
                reentrantLock.lock();
                try {
                    if (C1027m.f3861c == null) {
                        C1025k c1025k = null;
                        try {
                            C0465h c0465hM1888b = AbstractC1023i.m1888b();
                            if (c0465hM1888b != null) {
                                C0465h c0465h = C0465h.f2189n;
                                AbstractC3284h.m5898e(c0465h, "other");
                                Object value = c0465hM1888b.f2194m.getValue();
                                AbstractC3284h.m5897d(value, "<get-bigInteger>(...)");
                                Object value2 = c0465h.f2194m.getValue();
                                AbstractC3284h.m5897d(value2, "<get-bigInteger>(...)");
                                if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                    C1025k c1025k2 = new C1025k(context);
                                    if (c1025k2.m1894e()) {
                                        c1025k = c1025k2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        C1027m.f3861c = new C1027m(c1025k);
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            interfaceC0919a = C1027m.f3861c;
            AbstractC3284h.m5895b(interfaceC0919a);
        }
        int i4 = C0846n.f3288b;
        C0834b c0834b = new C0834b(interfaceC0919a);
        f3276c.getClass();
        return c0834b;
    }
}
