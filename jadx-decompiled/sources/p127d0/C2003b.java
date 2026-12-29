package p127d0;

import android.graphics.Outline;
import android.os.Build;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p068O1.C1122A;
import p090T2.C1395b;
import p107Z.AbstractC1504a;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1508e;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1545D;
import p112a0.C1542A;
import p112a0.C1543B;
import p112a0.C1544C;
import p112a0.C1565i;
import p112a0.InterfaceC1546E;
import p123c0.AbstractC1849c;
import p176o.AbstractC2589H;
import p176o.C2585D;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: d0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2003b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2005d f6913a;

    /* JADX INFO: renamed from: e */
    public Outline f6917e;

    /* JADX INFO: renamed from: i */
    public float f6921i;

    /* JADX INFO: renamed from: j */
    public AbstractC1545D f6922j;

    /* JADX INFO: renamed from: k */
    public InterfaceC1546E f6923k;

    /* JADX INFO: renamed from: l */
    public C1565i f6924l;

    /* JADX INFO: renamed from: m */
    public boolean f6925m;

    /* JADX INFO: renamed from: n */
    public C1122A f6926n;

    /* JADX INFO: renamed from: o */
    public int f6927o;

    /* JADX INFO: renamed from: q */
    public boolean f6929q;

    /* JADX INFO: renamed from: r */
    public long f6930r;

    /* JADX INFO: renamed from: s */
    public long f6931s;

    /* JADX INFO: renamed from: t */
    public long f6932t;

    /* JADX INFO: renamed from: b */
    public InterfaceC0906b f6914b = AbstractC1849c.f6425a;

    /* JADX INFO: renamed from: c */
    public EnumC0914j f6915c = EnumC0914j.f3546i;

    /* JADX INFO: renamed from: d */
    public AbstractC3285i f6916d = C2002a.f6910k;

    /* JADX INFO: renamed from: f */
    public boolean f6918f = true;

    /* JADX INFO: renamed from: g */
    public long f6919g = 0;

    /* JADX INFO: renamed from: h */
    public long f6920h = 9205357640488583168L;

    /* JADX INFO: renamed from: p */
    public final C1395b f6928p = new C1395b();

    public C2003b(InterfaceC2005d interfaceC2005d) {
        this.f6913a = interfaceC2005d;
        interfaceC2005d.mo4214w(false);
        this.f6930r = 0L;
        this.f6931s = 0L;
        this.f6932t = 9205357640488583168L;
    }

    /* JADX INFO: renamed from: a */
    public final void m4175a() {
        if (this.f6918f) {
            InterfaceC2005d interfaceC2005d = this.f6913a;
            Outline outline = null;
            if (interfaceC2005d.mo4205n() || interfaceC2005d.mo4185E() > 0.0f) {
                InterfaceC1546E interfaceC1546E = this.f6923k;
                if (interfaceC1546E != null) {
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 > 28 || ((C1565i) interfaceC1546E).f5384a.isConvex()) {
                        outline = this.f6917e;
                        if (outline == null) {
                            outline = new Outline();
                            this.f6917e = outline;
                        }
                        if (i4 >= 30) {
                            C2011j.f6994a.m4252a(outline, interfaceC1546E);
                        } else {
                            if (!(interfaceC1546E instanceof C1565i)) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setConvexPath(((C1565i) interfaceC1546E).f5384a);
                        }
                        this.f6925m = !outline.canClip();
                    } else {
                        Outline outline2 = this.f6917e;
                        if (outline2 != null) {
                            outline2.setEmpty();
                        }
                        this.f6925m = true;
                    }
                    this.f6923k = interfaceC1546E;
                    float fMo4192a = interfaceC2005d.mo4192a();
                    if (interfaceC2005d.mo4192a() != fMo4192a) {
                        interfaceC2005d.mo4193b(fMo4192a);
                    }
                    interfaceC2005d.mo4203l(outline);
                } else {
                    Outline outline3 = this.f6917e;
                    if (outline3 == null) {
                        outline3 = new Outline();
                        this.f6917e = outline3;
                    }
                    Outline outline4 = outline3;
                    long jM6027V = AbstractC3457a.m6027V(this.f6931s);
                    long j4 = this.f6919g;
                    long j5 = this.f6920h;
                    if (j5 != 9205357640488583168L) {
                        jM6027V = j5;
                    }
                    outline4.setRoundRect(Math.round(C1506c.m2722d(j4)), Math.round(C1506c.m2723e(j4)), Math.round(C1509f.m2739d(jM6027V) + C1506c.m2722d(j4)), Math.round(C1509f.m2737b(jM6027V) + C1506c.m2723e(j4)), this.f6921i);
                    outline4.setAlpha(interfaceC2005d.mo4192a());
                    interfaceC2005d.mo4203l(outline4);
                }
            } else {
                interfaceC2005d.mo4203l(null);
            }
        }
        this.f6918f = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:14:0x0027->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:14:0x0027->B:24:0x005e], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m4176b() {
        if (this.f6929q && this.f6927o == 0) {
            C1395b c1395b = this.f6928p;
            C2003b c2003b = (C2003b) c1395b.f4991b;
            if (c2003b != null) {
                c2003b.m4178d();
                c1395b.f4991b = null;
            }
            C2585D c2585d = (C2585D) c1395b.f4993d;
            if (c2585d != null) {
                Object[] objArr = c2585d.f8878b;
                long[] jArr = c2585d.f8877a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j4 = jArr[i4];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((255 & j4) < 128) {
                                    ((C2003b) objArr[(i4 << 3) + i6]).m4178d();
                                }
                                j4 >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                c2585d.m4986b();
            }
            this.f6913a.mo4197f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1545D m4177c() {
        AbstractC1545D c1543b;
        AbstractC1545D abstractC1545D = this.f6922j;
        InterfaceC1546E interfaceC1546E = this.f6923k;
        if (abstractC1545D != null) {
            return abstractC1545D;
        }
        if (interfaceC1546E != null) {
            C1542A c1542a = new C1542A(interfaceC1546E);
            this.f6922j = c1542a;
            return c1542a;
        }
        long jM6027V = AbstractC3457a.m6027V(this.f6931s);
        long j4 = this.f6919g;
        long j5 = this.f6920h;
        if (j5 != 9205357640488583168L) {
            jM6027V = j5;
        }
        float fM2722d = C1506c.m2722d(j4);
        float fM2723e = C1506c.m2723e(j4);
        float fM2739d = C1509f.m2739d(jM6027V) + fM2722d;
        float fM2737b = C1509f.m2737b(jM6027V) + fM2723e;
        float f = this.f6921i;
        if (f > 0.0f) {
            long jM2825f = AbstractC1541a.m2825f(f, f);
            long jM2825f2 = AbstractC1541a.m2825f(AbstractC1504a.m2714b(jM2825f), AbstractC1504a.m2715c(jM2825f));
            c1543b = new C1544C(new C1508e(fM2722d, fM2723e, fM2739d, fM2737b, jM2825f2, jM2825f2, jM2825f2, jM2825f2));
        } else {
            c1543b = new C1543B(new C1507d(fM2722d, fM2723e, fM2739d, fM2737b));
        }
        this.f6922j = c1543b;
        return c1543b;
    }

    /* JADX INFO: renamed from: d */
    public final void m4178d() {
        this.f6927o--;
        m4176b();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0090 A[LOOP:0: B:20:0x0059->B:30:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[EDGE_INSN: B:34:0x0093->B:31:0x0093 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0090], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [v3.c, w3.i] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    public final void m4179e() {
        C1395b c1395b = this.f6928p;
        c1395b.f4992c = (C2003b) c1395b.f4991b;
        C2585D c2585d = (C2585D) c1395b.f4993d;
        if (c2585d != null && c2585d.m4992h()) {
            C2585D c2585d2 = (C2585D) c1395b.f4994e;
            if (c2585d2 == null) {
                int i4 = AbstractC2589H.f8885a;
                c2585d2 = new C2585D();
                c1395b.f4994e = c2585d2;
            }
            c2585d2.m4993i(c2585d);
            c2585d.m4986b();
        }
        c1395b.f4990a = true;
        this.f6913a.mo4184D(this.f6914b, this.f6915c, this, this.f6916d);
        c1395b.f4990a = false;
        C2003b c2003b = (C2003b) c1395b.f4992c;
        if (c2003b != null) {
            c2003b.m4178d();
        }
        C2585D c2585d3 = (C2585D) c1395b.f4994e;
        if (c2585d3 == null || !c2585d3.m4992h()) {
            return;
        }
        Object[] objArr = c2585d3.f8878b;
        long[] jArr = c2585d3.f8877a;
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
                            ((C2003b) objArr[(i5 << 3) + i7]).m4178d();
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        c2585d3.m4986b();
    }

    /* JADX INFO: renamed from: f */
    public final void m4180f(long j4, long j5, float f) {
        if (C1506c.m2720b(this.f6919g, j4) && C1509f.m2736a(this.f6920h, j5) && this.f6921i == f && this.f6923k == null) {
            return;
        }
        this.f6922j = null;
        this.f6923k = null;
        this.f6918f = true;
        this.f6925m = false;
        this.f6919g = j4;
        this.f6920h = j5;
        this.f6921i = f;
        m4175a();
    }
}
