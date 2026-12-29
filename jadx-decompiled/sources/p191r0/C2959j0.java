package p191r0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import p008B2.C0039g;
import p011C0.C0058e;
import p045J0.C0907c;
import p045J0.C0911g;
import p045J0.C0913i;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p068O1.C1122A;
import p090T2.C1395b;
import p107Z.AbstractC1504a;
import p107Z.C1505b;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1508e;
import p111a.AbstractC1541a;
import p112a0.AbstractC1545D;
import p112a0.AbstractC1561e;
import p112a0.AbstractC1570n;
import p112a0.C1542A;
import p112a0.C1543B;
import p112a0.C1544C;
import p112a0.C1549H;
import p112a0.C1555N;
import p112a0.C1565i;
import p112a0.C1574r;
import p112a0.InterfaceC1546E;
import p112a0.InterfaceC1571o;
import p112a0.InterfaceC1579w;
import p123c0.C1848b;
import p127d0.C2003b;
import p127d0.InterfaceC2005d;
import p176o.AbstractC2589H;
import p176o.C2585D;
import p183p2.AbstractC2686a;
import p186q0.InterfaceC2770e0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2959j0 implements InterfaceC2770e0 {

    /* JADX INFO: renamed from: i */
    public C2003b f10118i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC1579w f10119j;

    /* JADX INFO: renamed from: k */
    public final C2974r f10120k;

    /* JADX INFO: renamed from: l */
    public InterfaceC3206e f10121l;

    /* JADX INFO: renamed from: m */
    public InterfaceC3202a f10122m;

    /* JADX INFO: renamed from: o */
    public boolean f10124o;

    /* JADX INFO: renamed from: q */
    public float[] f10126q;

    /* JADX INFO: renamed from: r */
    public boolean f10127r;

    /* JADX INFO: renamed from: v */
    public int f10131v;

    /* JADX INFO: renamed from: x */
    public AbstractC1545D f10133x;

    /* JADX INFO: renamed from: y */
    public C1565i f10134y;

    /* JADX INFO: renamed from: z */
    public C1122A f10135z;

    /* JADX INFO: renamed from: n */
    public long f10123n = AbstractC3457a.m6040e(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: p */
    public final float[] f10125p = AbstractC1570n.m2967h();

    /* JADX INFO: renamed from: s */
    public InterfaceC0906b f10128s = new C0907c(1.0f, 1.0f);

    /* JADX INFO: renamed from: t */
    public EnumC0914j f10129t = EnumC0914j.f3546i;

    /* JADX INFO: renamed from: u */
    public final C1848b f10130u = new C1848b();

    /* JADX INFO: renamed from: w */
    public long f10132w = C1555N.f5372b;

    /* JADX INFO: renamed from: A */
    public final C0058e f10117A = new C0058e(22, this);

    public C2959j0(C2003b c2003b, InterfaceC1579w interfaceC1579w, C2974r c2974r, InterfaceC3206e interfaceC3206e, InterfaceC3202a interfaceC3202a) {
        this.f10118i = c2003b;
        this.f10119j = interfaceC1579w;
        this.f10120k = c2974r;
        this.f10121l = interfaceC3206e;
        this.f10122m = interfaceC3202a;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: a */
    public final long mo5411a(long j4, boolean z4) {
        if (!z4) {
            return AbstractC1570n.m2969j(m5640j(), j4);
        }
        float[] fArrM5640j = m5640j();
        float[] fArrM2967h = this.f10126q;
        if (fArrM2967h == null) {
            fArrM2967h = AbstractC1570n.m2967h();
            this.f10126q = fArrM2967h;
        }
        if (!AbstractC2905H.m5570l(fArrM5640j, fArrM2967h)) {
            fArrM2967h = null;
        }
        if (fArrM2967h != null) {
            return AbstractC1570n.m2969j(fArrM2967h, j4);
        }
        return 9187343241974906880L;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: b */
    public final void mo5412b(long j4) {
        if (C0913i.m1718a(j4, this.f10123n)) {
            return;
        }
        this.f10123n = j4;
        if (this.f10127r || this.f10124o) {
            return;
        }
        C2974r c2974r = this.f10120k;
        c2974r.invalidate();
        if (true != this.f10127r) {
            this.f10127r = true;
            c2974r.m5675u(this, true);
        }
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: c */
    public final void mo5413c(InterfaceC3206e interfaceC3206e, InterfaceC3202a interfaceC3202a) {
        InterfaceC1579w interfaceC1579w = this.f10119j;
        if (interfaceC1579w == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.f10118i.f6929q) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.f10118i = interfaceC1579w.mo120t();
        this.f10124o = false;
        this.f10121l = interfaceC3206e;
        this.f10122m = interfaceC3202a;
        this.f10132w = C1555N.f5372b;
        this.f10123n = AbstractC3457a.m6040e(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f10133x = null;
        this.f10131v = 0;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: d */
    public final void mo5414d(C1549H c1549h) {
        InterfaceC3202a interfaceC3202a;
        int i4 = c1549h.f5340i | this.f10131v;
        this.f10129t = c1549h.f5353v;
        this.f10128s = c1549h.f5352u;
        int i5 = i4 & 4096;
        if (i5 != 0) {
            this.f10132w = c1549h.f5348q;
        }
        if ((i4 & 1) != 0) {
            C2003b c2003b = this.f10118i;
            float f = c1549h.f5341j;
            InterfaceC2005d interfaceC2005d = c2003b.f6913a;
            if (interfaceC2005d.mo4206o() != f) {
                interfaceC2005d.mo4196e(f);
            }
        }
        if ((i4 & 2) != 0) {
            C2003b c2003b2 = this.f10118i;
            float f4 = c1549h.f5342k;
            InterfaceC2005d interfaceC2005d2 = c2003b2.f6913a;
            if (interfaceC2005d2.mo4187G() != f4) {
                interfaceC2005d2.mo4200i(f4);
            }
        }
        if ((i4 & 4) != 0) {
            C2003b c2003b3 = this.f10118i;
            float f5 = c1549h.f5343l;
            InterfaceC2005d interfaceC2005d3 = c2003b3.f6913a;
            if (interfaceC2005d3.mo4192a() != f5) {
                interfaceC2005d3.mo4193b(f5);
            }
        }
        if ((i4 & 8) != 0) {
            InterfaceC2005d interfaceC2005d4 = this.f10118i.f6913a;
            if (interfaceC2005d4.mo4213v() != 0.0f) {
                interfaceC2005d4.mo4198g();
            }
        }
        if ((i4 & 16) != 0) {
            InterfaceC2005d interfaceC2005d5 = this.f10118i.f6913a;
            if (interfaceC2005d5.mo4207p() != 0.0f) {
                interfaceC2005d5.mo4194c();
            }
        }
        boolean z4 = true;
        if ((i4 & 32) != 0) {
            C2003b c2003b4 = this.f10118i;
            InterfaceC2005d interfaceC2005d6 = c2003b4.f6913a;
            if (interfaceC2005d6.mo4185E() != 0.0f) {
                interfaceC2005d6.mo4211t();
                interfaceC2005d6.mo4214w(interfaceC2005d6.mo4205n());
                c2003b4.f6918f = true;
                c2003b4.m4175a();
            }
        }
        if ((i4 & 64) != 0) {
            C2003b c2003b5 = this.f10118i;
            long j4 = c1549h.f5344m;
            InterfaceC2005d interfaceC2005d7 = c2003b5.f6913a;
            if (!C1574r.m2987c(j4, interfaceC2005d7.mo4191K())) {
                interfaceC2005d7.mo4209r(j4);
            }
        }
        if ((i4 & 128) != 0) {
            C2003b c2003b6 = this.f10118i;
            long j5 = c1549h.f5345n;
            InterfaceC2005d interfaceC2005d8 = c2003b6.f6913a;
            if (!C1574r.m2987c(j5, interfaceC2005d8.mo4208q())) {
                interfaceC2005d8.mo4181A(j5);
            }
        }
        if ((i4 & 1024) != 0) {
            InterfaceC2005d interfaceC2005d9 = this.f10118i.f6913a;
            if (interfaceC2005d9.mo4188H() != 0.0f) {
                interfaceC2005d9.mo4199h();
            }
        }
        if ((i4 & 256) != 0) {
            C2003b c2003b7 = this.f10118i;
            float f6 = c1549h.f5346o;
            InterfaceC2005d interfaceC2005d10 = c2003b7.f6913a;
            if (interfaceC2005d10.mo4216y() != f6) {
                interfaceC2005d10.mo4204m(f6);
            }
        }
        if ((i4 & 512) != 0) {
            InterfaceC2005d interfaceC2005d11 = this.f10118i.f6913a;
            if (interfaceC2005d11.mo4183C() != 0.0f) {
                interfaceC2005d11.mo4195d();
            }
        }
        if ((i4 & 2048) != 0) {
            C2003b c2003b8 = this.f10118i;
            float f7 = c1549h.f5347p;
            InterfaceC2005d interfaceC2005d12 = c2003b8.f6913a;
            if (interfaceC2005d12.mo4210s() != f7) {
                interfaceC2005d12.mo4201j(f7);
            }
        }
        if (i5 != 0) {
            if (C1555N.m2865a(this.f10132w, C1555N.f5372b)) {
                C2003b c2003b9 = this.f10118i;
                if (!C1506c.m2720b(c2003b9.f6932t, 9205357640488583168L)) {
                    c2003b9.f6932t = 9205357640488583168L;
                    c2003b9.f6913a.mo4190J(9205357640488583168L);
                }
            } else {
                C2003b c2003b10 = this.f10118i;
                long jM5193e = AbstractC2686a.m5193e(C1555N.m2866b(this.f10132w) * ((int) (this.f10123n >> 32)), C1555N.m2867c(this.f10132w) * ((int) (this.f10123n & 4294967295L)));
                if (!C1506c.m2720b(c2003b10.f6932t, jM5193e)) {
                    c2003b10.f6932t = jM5193e;
                    c2003b10.f6913a.mo4190J(jM5193e);
                }
            }
        }
        if ((i4 & 16384) != 0) {
            C2003b c2003b11 = this.f10118i;
            boolean z5 = c1549h.f5350s;
            InterfaceC2005d interfaceC2005d13 = c2003b11.f6913a;
            if (interfaceC2005d13.mo4205n() != z5) {
                interfaceC2005d13.mo4214w(z5);
                c2003b11.f6918f = true;
                c2003b11.m4175a();
            }
        }
        if ((131072 & i4) != 0) {
            InterfaceC2005d interfaceC2005d14 = this.f10118i.f6913a;
        }
        if ((32768 & i4) != 0) {
            InterfaceC2005d interfaceC2005d15 = this.f10118i.f6913a;
            if (interfaceC2005d15.mo4215x() != 0) {
                interfaceC2005d15.mo4217z(0);
            }
        }
        if (AbstractC3284h.m5894a(this.f10133x, c1549h.f5354w)) {
            z4 = false;
        } else {
            AbstractC1545D abstractC1545D = c1549h.f5354w;
            this.f10133x = abstractC1545D;
            if (abstractC1545D != null) {
                C2003b c2003b12 = this.f10118i;
                if (abstractC1545D instanceof C1543B) {
                    C1507d c1507d = ((C1543B) abstractC1545D).f5334a;
                    c2003b12.m4180f(AbstractC2686a.m5193e(c1507d.f5256a, c1507d.f5257b), AbstractC1541a.m2831k(c1507d.m2731c(), c1507d.m2730b()), 0.0f);
                } else if (abstractC1545D instanceof C1542A) {
                    InterfaceC1546E interfaceC1546E = ((C1542A) abstractC1545D).f5333a;
                    c2003b12.f6922j = null;
                    c2003b12.f6920h = 9205357640488583168L;
                    c2003b12.f6919g = 0L;
                    c2003b12.f6921i = 0.0f;
                    c2003b12.f6918f = true;
                    c2003b12.f6925m = false;
                    c2003b12.f6923k = interfaceC1546E;
                    c2003b12.m4175a();
                } else if (abstractC1545D instanceof C1544C) {
                    C1544C c1544c = (C1544C) abstractC1545D;
                    C1565i c1565i = c1544c.f5336b;
                    if (c1565i != null) {
                        c2003b12.f6922j = null;
                        c2003b12.f6920h = 9205357640488583168L;
                        c2003b12.f6919g = 0L;
                        c2003b12.f6921i = 0.0f;
                        c2003b12.f6918f = true;
                        c2003b12.f6925m = false;
                        c2003b12.f6923k = c1565i;
                        c2003b12.m4175a();
                    } else {
                        C1508e c1508e = c1544c.f5335a;
                        c2003b12.m4180f(AbstractC2686a.m5193e(c1508e.f5260a, c1508e.f5261b), AbstractC1541a.m2831k(c1508e.m2735b(), c1508e.m2734a()), AbstractC1504a.m2714b(c1508e.f5267h));
                    }
                }
                if ((abstractC1545D instanceof C1542A) && Build.VERSION.SDK_INT < 33 && (interfaceC3202a = this.f10122m) != null) {
                    interfaceC3202a.mo135a();
                }
            }
        }
        this.f10131v = c1549h.f5340i;
        if (i4 != 0 || z4) {
            C2935W0.f10051a.m5586a(this.f10120k);
        }
    }

    @Override // p186q0.InterfaceC2770e0
    public final void destroy() {
        this.f10121l = null;
        this.f10122m = null;
        this.f10124o = true;
        boolean z4 = this.f10127r;
        C2974r c2974r = this.f10120k;
        if (z4) {
            this.f10127r = false;
            c2974r.m5675u(this, false);
        }
        InterfaceC1579w interfaceC1579w = this.f10119j;
        if (interfaceC1579w != null) {
            interfaceC1579w.mo109g(this.f10118i);
            c2974r.m5661C(this);
        }
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: e */
    public final void mo5415e(long j4) {
        C2003b c2003b = this.f10118i;
        if (!C0911g.m1714a(c2003b.f6930r, j4)) {
            c2003b.f6930r = j4;
            c2003b.f6913a.mo4212u(c2003b.f6931s, (int) (j4 >> 32), (int) (j4 & 4294967295L));
        }
        C2935W0.f10051a.m5586a(this.f10120k);
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: f */
    public final void mo5416f() {
        if (this.f10127r) {
            if (!C1555N.m2865a(this.f10132w, C1555N.f5372b) && !C0913i.m1718a(this.f10118i.f6931s, this.f10123n)) {
                C2003b c2003b = this.f10118i;
                long jM5193e = AbstractC2686a.m5193e(C1555N.m2866b(this.f10132w) * ((int) (this.f10123n >> 32)), C1555N.m2867c(this.f10132w) * ((int) (this.f10123n & 4294967295L)));
                if (!C1506c.m2720b(c2003b.f6932t, jM5193e)) {
                    c2003b.f6932t = jM5193e;
                    c2003b.f6913a.mo4190J(jM5193e);
                }
            }
            C2003b c2003b2 = this.f10118i;
            InterfaceC0906b interfaceC0906b = this.f10128s;
            EnumC0914j enumC0914j = this.f10129t;
            long j4 = this.f10123n;
            if (!C0913i.m1718a(c2003b2.f6931s, j4)) {
                c2003b2.f6931s = j4;
                long j5 = c2003b2.f6930r;
                c2003b2.f6913a.mo4212u(j4, (int) (j5 >> 32), (int) (4294967295L & j5));
                if (c2003b2.f6920h == 9205357640488583168L) {
                    c2003b2.f6918f = true;
                    c2003b2.m4175a();
                }
            }
            c2003b2.f6914b = interfaceC0906b;
            c2003b2.f6915c = enumC0914j;
            c2003b2.f6916d = this.f10117A;
            c2003b2.m4179e();
            if (this.f10127r) {
                this.f10127r = false;
                this.f10120k.m5675u(this, false);
            }
        }
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: g */
    public final boolean mo5417g(long j4) {
        float fM2722d = C1506c.m2722d(j4);
        float fM2723e = C1506c.m2723e(j4);
        if (this.f10118i.f6913a.mo4205n()) {
            return AbstractC2905H.m5572n(this.f10118i.m4177c(), fM2722d, fM2723e);
        }
        return true;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: h */
    public final void mo5418h(C1505b c1505b, boolean z4) {
        if (!z4) {
            AbstractC1570n.m2970k(m5640j(), c1505b);
            return;
        }
        float[] fArrM5640j = m5640j();
        float[] fArrM2967h = this.f10126q;
        if (fArrM2967h == null) {
            fArrM2967h = AbstractC1570n.m2967h();
            this.f10126q = fArrM2967h;
        }
        if (!AbstractC2905H.m5570l(fArrM5640j, fArrM2967h)) {
            fArrM2967h = null;
        }
        if (fArrM2967h != null) {
            AbstractC1570n.m2970k(fArrM2967h, c1505b);
            return;
        }
        c1505b.f5250a = 0.0f;
        c1505b.f5251b = 0.0f;
        c1505b.f5252c = 0.0f;
        c1505b.f5253d = 0.0f;
    }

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
    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: i */
    public final void mo5419i(InterfaceC1571o interfaceC1571o, C2003b c2003b) {
        float f;
        boolean z4;
        float f4;
        Canvas canvasM2948a = AbstractC1561e.m2948a(interfaceC1571o);
        if (!canvasM2948a.isHardwareAccelerated()) {
            C2003b c2003b2 = this.f10118i;
            long j4 = c2003b2.f6930r;
            float f5 = (int) (j4 >> 32);
            float f6 = (int) (j4 & 4294967295L);
            long j5 = this.f10123n;
            float f7 = ((int) (j5 >> 32)) + f5;
            float f8 = ((int) (j5 & 4294967295L)) + f6;
            if (c2003b2.f6913a.mo4192a() < 1.0f) {
                C1122A c1122aM2963c = this.f10135z;
                if (c1122aM2963c == null) {
                    c1122aM2963c = AbstractC1570n.m2963c();
                    this.f10135z = c1122aM2963c;
                }
                c1122aM2963c.m2006c(this.f10118i.f6913a.mo4192a());
                Paint paint = (Paint) c1122aM2963c.f4139b;
                f = f5;
                canvasM2948a.saveLayer(f, f6, f7, f8, paint);
            } else {
                f = f5;
                interfaceC1571o.mo2940l();
            }
            interfaceC1571o.mo2938j(f, f6);
            interfaceC1571o.mo2945q(m5640j());
            if (this.f10118i.f6913a.mo4205n() && this.f10118i.f6913a.mo4205n()) {
                AbstractC1545D abstractC1545DM4177c = this.f10118i.m4177c();
                if (abstractC1545DM4177c instanceof C1543B) {
                    InterfaceC1571o.m2983g(interfaceC1571o, ((C1543B) abstractC1545DM4177c).f5334a);
                } else if (abstractC1545DM4177c instanceof C1544C) {
                    C1565i c1565iM2964d = this.f10134y;
                    if (c1565iM2964d == null) {
                        c1565iM2964d = AbstractC1570n.m2964d();
                        this.f10134y = c1565iM2964d;
                    }
                    c1565iM2964d.m2956h();
                    InterfaceC1546E.m2856b(c1565iM2964d, ((C1544C) abstractC1545DM4177c).f5335a);
                    interfaceC1571o.mo2935f(c1565iM2964d);
                } else if (abstractC1545DM4177c instanceof C1542A) {
                    interfaceC1571o.mo2935f(((C1542A) abstractC1545DM4177c).f5333a);
                }
            }
            InterfaceC3206e interfaceC3206e = this.f10121l;
            if (interfaceC3206e != null) {
                interfaceC3206e.mo63f(interfaceC1571o, null);
            }
            interfaceC1571o.mo2939k();
            return;
        }
        mo5416f();
        this.f10118i.f6913a.mo4185E();
        C1848b c1848b = this.f10130u;
        C0039g c0039g = c1848b.f6422j;
        C0039g c0039g2 = c1848b.f6422j;
        c0039g.m98Q(interfaceC1571o);
        c0039g.f99k = c2003b;
        C2003b c2003b3 = this.f10118i;
        InterfaceC1571o interfaceC1571oM87E = c0039g2.m87E();
        C2003b c2003b4 = (C2003b) c0039g2.f99k;
        InterfaceC2005d interfaceC2005d = c2003b3.f6913a;
        if (c2003b3.f6929q) {
            return;
        }
        if (!interfaceC2005d.mo4202k()) {
            try {
                c2003b3.m4179e();
            } catch (Throwable unused) {
            }
        }
        c2003b3.m4175a();
        boolean z5 = interfaceC2005d.mo4185E() > 0.0f;
        if (z5) {
            interfaceC1571oM87E.mo2946r();
        }
        Canvas canvasM2948a2 = AbstractC1561e.m2948a(interfaceC1571oM87E);
        boolean zIsHardwareAccelerated = canvasM2948a2.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            canvasM2948a2.save();
            long j6 = c2003b3.f6930r;
            float f9 = (int) (j6 >> 32);
            float f10 = (int) (j6 & 4294967295L);
            long j7 = c2003b3.f6931s;
            float f11 = ((int) (j7 >> 32)) + f9;
            float f12 = f10 + ((int) (j7 & 4294967295L));
            float fMo4192a = interfaceC2005d.mo4192a();
            int iMo4189I = interfaceC2005d.mo4189I();
            if (fMo4192a < 1.0f || iMo4189I != 3 || interfaceC2005d.mo4215x() == 1) {
                C1122A c1122aM2963c2 = c2003b3.f6926n;
                if (c1122aM2963c2 == null) {
                    c1122aM2963c2 = AbstractC1570n.m2963c();
                    c2003b3.f6926n = c1122aM2963c2;
                }
                c1122aM2963c2.m2006c(fMo4192a);
                c1122aM2963c2.m2007d(iMo4189I);
                c1122aM2963c2.m2009f(null);
                canvasM2948a2 = canvasM2948a2;
                f4 = f9;
                canvasM2948a2.saveLayer(f4, f10, f11, f12, (Paint) c1122aM2963c2.f4139b);
            } else {
                canvasM2948a2.save();
                canvasM2948a2 = canvasM2948a2;
                f4 = f9;
            }
            canvasM2948a2.translate(f4, f10);
            canvasM2948a2.concat(interfaceC2005d.mo4182B());
        }
        boolean z6 = c2003b3.f6925m || (!zIsHardwareAccelerated && interfaceC2005d.mo4205n());
        if (z6) {
            interfaceC1571oM87E.mo2940l();
            AbstractC1545D abstractC1545DM4177c2 = c2003b3.m4177c();
            if (abstractC1545DM4177c2 instanceof C1543B) {
                InterfaceC1571o.m2983g(interfaceC1571oM87E, abstractC1545DM4177c2.mo2854a());
            } else if (abstractC1545DM4177c2 instanceof C1544C) {
                C1565i c1565iM2964d2 = c2003b3.f6924l;
                if (c1565iM2964d2 != null) {
                    c1565iM2964d2.f5384a.rewind();
                } else {
                    c1565iM2964d2 = AbstractC1570n.m2964d();
                    c2003b3.f6924l = c1565iM2964d2;
                }
                InterfaceC1546E.m2856b(c1565iM2964d2, ((C1544C) abstractC1545DM4177c2).f5335a);
                interfaceC1571oM87E.mo2935f(c1565iM2964d2);
            } else if (abstractC1545DM4177c2 instanceof C1542A) {
                interfaceC1571oM87E.mo2935f(((C1542A) abstractC1545DM4177c2).f5333a);
            }
        }
        if (c2003b4 != null) {
            C1395b c1395b = c2003b4.f6928p;
            if (!c1395b.f4990a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            C2585D c2585d = (C2585D) c1395b.f4993d;
            if (c2585d != null) {
                c2585d.m4985a(c2003b3);
            } else if (((C2003b) c1395b.f4991b) != null) {
                int i4 = AbstractC2589H.f8885a;
                C2585D c2585d2 = new C2585D();
                C2003b c2003b5 = (C2003b) c1395b.f4991b;
                AbstractC3284h.m5895b(c2003b5);
                c2585d2.m4985a(c2003b5);
                c2585d2.m4985a(c2003b3);
                c1395b.f4993d = c2585d2;
                c1395b.f4991b = null;
            } else {
                c1395b.f4991b = c2003b3;
            }
            C2585D c2585d3 = (C2585D) c1395b.f4994e;
            if (c2585d3 != null) {
                z4 = !c2585d3.m4994j(c2003b3);
            } else if (((C2003b) c1395b.f4992c) != c2003b3) {
                z4 = true;
            } else {
                c1395b.f4992c = null;
                z4 = false;
            }
            if (z4) {
                c2003b3.f6927o++;
            }
        }
        interfaceC2005d.mo4186F(interfaceC1571oM87E);
        if (z6) {
            interfaceC1571oM87E.mo2939k();
        }
        if (z5) {
            interfaceC1571oM87E.mo2941m();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasM2948a2.restore();
    }

    @Override // p186q0.InterfaceC2770e0
    public final void invalidate() {
        if (this.f10127r || this.f10124o) {
            return;
        }
        C2974r c2974r = this.f10120k;
        c2974r.invalidate();
        if (true != this.f10127r) {
            this.f10127r = true;
            c2974r.m5675u(this, true);
        }
    }

    /* JADX INFO: renamed from: j */
    public final float[] m5640j() {
        C2003b c2003b = this.f10118i;
        long j4 = c2003b.f6932t;
        InterfaceC2005d interfaceC2005d = c2003b.f6913a;
        long jM2802H = AbstractC2686a.m5177G(j4) ? AbstractC1541a.m2802H(AbstractC3457a.m6027V(this.f10123n)) : c2003b.f6932t;
        float[] fArr = this.f10125p;
        AbstractC1570n.m2971l(fArr);
        float[] fArrM2967h = AbstractC1570n.m2967h();
        AbstractC1570n.m2980u(fArrM2967h, -C1506c.m2722d(jM2802H), -C1506c.m2723e(jM2802H));
        AbstractC1570n.m2973n(fArr, fArrM2967h);
        float[] fArrM2967h2 = AbstractC1570n.m2967h();
        AbstractC1570n.m2980u(fArrM2967h2, interfaceC2005d.mo4213v(), interfaceC2005d.mo4207p());
        double dMo4216y = (((double) interfaceC2005d.mo4216y()) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(dMo4216y);
        float fSin = (float) Math.sin(dMo4216y);
        float f = fArrM2967h2[1];
        float f4 = fArrM2967h2[2];
        float f5 = fArrM2967h2[5];
        float f6 = fArrM2967h2[6];
        float f7 = fArrM2967h2[9];
        float f8 = fArrM2967h2[10];
        float f9 = fArrM2967h2[13];
        float f10 = fArrM2967h2[14];
        fArrM2967h2[1] = (f * fCos) - (f4 * fSin);
        fArrM2967h2[2] = (f4 * fCos) + (f * fSin);
        fArrM2967h2[5] = (f5 * fCos) - (f6 * fSin);
        fArrM2967h2[6] = (f6 * fCos) + (f5 * fSin);
        fArrM2967h2[9] = (f7 * fCos) - (f8 * fSin);
        fArrM2967h2[10] = (f8 * fCos) + (f7 * fSin);
        fArrM2967h2[13] = (f9 * fCos) - (f10 * fSin);
        fArrM2967h2[14] = (f10 * fCos) + (f9 * fSin);
        double dMo4183C = (((double) interfaceC2005d.mo4183C()) * 3.141592653589793d) / 180.0d;
        float fCos2 = (float) Math.cos(dMo4183C);
        float fSin2 = (float) Math.sin(dMo4183C);
        float f11 = fArrM2967h2[0];
        float f12 = fArrM2967h2[2];
        float f13 = fArrM2967h2[4];
        float f14 = fArrM2967h2[6];
        float f15 = fArrM2967h2[8];
        float f16 = fArrM2967h2[10];
        float f17 = (f16 * fSin2) + (f15 * fCos2);
        float f18 = (f16 * fCos2) + ((-f15) * fSin2);
        float f19 = fArrM2967h2[12];
        float f20 = fArrM2967h2[14];
        fArrM2967h2[0] = (f12 * fSin2) + (f11 * fCos2);
        fArrM2967h2[2] = (f12 * fCos2) + ((-f11) * fSin2);
        fArrM2967h2[4] = (f14 * fSin2) + (f13 * fCos2);
        fArrM2967h2[6] = (f14 * fCos2) + ((-f13) * fSin2);
        fArrM2967h2[8] = f17;
        fArrM2967h2[10] = f18;
        fArrM2967h2[12] = (f20 * fSin2) + (f19 * fCos2);
        fArrM2967h2[14] = (f20 * fCos2) + ((-f19) * fSin2);
        double dMo4188H = (((double) interfaceC2005d.mo4188H()) * 3.141592653589793d) / 180.0d;
        float fCos3 = (float) Math.cos(dMo4188H);
        float fSin3 = (float) Math.sin(dMo4188H);
        float f21 = fArrM2967h2[0];
        float f22 = fArrM2967h2[4];
        float f23 = (fSin3 * f22) + (fCos3 * f21);
        float f24 = -fSin3;
        float f25 = (f22 * fCos3) + (f21 * f24);
        float f26 = fArrM2967h2[1];
        float f27 = fArrM2967h2[5];
        float f28 = (fSin3 * f27) + (fCos3 * f26);
        float f29 = (f27 * fCos3) + (f26 * f24);
        float f30 = fArrM2967h2[2];
        float f31 = fArrM2967h2[6];
        float f32 = (fSin3 * f31) + (fCos3 * f30);
        float f33 = fArrM2967h2[3];
        float f34 = fArrM2967h2[7];
        fArrM2967h2[0] = f23;
        fArrM2967h2[1] = f28;
        fArrM2967h2[2] = f32;
        fArrM2967h2[3] = (fSin3 * f34) + (fCos3 * f33);
        fArrM2967h2[4] = f25;
        fArrM2967h2[5] = f29;
        fArrM2967h2[6] = (f31 * fCos3) + (f30 * f24);
        fArrM2967h2[7] = (fCos3 * f34) + (f24 * f33);
        float fMo4206o = interfaceC2005d.mo4206o();
        float fMo4187G = interfaceC2005d.mo4187G();
        fArrM2967h2[0] = fArrM2967h2[0] * fMo4206o;
        fArrM2967h2[1] = fArrM2967h2[1] * fMo4206o;
        fArrM2967h2[2] = fArrM2967h2[2] * fMo4206o;
        fArrM2967h2[3] = fArrM2967h2[3] * fMo4206o;
        fArrM2967h2[4] = fArrM2967h2[4] * fMo4187G;
        fArrM2967h2[5] = fArrM2967h2[5] * fMo4187G;
        fArrM2967h2[6] = fArrM2967h2[6] * fMo4187G;
        fArrM2967h2[7] = fArrM2967h2[7] * fMo4187G;
        fArrM2967h2[8] = fArrM2967h2[8] * 1.0f;
        fArrM2967h2[9] = fArrM2967h2[9] * 1.0f;
        fArrM2967h2[10] = fArrM2967h2[10] * 1.0f;
        fArrM2967h2[11] = fArrM2967h2[11] * 1.0f;
        AbstractC1570n.m2973n(fArr, fArrM2967h2);
        float[] fArrM2967h3 = AbstractC1570n.m2967h();
        AbstractC1570n.m2980u(fArrM2967h3, C1506c.m2722d(jM2802H), C1506c.m2723e(jM2802H));
        AbstractC1570n.m2973n(fArr, fArrM2967h3);
        return fArr;
    }
}
