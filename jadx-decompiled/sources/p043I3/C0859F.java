package p043I3;

import java.util.Arrays;
import p002A1.C0017c;
import p029F3.C0586e;
import p029F3.C0590g;
import p038H3.EnumC0768a;
import p048J3.AbstractC0939b;
import p048J3.AbstractC0940c;
import p048J3.AbstractC0941d;
import p048J3.C0947j;
import p048J3.InterfaceC0954q;
import p053K3.C1000t;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I3.F */
/* JADX INFO: loaded from: classes.dex */
public class C0859F extends AbstractC0939b implements InterfaceC0879g, InterfaceC0880h, InterfaceC0954q {

    /* JADX INFO: renamed from: m */
    public final int f3385m;

    /* JADX INFO: renamed from: n */
    public final int f3386n;

    /* JADX INFO: renamed from: o */
    public final EnumC0768a f3387o;

    /* JADX INFO: renamed from: p */
    public Object[] f3388p;

    /* JADX INFO: renamed from: q */
    public long f3389q;

    /* JADX INFO: renamed from: r */
    public long f3390r;

    /* JADX INFO: renamed from: s */
    public int f3391s;

    /* JADX INFO: renamed from: t */
    public int f3392t;

    public C0859F(int i4, int i5, EnumC0768a enumC0768a) {
        this.f3385m = i4;
        this.f3386n = i5;
        this.f3387o = enumC0768a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0082 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0078, B:35:0x0082, B:39:0x0095, B:42:0x009c, B:43:0x00a0, B:44:0x00a1, B:22:0x0049), top: B:53:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0095 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0078, B:35:0x0082, B:39:0x0095, B:42:0x009c, B:43:0x00a0, B:44:0x00a1, B:22:0x0049), top: B:53:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [I3.h] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [J3.b] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [I3.F] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [I3.h] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [J3.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [I3.H] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [I3.H] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00af -> B:16:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:35:0x0082
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public static void m1643h(p043I3.C0859F r8, p043I3.InterfaceC0880h r9, p171m3.InterfaceC2542c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof p043I3.C0858E
            if (r0 == 0) goto L13
            r0 = r10
            I3.E r0 = (p043I3.C0858E) r0
            int r1 = r0.f3384r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3384r = r1
            goto L18
        L13:
            I3.E r0 = new I3.E
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f3382p
            int r1 = r0.f3384r
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L5c
            r8 = 1
            if (r1 == r8) goto L4d
            if (r1 == r3) goto L41
            if (r1 != r2) goto L39
            F3.W r8 = r0.f3381o
            I3.H r9 = r0.f3380n
            I3.h r1 = r0.f3379m
            I3.F r4 = r0.f3378l
            p226y3.AbstractC3457a.m6026U(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L75
        L36:
            r8 = move-exception
            goto Lb5
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            F3.W r8 = r0.f3381o
            I3.H r9 = r0.f3380n
            I3.h r1 = r0.f3379m
            I3.F r4 = r0.f3378l
            p226y3.AbstractC3457a.m6026U(r10)     // Catch: java.lang.Throwable -> L36
            goto L78
        L4d:
            I3.H r9 = r0.f3380n
            I3.h r8 = r0.f3379m
            I3.F r1 = r0.f3378l
            p226y3.AbstractC3457a.m6026U(r10)     // Catch: java.lang.Throwable -> L59
            r10 = r8
            r8 = r1
            goto L68
        L59:
            r8 = move-exception
            r4 = r1
            goto Lb5
        L5c:
            p226y3.AbstractC3457a.m6026U(r10)
            J3.d r10 = r8.m1756a()
            I3.H r10 = (p043I3.C0861H) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L68:
            m3.h r1 = r0.f9069j     // Catch: java.lang.Throwable -> Lb2
            p216w3.AbstractC3284h.m5895b(r1)     // Catch: java.lang.Throwable -> Lb2
            F3.s r4 = p029F3.C0614s.f2590j     // Catch: java.lang.Throwable -> Lb2
            m3.f r1 = r1.mo1163s(r4)     // Catch: java.lang.Throwable -> Lb2
            F3.W r1 = (p029F3.InterfaceC0574W) r1     // Catch: java.lang.Throwable -> Lb2
        L75:
            r4 = r8
            r8 = r1
            r1 = r10
        L78:
            java.lang.Object r10 = r4.m1656t(r9)     // Catch: java.lang.Throwable -> L36
            K3.t r5 = p043I3.AbstractC0860G.f3393a     // Catch: java.lang.Throwable -> L36
            n3.a r6 = p175n3.EnumC2577a.f8847i
            if (r10 != r5) goto L93
            r0.f3378l = r4     // Catch: java.lang.Throwable -> L36
            r0.f3379m = r1     // Catch: java.lang.Throwable -> L36
            r0.f3380n = r9     // Catch: java.lang.Throwable -> L36
            r0.f3381o = r8     // Catch: java.lang.Throwable -> L36
            r0.f3384r = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r4.m1646f(r9, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L78
            goto Lb1
        L93:
            if (r8 == 0) goto La1
            boolean r5 = r8.mo1113b()     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L9c
            goto La1
        L9c:
            java.util.concurrent.CancellationException r8 = r8.mo1117n()     // Catch: java.lang.Throwable -> L36
            throw r8     // Catch: java.lang.Throwable -> L36
        La1:
            r0.f3378l = r4     // Catch: java.lang.Throwable -> L36
            r0.f3379m = r1     // Catch: java.lang.Throwable -> L36
            r0.f3380n = r9     // Catch: java.lang.Throwable -> L36
            r0.f3381o = r8     // Catch: java.lang.Throwable -> L36
            r0.f3384r = r2     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.mo1227i(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L32
        Lb1:
            return
        Lb2:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lb5:
            r4.m1757d(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p043I3.C0859F.m1643h(I3.F, I3.h, m3.c):void");
    }

    @Override // p048J3.AbstractC0939b
    /* JADX INFO: renamed from: b */
    public final AbstractC0941d mo1644b() {
        C0861H c0861h = new C0861H();
        c0861h.f3396a = -1L;
        return c0861h;
    }

    @Override // p048J3.AbstractC0939b
    /* JADX INFO: renamed from: c */
    public final AbstractC0941d[] mo1645c() {
        return new C0861H[2];
    }

    /* JADX INFO: renamed from: f */
    public final Object m1646f(C0861H c0861h, C0858E c0858e) {
        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(c0858e));
        c0590g.m1181r();
        synchronized (this) {
            try {
                if (m1655s(c0861h) < 0) {
                    c0861h.f3397b = c0590g;
                } else {
                    c0590g.resumeWith(C2246m.f7694a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objM1180q = c0590g.m1180q();
        return objM1180q == EnumC2577a.f8847i ? objM1180q : C2246m.f7694a;
    }

    /* JADX INFO: renamed from: g */
    public final void m1647g() {
        if (this.f3386n != 0 || this.f3392t > 1) {
            Object[] objArr = this.f3388p;
            AbstractC3284h.m5895b(objArr);
            while (this.f3392t > 0) {
                long jM1651n = m1651n();
                int i4 = this.f3391s;
                int i5 = this.f3392t;
                if (objArr[((int) ((jM1651n + ((long) (i4 + i5))) - 1)) & (objArr.length - 1)] != AbstractC0860G.f3393a) {
                    return;
                }
                this.f3392t = i5 - 1;
                AbstractC0860G.m1661c(objArr, m1651n() + ((long) (this.f3391s + this.f3392t)), null);
            }
        }
    }

    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) throws Throwable {
        Throwable th;
        InterfaceC2542c[] interfaceC2542cArrM1650m;
        C0857D c0857d;
        if (m1653p(obj)) {
            return C2246m.f7694a;
        }
        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(interfaceC2542c));
        c0590g.m1181r();
        InterfaceC2542c[] interfaceC2542cArrM1650m2 = AbstractC0940c.f3659a;
        synchronized (this) {
            try {
                if (m1654r(obj)) {
                    try {
                        c0590g.resumeWith(C2246m.f7694a);
                        interfaceC2542cArrM1650m = m1650m(interfaceC2542cArrM1650m2);
                        c0857d = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        C0857D c0857d2 = new C0857D(this, m1651n() + ((long) (this.f3391s + this.f3392t)), obj, c0590g);
                        m1649l(c0857d2);
                        this.f3392t++;
                        if (this.f3386n == 0) {
                            interfaceC2542cArrM1650m2 = m1650m(interfaceC2542cArrM1650m2);
                        }
                        interfaceC2542cArrM1650m = interfaceC2542cArrM1650m2;
                        c0857d = c0857d2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (c0857d != null) {
                    c0590g.m1184u(new C0586e(2, c0857d));
                }
                for (InterfaceC2542c interfaceC2542c2 : interfaceC2542cArrM1650m) {
                    if (interfaceC2542c2 != null) {
                        interfaceC2542c2.resumeWith(C2246m.f7694a);
                    }
                }
                Object objM1180q = c0590g.m1180q();
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM1180q != enumC2577a) {
                    objM1180q = C2246m.f7694a;
                }
                return objM1180q == enumC2577a ? objM1180q : C2246m.f7694a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // p048J3.InterfaceC0954q
    /* JADX INFO: renamed from: j */
    public final InterfaceC0879g mo1642j(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        return ((i4 == 0 || i4 == -3) && enumC0768a == EnumC0768a.f3119i) ? this : new C0947j(this, interfaceC2547h, i4, enumC0768a);
    }

    /* JADX INFO: renamed from: k */
    public final void m1648k() {
        AbstractC0941d[] abstractC0941dArr;
        Object[] objArr = this.f3388p;
        AbstractC3284h.m5895b(objArr);
        AbstractC0860G.m1661c(objArr, m1651n(), null);
        this.f3391s--;
        long jM1651n = m1651n() + 1;
        if (this.f3389q < jM1651n) {
            this.f3389q = jM1651n;
        }
        if (this.f3390r < jM1651n) {
            if (this.f3656j != 0 && (abstractC0941dArr = this.f3655i) != null) {
                for (AbstractC0941d abstractC0941d : abstractC0941dArr) {
                    if (abstractC0941d != null) {
                        C0861H c0861h = (C0861H) abstractC0941d;
                        long j4 = c0861h.f3396a;
                        if (j4 >= 0 && j4 < jM1651n) {
                            c0861h.f3396a = jM1651n;
                        }
                    }
                }
            }
            this.f3390r = jM1651n;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1649l(Object obj) {
        int i4 = this.f3391s + this.f3392t;
        Object[] objArrM1652o = this.f3388p;
        if (objArrM1652o == null) {
            objArrM1652o = m1652o(null, 0, 2);
        } else if (i4 >= objArrM1652o.length) {
            objArrM1652o = m1652o(objArrM1652o, i4, objArrM1652o.length * 2);
        }
        AbstractC0860G.m1661c(objArrM1652o, m1651n() + ((long) i4), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [m3.c[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: m */
    public final InterfaceC2542c[] m1650m(InterfaceC2542c[] interfaceC2542cArr) {
        AbstractC0941d[] abstractC0941dArr;
        C0861H c0861h;
        C0590g c0590g;
        int length = interfaceC2542cArr.length;
        if (this.f3656j != 0 && (abstractC0941dArr = this.f3655i) != null) {
            int length2 = abstractC0941dArr.length;
            int i4 = 0;
            interfaceC2542cArr = interfaceC2542cArr;
            while (i4 < length2) {
                AbstractC0941d abstractC0941d = abstractC0941dArr[i4];
                if (abstractC0941d != null && (c0590g = (c0861h = (C0861H) abstractC0941d).f3397b) != null && m1655s(c0861h) >= 0) {
                    int length3 = interfaceC2542cArr.length;
                    interfaceC2542cArr = interfaceC2542cArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) interfaceC2542cArr, Math.max(2, interfaceC2542cArr.length * 2));
                        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(...)");
                        interfaceC2542cArr = objArrCopyOf;
                    }
                    ((InterfaceC2542c[]) interfaceC2542cArr)[length] = c0590g;
                    c0861h.f3397b = null;
                    length++;
                }
                i4++;
                interfaceC2542cArr = interfaceC2542cArr;
            }
        }
        return (InterfaceC2542c[]) interfaceC2542cArr;
    }

    /* JADX INFO: renamed from: n */
    public final long m1651n() {
        return Math.min(this.f3390r, this.f3389q);
    }

    /* JADX INFO: renamed from: o */
    public final Object[] m1652o(Object[] objArr, int i4, int i5) {
        if (i5 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i5];
        this.f3388p = objArr2;
        if (objArr != null) {
            long jM1651n = m1651n();
            for (int i6 = 0; i6 < i4; i6++) {
                long j4 = ((long) i6) + jM1651n;
                AbstractC0860G.m1661c(objArr2, j4, objArr[((int) j4) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m1653p(Object obj) {
        int i4;
        boolean z4;
        InterfaceC2542c[] interfaceC2542cArrM1650m = AbstractC0940c.f3659a;
        synchronized (this) {
            if (m1654r(obj)) {
                interfaceC2542cArrM1650m = m1650m(interfaceC2542cArrM1650m);
                z4 = true;
            } else {
                z4 = false;
            }
        }
        for (InterfaceC2542c interfaceC2542c : interfaceC2542cArrM1650m) {
            if (interfaceC2542c != null) {
                interfaceC2542c.resumeWith(C2246m.f7694a);
            }
        }
        return z4;
    }

    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public final Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) throws Throwable {
        m1643h(this, interfaceC0880h, interfaceC2542c);
        return EnumC2577a.f8847i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX INFO: renamed from: r */
    public final boolean m1654r(Object obj) {
        int i4;
        long jM1651n;
        long j4;
        int i5 = this.f3656j;
        int i6 = this.f3385m;
        if (i5 != 0) {
            int i7 = this.f3391s;
            int i8 = this.f3386n;
            if (i7 < i8 || this.f3390r > this.f3389q) {
                m1649l(obj);
                i4 = this.f3391s + 1;
                this.f3391s = i4;
                if (i4 > i8) {
                    m1648k();
                }
                jM1651n = m1651n() + ((long) this.f3391s);
                j4 = this.f3389q;
                if (((int) (jM1651n - j4)) > i6) {
                    m1657u(1 + j4, this.f3390r, m1651n() + ((long) this.f3391s), m1651n() + ((long) this.f3391s) + ((long) this.f3392t));
                }
            } else {
                int iOrdinal = this.f3387o.ordinal();
                if (iOrdinal == 0) {
                    return false;
                }
                if (iOrdinal == 1) {
                    m1649l(obj);
                    i4 = this.f3391s + 1;
                    this.f3391s = i4;
                    if (i4 > i8) {
                        m1648k();
                    }
                    jM1651n = m1651n() + ((long) this.f3391s);
                    j4 = this.f3389q;
                    if (((int) (jM1651n - j4)) > i6) {
                        m1657u(1 + j4, this.f3390r, m1651n() + ((long) this.f3391s), m1651n() + ((long) this.f3391s) + ((long) this.f3392t));
                    }
                } else if (iOrdinal != 2) {
                    throw new C0017c();
                }
            }
        } else if (i6 != 0) {
            m1649l(obj);
            int i9 = this.f3391s + 1;
            this.f3391s = i9;
            if (i9 > i6) {
                m1648k();
            }
            this.f3390r = m1651n() + ((long) this.f3391s);
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final long m1655s(C0861H c0861h) {
        long j4 = c0861h.f3396a;
        if (j4 < m1651n() + ((long) this.f3391s)) {
            return j4;
        }
        if (this.f3386n <= 0 && j4 <= m1651n() && this.f3392t != 0) {
            return j4;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: t */
    public final Object m1656t(C0861H c0861h) {
        Object obj;
        InterfaceC2542c[] interfaceC2542cArrM1658v = AbstractC0940c.f3659a;
        synchronized (this) {
            try {
                long jM1655s = m1655s(c0861h);
                if (jM1655s < 0) {
                    obj = AbstractC0860G.f3393a;
                } else {
                    long j4 = c0861h.f3396a;
                    Object[] objArr = this.f3388p;
                    AbstractC3284h.m5895b(objArr);
                    Object obj2 = objArr[((int) jM1655s) & (objArr.length - 1)];
                    if (obj2 instanceof C0857D) {
                        obj2 = ((C0857D) obj2).f3376k;
                    }
                    c0861h.f3396a = jM1655s + 1;
                    Object obj3 = obj2;
                    interfaceC2542cArrM1658v = m1658v(j4);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC2542c interfaceC2542c : interfaceC2542cArrM1658v) {
            if (interfaceC2542c != null) {
                interfaceC2542c.resumeWith(C2246m.f7694a);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: u */
    public final void m1657u(long j4, long j5, long j6, long j7) {
        long jMin = Math.min(j5, j4);
        for (long jM1651n = m1651n(); jM1651n < jMin; jM1651n++) {
            Object[] objArr = this.f3388p;
            AbstractC3284h.m5895b(objArr);
            AbstractC0860G.m1661c(objArr, jM1651n, null);
        }
        this.f3389q = j4;
        this.f3390r = j5;
        this.f3391s = (int) (j6 - jMin);
        this.f3392t = (int) (j7 - j6);
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC2542c[] m1658v(long j4) {
        long j5;
        long j6;
        InterfaceC2542c[] interfaceC2542cArr;
        InterfaceC2542c[] interfaceC2542cArr2;
        AbstractC0941d[] abstractC0941dArr;
        C1000t c1000t = AbstractC0860G.f3393a;
        InterfaceC2542c[] interfaceC2542cArr3 = AbstractC0940c.f3659a;
        if (j4 <= this.f3390r) {
            long jM1651n = m1651n();
            long j7 = ((long) this.f3391s) + jM1651n;
            int i4 = this.f3386n;
            if (i4 == 0 && this.f3392t > 0) {
                j7++;
            }
            int i5 = 0;
            if (this.f3656j != 0 && (abstractC0941dArr = this.f3655i) != null) {
                for (AbstractC0941d abstractC0941d : abstractC0941dArr) {
                    if (abstractC0941d != null) {
                        long j8 = ((C0861H) abstractC0941d).f3396a;
                        if (j8 >= 0 && j8 < j7) {
                            j7 = j8;
                        }
                    }
                }
            }
            if (j7 > this.f3390r) {
                long jM1651n2 = m1651n() + ((long) this.f3391s);
                int iMin = this.f3656j > 0 ? Math.min(this.f3392t, i4 - ((int) (jM1651n2 - j7))) : this.f3392t;
                long j9 = ((long) this.f3392t) + jM1651n2;
                if (iMin > 0) {
                    j6 = 1;
                    Object[] objArr = this.f3388p;
                    AbstractC3284h.m5895b(objArr);
                    InterfaceC2542c[] interfaceC2542cArr4 = new InterfaceC2542c[iMin];
                    long j10 = jM1651n2;
                    while (true) {
                        if (jM1651n2 >= j9) {
                            interfaceC2542cArr2 = interfaceC2542cArr4;
                            j5 = j7;
                            break;
                        }
                        interfaceC2542cArr2 = interfaceC2542cArr4;
                        Object obj = objArr[(objArr.length - 1) & ((int) jM1651n2)];
                        if (obj != c1000t) {
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            C0857D c0857d = (C0857D) obj;
                            int i6 = i5 + 1;
                            j5 = j7;
                            interfaceC2542cArr2[i5] = c0857d.f3377l;
                            AbstractC0860G.m1661c(objArr, jM1651n2, c1000t);
                            AbstractC0860G.m1661c(objArr, j10, c0857d.f3376k);
                            j10++;
                            if (i6 >= iMin) {
                                break;
                            }
                            i5 = i6;
                        } else {
                            j5 = j7;
                        }
                        jM1651n2++;
                        interfaceC2542cArr4 = interfaceC2542cArr2;
                        j7 = j5;
                    }
                    jM1651n2 = j10;
                    interfaceC2542cArr = interfaceC2542cArr2;
                } else {
                    j5 = j7;
                    j6 = 1;
                    interfaceC2542cArr = interfaceC2542cArr3;
                }
                int i7 = (int) (jM1651n2 - jM1651n);
                long j11 = this.f3656j == 0 ? jM1651n2 : j5;
                long jMax = Math.max(this.f3389q, jM1651n2 - ((long) Math.min(this.f3385m, i7)));
                if (i4 == 0 && jMax < j9) {
                    Object[] objArr2 = this.f3388p;
                    AbstractC3284h.m5895b(objArr2);
                    if (AbstractC3284h.m5894a(objArr2[((int) jMax) & (objArr2.length - 1)], c1000t)) {
                        jM1651n2 += j6;
                        jMax += j6;
                    }
                }
                m1657u(jMax, j11, jM1651n2, j9);
                m1647g();
                return interfaceC2542cArr.length == 0 ? interfaceC2542cArr : m1650m(interfaceC2542cArr);
            }
        }
        return interfaceC2542cArr3;
    }
}
