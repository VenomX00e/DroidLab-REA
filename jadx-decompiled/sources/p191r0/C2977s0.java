package p191r0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import p011C0.C0058e;
import p068O1.C1122A;
import p105Y1.C1485d;
import p107Z.C1505b;
import p107Z.C1506c;
import p112a0.AbstractC1545D;
import p112a0.AbstractC1561e;
import p112a0.AbstractC1570n;
import p112a0.C1549H;
import p112a0.C1555N;
import p112a0.C1572p;
import p112a0.InterfaceC1546E;
import p112a0.InterfaceC1571o;
import p127d0.C2003b;
import p186q0.InterfaceC2770e0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: r0.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2977s0 implements InterfaceC2770e0 {

    /* JADX INFO: renamed from: i */
    public final C2974r f10257i;

    /* JADX INFO: renamed from: j */
    public InterfaceC3206e f10258j;

    /* JADX INFO: renamed from: k */
    public InterfaceC3202a f10259k;

    /* JADX INFO: renamed from: l */
    public boolean f10260l;

    /* JADX INFO: renamed from: n */
    public boolean f10262n;

    /* JADX INFO: renamed from: o */
    public boolean f10263o;

    /* JADX INFO: renamed from: p */
    public C1122A f10264p;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2945c0 f10268t;

    /* JADX INFO: renamed from: u */
    public int f10269u;

    /* JADX INFO: renamed from: m */
    public final C2969o0 f10261m = new C2969o0();

    /* JADX INFO: renamed from: q */
    public final C2963l0 f10265q = new C2963l0(C2938Y.f10054l);

    /* JADX INFO: renamed from: r */
    public final C1572p f10266r = new C1572p();

    /* JADX INFO: renamed from: s */
    public long f10267s = C1555N.f5372b;

    public C2977s0(C2974r c2974r, InterfaceC3206e interfaceC3206e, InterfaceC3202a interfaceC3202a) {
        this.f10257i = c2974r;
        this.f10258j = interfaceC3206e;
        this.f10259k = interfaceC3202a;
        InterfaceC2945c0 c2973q0 = Build.VERSION.SDK_INT >= 29 ? new C2973q0() : new C2971p0(c2974r);
        c2973q0.mo5607G();
        c2973q0.mo5632v(false);
        this.f10268t = c2973q0;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: a */
    public final long mo5411a(long j4, boolean z4) {
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        C2963l0 c2963l0 = this.f10265q;
        if (!z4) {
            return AbstractC1570n.m2969j(c2963l0.m5643b(interfaceC2945c0), j4);
        }
        float[] fArrM5642a = c2963l0.m5642a(interfaceC2945c0);
        if (fArrM5642a != null) {
            return AbstractC1570n.m2969j(fArrM5642a, j4);
        }
        return 9187343241974906880L;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: b */
    public final void mo5412b(long j4) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        float fM2866b = C1555N.m2866b(this.f10267s) * i4;
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        interfaceC2945c0.mo5631u(fM2866b);
        interfaceC2945c0.mo5601A(C1555N.m2867c(this.f10267s) * i5);
        if (interfaceC2945c0.mo5633w(interfaceC2945c0.mo5630t(), interfaceC2945c0.mo5629s(), interfaceC2945c0.mo5630t() + i4, interfaceC2945c0.mo5629s() + i5)) {
            interfaceC2945c0.mo5622l(this.f10261m.m5647b());
            if (!this.f10260l && !this.f10262n) {
                this.f10257i.invalidate();
                m5682j(true);
            }
            this.f10265q.m5644c();
        }
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: c */
    public final void mo5413c(InterfaceC3206e interfaceC3206e, InterfaceC3202a interfaceC3202a) {
        m5682j(false);
        this.f10262n = false;
        this.f10263o = false;
        int i4 = C1555N.f5373c;
        this.f10267s = C1555N.f5372b;
        this.f10258j = interfaceC3206e;
        this.f10259k = interfaceC3202a;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: d */
    public final void mo5414d(C1549H c1549h) {
        InterfaceC3202a interfaceC3202a;
        C1485d c1485d = AbstractC1570n.f5392a;
        int i4 = c1549h.f5340i | this.f10269u;
        int i5 = i4 & 4096;
        if (i5 != 0) {
            this.f10267s = c1549h.f5348q;
        }
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        boolean zMo5603C = interfaceC2945c0.mo5603C();
        C2969o0 c2969o0 = this.f10261m;
        boolean z4 = false;
        boolean z5 = zMo5603C && c2969o0.f10162g;
        if ((i4 & 1) != 0) {
            interfaceC2945c0.mo5615e(c1549h.f5341j);
        }
        if ((i4 & 2) != 0) {
            interfaceC2945c0.mo5619i(c1549h.f5342k);
        }
        if ((i4 & 4) != 0) {
            interfaceC2945c0.mo5612b(c1549h.f5343l);
        }
        if ((i4 & 8) != 0) {
            interfaceC2945c0.mo5617g();
        }
        if ((i4 & 16) != 0) {
            interfaceC2945c0.mo5613c();
        }
        if ((i4 & 32) != 0) {
            interfaceC2945c0.mo5634x();
        }
        if ((i4 & 64) != 0) {
            interfaceC2945c0.mo5636z(AbstractC1570n.m2977r(c1549h.f5344m));
        }
        if ((i4 & 128) != 0) {
            interfaceC2945c0.mo5606F(AbstractC1570n.m2977r(c1549h.f5345n));
        }
        if ((i4 & 1024) != 0) {
            interfaceC2945c0.mo5618h();
        }
        if ((i4 & 256) != 0) {
            interfaceC2945c0.mo5623m(c1549h.f5346o);
        }
        if ((i4 & 512) != 0) {
            interfaceC2945c0.mo5614d();
        }
        if ((i4 & 2048) != 0) {
            interfaceC2945c0.mo5620j(c1549h.f5347p);
        }
        if (i5 != 0) {
            interfaceC2945c0.mo5631u(C1555N.m2866b(this.f10267s) * interfaceC2945c0.getWidth());
            interfaceC2945c0.mo5601A(C1555N.m2867c(this.f10267s) * interfaceC2945c0.getHeight());
        }
        boolean z6 = c1549h.f5350s && c1549h.f5349r != c1485d;
        if ((i4 & 24576) != 0) {
            interfaceC2945c0.mo5605E(z6);
            interfaceC2945c0.mo5632v(c1549h.f5350s && c1549h.f5349r == c1485d);
        }
        if ((131072 & i4) != 0) {
            interfaceC2945c0.mo5627q();
        }
        if ((32768 & i4) != 0) {
            interfaceC2945c0.mo5635y();
        }
        boolean zM5648c = this.f10261m.m5648c(c1549h.f5354w, c1549h.f5343l, z6, c1549h.f5351t);
        if (c2969o0.f10161f) {
            interfaceC2945c0.mo5622l(c2969o0.m5647b());
        }
        if (z6 && c2969o0.f10162g) {
            z4 = true;
        }
        C2974r c2974r = this.f10257i;
        if (z5 == z4 && (!z4 || !zM5648c)) {
            C2935W0.f10051a.m5586a(c2974r);
        } else if (!this.f10260l && !this.f10262n) {
            c2974r.invalidate();
            m5682j(true);
        }
        if (!this.f10263o && interfaceC2945c0.mo5610J() > 0.0f && (interfaceC3202a = this.f10259k) != null) {
            interfaceC3202a.mo135a();
        }
        if ((i4 & 7963) != 0) {
            this.f10265q.m5644c();
        }
        this.f10269u = c1549h.f5340i;
    }

    @Override // p186q0.InterfaceC2770e0
    public final void destroy() {
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        if (interfaceC2945c0.mo5621k()) {
            interfaceC2945c0.mo5616f();
        }
        this.f10258j = null;
        this.f10259k = null;
        this.f10262n = true;
        m5682j(false);
        C2974r c2974r = this.f10257i;
        c2974r.f10194G = true;
        c2974r.m5661C(this);
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: e */
    public final void mo5415e(long j4) {
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        int iMo5630t = interfaceC2945c0.mo5630t();
        int iMo5629s = interfaceC2945c0.mo5629s();
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        if (iMo5630t == i4 && iMo5629s == i5) {
            return;
        }
        if (iMo5630t != i4) {
            interfaceC2945c0.mo5624n(i4 - iMo5630t);
        }
        if (iMo5629s != i5) {
            interfaceC2945c0.mo5604D(i5 - iMo5629s);
        }
        C2935W0.f10051a.m5586a(this.f10257i);
        this.f10265q.m5644c();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: f */
    public final void mo5416f() {
        InterfaceC1546E interfaceC1546E;
        boolean z4 = this.f10260l;
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        if (z4 || !interfaceC2945c0.mo5621k()) {
            if (interfaceC2945c0.mo5603C()) {
                C2969o0 c2969o0 = this.f10261m;
                if (c2969o0.f10162g) {
                    c2969o0.m5649d();
                    interfaceC1546E = c2969o0.f10160e;
                } else {
                    interfaceC1546E = null;
                }
            } else {
                interfaceC1546E = null;
            }
            InterfaceC3206e interfaceC3206e = this.f10258j;
            if (interfaceC3206e != null) {
                interfaceC2945c0.mo5609I(this.f10266r, interfaceC1546E, new C0058e(23, interfaceC3206e));
            }
            m5682j(false);
        }
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: g */
    public final boolean mo5417g(long j4) {
        AbstractC1545D abstractC1545D;
        float fM2722d = C1506c.m2722d(j4);
        float fM2723e = C1506c.m2723e(j4);
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        if (interfaceC2945c0.mo5626p()) {
            if (0.0f > fM2722d || fM2722d >= interfaceC2945c0.getWidth() || 0.0f > fM2723e || fM2723e >= interfaceC2945c0.getHeight()) {
                return false;
            }
        } else if (interfaceC2945c0.mo5603C()) {
            C2969o0 c2969o0 = this.f10261m;
            if (c2969o0.f10168m && (abstractC1545D = c2969o0.f10158c) != null) {
                return AbstractC2905H.m5572n(abstractC1545D, C1506c.m2722d(j4), C1506c.m2723e(j4));
            }
            return true;
        }
        return true;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: h */
    public final void mo5418h(C1505b c1505b, boolean z4) {
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        C2963l0 c2963l0 = this.f10265q;
        if (!z4) {
            AbstractC1570n.m2970k(c2963l0.m5643b(interfaceC2945c0), c1505b);
            return;
        }
        float[] fArrM5642a = c2963l0.m5642a(interfaceC2945c0);
        if (fArrM5642a != null) {
            AbstractC1570n.m2970k(fArrM5642a, c1505b);
            return;
        }
        c1505b.f5250a = 0.0f;
        c1505b.f5251b = 0.0f;
        c1505b.f5252c = 0.0f;
        c1505b.f5253d = 0.0f;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: i */
    public final void mo5419i(InterfaceC1571o interfaceC1571o, C2003b c2003b) {
        Canvas canvasM2948a = AbstractC1561e.m2948a(interfaceC1571o);
        boolean zIsHardwareAccelerated = canvasM2948a.isHardwareAccelerated();
        InterfaceC2945c0 interfaceC2945c0 = this.f10268t;
        if (zIsHardwareAccelerated) {
            mo5416f();
            boolean z4 = interfaceC2945c0.mo5610J() > 0.0f;
            this.f10263o = z4;
            if (z4) {
                interfaceC1571o.mo2946r();
            }
            interfaceC2945c0.mo5628r(canvasM2948a);
            if (this.f10263o) {
                interfaceC1571o.mo2941m();
                return;
            }
            return;
        }
        float fMo5630t = interfaceC2945c0.mo5630t();
        float fMo5629s = interfaceC2945c0.mo5629s();
        float fMo5602B = interfaceC2945c0.mo5602B();
        float fMo5625o = interfaceC2945c0.mo5625o();
        if (interfaceC2945c0.mo5611a() < 1.0f) {
            C1122A c1122aM2963c = this.f10264p;
            if (c1122aM2963c == null) {
                c1122aM2963c = AbstractC1570n.m2963c();
                this.f10264p = c1122aM2963c;
            }
            c1122aM2963c.m2006c(interfaceC2945c0.mo5611a());
            canvasM2948a.saveLayer(fMo5630t, fMo5629s, fMo5602B, fMo5625o, (Paint) c1122aM2963c.f4139b);
        } else {
            interfaceC1571o.mo2940l();
        }
        interfaceC1571o.mo2938j(fMo5630t, fMo5629s);
        interfaceC1571o.mo2945q(this.f10265q.m5643b(interfaceC2945c0));
        if (interfaceC2945c0.mo5603C() || interfaceC2945c0.mo5626p()) {
            this.f10261m.m5646a(interfaceC1571o);
        }
        InterfaceC3206e interfaceC3206e = this.f10258j;
        if (interfaceC3206e != null) {
            interfaceC3206e.mo63f(interfaceC1571o, null);
        }
        interfaceC1571o.mo2939k();
        m5682j(false);
    }

    @Override // p186q0.InterfaceC2770e0
    public final void invalidate() {
        if (this.f10260l || this.f10262n) {
            return;
        }
        this.f10257i.invalidate();
        m5682j(true);
    }

    /* JADX INFO: renamed from: j */
    public final void m5682j(boolean z4) {
        if (z4 != this.f10260l) {
            this.f10260l = z4;
            this.f10257i.m5675u(this, z4);
        }
    }
}
