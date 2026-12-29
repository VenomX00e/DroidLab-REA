package p029F3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p019D3.AbstractC0388i;
import p053K3.AbstractC0981a;
import p053K3.C0983c;
import p053K3.C0986f;
import p053K3.C0997q;
import p053K3.C1000t;
import p061M3.C1090e;
import p111a.AbstractC1541a;
import p152i3.C2242i;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.C2543d;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2544e;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2546g;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2664a;
import p179o3.AbstractC2666c;
import p179o3.InterfaceC2667d;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F3.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0624y {

    /* JADX INFO: renamed from: a */
    public static final C1000t f2600a = new C1000t(0, "RESUME_TOKEN");

    /* JADX INFO: renamed from: b */
    public static final C1000t f2601b = new C1000t(0, "REMOVED_TASK");

    /* JADX INFO: renamed from: c */
    public static final C1000t f2602c = new C1000t(0, "CLOSED_EMPTY");

    /* JADX INFO: renamed from: d */
    public static final C1000t f2603d = new C1000t(0, "COMPLETING_ALREADY");

    /* JADX INFO: renamed from: e */
    public static final C1000t f2604e = new C1000t(0, "COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: f */
    public static final C1000t f2605f = new C1000t(0, "COMPLETING_RETRY");

    /* JADX INFO: renamed from: g */
    public static final C1000t f2606g = new C1000t(0, "TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: h */
    public static final C1000t f2607h = new C1000t(0, "SEALED");

    /* JADX INFO: renamed from: i */
    public static final C0561I f2608i = new C0561I(false);

    /* JADX INFO: renamed from: j */
    public static final C0561I f2609j = new C0561I(true);

    /* JADX INFO: renamed from: A */
    public static final Object m1196A(InterfaceC2547h interfaceC2547h, InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) throws Throwable {
        InterfaceC2547h context = interfaceC2542c.getContext();
        InterfaceC2547h interfaceC2547hMo1162o = !((Boolean) interfaceC2547h.mo1161i(Boolean.FALSE, new C0608p(2))).booleanValue() ? context.mo1162o(interfaceC2547h) : m1206i(context, interfaceC2547h, false);
        m1205h(interfaceC2547hMo1162o);
        if (interfaceC2547hMo1162o == context) {
            C0997q c0997q = new C0997q(interfaceC2542c, interfaceC2547hMo1162o);
            return AbstractC1541a.m2812S(c0997q, c0997q, interfaceC3206e);
        }
        C2543d c2543d = C2543d.f8780i;
        if (AbstractC3284h.m5894a(interfaceC2547hMo1162o.mo1163s(c2543d), context.mo1163s(c2543d))) {
            C0617t0 c0617t0 = new C0617t0(interfaceC2542c, interfaceC2547hMo1162o);
            InterfaceC2547h interfaceC2547h2 = c0617t0.f2541k;
            Object objM1791l = AbstractC0981a.m1791l(interfaceC2547h2, null);
            try {
                return AbstractC1541a.m2812S(c0617t0, c0617t0, interfaceC3206e);
            } finally {
                AbstractC0981a.m1786g(interfaceC2547h2, objM1791l);
            }
        }
        C0555C c0555c = new C0555C(interfaceC2542c, interfaceC2547hMo1162o);
        try {
            AbstractC0981a.m1787h(C2246m.f7694a, AbstractC2350m.m4589r(AbstractC2350m.m4580i(c0555c, c0555c, interfaceC3206e)));
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0555C.f2513m;
            do {
                int i4 = atomicIntegerFieldUpdater.get(c0555c);
                if (i4 != 0) {
                    if (i4 != 2) {
                        throw new IllegalStateException("Already suspended");
                    }
                    Object objM1222y = m1222y(C0587e0.f2558i.get(c0555c));
                    if (objM1222y instanceof C0606o) {
                        throw ((C0606o) objM1222y).f2578a;
                    }
                    return objM1222y;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(c0555c, 0, 1));
            return EnumC2577a.f8847i;
        } catch (Throwable th) {
            c0555c.resumeWith(AbstractC3457a.m6062s(th));
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B */
    public static final Object m1197B(long j4, InterfaceC3206e interfaceC3206e, AbstractC2666c abstractC2666c) throws Throwable {
        C0613r0 c0613r0;
        C3295s c3295s;
        if (abstractC2666c instanceof C0613r0) {
            c0613r0 = (C0613r0) abstractC2666c;
            int i4 = c0613r0.f2588n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0613r0.f2588n = i4 - Integer.MIN_VALUE;
            } else {
                c0613r0 = new C0613r0(abstractC2666c);
            }
        } else {
            c0613r0 = new C0613r0(abstractC2666c);
        }
        Object obj = c0613r0.f2587m;
        int i5 = c0613r0.f2588n;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            if (j4 <= 0) {
                return null;
            }
            C3295s c3295s2 = new C3295s();
            try {
                c0613r0.f2586l = c3295s2;
                c0613r0.f2588n = 1;
                RunnableC0611q0 runnableC0611q0 = new RunnableC0611q0(j4, c0613r0);
                c3295s2.f11164i = runnableC0611q0;
                Object objM1220w = m1220w(runnableC0611q0, interfaceC3206e);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                return objM1220w == enumC2577a ? enumC2577a : objM1220w;
            } catch (C0609p0 e2) {
                e = e2;
                c3295s = c3295s2;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3295s = c0613r0.f2586l;
            try {
                AbstractC3457a.m6026U(obj);
                return obj;
            } catch (C0609p0 e4) {
                e = e4;
            }
        }
        if (e.f2581i == c3295s.f11164i) {
            return null;
        }
        throw e;
    }

    /* JADX INFO: renamed from: a */
    public static C0602m m1198a() {
        C0602m c0602m = new C0602m(true);
        c0602m.m1146N(null);
        return c0602m;
    }

    /* JADX INFO: renamed from: b */
    public static final C0983c m1199b(InterfaceC2547h interfaceC2547h) {
        if (interfaceC2547h.mo1163s(C0614s.f2590j) == null) {
            interfaceC2547h = interfaceC2547h.mo1162o(new C0576Y(null));
        }
        return new C0983c(interfaceC2547h);
    }

    /* JADX INFO: renamed from: c */
    public static C0603m0 m1200c() {
        return new C0603m0(null);
    }

    /* JADX INFO: renamed from: d */
    public static final void m1201d(C0983c c0983c, CancellationException cancellationException) {
        InterfaceC0574W interfaceC0574W = (InterfaceC0574W) c0983c.f3771i.mo1163s(C0614s.f2590j);
        if (interfaceC0574W != null) {
            interfaceC0574W.mo1112a(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + c0983c).toString());
        }
    }

    /* JADX INFO: renamed from: f */
    public static final Object m1203f(InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        C0997q c0997q = new C0997q(interfaceC2542c, interfaceC2542c.getContext());
        return AbstractC1541a.m2812S(c0997q, c0997q, interfaceC3206e);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m1204g(long j4, InterfaceC2542c interfaceC2542c) {
        if (j4 > 0) {
            C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(interfaceC2542c));
            c0590g.m1181r();
            if (j4 < Long.MAX_VALUE) {
                m1207j(c0590g.f2565m).mo1083e(j4, c0590g);
            }
            Object objM1180q = c0590g.m1180q();
            if (objM1180q == EnumC2577a.f8847i) {
                return objM1180q;
            }
        }
        return C2246m.f7694a;
    }

    /* JADX INFO: renamed from: h */
    public static final void m1205h(InterfaceC2547h interfaceC2547h) {
        InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j);
        if (interfaceC0574W != null && !interfaceC0574W.mo1113b()) {
            throw interfaceC0574W.mo1117n();
        }
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC2547h m1206i(InterfaceC2547h interfaceC2547h, InterfaceC2547h interfaceC2547h2, boolean z4) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) interfaceC2547h.mo1161i(bool, new C0608p(2))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC2547h2.mo1161i(bool, new C0608p(2))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return interfaceC2547h.mo1162o(interfaceC2547h2);
        }
        C0608p c0608p = new C0608p(0);
        C2548i c2548i = C2548i.f8781i;
        InterfaceC2547h interfaceC2547h3 = (InterfaceC2547h) interfaceC2547h.mo1161i(c2548i, c0608p);
        Object objMo1161i = interfaceC2547h2;
        if (zBooleanValue2) {
            objMo1161i = interfaceC2547h2.mo1161i(c2548i, new C0608p(1));
        }
        return interfaceC2547h3.mo1162o((InterfaceC2547h) objMo1161i);
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC0554B m1207j(InterfaceC2547h interfaceC2547h) {
        InterfaceC2545f interfaceC2545fMo1163s = interfaceC2547h.mo1163s(C2543d.f8780i);
        InterfaceC0554B interfaceC0554B = interfaceC2545fMo1163s instanceof InterfaceC0554B ? (InterfaceC0554B) interfaceC2545fMo1163s : null;
        return interfaceC0554B == null ? AbstractC0553A.f2512a : interfaceC0554B;
    }

    /* JADX INFO: renamed from: k */
    public static final String m1208k(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: l */
    public static final InterfaceC0574W m1209l(InterfaceC2547h interfaceC2547h) {
        InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j);
        if (interfaceC0574W != null) {
            return interfaceC0574W;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + interfaceC2547h).toString());
    }

    /* JADX INFO: renamed from: m */
    public static final C0590g m1210m(InterfaceC2542c interfaceC2542c) {
        C0590g c0590g;
        C0590g c0590g2;
        if (!(interfaceC2542c instanceof C0986f)) {
            return new C0590g(1, interfaceC2542c);
        }
        C0986f c0986f = (C0986f) interfaceC2542c;
        C1000t c1000t = AbstractC0981a.f3764c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0986f.f3774p;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(c0986f);
            c0590g = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c0986f, c1000t);
                c0590g2 = null;
                break;
            }
            if (obj instanceof C0590g) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c0986f, obj, c1000t)) {
                        c0590g2 = (C0590g) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c0986f) == obj);
            } else if (obj != c1000t && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0590g2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0590g.f2562o;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0590g2);
            if (!(obj2 instanceof C0604n) || ((C0604n) obj2).f2575d == null) {
                C0590g.f2561n.set(c0590g2, 536870911);
                atomicReferenceFieldUpdater2.set(c0590g2, C0580b.f2543a);
                c0590g = c0590g2;
            } else {
                c0590g2.m1178n();
            }
            if (c0590g != null) {
                return c0590g;
            }
        }
        return new C0590g(2, interfaceC2542c);
    }

    /* JADX INFO: renamed from: n */
    public static final void m1211n(Throwable th, InterfaceC2547h interfaceC2547h) {
        try {
            InterfaceC0616t interfaceC0616t = (InterfaceC0616t) interfaceC2547h.mo1163s(C0614s.f2589i);
            if (interfaceC0616t != null) {
                interfaceC0616t.mo142u(th);
            } else {
                AbstractC0981a.m1783d(th, interfaceC2547h);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0388i.m942n(runtimeException, th);
                th = runtimeException;
            }
            AbstractC0981a.m1783d(th, interfaceC2547h);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final InterfaceC0559G m1212o(InterfaceC0574W interfaceC0574W, boolean z4, AbstractC0579a0 abstractC0579a0) {
        if (interfaceC0574W instanceof C0587e0) {
            return ((C0587e0) interfaceC0574W).m1147O(z4, abstractC0579a0);
        }
        return interfaceC0574W.mo1115j(abstractC0579a0.mo1093k(), z4, new C0577Z(1, abstractC0579a0, AbstractC0579a0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0, 0));
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m1213p(InterfaceC0620v interfaceC0620v) {
        InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC0620v.mo1127h().mo1163s(C0614s.f2590j);
        if (interfaceC0574W != null) {
            return interfaceC0574W.mo1113b();
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m1214q(InterfaceC2547h interfaceC2547h) {
        InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j);
        if (interfaceC0574W != null) {
            return interfaceC0574W.mo1113b();
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public static C0601l0 m1215r(InterfaceC0620v interfaceC0620v, InterfaceC2547h interfaceC2547h, InterfaceC3206e interfaceC3206e, int i4) {
        if ((i4 & 1) != 0) {
            interfaceC2547h = C2548i.f8781i;
        }
        EnumC0622w enumC0622w = (i4 & 2) != 0 ? EnumC0622w.f2595i : EnumC0622w.f2598l;
        InterfaceC2547h interfaceC2547hM1206i = m1206i(interfaceC0620v.mo1127h(), interfaceC2547h, true);
        C1090e c1090e = AbstractC0557E.f2515a;
        if (interfaceC2547hM1206i != c1090e && interfaceC2547hM1206i.mo1163s(C2543d.f8780i) == null) {
            interfaceC2547hM1206i = interfaceC2547hM1206i.mo1162o(c1090e);
        }
        C0601l0 c0589f0 = enumC0622w == EnumC0622w.f2596j ? new C0589f0(interfaceC2547hM1206i, interfaceC3206e) : new C0601l0(interfaceC2547hM1206i, true);
        c0589f0.m1126g0(enumC0622w, c0589f0, interfaceC3206e);
        return c0589f0;
    }

    /* JADX INFO: renamed from: s */
    public static final Object m1216s(Object obj) {
        return obj instanceof C0606o ? AbstractC3457a.m6062s(((C0606o) obj).f2578a) : obj;
    }

    /* JADX INFO: renamed from: t */
    public static final void m1217t(C0590g c0590g, InterfaceC2542c interfaceC2542c, boolean z4) {
        Object obj = C0590g.f2562o.get(c0590g);
        Throwable thMo1088f = c0590g.mo1088f(obj);
        Object objM6062s = thMo1088f != null ? AbstractC3457a.m6062s(thMo1088f) : c0590g.mo1089g(obj);
        if (!z4) {
            interfaceC2542c.resumeWith(objM6062s);
            return;
        }
        AbstractC3284h.m5896c(interfaceC2542c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C0986f c0986f = (C0986f) interfaceC2542c;
        AbstractC2666c abstractC2666c = c0986f.f3776m;
        Object obj2 = c0986f.f3778o;
        InterfaceC2547h context = abstractC2666c.getContext();
        Object objM1791l = AbstractC0981a.m1791l(context, obj2);
        C0617t0 c0617t0M1223z = objM1791l != AbstractC0981a.f3765d ? m1223z(abstractC2666c, context, objM1791l) : null;
        try {
            abstractC2666c.resumeWith(objM6062s);
        } finally {
            if (c0617t0M1223z == null || c0617t0M1223z.m1194h0()) {
                AbstractC0981a.m1786g(context, objM1791l);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static final Object m1218u(InterfaceC2547h interfaceC2547h, InterfaceC3206e interfaceC3206e) throws Throwable {
        AbstractC0567O abstractC0567OM1191a;
        InterfaceC2547h interfaceC2547hM1206i;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC2546g interfaceC2546g = C2543d.f8780i;
        InterfaceC2544e interfaceC2544e = (InterfaceC2544e) interfaceC2547h.mo1163s(interfaceC2546g);
        C2548i c2548i = C2548i.f8781i;
        if (interfaceC2544e == null) {
            abstractC0567OM1191a = AbstractC0607o0.m1191a();
            interfaceC2547hM1206i = m1206i(c2548i, interfaceC2547h.mo1162o(abstractC0567OM1191a), true);
            C1090e c1090e = AbstractC0557E.f2515a;
            if (interfaceC2547hM1206i != c1090e && interfaceC2547hM1206i.mo1163s(interfaceC2546g) == null) {
                interfaceC2547hM1206i = interfaceC2547hM1206i.mo1162o(c1090e);
            }
        } else {
            if (interfaceC2544e instanceof AbstractC0567O) {
            }
            abstractC0567OM1191a = (AbstractC0567O) AbstractC0607o0.f2579a.get();
            interfaceC2547hM1206i = m1206i(c2548i, interfaceC2547h, true);
            C1090e c1090e2 = AbstractC0557E.f2515a;
            if (interfaceC2547hM1206i != c1090e2 && interfaceC2547hM1206i.mo1163s(interfaceC2546g) == null) {
                interfaceC2547hM1206i = interfaceC2547hM1206i.mo1162o(c1090e2);
            }
        }
        C0582c c0582c = new C0582c(interfaceC2547hM1206i, threadCurrentThread, abstractC0567OM1191a);
        c0582c.m1126g0(EnumC0622w.f2595i, c0582c, interfaceC3206e);
        AbstractC0567O abstractC0567O = c0582c.f2546m;
        if (abstractC0567O != null) {
            int i4 = AbstractC0567O.f2529n;
            abstractC0567O.m1109v(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jMo1105x = abstractC0567O != null ? abstractC0567O.mo1105x() : Long.MAX_VALUE;
                if (c0582c.m1148P()) {
                    if (abstractC0567O != null) {
                        int i5 = AbstractC0567O.f2529n;
                        abstractC0567O.m1106p(false);
                    }
                    Object objM1222y = m1222y(C0587e0.f2558i.get(c0582c));
                    C0606o c0606o = objM1222y instanceof C0606o ? (C0606o) objM1222y : null;
                    if (c0606o == null) {
                        return objM1222y;
                    }
                    throw c0606o.f2578a;
                }
                LockSupport.parkNanos(c0582c, jMo1105x);
            } catch (Throwable th) {
                if (abstractC0567O != null) {
                    int i6 = AbstractC0567O.f2529n;
                    abstractC0567O.m1106p(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0582c.m1164z(interruptedException);
        throw interruptedException;
    }

    /* JADX INFO: renamed from: w */
    public static final Object m1220w(RunnableC0611q0 runnableC0611q0, InterfaceC3206e interfaceC3206e) throws Throwable {
        Object c0606o;
        Object objM1151S;
        m1212o(runnableC0611q0, true, new C0560H(0, m1207j(runnableC0611q0.f3801l.getContext()).mo1082d(runnableC0611q0.f2584m, runnableC0611q0, runnableC0611q0.f2541k)));
        try {
            if (interfaceC3206e instanceof AbstractC2664a) {
                AbstractC3298v.m5910d(2, interfaceC3206e);
                c0606o = interfaceC3206e.mo63f(runnableC0611q0, runnableC0611q0);
            } else {
                c0606o = AbstractC2350m.m4570H(interfaceC3206e, runnableC0611q0, runnableC0611q0);
            }
        } catch (Throwable th) {
            c0606o = new C0606o(th, false);
        }
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (c0606o == enumC2577a || (objM1151S = runnableC0611q0.m1151S(c0606o)) == f2604e) {
            return enumC2577a;
        }
        if (objM1151S instanceof C0606o) {
            Throwable th2 = ((C0606o) objM1151S).f2578a;
            if (!(th2 instanceof C0609p0) || ((C0609p0) th2).f2581i != runnableC0611q0) {
                throw th2;
            }
            if (c0606o instanceof C0606o) {
                throw ((C0606o) c0606o).f2578a;
            }
        } else {
            c0606o = m1222y(objM1151S);
        }
        return c0606o;
    }

    /* JADX INFO: renamed from: x */
    public static final String m1221x(InterfaceC2542c interfaceC2542c) {
        Object objM6062s;
        if (interfaceC2542c instanceof C0986f) {
            return ((C0986f) interfaceC2542c).toString();
        }
        try {
            objM6062s = interfaceC2542c + '@' + m1208k(interfaceC2542c);
        } catch (Throwable th) {
            objM6062s = AbstractC3457a.m6062s(th);
        }
        if (C2242i.m4403a(objM6062s) != null) {
            objM6062s = interfaceC2542c.getClass().getName() + '@' + m1208k(interfaceC2542c);
        }
        return (String) objM6062s;
    }

    /* JADX INFO: renamed from: y */
    public static final Object m1222y(Object obj) {
        InterfaceC0571T interfaceC0571T;
        C0572U c0572u = obj instanceof C0572U ? (C0572U) obj : null;
        return (c0572u == null || (interfaceC0571T = c0572u.f2535a) == null) ? obj : interfaceC0571T;
    }

    /* JADX INFO: renamed from: z */
    public static final C0617t0 m1223z(InterfaceC2542c interfaceC2542c, InterfaceC2547h interfaceC2547h, Object obj) {
        C0617t0 c0617t0 = null;
        if ((interfaceC2542c instanceof InterfaceC2667d) && interfaceC2547h.mo1163s(C0619u0.f2594i) != null) {
            InterfaceC2667d interfaceC2667dMo1174d = (InterfaceC2667d) interfaceC2542c;
            while (!(interfaceC2667dMo1174d instanceof C0555C) && (interfaceC2667dMo1174d = interfaceC2667dMo1174d.mo1174d()) != null) {
                if (interfaceC2667dMo1174d instanceof C0617t0) {
                    c0617t0 = (C0617t0) interfaceC2667dMo1174d;
                    break;
                }
            }
            if (c0617t0 != null) {
                c0617t0.m1195i0(interfaceC2547h, obj);
            }
        }
        return c0617t0;
    }
}
