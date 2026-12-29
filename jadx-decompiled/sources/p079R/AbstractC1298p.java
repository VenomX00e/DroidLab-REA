package p079R;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p008B2.C0039g;
import p035H.C0716e;
import p035H.C0718e1;
import p044J.C0904f;
import p156j3.AbstractC2348k;
import p156j3.C2357t;
import p176o.C2585D;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: R.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1298p {

    /* JADX INFO: renamed from: a */
    public static final C0039g f4704a = new C0039g(5);

    /* JADX INFO: renamed from: b */
    public static final Object f4705b = new Object();

    /* JADX INFO: renamed from: c */
    public static C1295m f4706c;

    /* JADX INFO: renamed from: d */
    public static int f4707d;

    /* JADX INFO: renamed from: e */
    public static final C1293k f4708e;

    /* JADX INFO: renamed from: f */
    public static final C1305w f4709f;

    /* JADX INFO: renamed from: g */
    public static Object f4710g;

    /* JADX INFO: renamed from: h */
    public static Object f4711h;

    /* JADX INFO: renamed from: i */
    public static final AtomicReference f4712i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC1290h f4713j;

    /* JADX INFO: renamed from: k */
    public static final C0716e f4714k;

    static {
        C1295m c1295m = C1295m.f4694m;
        f4706c = c1295m;
        f4707d = 2;
        C1293k c1293k = new C1293k();
        c1293k.f4685c = new int[16];
        c1293k.f4686d = new int[16];
        int[] iArr = new int[16];
        int i4 = 0;
        while (i4 < 16) {
            int i5 = i4 + 1;
            iArr[i4] = i5;
            i4 = i5;
        }
        c1293k.f4687e = iArr;
        f4708e = c1293k;
        C1305w c1305w = new C1305w();
        c1305w.f4742b = new int[16];
        c1305w.f4743c = new C0718e1[16];
        f4709f = c1305w;
        C2357t c2357t = C2357t.f8136i;
        f4710g = c2357t;
        f4711h = c2357t;
        int i6 = f4707d;
        f4707d = i6 + 1;
        C1285c c1285c = new C1285c(i6, c1295m);
        f4706c = f4706c.m2301g(c1285c.f4679b);
        AtomicReference atomicReference = new AtomicReference(c1285c);
        f4712i = atomicReference;
        f4713j = (AbstractC1290h) atomicReference.get();
        f4714k = new C0716e(0);
    }

    /* JADX INFO: renamed from: a */
    public static final void m2302a() {
        m2307f(C1296n.f4699k);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC3204c m2303b(InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2) {
        if (interfaceC3204c == null || interfaceC3204c2 == null || interfaceC3204c == interfaceC3204c2) {
            return interfaceC3204c == null ? interfaceC3204c2 : interfaceC3204c;
        }
        return new C1283a(interfaceC3204c, interfaceC3204c2, 2);
    }

    /* JADX INFO: renamed from: c */
    public static final HashMap m2304c(C1286d c1286d, C1286d c1286d2, C1295m c1295m) {
        long[] jArr;
        int i4;
        C1295m c1295m2;
        long[] jArr2;
        int i5;
        C2585D c2585dMo2283w = c1286d2.mo2283w();
        int iMo2268d = c1286d.mo2268d();
        if (c2585dMo2283w != null) {
            C1295m c1295mM2300f = c1286d2.mo2269e().m2301g(c1286d2.mo2268d()).m2300f(c1286d2.f4668j);
            Object[] objArr = c2585dMo2283w.f8878b;
            long[] jArr3 = c2585dMo2283w.f8877a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                HashMap map = null;
                while (true) {
                    long j4 = jArr3[i6];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8;
                        int i8 = 8 - ((~(i6 - length)) >>> 31);
                        int i9 = 0;
                        while (i9 < i8) {
                            if ((255 & j4) < 128) {
                                InterfaceC1307y interfaceC1307y = (InterfaceC1307y) objArr[(i6 << 3) + i9];
                                AbstractC1278A abstractC1278AMo1290b = interfaceC1307y.mo1290b();
                                i5 = i7;
                                AbstractC1278A abstractC1278AM2320s = m2320s(abstractC1278AMo1290b, iMo2268d, c1295m);
                                if (abstractC1278AM2320s == null) {
                                    jArr2 = jArr3;
                                } else {
                                    jArr2 = jArr3;
                                    AbstractC1278A abstractC1278AM2320s2 = m2320s(abstractC1278AMo1290b, iMo2268d, c1295mM2300f);
                                    if (abstractC1278AM2320s2 != null && !abstractC1278AM2320s.equals(abstractC1278AM2320s2)) {
                                        AbstractC1278A abstractC1278AM2320s3 = m2320s(abstractC1278AMo1290b, c1286d2.mo2268d(), c1286d2.mo2269e());
                                        if (abstractC1278AM2320s3 == null) {
                                            m2319r();
                                            throw null;
                                        }
                                        AbstractC1278A abstractC1278AMo1409d = interfaceC1307y.mo1409d(abstractC1278AM2320s2, abstractC1278AM2320s, abstractC1278AM2320s3);
                                        if (abstractC1278AMo1409d == null) {
                                            return null;
                                        }
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(abstractC1278AM2320s, abstractC1278AMo1409d);
                                        map = map;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                i5 = i7;
                            }
                            j4 >>= i5;
                            i9++;
                            i7 = i5;
                            jArr3 = jArr2;
                            iMo2268d = iMo2268d;
                            c1295mM2300f = c1295mM2300f;
                        }
                        jArr = jArr3;
                        i4 = iMo2268d;
                        c1295m2 = c1295mM2300f;
                        if (i8 != i7) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        i4 = iMo2268d;
                        c1295m2 = c1295mM2300f;
                    }
                    if (i6 == length) {
                        return map;
                    }
                    i6++;
                    jArr3 = jArr;
                    iMo2268d = i4;
                    c1295mM2300f = c1295m2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final void m2305d(AbstractC1290h abstractC1290h) {
        int i4;
        if (f4706c.m2299d(abstractC1290h.mo2268d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(abstractC1290h.mo2268d());
        sb.append(", disposed=");
        sb.append(abstractC1290h.f4680c);
        sb.append(", applied=");
        C1286d c1286d = abstractC1290h instanceof C1286d ? (C1286d) abstractC1290h : null;
        sb.append(c1286d != null ? Boolean.valueOf(c1286d.f4671m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f4705b) {
            C1293k c1293k = f4708e;
            i4 = c1293k.f4683a > 0 ? ((int[]) c1293k.f4685c)[0] : -1;
        }
        sb.append(i4);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: e */
    public static final C1295m m2306e(C1295m c1295m, int i4, int i5) {
        while (i4 < i5) {
            c1295m = c1295m.m2301g(i4);
            i4++;
        }
        return c1295m;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[LOOP:1: B:30:0x0069->B:43:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[EDGE_INSN: B:58:0x00a6->B:44:0x00a6 BREAK  A[LOOP:1: B:30:0x0069->B:43:0x00a3], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: f */
    public static final Object m2307f(InterfaceC3204c interfaceC3204c) {
        Object obj;
        C2585D c2585d;
        Object objM2323v;
        AbstractC1290h abstractC1290h = f4713j;
        AbstractC3284h.m5896c(abstractC1290h, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (f4705b) {
            try {
                obj = f4712i.get();
                c2585d = ((C1285c) obj).f4666h;
                if (c2585d != null) {
                    f4714k.addAndGet(1);
                }
                objM2323v = m2323v((AbstractC1290h) obj, interfaceC3204c);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2585d != null) {
            try {
                ?? r4 = f4710g;
                int size = r4.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((InterfaceC3206e) r4.get(i4)).mo63f(new C0904f(c2585d), obj);
                }
                f4714k.addAndGet(-1);
            } catch (Throwable th2) {
                f4714k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (f4705b) {
            m2308g();
            if (c2585d != null) {
                Object[] objArr = c2585d.f8878b;
                long[] jArr = c2585d.f8877a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr[i5];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i5 != length) {
                                break;
                                break;
                            }
                            i5++;
                        } else {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j4) < 128) {
                                    m2318q((InterfaceC1307y) objArr[(i5 << 3) + i7]);
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                            if (i5 != length) {
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
        }
        return objM2323v;
    }

    /* JADX INFO: renamed from: g */
    public static final void m2308g() {
        C1305w c1305w = f4709f;
        int i4 = c1305w.f4741a;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= i4) {
                break;
            }
            C0718e1 c0718e1 = ((C0718e1[]) c1305w.f4743c)[i5];
            Object obj = c0718e1 != null ? c0718e1.get() : null;
            if (obj != null && m2317p((InterfaceC1307y) obj)) {
                if (i6 != i5) {
                    ((C0718e1[]) c1305w.f4743c)[i6] = c0718e1;
                    int[] iArr = (int[]) c1305w.f4742b;
                    iArr[i6] = iArr[i5];
                }
                i6++;
            }
            i5++;
        }
        for (int i7 = i6; i7 < i4; i7++) {
            ((C0718e1[]) c1305w.f4743c)[i7] = null;
            ((int[]) c1305w.f4742b)[i7] = 0;
        }
        if (i6 != i4) {
            c1305w.f4741a = i6;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC1290h m2309h(AbstractC1290h abstractC1290h, InterfaceC3204c interfaceC3204c, boolean z4) {
        boolean z5 = abstractC1290h instanceof C1286d;
        if (z5 || abstractC1290h == null) {
            return new C1281D(z5 ? (C1286d) abstractC1290h : null, interfaceC3204c, null, false, z4);
        }
        return new C1282E(abstractC1290h, interfaceC3204c, z4);
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC1278A m2310i(AbstractC1278A abstractC1278A) {
        AbstractC1278A abstractC1278AM2320s;
        AbstractC1290h abstractC1290hM2312k = m2312k();
        AbstractC1278A abstractC1278AM2320s2 = m2320s(abstractC1278A, abstractC1290hM2312k.mo2268d(), abstractC1290hM2312k.mo2269e());
        if (abstractC1278AM2320s2 != null) {
            return abstractC1278AM2320s2;
        }
        synchronized (f4705b) {
            AbstractC1290h abstractC1290hM2312k2 = m2312k();
            abstractC1278AM2320s = m2320s(abstractC1278A, abstractC1290hM2312k2.mo2268d(), abstractC1290hM2312k2.mo2269e());
        }
        if (abstractC1278AM2320s != null) {
            return abstractC1278AM2320s;
        }
        m2319r();
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC1278A m2311j(AbstractC1278A abstractC1278A, AbstractC1290h abstractC1290h) {
        AbstractC1278A abstractC1278AM2320s = m2320s(abstractC1278A, abstractC1290h.mo2268d(), abstractC1290h.mo2269e());
        if (abstractC1278AM2320s != null) {
            return abstractC1278AM2320s;
        }
        m2319r();
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static final AbstractC1290h m2312k() {
        AbstractC1290h abstractC1290h = (AbstractC1290h) f4704a.get();
        return abstractC1290h == null ? (AbstractC1290h) f4712i.get() : abstractC1290h;
    }

    /* JADX INFO: renamed from: l */
    public static final InterfaceC3204c m2313l(InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2, boolean z4) {
        if (!z4) {
            interfaceC3204c2 = null;
        }
        if (interfaceC3204c == null || interfaceC3204c2 == null || interfaceC3204c == interfaceC3204c2) {
            return interfaceC3204c == null ? interfaceC3204c2 : interfaceC3204c;
        }
        return new C1283a(interfaceC3204c, interfaceC3204c2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055 A[EDGE_INSN: B:31:0x0055->B:33:0x005a BREAK  A[LOOP:0: B:6:0x0017->B:32:0x0057]] */
    /* JADX WARN: Code duplicated, block: B:41:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = true;
     */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC1278A m2314m(AbstractC1278A abstractC1278A, InterfaceC1307y interfaceC1307y) {
        boolean z4;
        int i4 = f4707d;
        C1293k c1293k = f4708e;
        if (c1293k.f4683a > 0) {
            i4 = ((int[]) c1293k.f4685c)[0];
        }
        int i5 = i4 - 1;
        AbstractC1278A abstractC1278A2 = null;
        AbstractC1278A abstractC1278A3 = null;
        for (AbstractC1278A abstractC1278AMo1290b = interfaceC1307y.mo1290b(); abstractC1278AMo1290b != null; abstractC1278AMo1290b = abstractC1278AMo1290b.f4640b) {
            int i6 = abstractC1278AMo1290b.f4639a;
            if (i6 != 0) {
                if (i6 != 0 && i6 <= i5) {
                    if ((r6 = i6 + 0) < 0) {
                        z4 = false;
                        if (z4) {
                            if (abstractC1278A3 == null) {
                                if (abstractC1278AMo1290b.f4639a < abstractC1278A3.f4639a) {
                                    abstractC1278A2 = abstractC1278A3;
                                    break;
                                }
                                break;
                            }
                            abstractC1278A3 = abstractC1278AMo1290b;
                        } else {
                            continue;
                        }
                    } else {
                        z4 = false;
                        if (z4) {
                            if (abstractC1278A3 == null) {
                                if (abstractC1278AMo1290b.f4639a < abstractC1278A3.f4639a) {
                                    abstractC1278A2 = abstractC1278A3;
                                    break;
                                }
                                break;
                            }
                            abstractC1278A3 = abstractC1278AMo1290b;
                        } else {
                            continue;
                        }
                    }
                }
            }
            abstractC1278A2 = abstractC1278AMo1290b;
            break;
        }
        if (abstractC1278A2 != null) {
            abstractC1278A2.f4639a = Integer.MAX_VALUE;
            return abstractC1278A2;
        }
        AbstractC1278A abstractC1278AMo1287b = abstractC1278A.mo1287b();
        abstractC1278AMo1287b.f4639a = Integer.MAX_VALUE;
        abstractC1278AMo1287b.f4640b = interfaceC1307y.mo1290b();
        interfaceC1307y.mo1291c(abstractC1278AMo1287b);
        return abstractC1278AMo1287b;
    }

    /* JADX INFO: renamed from: n */
    public static final void m2315n(AbstractC1290h abstractC1290h, InterfaceC1307y interfaceC1307y) {
        abstractC1290h.mo2280s(abstractC1290h.mo2272h() + 1);
        InterfaceC3204c interfaceC3204cMo2273i = abstractC1290h.mo2273i();
        if (interfaceC3204cMo2273i != null) {
            interfaceC3204cMo2273i.mo64h(interfaceC1307y);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final AbstractC1278A m2316o(AbstractC1278A abstractC1278A, AbstractC1308z abstractC1308z, AbstractC1290h abstractC1290h, AbstractC1278A abstractC1278A2) {
        AbstractC1278A abstractC1278AM2314m;
        if (abstractC1290h.mo2271g()) {
            abstractC1290h.mo2277n(abstractC1308z);
        }
        int iMo2268d = abstractC1290h.mo2268d();
        if (abstractC1278A2.f4639a == iMo2268d) {
            return abstractC1278A2;
        }
        synchronized (f4705b) {
            abstractC1278AM2314m = m2314m(abstractC1278A, abstractC1308z);
        }
        abstractC1278AM2314m.f4639a = iMo2268d;
        if (abstractC1278A2.f4639a != 1) {
            abstractC1290h.mo2277n(abstractC1308z);
        }
        return abstractC1278AM2314m;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m2317p(InterfaceC1307y interfaceC1307y) {
        AbstractC1278A abstractC1278A;
        int i4 = f4707d;
        C1293k c1293k = f4708e;
        if (c1293k.f4683a > 0) {
            i4 = ((int[]) c1293k.f4685c)[0];
        }
        AbstractC1278A abstractC1278A2 = null;
        AbstractC1278A abstractC1278AMo1290b = null;
        int i5 = 0;
        for (AbstractC1278A abstractC1278AMo1290b2 = interfaceC1307y.mo1290b(); abstractC1278AMo1290b2 != null; abstractC1278AMo1290b2 = abstractC1278AMo1290b2.f4640b) {
            int i6 = abstractC1278AMo1290b2.f4639a;
            if (i6 != 0) {
                if (i6 >= i4) {
                    i5++;
                } else if (abstractC1278A2 == null) {
                    i5++;
                    abstractC1278A2 = abstractC1278AMo1290b2;
                } else {
                    if (i6 < abstractC1278A2.f4639a) {
                        abstractC1278A = abstractC1278A2;
                        abstractC1278A2 = abstractC1278AMo1290b2;
                    } else {
                        abstractC1278A = abstractC1278AMo1290b2;
                    }
                    if (abstractC1278AMo1290b == null) {
                        abstractC1278AMo1290b = interfaceC1307y.mo1290b();
                        AbstractC1278A abstractC1278A3 = abstractC1278AMo1290b;
                        while (true) {
                            if (abstractC1278AMo1290b == null) {
                                abstractC1278AMo1290b = abstractC1278A3;
                                break;
                            }
                            int i7 = abstractC1278AMo1290b.f4639a;
                            if (i7 >= i4) {
                                break;
                            }
                            if (abstractC1278A3.f4639a < i7) {
                                abstractC1278A3 = abstractC1278AMo1290b;
                            }
                            abstractC1278AMo1290b = abstractC1278AMo1290b.f4640b;
                        }
                    }
                    abstractC1278A2.f4639a = 0;
                    abstractC1278A2.mo1286a(abstractC1278AMo1290b);
                    abstractC1278A2 = abstractC1278A;
                }
            }
        }
        return i5 > 1;
    }

    /* JADX INFO: renamed from: q */
    public static final void m2318q(InterfaceC1307y interfaceC1307y) {
        if (m2317p(interfaceC1307y)) {
            C1305w c1305w = f4709f;
            int i4 = c1305w.f4741a;
            int iIdentityHashCode = System.identityHashCode(interfaceC1307y);
            int i5 = -1;
            if (i4 > 0) {
                int i6 = c1305w.f4741a - 1;
                int i7 = 0;
                while (true) {
                    if (i7 > i6) {
                        i5 = -(i7 + 1);
                        break;
                    }
                    int i8 = (i7 + i6) >>> 1;
                    int i9 = ((int[]) c1305w.f4742b)[i8];
                    if (i9 < iIdentityHashCode) {
                        i7 = i8 + 1;
                    } else if (i9 > iIdentityHashCode) {
                        i6 = i8 - 1;
                    } else {
                        C0718e1 c0718e1 = ((C0718e1[]) c1305w.f4743c)[i8];
                        if (interfaceC1307y == (c0718e1 != null ? c0718e1.get() : null)) {
                            i5 = i8;
                            break;
                        }
                        int i10 = i8 - 1;
                        while (true) {
                            if (-1 >= i10 || ((int[]) c1305w.f4742b)[i10] != iIdentityHashCode) {
                                i8++;
                                int i11 = c1305w.f4741a;
                                while (true) {
                                    if (i8 >= i11) {
                                        i5 = -(c1305w.f4741a + 1);
                                        break;
                                    }
                                    if (((int[]) c1305w.f4742b)[i8] != iIdentityHashCode) {
                                        i5 = -(i8 + 1);
                                        break;
                                    }
                                    C0718e1 c0718e2 = ((C0718e1[]) c1305w.f4743c)[i8];
                                    if ((c0718e2 != null ? c0718e2.get() : null) == interfaceC1307y) {
                                        i5 = i8;
                                        break;
                                    }
                                    i8++;
                                }
                            } else {
                                C0718e1 c0718e3 = ((C0718e1[]) c1305w.f4743c)[i10];
                                if ((c0718e3 != null ? c0718e3.get() : null) == interfaceC1307y) {
                                    i5 = i10;
                                    break;
                                }
                                i10--;
                            }
                        }
                    }
                }
                if (i5 >= 0) {
                    return;
                }
            }
            int i12 = -(i5 + 1);
            C0718e1[] c0718e1Arr = (C0718e1[]) c1305w.f4743c;
            int length = c0718e1Arr.length;
            if (i4 == length) {
                int i13 = length * 2;
                C0718e1[] c0718e1Arr2 = new C0718e1[i13];
                int[] iArr = new int[i13];
                int i14 = i12 + 1;
                AbstractC2348k.m4533o0(c0718e1Arr, c0718e1Arr2, i14, i12, i4);
                AbstractC2348k.m4535q0((C0718e1[]) c1305w.f4743c, c0718e1Arr2, 0, i12, 6);
                AbstractC2348k.m4532n0(i14, i12, i4, (int[]) c1305w.f4742b, iArr);
                AbstractC2348k.m4534p0(0, i12, 6, (int[]) c1305w.f4742b, iArr);
                c1305w.f4743c = c0718e1Arr2;
                c1305w.f4742b = iArr;
            } else {
                int i15 = i12 + 1;
                AbstractC2348k.m4533o0(c0718e1Arr, c0718e1Arr, i15, i12, i4);
                int[] iArr2 = (int[]) c1305w.f4742b;
                AbstractC2348k.m4532n0(i15, i12, i4, iArr2, iArr2);
            }
            ((C0718e1[]) c1305w.f4743c)[i12] = new C0718e1(interfaceC1307y);
            ((int[]) c1305w.f4742b)[i12] = iIdentityHashCode;
            c1305w.f4741a++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m2319r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: renamed from: s */
    public static final AbstractC1278A m2320s(AbstractC1278A abstractC1278A, int i4, C1295m c1295m) {
        AbstractC1278A abstractC1278A2 = null;
        while (abstractC1278A != null) {
            int i5 = abstractC1278A.f4639a;
            if (i5 != 0 && i5 <= i4 && !c1295m.m2299d(i5) && (abstractC1278A2 == null || abstractC1278A2.f4639a < abstractC1278A.f4639a)) {
                abstractC1278A2 = abstractC1278A;
            }
            abstractC1278A = abstractC1278A.f4640b;
        }
        if (abstractC1278A2 != null) {
            return abstractC1278A2;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC1278A m2321t(AbstractC1278A abstractC1278A, InterfaceC1307y interfaceC1307y) {
        AbstractC1278A abstractC1278AM2320s;
        AbstractC1290h abstractC1290hM2312k = m2312k();
        InterfaceC3204c interfaceC3204cMo2270f = abstractC1290hM2312k.mo2270f();
        if (interfaceC3204cMo2270f != null) {
            interfaceC3204cMo2270f.mo64h(interfaceC1307y);
        }
        AbstractC1278A abstractC1278AM2320s2 = m2320s(abstractC1278A, abstractC1290hM2312k.mo2268d(), abstractC1290hM2312k.mo2269e());
        if (abstractC1278AM2320s2 != null) {
            return abstractC1278AM2320s2;
        }
        synchronized (f4705b) {
            AbstractC1290h abstractC1290hM2312k2 = m2312k();
            AbstractC1278A abstractC1278AMo1290b = interfaceC1307y.mo1290b();
            AbstractC3284h.m5896c(abstractC1278AMo1290b, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            abstractC1278AM2320s = m2320s(abstractC1278AMo1290b, abstractC1290hM2312k2.mo2268d(), abstractC1290hM2312k2.mo2269e());
            if (abstractC1278AM2320s == null) {
                m2319r();
                throw null;
            }
        }
        return abstractC1278AM2320s;
    }

    /* JADX INFO: renamed from: u */
    public static final void m2322u(int i4) {
        int i5;
        C1293k c1293k = f4708e;
        int i6 = ((int[]) c1293k.f4687e)[i4];
        c1293k.m2296c(i6, c1293k.f4683a - 1);
        c1293k.f4683a--;
        int[] iArr = (int[]) c1293k.f4685c;
        int i7 = iArr[i6];
        int i8 = i6;
        while (i8 > 0) {
            int i9 = ((i8 + 1) >> 1) - 1;
            if (iArr[i9] <= i7) {
                break;
            }
            c1293k.m2296c(i9, i8);
            i8 = i9;
        }
        int[] iArr2 = (int[]) c1293k.f4685c;
        int i10 = c1293k.f4683a >> 1;
        while (i6 < i10) {
            int i11 = (i6 + 1) << 1;
            int i12 = i11 - 1;
            if (i11 < c1293k.f4683a && (i5 = iArr2[i11]) < iArr2[i12]) {
                if (i5 >= iArr2[i6]) {
                    break;
                }
                c1293k.m2296c(i11, i6);
                i6 = i11;
            } else {
                if (iArr2[i12] >= iArr2[i6]) {
                    break;
                }
                c1293k.m2296c(i12, i6);
                i6 = i12;
            }
        }
        ((int[]) c1293k.f4687e)[i4] = c1293k.f4684b;
        c1293k.f4684b = i4;
    }

    /* JADX INFO: renamed from: v */
    public static final Object m2323v(AbstractC1290h abstractC1290h, InterfaceC3204c interfaceC3204c) {
        Object objMo64h = interfaceC3204c.mo64h(f4706c.m2298c(abstractC1290h.mo2268d()));
        synchronized (f4705b) {
            int i4 = f4707d;
            f4707d = i4 + 1;
            C1295m c1295mM2298c = f4706c.m2298c(abstractC1290h.mo2268d());
            f4706c = c1295mM2298c;
            f4712i.set(new C1285c(i4, c1295mM2298c));
            abstractC1290h.mo2267c();
            f4706c = f4706c.m2301g(i4);
        }
        return objMo64h;
    }

    /* JADX INFO: renamed from: w */
    public static final AbstractC1278A m2324w(AbstractC1278A abstractC1278A, InterfaceC1307y interfaceC1307y, AbstractC1290h abstractC1290h) {
        AbstractC1278A abstractC1278AM2320s;
        if (abstractC1290h.mo2271g()) {
            abstractC1290h.mo2277n(interfaceC1307y);
        }
        int iMo2268d = abstractC1290h.mo2268d();
        AbstractC1278A abstractC1278AM2320s2 = m2320s(abstractC1278A, iMo2268d, abstractC1290h.mo2269e());
        if (abstractC1278AM2320s2 == null) {
            m2319r();
            throw null;
        }
        if (abstractC1278AM2320s2.f4639a == abstractC1290h.mo2268d()) {
            return abstractC1278AM2320s2;
        }
        synchronized (f4705b) {
            abstractC1278AM2320s = m2320s(interfaceC1307y.mo1290b(), iMo2268d, abstractC1290h.mo2269e());
            if (abstractC1278AM2320s == null) {
                m2319r();
                throw null;
            }
            if (abstractC1278AM2320s.f4639a != iMo2268d) {
                AbstractC1278A abstractC1278AM2314m = m2314m(abstractC1278AM2320s, interfaceC1307y);
                abstractC1278AM2314m.mo1286a(abstractC1278AM2320s);
                abstractC1278AM2314m.f4639a = abstractC1290h.mo2268d();
                abstractC1278AM2320s = abstractC1278AM2314m;
            }
        }
        if (abstractC1278AM2320s2.f4639a != 1) {
            abstractC1290h.mo2277n(interfaceC1307y);
        }
        return abstractC1278AM2320s;
    }
}
