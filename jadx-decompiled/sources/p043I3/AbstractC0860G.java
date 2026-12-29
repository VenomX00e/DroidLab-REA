package p043I3;

import java.lang.reflect.InvocationTargetException;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import p003A2.C0020c;
import p011C0.C0072s;
import p019D3.AbstractC0388i;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0578a;
import p029F3.AbstractC0624y;
import p029F3.C0589f0;
import p029F3.C0601l0;
import p029F3.EnumC0622w;
import p032G1.C0630a;
import p038H3.C0769b;
import p038H3.C0773f;
import p038H3.C0784q;
import p038H3.EnumC0768a;
import p038H3.InterfaceC0774g;
import p038H3.InterfaceC0786s;
import p048J3.AbstractC0940c;
import p048J3.C0938a;
import p048J3.C0947j;
import p048J3.InterfaceC0954q;
import p053K3.C0983c;
import p053K3.C1000t;
import p061M3.C1090e;
import p106Y2.AbstractC1489d;
import p150i1.C2213q;
import p152i3.C2246m;
import p171m3.C2543d;
import p171m3.C2548i;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.G */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0860G {

    /* JADX INFO: renamed from: a */
    public static final C1000t f3393a = new C1000t(0, "NO_VALUE");

    /* JADX INFO: renamed from: b */
    public static final C1000t f3394b = new C1000t(0, "NONE");

    /* JADX INFO: renamed from: c */
    public static final C1000t f3395c = new C1000t(0, "PENDING");

    /* JADX INFO: renamed from: a */
    public static final C0870Q m1659a(Object obj) {
        if (obj == null) {
            obj = AbstractC0940c.f3660b;
        }
        return new C0870Q(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m1660b(C0872T c0872t, C2213q c2213q, Throwable th, AbstractC2666c abstractC2666c) throws IllegalAccessException, InvocationTargetException {
        C0883k c0883k;
        if (abstractC2666c instanceof C0883k) {
            c0883k = (C0883k) abstractC2666c;
            int i4 = c0883k.f3449n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0883k.f3449n = i4 - Integer.MIN_VALUE;
            } else {
                c0883k = new C0883k(abstractC2666c);
            }
        } else {
            c0883k = new C0883k(abstractC2666c);
        }
        Object obj = c0883k.f3448m;
        int i5 = c0883k.f3449n;
        try {
            if (i5 == 0) {
                AbstractC3457a.m6026U(obj);
                c0883k.f3447l = th;
                c0883k.f3449n = 1;
                Object objMo955c = c2213q.mo955c(c0872t, th, c0883k);
                Object obj2 = EnumC2577a.f8847i;
                if (objMo955c == obj2) {
                    return obj2;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = c0883k.f3447l;
                AbstractC3457a.m6026U(obj);
            }
            return C2246m.f7694a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                AbstractC0388i.m942n(th2, th);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1661c(Object[] objArr, long j4, Object obj) {
        objArr[((int) j4) & (objArr.length - 1)] = obj;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC0879g m1662d(InterfaceC0879g interfaceC0879g, int i4) {
        EnumC0768a enumC0768a;
        if (i4 < 0 && i4 != -2 && i4 != -1) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i4 == -1) {
            i4 = 0;
            enumC0768a = EnumC0768a.f3120j;
        } else {
            enumC0768a = EnumC0768a.f3119i;
        }
        return interfaceC0879g instanceof InterfaceC0954q ? AbstractC0940c.m1759a((InterfaceC0954q) interfaceC0879g, null, i4, enumC0768a, 1) : new C0947j(interfaceC0879g, C2548i.f8781i, i4, enumC0768a);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC0879g m1663e(InterfaceC0879g interfaceC0879g) {
        if (interfaceC0879g instanceof InterfaceC0868O) {
            return interfaceC0879g;
        }
        if (!(interfaceC0879g instanceof C0878f)) {
            return new C0878f(interfaceC0879g);
        }
        ((C0878f) interfaceC0879g).getClass();
        return interfaceC0879g;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0056, B:29:0x006b, B:31:0x0073, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (r1.mo1227i(r10, r0) == r5) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [H3.q] */
    /* JADX WARN: Type inference failed for: r8v1, types: [H3.s] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [H3.s] */
    /* JADX WARN: Type inference failed for: r8v3, types: [H3.s] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1664f(InterfaceC0880h interfaceC0880h, C0784q c0784q, boolean z4, AbstractC2666c abstractC2666c) throws Throwable {
        C0881i c0881i;
        C0769b it;
        ?? r8;
        C0769b c0769b;
        InterfaceC0880h interfaceC0880h2;
        Object objM1528b;
        ?? r9;
        if (abstractC2666c instanceof C0881i) {
            c0881i = (C0881i) abstractC2666c;
            int i4 = c0881i.f3444q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0881i.f3444q = i4 - Integer.MIN_VALUE;
            } else {
                c0881i = new C0881i(abstractC2666c);
            }
        } else {
            c0881i = new C0881i(abstractC2666c);
        }
        Object obj = c0881i.f3443p;
        int i5 = c0881i.f3444q;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (i5 == 0) {
                AbstractC3457a.m6026U(obj);
                if (interfaceC0880h instanceof C0872T) {
                    throw ((C0872T) interfaceC0880h).f3421i;
                }
                it = c0784q.iterator();
                c0784q = c0784q;
                c0881i.f3439l = interfaceC0880h;
                c0881i.f3440m = c0784q;
                c0881i.f3441n = it;
                c0881i.f3442o = z4;
                c0881i.f3444q = 1;
                objM1528b = it.m1528b(c0881i);
                if (objM1528b == enumC2577a) {
                    interfaceC0880h2 = interfaceC0880h;
                    c0769b = it;
                    obj = objM1528b;
                    r8 = c0784q;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z4) {
                            r8.mo1539a(null);
                        }
                        return C2246m.f7694a;
                    }
                    Object objM1529c = c0769b.m1529c();
                    c0881i.f3439l = interfaceC0880h2;
                    c0881i.f3440m = r8;
                    c0881i.f3441n = c0769b;
                    c0881i.f3442o = z4;
                    c0881i.f3444q = 2;
                    r9 = r8;
                }
                return enumC2577a;
            }
            if (i5 == 1) {
                z4 = c0881i.f3442o;
                c0769b = c0881i.f3441n;
                InterfaceC0786s interfaceC0786s = c0881i.f3440m;
                interfaceC0880h2 = c0881i.f3439l;
                AbstractC3457a.m6026U(obj);
                r8 = interfaceC0786s;
                if (!((Boolean) obj).booleanValue()) {
                    if (z4) {
                        r8.mo1539a(null);
                    }
                    return C2246m.f7694a;
                }
                Object objM1529c2 = c0769b.m1529c();
                c0881i.f3439l = interfaceC0880h2;
                c0881i.f3440m = r8;
                c0881i.f3441n = c0769b;
                c0881i.f3442o = z4;
                c0881i.f3444q = 2;
                r9 = r8;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z4 = c0881i.f3442o;
                c0769b = c0881i.f3441n;
                InterfaceC0786s interfaceC0786s2 = c0881i.f3440m;
                interfaceC0880h2 = c0881i.f3439l;
                AbstractC3457a.m6026U(obj);
                r9 = interfaceC0786s2;
            }
            it = c0769b;
            interfaceC0880h = interfaceC0880h2;
            c0784q = r9;
            c0881i.f3439l = interfaceC0880h;
            c0881i.f3440m = c0784q;
            c0881i.f3441n = it;
            c0881i.f3442o = z4;
            c0881i.f3444q = 1;
            objM1528b = it.m1528b(c0881i);
            if (objM1528b == enumC2577a) {
                interfaceC0880h2 = interfaceC0880h;
                c0769b = it;
                obj = objM1528b;
                r8 = c0784q;
                if (!((Boolean) obj).booleanValue()) {
                    if (z4) {
                        r8.mo1539a(null);
                    }
                    return C2246m.f7694a;
                }
                Object objM1529c3 = c0769b.m1529c();
                c0881i.f3439l = interfaceC0880h2;
                c0881i.f3440m = r8;
                c0881i.f3441n = c0769b;
                c0881i.f3442o = z4;
                c0881i.f3444q = 2;
                r9 = r8;
            }
            return enumC2577a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z4) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    c0784q.mo1539a(cancellationException);
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [v3.e] */
    /* JADX WARN: Type inference failed for: r5v0, types: [I3.g] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, v3.e] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.StringBuilder] */
    /* JADX INFO: renamed from: g */
    public static final Object m1665g(InterfaceC0879g interfaceC0879g, InterfaceC3206e interfaceC3206e, AbstractC2666c abstractC2666c) {
        C0894v c0894v;
        ?? r4;
        C3295s c3295s;
        C0938a e2;
        C0877e c0877e;
        ?? r5;
        C1000t c1000t = AbstractC0940c.f3660b;
        if (abstractC2666c instanceof C0894v) {
            c0894v = (C0894v) abstractC2666c;
            int i4 = c0894v.f3495p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0894v.f3495p = i4 - Integer.MIN_VALUE;
            } else {
                c0894v = new C0894v(abstractC2666c);
            }
        } else {
            c0894v = new C0894v(abstractC2666c);
        }
        Object obj = c0894v.f3494o;
        int i5 = c0894v.f3495p;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            C3295s c3295s2 = new C3295s();
            c3295s2.f11164i = c1000t;
            C0877e c0877e2 = new C0877e((Object) interfaceC3206e, c3295s2, 2);
            try {
                c0894v.f3491l = (AbstractC2672i) interfaceC3206e;
                c0894v.f3492m = c3295s2;
                c0894v.f3493n = c0877e2;
                c0894v.f3495p = 1;
                Object objMo27q = interfaceC0879g.mo27q(c0877e2, c0894v);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objMo27q == enumC2577a) {
                    return enumC2577a;
                }
                r5 = interfaceC3206e;
                c3295s = c3295s2;
            } catch (C0938a e4) {
                r4 = interfaceC3206e;
                c3295s = c3295s2;
                e2 = e4;
                c0877e = c0877e2;
                r5 = r4;
                if (e2.f3654i != c0877e) {
                    throw e2;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0877e = c0894v.f3493n;
            c3295s = c0894v.f3492m;
            r4 = (InterfaceC3206e) c0894v.f3491l;
            try {
                AbstractC3457a.m6026U(obj);
                r5 = r4;
            } catch (C0938a e5) {
                e2 = e5;
                r5 = r4;
                if (e2.f3654i != c0877e) {
                    throw e2;
                }
            }
        }
        Object obj2 = c3295s.f11164i;
        if (obj2 != c1000t) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + r5);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Object m1666h(InterfaceC0879g interfaceC0879g, AbstractC2666c abstractC2666c) {
        C0895w c0895w;
        C3295s c3295s;
        C0938a e2;
        C0630a c0630a;
        if (abstractC2666c instanceof C0895w) {
            c0895w = (C0895w) abstractC2666c;
            int i4 = c0895w.f3499o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0895w.f3499o = i4 - Integer.MIN_VALUE;
            } else {
                c0895w = new C0895w(abstractC2666c);
            }
        } else {
            c0895w = new C0895w(abstractC2666c);
        }
        Object obj = c0895w.f3498n;
        int i5 = c0895w.f3499o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            C3295s c3295s2 = new C3295s();
            C0630a c0630a2 = new C0630a(1, c3295s2);
            try {
                c0895w.f3496l = c3295s2;
                c0895w.f3497m = c0630a2;
                c0895w.f3499o = 1;
                Object objMo27q = interfaceC0879g.mo27q(c0630a2, c0895w);
                Object obj2 = EnumC2577a.f8847i;
                if (objMo27q == obj2) {
                    return obj2;
                }
                c3295s = c3295s2;
            } catch (C0938a e4) {
                c3295s = c3295s2;
                e2 = e4;
                c0630a = c0630a2;
                if (e2.f3654i != c0630a) {
                    throw e2;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0630a = c0895w.f3497m;
            c3295s = c0895w.f3496l;
            try {
                AbstractC3457a.m6026U(obj);
            } catch (C0938a e5) {
                e2 = e5;
                if (e2.f3654i != c0630a) {
                    throw e2;
                }
            }
        }
        return c3295s.f11164i;
    }

    /* JADX INFO: renamed from: i */
    public static final C0856C m1667i(C0020c c0020c, C0983c c0983c, C0867N c0867n, Float f) {
        InterfaceC0774g.f3158b.getClass();
        C0773f c0773f = C0773f.f3156a;
        C0072s c0072s = new C0072s(c0020c, 10, C2548i.f8781i);
        C0870Q c0870qM1659a = m1659a(f);
        InterfaceC2547h interfaceC2547h = (InterfaceC2547h) c0072s.f201k;
        InterfaceC0879g interfaceC0879g = (InterfaceC0879g) c0072s.f200j;
        EnumC0622w enumC0622w = c0867n.equals(C0863J.f3402a) ? EnumC0622w.f2595i : EnumC0622w.f2598l;
        C0898z c0898z = new C0898z(c0867n, interfaceC0879g, c0870qM1659a, f, null);
        InterfaceC2547h interfaceC2547hM1206i = AbstractC0624y.m1206i(c0983c.mo1127h(), interfaceC2547h, true);
        C1090e c1090e = AbstractC0557E.f2515a;
        if (interfaceC2547hM1206i != c1090e && interfaceC2547hM1206i.mo1163s(C2543d.f8780i) == null) {
            interfaceC2547hM1206i = interfaceC2547hM1206i.mo1162o(c1090e);
        }
        AbstractC0578a c0589f0 = enumC0622w == EnumC0622w.f2596j ? new C0589f0(interfaceC2547hM1206i, c0898z) : new C0601l0(interfaceC2547hM1206i, true);
        c0589f0.m1126g0(enumC0622w, c0589f0, c0898z);
        return new C0856C(c0870qM1659a);
    }
}
