package p029F3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p002A1.C0017c;
import p053K3.AbstractC0981a;
import p053K3.AbstractC0998r;
import p053K3.C0986f;
import p053K3.C1000t;
import p152i3.C2242i;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.InterfaceC2667d;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.g */
/* JADX INFO: loaded from: classes.dex */
public class C0590g extends AbstractC0556D implements InterfaceC0588f, InterfaceC2667d, InterfaceC0621v0 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2561n = AtomicIntegerFieldUpdater.newUpdater(C0590g.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2562o = AtomicReferenceFieldUpdater.newUpdater(C0590g.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2563p = AtomicReferenceFieldUpdater.newUpdater(C0590g.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: l */
    public final InterfaceC2542c f2564l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2547h f2565m;

    public C0590g(int i4, InterfaceC2542c interfaceC2542c) {
        super(i4);
        this.f2564l = interfaceC2542c;
        this.f2565m = interfaceC2542c.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0580b.f2543a;
    }

    /* JADX INFO: renamed from: D */
    public static Object m1168D(InterfaceC0597j0 interfaceC0597j0, Object obj, int i4, InterfaceC3207f interfaceC3207f) {
        if (obj instanceof C0606o) {
            return obj;
        }
        if (i4 != 1 && i4 != 2) {
            return obj;
        }
        if (interfaceC3207f != null || (interfaceC0597j0 instanceof C0586e)) {
            return new C0604n(obj, interfaceC0597j0 instanceof C0586e ? (C0586e) interfaceC0597j0 : null, interfaceC3207f, (Throwable) null, 16);
        }
        return obj;
    }

    /* JADX INFO: renamed from: x */
    public static void m1169x(InterfaceC0597j0 interfaceC0597j0, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC0597j0 + ", already has " + obj).toString());
    }

    /* JADX INFO: renamed from: A */
    public final void m1170A(Object obj, InterfaceC3207f interfaceC3207f) {
        m1171B(obj, this.f2514k, interfaceC3207f);
    }

    /* JADX INFO: renamed from: B */
    public final void m1171B(Object obj, int i4, InterfaceC3207f interfaceC3207f) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2562o;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC0597j0)) {
                if (obj2 instanceof C0592h) {
                    C0592h c0592h = (C0592h) obj2;
                    c0592h.getClass();
                    if (C0592h.f2566c.compareAndSet(c0592h, 0, 1)) {
                        if (interfaceC3207f != null) {
                            m1176k(interfaceC3207f, c0592h.f2578a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objM1168D = m1168D((InterfaceC0597j0) obj2, obj, i4, interfaceC3207f);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objM1168D)) {
                    if (!m1185w()) {
                        m1178n();
                    }
                    m1179o(i4);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m1172C(AbstractC0612r abstractC0612r) {
        InterfaceC2542c interfaceC2542c = this.f2564l;
        C0986f c0986f = interfaceC2542c instanceof C0986f ? (C0986f) interfaceC2542c : null;
        m1171B(C2246m.f7694a, (c0986f != null ? c0986f.f3775l : null) == abstractC0612r ? 4 : this.f2514k, null);
    }

    @Override // p029F3.InterfaceC0621v0
    /* JADX INFO: renamed from: a */
    public final void mo1173a(AbstractC0998r abstractC0998r, int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f2561n;
            i5 = atomicIntegerFieldUpdater.get(this);
            if ((i5 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, ((i5 >> 29) << 29) + i4));
        m1184u(abstractC0998r);
    }

    @Override // p029F3.AbstractC0556D
    /* JADX INFO: renamed from: b */
    public final void mo1086b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2562o;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof InterfaceC0597j0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C0606o) {
                return;
            }
            if (!(obj instanceof C0604n)) {
                cancellationException2 = cancellationException;
                C0604n c0604n = new C0604n(obj, (C0586e) null, (InterfaceC3207f) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0604n)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C0604n c0604n2 = (C0604n) obj;
            if (c0604n2.f2576e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0604n c0604nM1190a = C0604n.m1190a(c0604n2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0604nM1190a)) {
                    C0586e c0586e = c0604n2.f2573b;
                    if (c0586e != null) {
                        m1175j(c0586e, cancellationException);
                    }
                    InterfaceC3207f interfaceC3207f = c0604n2.f2574c;
                    if (interfaceC3207f != null) {
                        m1176k(interfaceC3207f, cancellationException, c0604n2.f2572a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // p029F3.AbstractC0556D
    /* JADX INFO: renamed from: c */
    public final InterfaceC2542c mo1087c() {
        return this.f2564l;
    }

    @Override // p179o3.InterfaceC2667d
    /* JADX INFO: renamed from: d */
    public final InterfaceC2667d mo1174d() {
        InterfaceC2542c interfaceC2542c = this.f2564l;
        if (interfaceC2542c instanceof InterfaceC2667d) {
            return (InterfaceC2667d) interfaceC2542c;
        }
        return null;
    }

    @Override // p029F3.InterfaceC0588f
    /* JADX INFO: renamed from: e */
    public final C1000t mo1165e(Object obj, InterfaceC3207f interfaceC3207f) {
        C1000t c1000t = AbstractC0624y.f2600a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2562o;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC0597j0)) {
                return null;
            }
            Object objM1168D = m1168D((InterfaceC0597j0) obj2, obj, this.f2514k, interfaceC3207f);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objM1168D)) {
                    if (!m1185w()) {
                        m1178n();
                    }
                    return c1000t;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // p029F3.AbstractC0556D
    /* JADX INFO: renamed from: f */
    public final Throwable mo1088f(Object obj) {
        Throwable thMo1088f = super.mo1088f(obj);
        if (thMo1088f != null) {
            return thMo1088f;
        }
        return null;
    }

    @Override // p029F3.AbstractC0556D
    /* JADX INFO: renamed from: g */
    public final Object mo1089g(Object obj) {
        return obj instanceof C0604n ? ((C0604n) obj).f2572a : obj;
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return this.f2565m;
    }

    @Override // p029F3.AbstractC0556D
    /* JADX INFO: renamed from: i */
    public final Object mo1091i() {
        return f2562o.get(this);
    }

    /* JADX INFO: renamed from: j */
    public final void m1175j(C0586e c0586e, Throwable th) {
        try {
            switch (c0586e.f2556a) {
                case 0:
                    ((ScheduledFuture) c0586e.f2557b).cancel(false);
                    break;
                case 1:
                    ((InterfaceC3204c) c0586e.f2557b).mo64h(th);
                    break;
                default:
                    ((InterfaceC0559G) c0586e.f2557b).mo1092a();
                    break;
            }
        } catch (Throwable th2) {
            AbstractC0624y.m1211n(new C0017c("Exception in invokeOnCancellation handler for " + this, th2), this.f2565m);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1176k(InterfaceC3207f interfaceC3207f, Throwable th, Object obj) {
        InterfaceC2547h interfaceC2547h = this.f2565m;
        try {
            interfaceC3207f.mo955c(th, obj, interfaceC2547h);
        } catch (Throwable th2) {
            AbstractC0624y.m1211n(new C0017c("Exception in resume onCancellation handler for " + this, th2), interfaceC2547h);
        }
    }

    @Override // p029F3.InterfaceC0588f
    /* JADX INFO: renamed from: l */
    public final boolean mo1166l(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2562o;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC0597j0)) {
                return false;
            }
            C0592h c0592h = new C0592h(this, th, (obj instanceof C0586e) || (obj instanceof AbstractC0998r));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0592h)) {
                    InterfaceC0597j0 interfaceC0597j0 = (InterfaceC0597j0) obj;
                    if (interfaceC0597j0 instanceof C0586e) {
                        m1175j((C0586e) obj, th);
                    } else if (interfaceC0597j0 instanceof AbstractC0998r) {
                        m1177m((AbstractC0998r) obj, th);
                    }
                    if (!m1185w()) {
                        m1178n();
                    }
                    m1179o(this.f2514k);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1177m(AbstractC0998r abstractC0998r, Throwable th) {
        InterfaceC2547h interfaceC2547h = this.f2565m;
        int i4 = f2561n.get(this) & 536870911;
        if (i4 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC0998r.mo1564g(i4, interfaceC2547h);
        } catch (Throwable th2) {
            AbstractC0624y.m1211n(new C0017c("Exception in invokeOnCancellation handler for " + this, th2), interfaceC2547h);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m1178n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2563p;
        InterfaceC0559G interfaceC0559G = (InterfaceC0559G) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0559G == null) {
            return;
        }
        interfaceC0559G.mo1092a();
        atomicReferenceFieldUpdater.set(this, C0595i0.f2570i);
    }

    /* JADX INFO: renamed from: o */
    public final void m1179o(int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f2561n;
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z4 = i4 == 4;
                InterfaceC2542c interfaceC2542c = this.f2564l;
                if (!z4 && (interfaceC2542c instanceof C0986f)) {
                    boolean z5 = i4 == 1 || i4 == 2;
                    int i7 = this.f2514k;
                    if (z5 == (i7 == 1 || i7 == 2)) {
                        C0986f c0986f = (C0986f) interfaceC2542c;
                        AbstractC0612r abstractC0612r = c0986f.f3775l;
                        InterfaceC2547h context = c0986f.f3776m.getContext();
                        if (abstractC0612r.mo1192k(context)) {
                            abstractC0612r.mo1104h(context, this);
                            return;
                        }
                        AbstractC0567O abstractC0567OM1191a = AbstractC0607o0.m1191a();
                        if (abstractC0567OM1191a.f2530k >= 4294967296L) {
                            abstractC0567OM1191a.m1107q(this);
                            return;
                        }
                        abstractC0567OM1191a.m1109v(true);
                        try {
                            AbstractC0624y.m1217t(this, interfaceC2542c, true);
                            do {
                            } while (abstractC0567OM1191a.m1110y());
                        } catch (Throwable th) {
                            try {
                                m1090h(th);
                            } finally {
                                abstractC0567OM1191a.m1106p(true);
                            }
                        }
                        return;
                    }
                }
                AbstractC0624y.m1217t(this, interfaceC2542c, z4);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 1073741824 + (536870911 & i5)));
    }

    /* JADX INFO: renamed from: p */
    public Throwable mo1129p(C0587e0 c0587e0) {
        return c0587e0.mo1117n();
    }

    /* JADX INFO: renamed from: q */
    public final Object m1180q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        InterfaceC0574W interfaceC0574W;
        boolean zM1185w = m1185w();
        do {
            atomicIntegerFieldUpdater = f2561n;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = i4 >> 29;
            if (i5 != 0) {
                if (i5 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zM1185w) {
                    m1186z();
                }
                Object obj = f2562o.get(this);
                if (obj instanceof C0606o) {
                    throw ((C0606o) obj).f2578a;
                }
                int i6 = this.f2514k;
                if ((i6 != 1 && i6 != 2) || (interfaceC0574W = (InterfaceC0574W) this.f2565m.mo1163s(C0614s.f2590j)) == null || interfaceC0574W.mo1113b()) {
                    return mo1089g(obj);
                }
                CancellationException cancellationExceptionMo1117n = interfaceC0574W.mo1117n();
                mo1086b(cancellationExceptionMo1117n);
                throw cancellationExceptionMo1117n;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 536870912 + (536870911 & i4)));
        if (((InterfaceC0559G) f2563p.get(this)) == null) {
            m1182s();
        }
        if (zM1185w) {
            m1186z();
        }
        return EnumC2577a.f8847i;
    }

    /* JADX INFO: renamed from: r */
    public final void m1181r() {
        InterfaceC0559G interfaceC0559GM1182s = m1182s();
        if (interfaceC0559GM1182s == null || (f2562o.get(this) instanceof InterfaceC0597j0)) {
            return;
        }
        interfaceC0559GM1182s.mo1092a();
        f2563p.set(this, C0595i0.f2570i);
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        Throwable thM4403a = C2242i.m4403a(obj);
        if (thM4403a != null) {
            obj = new C0606o(thM4403a, false);
        }
        m1171B(obj, this.f2514k, null);
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC0559G m1182s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC0574W interfaceC0574W = (InterfaceC0574W) this.f2565m.mo1163s(C0614s.f2590j);
        if (interfaceC0574W == null) {
            return null;
        }
        InterfaceC0559G interfaceC0559GM1212o = AbstractC0624y.m1212o(interfaceC0574W, true, new C0594i(this, 0));
        do {
            atomicReferenceFieldUpdater = f2563p;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC0559GM1212o)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return interfaceC0559GM1212o;
    }

    /* JADX INFO: renamed from: t */
    public final void m1183t(InterfaceC3204c interfaceC3204c) {
        m1184u(new C0586e(1, interfaceC3204c));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(mo1130y());
        sb.append('(');
        sb.append(AbstractC0624y.m1221x(this.f2564l));
        sb.append("){");
        Object obj = f2562o.get(this);
        if (obj instanceof InterfaceC0597j0) {
            str = "Active";
        } else {
            str = obj instanceof C0592h ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0624y.m1208k(this));
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m1184u(InterfaceC0597j0 interfaceC0597j0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2562o;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0580b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, interfaceC0597j0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof C0586e) || (obj instanceof AbstractC0998r)) {
                m1169x(interfaceC0597j0, obj);
                throw null;
            }
            if (obj instanceof C0606o) {
                C0606o c0606o = (C0606o) obj;
                c0606o.getClass();
                if (!C0606o.f2577b.compareAndSet(c0606o, 0, 1)) {
                    m1169x(interfaceC0597j0, obj);
                    throw null;
                }
                if (obj instanceof C0592h) {
                    if (obj == null) {
                        c0606o = null;
                    }
                    Throwable th = c0606o != null ? c0606o.f2578a : null;
                    if (interfaceC0597j0 instanceof C0586e) {
                        m1175j((C0586e) interfaceC0597j0, th);
                        return;
                    } else {
                        m1177m((AbstractC0998r) interfaceC0597j0, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C0604n)) {
                if (interfaceC0597j0 instanceof AbstractC0998r) {
                    return;
                }
                C0604n c0604n = new C0604n(obj, (C0586e) interfaceC0597j0, (InterfaceC3207f) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0604n)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C0604n c0604n2 = (C0604n) obj;
            if (c0604n2.f2573b != null) {
                m1169x(interfaceC0597j0, obj);
                throw null;
            }
            if (interfaceC0597j0 instanceof AbstractC0998r) {
                return;
            }
            C0586e c0586e = (C0586e) interfaceC0597j0;
            Throwable th2 = c0604n2.f2576e;
            if (th2 != null) {
                m1175j(c0586e, th2);
                return;
            }
            C0604n c0604nM1190a = C0604n.m1190a(c0604n2, c0586e, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0604nM1190a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    @Override // p029F3.InterfaceC0588f
    /* JADX INFO: renamed from: v */
    public final void mo1167v(Object obj) {
        m1179o(this.f2514k);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m1185w() {
        if (this.f2514k != 2) {
            return false;
        }
        InterfaceC2542c interfaceC2542c = this.f2564l;
        AbstractC3284h.m5896c(interfaceC2542c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return C0986f.f3774p.get((C0986f) interfaceC2542c) != null;
    }

    /* JADX INFO: renamed from: y */
    public String mo1130y() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: z */
    public final void m1186z() {
        InterfaceC2542c interfaceC2542c = this.f2564l;
        Throwable th = null;
        C0986f c0986f = interfaceC2542c instanceof C0986f ? (C0986f) interfaceC2542c : null;
        if (c0986f != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0986f.f3774p;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(c0986f);
                C1000t c1000t = AbstractC0981a.f3764c;
                if (obj != c1000t) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0986f, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c0986f) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c0986f, c1000t, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c0986f) == c1000t);
            }
            if (th == null) {
                return;
            }
            m1178n();
            mo1166l(th);
        }
    }
}
