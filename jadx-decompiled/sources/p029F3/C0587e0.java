package p029F3;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p002A1.C0017c;
import p019D3.AbstractC0388i;
import p053K3.C0988h;
import p053K3.C0990j;
import p053K3.C1000t;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p163l0.AbstractC2517d;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2546g;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C0587e0 implements InterfaceC0574W, InterfaceC0599k0 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2558i = AtomicReferenceFieldUpdater.newUpdater(C0587e0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2559j = AtomicReferenceFieldUpdater.newUpdater(C0587e0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C0587e0(boolean z4) {
        this._state$volatile = z4 ? AbstractC0624y.f2609j : AbstractC0624y.f2608i;
    }

    /* JADX INFO: renamed from: U */
    public static C0598k m1135U(C0990j c0990j) {
        while (c0990j.mo1187i()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0990j.f3788j;
            C0990j c0990jM1799f = c0990j.m1799f();
            if (c0990jM1799f == null) {
                Object obj = atomicReferenceFieldUpdater.get(c0990j);
                while (true) {
                    c0990j = (C0990j) obj;
                    if (!c0990j.mo1187i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c0990j);
                }
            } else {
                c0990j = c0990jM1799f;
            }
        }
        while (true) {
            c0990j = c0990j.m1801h();
            if (!c0990j.mo1187i()) {
                if (c0990j instanceof C0598k) {
                    return (C0598k) c0990j;
                }
                if (c0990j instanceof C0591g0) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static String m1136b0(Object obj) {
        if (!(obj instanceof C0585d0)) {
            if (obj instanceof InterfaceC0571T) {
                return ((InterfaceC0571T) obj).mo1095b() ? "Active" : "New";
            }
            return obj instanceof C0606o ? "Cancelled" : "Completed";
        }
        C0585d0 c0585d0 = (C0585d0) obj;
        if (c0585d0.m1133e()) {
            return "Cancelling";
        }
        return C0585d0.f2552j.get(c0585d0) != 0 ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: A */
    public void mo1137A(CancellationException cancellationException) {
        m1164z(cancellationException);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m1138B(Throwable th) {
        if (mo1149Q()) {
            return true;
        }
        boolean z4 = th instanceof CancellationException;
        InterfaceC0596j interfaceC0596j = (InterfaceC0596j) f2559j.get(this);
        if (interfaceC0596j == null || interfaceC0596j == C0595i0.f2570i) {
            return z4;
        }
        return interfaceC0596j.mo1188c(th) || z4;
    }

    /* JADX INFO: renamed from: C */
    public String mo1121C() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: D */
    public boolean mo1139D(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m1164z(th) && mo1119I();
    }

    /* JADX INFO: renamed from: E */
    public final void m1140E(InterfaceC0571T interfaceC0571T, Object obj) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2559j;
        InterfaceC0596j interfaceC0596j = (InterfaceC0596j) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0596j != null) {
            interfaceC0596j.mo1092a();
            atomicReferenceFieldUpdater.set(this, C0595i0.f2570i);
        }
        C0017c c0017c = null;
        C0606o c0606o = obj instanceof C0606o ? (C0606o) obj : null;
        Throwable th = c0606o != null ? c0606o.f2578a : null;
        if (interfaceC0571T instanceof AbstractC0579a0) {
            try {
                ((AbstractC0579a0) interfaceC0571T).mo1094l(th);
                return;
            } catch (Throwable th2) {
                mo1122M(new C0017c("Exception in completion handler " + interfaceC0571T + " for " + this, th2));
                return;
            }
        }
        C0591g0 c0591g0Mo1096d = interfaceC0571T.mo1096d();
        if (c0591g0Mo1096d != null) {
            c0591g0Mo1096d.m1798e(new C0988h(1), 1);
            Object obj2 = C0990j.f3787i.get(c0591g0Mo1096d);
            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (C0990j c0990jM1801h = (C0990j) obj2; !c0990jM1801h.equals(c0591g0Mo1096d); c0990jM1801h = c0990jM1801h.m1801h()) {
                if (c0990jM1801h instanceof AbstractC0579a0) {
                    try {
                        ((AbstractC0579a0) c0990jM1801h).mo1094l(th);
                    } catch (Throwable th3) {
                        if (c0017c != null) {
                            AbstractC0388i.m942n(c0017c, th3);
                        } else {
                            c0017c = new C0017c("Exception in completion handler " + c0990jM1801h + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0017c != null) {
                mo1122M(c0017c);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final Throwable m1141F(Object obj) {
        Throwable thM1132c;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        C0587e0 c0587e0 = (C0587e0) ((InterfaceC0599k0) obj);
        Object obj2 = f2558i.get(c0587e0);
        if (obj2 instanceof C0585d0) {
            thM1132c = ((C0585d0) obj2).m1132c();
        } else if (obj2 instanceof C0606o) {
            thM1132c = ((C0606o) obj2).f2578a;
        } else {
            if (obj2 instanceof InterfaceC0571T) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thM1132c = null;
        }
        CancellationException cancellationException = thM1132c instanceof CancellationException ? (CancellationException) thM1132c : null;
        return cancellationException == null ? new C0575X("Parent job is ".concat(m1136b0(obj2)), thM1132c, c0587e0) : cancellationException;
    }

    /* JADX INFO: renamed from: G */
    public final Object m1142G(C0585d0 c0585d0, Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thM1143H;
        C0606o c0606o = obj instanceof C0606o ? (C0606o) obj : null;
        Throwable th = c0606o != null ? c0606o.f2578a : null;
        synchronized (c0585d0) {
            c0585d0.m1133e();
            ArrayList arrayListM1134f = c0585d0.m1134f(th);
            thM1143H = m1143H(c0585d0, arrayListM1134f);
            if (thM1143H != null && arrayListM1134f.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListM1134f.size()));
                int size = arrayListM1134f.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayListM1134f.get(i4);
                    i4++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thM1143H && th2 != thM1143H && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        AbstractC0388i.m942n(thM1143H, th2);
                    }
                }
            }
        }
        if (thM1143H != null && thM1143H != th) {
            obj = new C0606o(thM1143H, false);
        }
        if (thM1143H != null && (m1138B(thM1143H) || mo1145L(thM1143H))) {
            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0606o.f2577b.compareAndSet((C0606o) obj, 0, 1);
        }
        mo1123W(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2558i;
        Object c0572u = obj instanceof InterfaceC0571T ? new C0572U((InterfaceC0571T) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c0585d0, c0572u) && atomicReferenceFieldUpdater.get(this) == c0585d0) {
        }
        m1140E(c0585d0, obj);
        return obj;
    }

    /* JADX INFO: renamed from: H */
    public final Throwable m1143H(C0585d0 c0585d0, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (c0585d0.m1133e()) {
                return new C0575X(mo1121C(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        do {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i5);
            i5++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof C0609p0) {
            int size2 = arrayList.size();
            while (i4 < size2) {
                Object obj3 = arrayList.get(i4);
                i4++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof C0609p0)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* JADX INFO: renamed from: I */
    public boolean mo1119I() {
        return true;
    }

    /* JADX INFO: renamed from: J */
    public boolean mo1120J() {
        return this instanceof C0602m;
    }

    /* JADX INFO: renamed from: K */
    public final C0591g0 m1144K(InterfaceC0571T interfaceC0571T) {
        C0591g0 c0591g0Mo1096d = interfaceC0571T.mo1096d();
        if (c0591g0Mo1096d != null) {
            return c0591g0Mo1096d;
        }
        if (interfaceC0571T instanceof C0561I) {
            return new C0591g0();
        }
        if (interfaceC0571T instanceof AbstractC0579a0) {
            m1156Z((AbstractC0579a0) interfaceC0571T);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC0571T).toString());
    }

    /* JADX INFO: renamed from: L */
    public boolean mo1145L(Throwable th) {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public void mo1122M(C0017c c0017c) {
        throw c0017c;
    }

    /* JADX INFO: renamed from: N */
    public final void m1146N(InterfaceC0574W interfaceC0574W) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2559j;
        C0595i0 c0595i0 = C0595i0.f2570i;
        if (interfaceC0574W == null) {
            atomicReferenceFieldUpdater.set(this, c0595i0);
            return;
        }
        interfaceC0574W.start();
        InterfaceC0596j interfaceC0596jMo1114c = interfaceC0574W.mo1114c(this);
        atomicReferenceFieldUpdater.set(this, interfaceC0596jMo1114c);
        if (m1148P()) {
            interfaceC0596jMo1114c.mo1092a();
            atomicReferenceFieldUpdater.set(this, c0595i0);
        }
    }

    /* JADX INFO: renamed from: O */
    public final InterfaceC0559G m1147O(boolean z4, AbstractC0579a0 abstractC0579a0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z5;
        boolean zM1798e;
        abstractC0579a0.f2542l = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f2558i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z6 = obj instanceof C0561I;
            C0595i0 c0595i0 = C0595i0.f2570i;
            z5 = true;
            if (!z6) {
                if (!(obj instanceof InterfaceC0571T)) {
                    z5 = false;
                    break;
                }
                InterfaceC0571T interfaceC0571T = (InterfaceC0571T) obj;
                C0591g0 c0591g0Mo1096d = interfaceC0571T.mo1096d();
                if (c0591g0Mo1096d == null) {
                    AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m1156Z((AbstractC0579a0) obj);
                } else {
                    if (abstractC0579a0.mo1093k()) {
                        C0585d0 c0585d0 = interfaceC0571T instanceof C0585d0 ? (C0585d0) interfaceC0571T : null;
                        Throwable thM1132c = c0585d0 != null ? c0585d0.m1132c() : null;
                        if (thM1132c == null) {
                            zM1798e = c0591g0Mo1096d.m1798e(abstractC0579a0, 5);
                        } else if (z4) {
                            abstractC0579a0.mo1094l(thM1132c);
                            return c0595i0;
                        }
                    } else {
                        zM1798e = c0591g0Mo1096d.m1798e(abstractC0579a0, 1);
                    }
                    if (zM1798e) {
                        break;
                    }
                }
            } else {
                C0561I c0561i = (C0561I) obj;
                if (c0561i.f2519i) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, abstractC0579a0)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    m1155Y(c0561i);
                }
            }
            return c0595i0;
        }
        if (z5) {
            return abstractC0579a0;
        }
        if (z4) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0606o c0606o = obj2 instanceof C0606o ? (C0606o) obj2 : null;
            abstractC0579a0.mo1094l(c0606o != null ? c0606o.f2578a : null);
        }
        return c0595i0;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m1148P() {
        return !(f2558i.get(this) instanceof InterfaceC0571T);
    }

    /* JADX INFO: renamed from: Q */
    public boolean mo1149Q() {
        return this instanceof C0582c;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m1150R(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objM1158c0;
        do {
            objM1158c0 = m1158c0(f2558i.get(this), obj);
            if (objM1158c0 == AbstractC0624y.f2603d) {
                return false;
            }
            if (objM1158c0 == AbstractC0624y.f2604e) {
                return true;
            }
        } while (objM1158c0 == AbstractC0624y.f2605f);
        mo1084x(objM1158c0);
        return true;
    }

    /* JADX INFO: renamed from: S */
    public final Object m1151S(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objM1158c0;
        do {
            objM1158c0 = m1158c0(f2558i.get(this), obj);
            if (objM1158c0 == AbstractC0624y.f2603d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0606o c0606o = obj instanceof C0606o ? (C0606o) obj : null;
                throw new IllegalStateException(str, c0606o != null ? c0606o.f2578a : null);
            }
        } while (objM1158c0 == AbstractC0624y.f2605f);
        return objM1158c0;
    }

    /* JADX INFO: renamed from: T */
    public String mo1152T() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: V */
    public final void m1153V(C0591g0 c0591g0, Throwable th) throws IllegalAccessException, InvocationTargetException {
        c0591g0.m1798e(new C0988h(4), 4);
        Object obj = C0990j.f3787i.get(c0591g0);
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C0017c c0017c = null;
        for (C0990j c0990jM1801h = (C0990j) obj; !c0990jM1801h.equals(c0591g0); c0990jM1801h = c0990jM1801h.m1801h()) {
            if ((c0990jM1801h instanceof AbstractC0579a0) && ((AbstractC0579a0) c0990jM1801h).mo1093k()) {
                try {
                    ((AbstractC0579a0) c0990jM1801h).mo1094l(th);
                } catch (Throwable th2) {
                    if (c0017c != null) {
                        AbstractC0388i.m942n(c0017c, th2);
                    } else {
                        c0017c = new C0017c("Exception in completion handler " + c0990jM1801h + " for " + this, th2);
                    }
                }
            }
        }
        if (c0017c != null) {
            mo1122M(c0017c);
        }
        m1138B(th);
    }

    /* JADX INFO: renamed from: W */
    public void mo1123W(Object obj) {
    }

    /* JADX INFO: renamed from: X */
    public void mo1154X() {
    }

    /* JADX INFO: renamed from: Y */
    public final void m1155Y(C0561I c0561i) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0591g0 c0591g0 = new C0591g0();
        Object c0570s = c0591g0;
        if (!c0561i.f2519i) {
            c0570s = new C0570S(c0591g0);
        }
        do {
            atomicReferenceFieldUpdater = f2558i;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c0561i, c0570s)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == c0561i);
    }

    /* JADX INFO: renamed from: Z */
    public final void m1156Z(AbstractC0579a0 abstractC0579a0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0591g0 c0591g0 = new C0591g0();
        abstractC0579a0.getClass();
        C0990j.f3788j.set(c0591g0, abstractC0579a0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0990j.f3787i;
        atomicReferenceFieldUpdater2.set(c0591g0, abstractC0579a0);
        loop0: while (atomicReferenceFieldUpdater2.get(abstractC0579a0) == abstractC0579a0) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(abstractC0579a0, abstractC0579a0, c0591g0)) {
                    c0591g0.m1800g(abstractC0579a0);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(abstractC0579a0) == abstractC0579a0);
        }
        C0990j c0990jM1801h = abstractC0579a0.m1801h();
        do {
            atomicReferenceFieldUpdater = f2558i;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0579a0, c0990jM1801h)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC0579a0);
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: a */
    public void mo1112a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C0575X(mo1121C(), null, this);
        }
        mo1137A(cancellationException);
    }

    /* JADX INFO: renamed from: a0 */
    public final int m1157a0(Object obj) {
        boolean z4 = obj instanceof C0561I;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2558i;
        if (z4) {
            if (((C0561I) obj).f2519i) {
                return 0;
            }
            C0561I c0561i = AbstractC0624y.f2609j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0561i)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            mo1154X();
            return 1;
        }
        if (!(obj instanceof C0570S)) {
            return 0;
        }
        C0591g0 c0591g0 = ((C0570S) obj).f2534i;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0591g0)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        mo1154X();
        return 1;
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: b */
    public boolean mo1113b() {
        Object obj = f2558i.get(this);
        return (obj instanceof InterfaceC0571T) && ((InterfaceC0571T) obj).mo1095b();
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: c */
    public final InterfaceC0596j mo1114c(C0587e0 c0587e0) {
        C0598k c0598k = new C0598k(c0587e0);
        c0598k.f2542l = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2558i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0561I) {
                C0561I c0561i = (C0561I) obj;
                if (c0561i.f2519i) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0598k)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                m1155Y(c0561i);
            } else {
                boolean z4 = obj instanceof InterfaceC0571T;
                C0595i0 c0595i0 = C0595i0.f2570i;
                Throwable thM1132c = null;
                if (!z4) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C0606o c0606o = obj2 instanceof C0606o ? (C0606o) obj2 : null;
                    c0598k.mo1094l(c0606o != null ? c0606o.f2578a : null);
                    return c0595i0;
                }
                C0591g0 c0591g0Mo1096d = ((InterfaceC0571T) obj).mo1096d();
                if (c0591g0Mo1096d != null) {
                    if (c0591g0Mo1096d.m1798e(c0598k, 7)) {
                        break;
                    }
                    boolean zM1798e = c0591g0Mo1096d.m1798e(c0598k, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof C0585d0) {
                        thM1132c = ((C0585d0) obj3).m1132c();
                    } else {
                        C0606o c0606o2 = obj3 instanceof C0606o ? (C0606o) obj3 : null;
                        if (c0606o2 != null) {
                            thM1132c = c0606o2.f2578a;
                        }
                    }
                    c0598k.mo1094l(thM1132c);
                    if (zM1798e) {
                        break;
                    }
                    return c0595i0;
                }
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                m1156Z((AbstractC0579a0) obj);
            }
        }
        return c0598k;
    }

    /* JADX INFO: renamed from: c0 */
    public final Object m1158c0(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        if (!(obj instanceof InterfaceC0571T)) {
            return AbstractC0624y.f2603d;
        }
        if (((obj instanceof C0561I) || (obj instanceof AbstractC0579a0)) && !(obj instanceof C0598k) && !(obj2 instanceof C0606o)) {
            InterfaceC0571T interfaceC0571T = (InterfaceC0571T) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2558i;
            Object c0572u = obj2 instanceof InterfaceC0571T ? new C0572U((InterfaceC0571T) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0571T, c0572u)) {
                if (atomicReferenceFieldUpdater.get(this) != interfaceC0571T) {
                    return AbstractC0624y.f2605f;
                }
            }
            mo1123W(obj2);
            m1140E(interfaceC0571T, obj2);
            return obj2;
        }
        InterfaceC0571T interfaceC0571T2 = (InterfaceC0571T) obj;
        C0591g0 c0591g0M1144K = m1144K(interfaceC0571T2);
        if (c0591g0M1144K == null) {
            return AbstractC0624y.f2605f;
        }
        C0585d0 c0585d0 = interfaceC0571T2 instanceof C0585d0 ? (C0585d0) interfaceC0571T2 : null;
        if (c0585d0 == null) {
            c0585d0 = new C0585d0(c0591g0M1144K, null);
        }
        synchronized (c0585d0) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0585d0.f2552j;
            if (atomicIntegerFieldUpdater.get(c0585d0) != 0) {
                return AbstractC0624y.f2603d;
            }
            atomicIntegerFieldUpdater.set(c0585d0, 1);
            if (c0585d0 != interfaceC0571T2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2558i;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC0571T2, c0585d0)) {
                    if (atomicReferenceFieldUpdater2.get(this) != interfaceC0571T2) {
                        return AbstractC0624y.f2605f;
                    }
                }
            }
            boolean zM1133e = c0585d0.m1133e();
            C0606o c0606o = obj2 instanceof C0606o ? (C0606o) obj2 : null;
            if (c0606o != null) {
                c0585d0.m1131a(c0606o.f2578a);
            }
            Throwable thM1132c = zM1133e ? null : c0585d0.m1132c();
            if (thM1132c != null) {
                m1153V(c0591g0M1144K, thM1132c);
            }
            C0598k c0598kM1135U = m1135U(c0591g0M1144K);
            if (c0598kM1135U != null && m1159d0(c0585d0, c0598kM1135U, obj2)) {
                return AbstractC0624y.f2604e;
            }
            c0591g0M1144K.m1798e(new C0988h(2), 2);
            C0598k c0598kM1135U2 = m1135U(c0591g0M1144K);
            return (c0598kM1135U2 == null || !m1159d0(c0585d0, c0598kM1135U2, obj2)) ? m1142G(c0585d0, obj2) : AbstractC0624y.f2604e;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m1159d0(C0585d0 c0585d0, C0598k c0598k, Object obj) {
        while (AbstractC0624y.m1212o(c0598k.f2571m, false, new C0583c0(this, c0585d0, c0598k, obj)) == C0595i0.f2570i) {
            c0598k = m1135U(c0598k);
            if (c0598k == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    public final InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4921n(this, interfaceC2546g);
    }

    @Override // p171m3.InterfaceC2545f
    public final InterfaceC2546g getKey() {
        return C0614s.f2590j;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: i */
    public final Object mo1161i(Object obj, InterfaceC3206e interfaceC3206e) {
        return interfaceC3206e.mo63f(obj, this);
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: j */
    public final InterfaceC0559G mo1115j(boolean z4, boolean z5, C0577Z c0577z) {
        return m1147O(z5, z4 ? new C0573V(c0577z) : new C0560H(1, c0577z));
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: m */
    public final InterfaceC0559G mo1116m(InterfaceC3204c interfaceC3204c) {
        return m1147O(true, new C0560H(1, interfaceC3204c));
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: n */
    public final CancellationException mo1117n() {
        CancellationException cancellationException;
        Object obj = f2558i.get(this);
        if (!(obj instanceof C0585d0)) {
            if (obj instanceof InterfaceC0571T) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C0606o)) {
                return new C0575X(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0606o) obj).f2578a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new C0575X(mo1121C(), th, this) : cancellationException;
        }
        Throwable thM1132c = ((C0585d0) obj).m1132c();
        if (thM1132c == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thM1132c instanceof CancellationException ? (CancellationException) thM1132c : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = mo1121C();
        }
        return new C0575X(strConcat, thM1132c, this);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: o */
    public final InterfaceC2547h mo1162o(InterfaceC2547h interfaceC2547h) {
        return AbstractC2517d.m4923p(this, interfaceC2547h);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: s */
    public final InterfaceC2545f mo1163s(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4919l(this, interfaceC2546g);
    }

    @Override // p029F3.InterfaceC0574W
    public final boolean start() {
        int iM1157a0;
        do {
            iM1157a0 = m1157a0(f2558i.get(this));
            if (iM1157a0 == 0) {
                return false;
            }
        } while (iM1157a0 != 1);
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo1152T() + '{' + m1136b0(f2558i.get(this)) + '}');
        sb.append('@');
        sb.append(AbstractC0624y.m1208k(this));
        return sb.toString();
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: w */
    public final Object mo1118w(AbstractC2666c abstractC2666c) {
        Object obj;
        C2246m c2246m;
        do {
            obj = f2558i.get(this);
            boolean z4 = obj instanceof InterfaceC0571T;
            c2246m = C2246m.f7694a;
            if (!z4) {
                AbstractC0624y.m1205h(abstractC2666c.getContext());
                return c2246m;
            }
        } while (m1157a0(obj) < 0);
        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(abstractC2666c));
        c0590g.m1181r();
        c0590g.m1184u(new C0586e(2, AbstractC0624y.m1212o(this, true, new C0594i(c0590g, 1))));
        Object objM1180q = c0590g.m1180q();
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (objM1180q != enumC2577a) {
            objM1180q = c2246m;
        }
        return objM1180q == enumC2577a ? objM1180q : c2246m;
    }

    /* JADX INFO: renamed from: x */
    public void mo1084x(Object obj) {
    }

    /* JADX INFO: renamed from: y */
    public void mo1085y(Object obj) {
        mo1084x(obj);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[PHI: r0
      0x0041: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v13 java.lang.Object) binds: [B:3:0x0008, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[Catch: all -> 0x006d, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0052, B:29:0x0067, B:34:0x006f, B:36:0x0078, B:37:0x007c), top: B:81:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[Catch: all -> 0x006d, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0052, B:29:0x0067, B:34:0x006f, B:36:0x0078, B:37:0x007c), top: B:81:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0078 A[Catch: all -> 0x006d, TryCatch #0 {, blocks: (B:24:0x0052, B:29:0x0067, B:34:0x006f, B:36:0x0078, B:37:0x007c), top: B:81:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x010c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:2: B:56:0x00ba->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:117)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0045, please report this as an issue */
    /* JADX INFO: renamed from: z */
    public final boolean m1164z(Object obj) {
        Throwable thM1141F;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        C0585d0 c0585d0;
        boolean z4;
        Throwable thM1132c;
        C1000t c1000t;
        InterfaceC0571T interfaceC0571T;
        C0591g0 c0591g0M1144K;
        C0585d0 c0585d1;
        Object objM1158c0;
        Object objM1158c1 = AbstractC0624y.f2603d;
        if (mo1120J()) {
            do {
                Object obj3 = f2558i.get(this);
                if (obj3 instanceof InterfaceC0571T) {
                    if (obj3 instanceof C0585d0) {
                        C0585d0 c0585d2 = (C0585d0) obj3;
                        c0585d2.getClass();
                        if (C0585d0.f2552j.get(c0585d2) != 0) {
                        }
                    }
                    objM1158c1 = m1158c0(obj3, new C0606o(m1141F(obj), false));
                }
                objM1158c1 = AbstractC0624y.f2603d;
                break;
            } while (objM1158c1 == AbstractC0624y.f2605f);
            if (objM1158c1 != AbstractC0624y.f2604e) {
                if (objM1158c1 == AbstractC0624y.f2603d) {
                    thM1141F = null;
                    loop1: while (true) {
                        atomicReferenceFieldUpdater = f2558i;
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof C0585d0) {
                            synchronized (obj2) {
                                c0585d0 = (C0585d0) obj2;
                                c0585d0.getClass();
                                if (C0585d0.f2554l.get(c0585d0) == AbstractC0624y.f2607h) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    c1000t = AbstractC0624y.f2606g;
                                } else {
                                    boolean zM1133e = ((C0585d0) obj2).m1133e();
                                    if (thM1141F == null) {
                                        thM1141F = m1141F(obj);
                                    }
                                    ((C0585d0) obj2).m1131a(thM1141F);
                                    thM1132c = zM1133e ? null : ((C0585d0) obj2).m1132c();
                                    if (thM1132c != null) {
                                        m1153V(((C0585d0) obj2).f2555i, thM1132c);
                                    }
                                    c1000t = AbstractC0624y.f2603d;
                                }
                            }
                        } else if (obj2 instanceof InterfaceC0571T) {
                            if (thM1141F == null) {
                                thM1141F = m1141F(obj);
                            }
                            interfaceC0571T = (InterfaceC0571T) obj2;
                            if (interfaceC0571T.mo1095b()) {
                                c0591g0M1144K = m1144K(interfaceC0571T);
                                if (c0591g0M1144K == null) {
                                    continue;
                                } else {
                                    c0585d1 = new C0585d0(c0591g0M1144K, thM1141F);
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0571T, c0585d1)) {
                                            m1153V(c0591g0M1144K, thM1141F);
                                            c1000t = AbstractC0624y.f2603d;
                                        } else if (atomicReferenceFieldUpdater.get(this) != interfaceC0571T) {
                                        }
                                    }
                                }
                            } else {
                                objM1158c0 = m1158c0(obj2, new C0606o(thM1141F, false));
                                if (objM1158c0 != AbstractC0624y.f2603d) {
                                    throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                                }
                                if (objM1158c0 != AbstractC0624y.f2605f) {
                                    objM1158c1 = objM1158c0;
                                    break;
                                }
                            }
                        } else {
                            c1000t = AbstractC0624y.f2606g;
                        }
                        objM1158c1 = c1000t;
                        break;
                    }
                }
                if (objM1158c1 != AbstractC0624y.f2603d && objM1158c1 != AbstractC0624y.f2604e) {
                    if (objM1158c1 == AbstractC0624y.f2606g) {
                        return false;
                    }
                    mo1084x(objM1158c1);
                    return true;
                }
            }
        } else {
            if (objM1158c1 == AbstractC0624y.f2603d) {
                thM1141F = null;
                loop1: while (true) {
                    atomicReferenceFieldUpdater = f2558i;
                    obj2 = atomicReferenceFieldUpdater.get(this);
                    if (obj2 instanceof C0585d0) {
                        synchronized (obj2) {
                            c0585d0 = (C0585d0) obj2;
                            c0585d0.getClass();
                            if (C0585d0.f2554l.get(c0585d0) == AbstractC0624y.f2607h) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                c1000t = AbstractC0624y.f2606g;
                            } else {
                                boolean zM1133e2 = ((C0585d0) obj2).m1133e();
                                if (thM1141F == null) {
                                    thM1141F = m1141F(obj);
                                }
                                ((C0585d0) obj2).m1131a(thM1141F);
                                if (zM1133e2) {
                                }
                                if (thM1132c != null) {
                                    m1153V(((C0585d0) obj2).f2555i, thM1132c);
                                }
                                c1000t = AbstractC0624y.f2603d;
                            }
                        }
                    } else if (obj2 instanceof InterfaceC0571T) {
                        if (thM1141F == null) {
                            thM1141F = m1141F(obj);
                        }
                        interfaceC0571T = (InterfaceC0571T) obj2;
                        if (interfaceC0571T.mo1095b()) {
                            c0591g0M1144K = m1144K(interfaceC0571T);
                            if (c0591g0M1144K == null) {
                                continue;
                            } else {
                                c0585d1 = new C0585d0(c0591g0M1144K, thM1141F);
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0571T, c0585d1)) {
                                        m1153V(c0591g0M1144K, thM1141F);
                                        c1000t = AbstractC0624y.f2603d;
                                    } else if (atomicReferenceFieldUpdater.get(this) != interfaceC0571T) {
                                    }
                                }
                            }
                        } else {
                            objM1158c0 = m1158c0(obj2, new C0606o(thM1141F, false));
                            if (objM1158c0 != AbstractC0624y.f2603d) {
                                throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                            }
                            if (objM1158c0 != AbstractC0624y.f2605f) {
                                objM1158c1 = objM1158c0;
                                break;
                            }
                        }
                    } else {
                        c1000t = AbstractC0624y.f2606g;
                    }
                    objM1158c1 = c1000t;
                    break;
                }
            }
            if (objM1158c1 != AbstractC0624y.f2603d) {
                if (objM1158c1 == AbstractC0624y.f2606g) {
                    return false;
                }
                mo1084x(objM1158c1);
                return true;
            }
        }
        return true;
    }
}
