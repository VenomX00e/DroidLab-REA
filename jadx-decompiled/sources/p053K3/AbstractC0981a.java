package p053K3;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p019D3.AbstractC0388i;
import p024E3.AbstractC0444n;
import p029F3.AbstractC0567O;
import p029F3.AbstractC0607o0;
import p029F3.AbstractC0612r;
import p029F3.AbstractC0624y;
import p029F3.C0606o;
import p029F3.C0608p;
import p029F3.C0614s;
import p029F3.C0617t0;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0605n0;
import p029F3.InterfaceC0616t;
import p106Y2.AbstractC1489d;
import p152i3.C2242i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p179o3.AbstractC2666c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: K3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0981a {

    /* JADX INFO: renamed from: a */
    public static final C1000t f3762a = new C1000t(0, "CLOSED");

    /* JADX INFO: renamed from: b */
    public static final C1000t f3763b = new C1000t(0, "UNDEFINED");

    /* JADX INFO: renamed from: c */
    public static final C1000t f3764c = new C1000t(0, "REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: d */
    public static final C1000t f3765d = new C1000t(0, "NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: e */
    public static final C0608p f3766e = new C0608p(4);

    /* JADX INFO: renamed from: f */
    public static final C0608p f3767f = new C0608p(5);

    /* JADX INFO: renamed from: g */
    public static final C0608p f3768g = new C0608p(6);

    /* JADX INFO: renamed from: a */
    public static final void m1780a(int i4) {
        if (i4 < 1) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "Expected positive parallelism level, but got ").toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m1781b(AbstractC0998r abstractC0998r, long j4, InterfaceC3206e interfaceC3206e) {
        while (true) {
            if (abstractC0998r.f3803c >= j4 && !abstractC0998r.mo1794c()) {
                return abstractC0998r;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC0982b.f3769a;
            Object obj = atomicReferenceFieldUpdater.get(abstractC0998r);
            C1000t c1000t = f3762a;
            if (obj == c1000t) {
                return c1000t;
            }
            AbstractC0998r abstractC0998r2 = (AbstractC0998r) ((AbstractC0982b) obj);
            if (abstractC0998r2 == null) {
                abstractC0998r2 = (AbstractC0998r) interfaceC3206e.mo63f(Long.valueOf(abstractC0998r.f3803c + 1), abstractC0998r);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC0998r, null, abstractC0998r2)) {
                        if (abstractC0998r.mo1794c()) {
                            abstractC0998r.m1795d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC0998r) == null);
            }
            abstractC0998r = abstractC0998r2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC0998r m1782c(Object obj) {
        if (obj != f3762a) {
            return (AbstractC0998r) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* JADX INFO: renamed from: d */
    public static final void m1783d(Throwable th, InterfaceC2547h interfaceC2547h) throws IllegalAccessException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = AbstractC0984d.f3772a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0616t) it.next()).mo142u(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0388i.m942n(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            AbstractC0388i.m942n(th, new C0985e(interfaceC2547h));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m1784e(Object obj) {
        return obj == f3762a;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m1785f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static final void m1786g(InterfaceC2547h interfaceC2547h, Object obj) {
        if (obj == f3765d) {
            return;
        }
        if (!(obj instanceof C1003w)) {
            Object objMo1161i = interfaceC2547h.mo1161i(null, f3767f);
            AbstractC3284h.m5896c(objMo1161i, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            AbstractC1489d.m2671u(objMo1161i);
            throw null;
        }
        C1003w c1003w = (C1003w) obj;
        InterfaceC0605n0[] interfaceC0605n0Arr = c1003w.f3811b;
        int length = interfaceC0605n0Arr.length - 1;
        if (length < 0) {
            return;
        }
        InterfaceC0605n0 interfaceC0605n0 = interfaceC0605n0Arr[length];
        AbstractC3284h.m5895b(null);
        Object obj2 = c1003w.f3810a[length];
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static final void m1787h(Object obj, InterfaceC2542c interfaceC2542c) {
        if (!(interfaceC2542c instanceof C0986f)) {
            interfaceC2542c.resumeWith(obj);
            return;
        }
        C0986f c0986f = (C0986f) interfaceC2542c;
        AbstractC0612r abstractC0612r = c0986f.f3775l;
        Throwable thM4403a = C2242i.m4403a(obj);
        Object c0606o = thM4403a == null ? obj : new C0606o(thM4403a, false);
        AbstractC2666c abstractC2666c = c0986f.f3776m;
        if (abstractC0612r.mo1192k(abstractC2666c.getContext())) {
            c0986f.f3777n = c0606o;
            c0986f.f2514k = 1;
            abstractC0612r.mo1104h(abstractC2666c.getContext(), c0986f);
            return;
        }
        AbstractC0567O abstractC0567OM1191a = AbstractC0607o0.m1191a();
        if (abstractC0567OM1191a.f2530k >= 4294967296L) {
            c0986f.f3777n = c0606o;
            c0986f.f2514k = 1;
            abstractC0567OM1191a.m1107q(c0986f);
            return;
        }
        abstractC0567OM1191a.m1109v(true);
        try {
            InterfaceC0574W interfaceC0574W = (InterfaceC0574W) abstractC2666c.getContext().mo1163s(C0614s.f2590j);
            if (interfaceC0574W == null || interfaceC0574W.mo1113b()) {
                Object obj2 = c0986f.f3778o;
                InterfaceC2547h context = abstractC2666c.getContext();
                Object objM1791l = m1791l(context, obj2);
                C0617t0 c0617t0M1223z = objM1791l != f3765d ? AbstractC0624y.m1223z(abstractC2666c, context, objM1791l) : null;
                try {
                    abstractC2666c.resumeWith(obj);
                    if (c0617t0M1223z == null || c0617t0M1223z.m1194h0()) {
                        m1786g(context, objM1791l);
                    }
                } catch (Throwable th) {
                    if (c0617t0M1223z == null || c0617t0M1223z.m1194h0()) {
                        m1786g(context, objM1791l);
                    }
                    throw th;
                }
            } else {
                c0986f.resumeWith(AbstractC3457a.m6062s(interfaceC0574W.mo1117n()));
            }
            while (abstractC0567OM1191a.m1110y()) {
            }
        } catch (Throwable th2) {
            try {
                c0986f.m1090h(th2);
            } finally {
                abstractC0567OM1191a.m1106p(true);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final long m1788i(String str, long j4, long j5, long j6) {
        String property;
        int i4 = AbstractC1001u.f3807a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j4;
        }
        Long lM1039g0 = AbstractC0444n.m1039g0(property);
        if (lM1039g0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lM1039g0.longValue();
        if (j5 <= jLongValue && jLongValue <= j6) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j5 + ".." + j6 + ", but is '" + jLongValue + '\'').toString());
    }

    /* JADX INFO: renamed from: j */
    public static int m1789j(int i4, int i5, String str) {
        return (int) m1788i(str, i4, 1, (i5 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    /* JADX INFO: renamed from: k */
    public static final Object m1790k(InterfaceC2547h interfaceC2547h) {
        Object objMo1161i = interfaceC2547h.mo1161i(0, f3766e);
        AbstractC3284h.m5895b(objMo1161i);
        return objMo1161i;
    }

    /* JADX INFO: renamed from: l */
    public static final Object m1791l(InterfaceC2547h interfaceC2547h, Object obj) {
        if (obj == null) {
            obj = m1790k(interfaceC2547h);
        }
        if (obj == 0) {
            return f3765d;
        }
        if (obj instanceof Integer) {
            return interfaceC2547h.mo1161i(new C1003w(((Number) obj).intValue(), interfaceC2547h), f3768g);
        }
        AbstractC1489d.m2671u(obj);
        throw null;
    }
}
