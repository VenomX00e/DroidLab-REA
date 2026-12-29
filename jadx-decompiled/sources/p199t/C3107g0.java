package p199t;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.AbstractC1653a;
import p008B2.C0039g;
import p011C0.C0058e;
import p014C3.InterfaceC0144e;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p033G2.C0641j;
import p035H.C0654A0;
import p038H3.C0770c;
import p045J0.InterfaceC0906b;
import p103Y.C1475q;
import p103Y.InterfaceC1467i;
import p103Y.InterfaceC1470l;
import p107Z.C1506c;
import p110Z2.C1522a;
import p149i0.C2158a;
import p149i0.InterfaceC2160c;
import p152i3.C2246m;
import p154j0.C2315f;
import p158k0.AbstractC2399r;
import p158k0.C2388g;
import p158k0.C2394m;
import p158k0.C2396o;
import p158k0.C2403v;
import p158k0.EnumC2389h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2779j;
import p186q0.InterfaceC2764b0;
import p186q0.InterfaceC2775h;
import p186q0.InterfaceC2782k0;
import p186q0.InterfaceC2786m0;
import p190r.C2887w;
import p195s.C3018L;
import p195s.InterfaceC3035b0;
import p207v.C3176a;
import p207v.C3182g;
import p213w0.AbstractC3247h;
import p213w0.AbstractC3258s;
import p213w0.C3240a;
import p213w0.C3248i;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p222y.C3359d;
import p226y3.AbstractC3457a;
import p227z.C3463f;

/* JADX INFO: renamed from: t.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3107g0 extends AbstractC2779j implements InterfaceC2764b0, InterfaceC1470l, InterfaceC2160c, InterfaceC2786m0, InterfaceC2782k0, InterfaceC2775h {

    /* JADX INFO: renamed from: A */
    public C3182g f10638A;

    /* JADX INFO: renamed from: B */
    public C0770c f10639B;

    /* JADX INFO: renamed from: C */
    public C3176a f10640C;

    /* JADX INFO: renamed from: D */
    public boolean f10641D;

    /* JADX INFO: renamed from: E */
    public C2403v f10642E;

    /* JADX INFO: renamed from: F */
    public InterfaceC3035b0 f10643F;

    /* JADX INFO: renamed from: G */
    public InterfaceC3077I f10644G;

    /* JADX INFO: renamed from: H */
    public final C0039g f10645H;

    /* JADX INFO: renamed from: I */
    public final C3085Q f10646I;

    /* JADX INFO: renamed from: J */
    public final C1522a f10647J;

    /* JADX INFO: renamed from: K */
    public final C3121n0 f10648K;

    /* JADX INFO: renamed from: L */
    public final C0641j f10649L;

    /* JADX INFO: renamed from: M */
    public final C3114k f10650M;

    /* JADX INFO: renamed from: N */
    public C3094a f10651N;

    /* JADX INFO: renamed from: O */
    public C0654A0 f10652O;

    /* JADX INFO: renamed from: P */
    public C3105f0 f10653P;

    /* JADX INFO: renamed from: x */
    public EnumC3080L f10654x;

    /* JADX INFO: renamed from: y */
    public C3102e f10655y;

    /* JADX INFO: renamed from: z */
    public boolean f10656z;

    public C3107g0(InterfaceC3035b0 interfaceC3035b0, InterfaceC3100d interfaceC3100d, InterfaceC3077I interfaceC3077I, C3182g c3182g, C3359d c3359d, boolean z4, boolean z5) {
        C3102e c3102e = C3102e.f10625m;
        this.f10654x = EnumC3080L.f10572j;
        this.f10655y = c3102e;
        this.f10656z = z4;
        this.f10638A = c3182g;
        this.f10643F = interfaceC3035b0;
        this.f10644G = interfaceC3077I;
        C0039g c0039g = new C0039g(27);
        this.f10645H = c0039g;
        C3085Q c3085q = new C3085Q();
        c3085q.f10587v = z4;
        m5421C0(c3085q);
        this.f10646I = c3085q;
        C1522a c1522a = new C1522a(new C2887w(new C2396o(AbstractC1653a.f5771c)));
        this.f10647J = c1522a;
        InterfaceC3035b0 interfaceC3035b1 = this.f10643F;
        InterfaceC3077I interfaceC3077I2 = this.f10644G;
        C3121n0 c3121n0 = new C3121n0(c3359d, interfaceC3035b1, interfaceC3077I2 == null ? c1522a : interfaceC3077I2, z5, c0039g);
        this.f10648K = c3121n0;
        C0641j c0641j = new C0641j(c3121n0, z4);
        this.f10649L = c0641j;
        C3114k c3114k = new C3114k(c3121n0, z5, interfaceC3100d);
        m5421C0(c3114k);
        this.f10650M = c3114k;
        m5421C0(new C2315f(c0641j, c0039g));
        m5421C0(new C1475q());
        C3463f c3463f = new C3463f();
        c3463f.f11750v = c3114k;
        m5421C0(c3463f);
        C0058e c0058e = new C0058e(27, this);
        C3018L c3018l = new C3018L();
        c3018l.f10366v = c0058e;
        m5421C0(c3018l);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F0 */
    public static final Object m5754F0(C3107g0 c3107g0, AbstractC2666c abstractC2666c) throws Throwable {
        C3072D c3072d;
        if (abstractC2666c instanceof C3072D) {
            c3072d = (C3072D) abstractC2666c;
            int i4 = c3072d.f10542o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3072d.f10542o = i4 - Integer.MIN_VALUE;
            } else {
                c3072d = new C3072D(c3107g0, abstractC2666c);
            }
        } else {
            c3072d = new C3072D(c3107g0, abstractC2666c);
        }
        Object obj = c3072d.f10540m;
        int i5 = c3072d.f10542o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            if (c3107g0.f10640C != null) {
                C3182g c3182g = c3107g0.f10638A;
                if (c3182g != null) {
                    C3176a c3176a = new C3176a();
                    c3072d.f10539l = c3107g0;
                    c3072d.f10542o = 1;
                    Object objM5808a = c3182g.m5808a(c3176a, c3072d);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objM5808a == enumC2577a) {
                        return enumC2577a;
                    }
                }
            }
            c3107g0.m5758J0(0L);
            return C2246m.f7694a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c3107g0 = c3072d.f10539l;
        AbstractC3457a.m6026U(obj);
        c3107g0.f10640C = null;
        c3107g0.m5758J0(0L);
        return C2246m.f7694a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: G0 */
    public static final Object m5755G0(C3107g0 c3107g0, C3128r c3128r, AbstractC2666c abstractC2666c) {
        C3073E c3073e;
        C3182g c3182g;
        C3176a c3176a;
        C3107g0 c3107g1;
        C3176a c3176a2;
        if (abstractC2666c instanceof C3073E) {
            c3073e = (C3073E) abstractC2666c;
            int i4 = c3073e.f10548q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3073e.f10548q = i4 - Integer.MIN_VALUE;
            } else {
                c3073e = new C3073E(c3107g0, abstractC2666c);
            }
        } else {
            c3073e = new C3073E(c3107g0, abstractC2666c);
        }
        Object obj = c3073e.f10546o;
        int i5 = c3073e.f10548q;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            if (c3107g0.f10640C != null && (c3182g = c3107g0.f10638A) != null) {
                C3176a c3176a3 = new C3176a();
                c3073e.f10543l = c3107g0;
                c3073e.f10544m = c3128r;
                c3073e.f10548q = 1;
                if (c3182g.m5808a(c3176a3, c3073e) != enumC2577a) {
                }
                return enumC2577a;
            }
            c3107g0.f10640C = c3176a;
            long j4 = c3128r.f10735a;
            return C2246m.f7694a;
        }
        if (i5 == 1) {
            c3128r = c3073e.f10544m;
            c3107g0 = c3073e.f10543l;
            AbstractC3457a.m6026U(obj);
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3176a2 = c3073e.f10545n;
            c3128r = c3073e.f10544m;
            c3107g1 = c3073e.f10543l;
            AbstractC3457a.m6026U(obj);
        }
        c3176a = c3176a2;
        c3107g0 = c3107g1;
        c3107g0.f10640C = c3176a;
        long j5 = c3128r.f10735a;
        return C2246m.f7694a;
        c3176a = new C3176a();
        C3182g c3182g2 = c3107g0.f10638A;
        if (c3182g2 != null) {
            c3073e.f10543l = c3107g0;
            c3073e.f10544m = c3128r;
            c3073e.f10545n = c3176a;
            c3073e.f10548q = 2;
            if (c3182g2.m5808a(c3176a, c3073e) != enumC2577a) {
                c3107g1 = c3107g0;
                c3176a2 = c3176a;
                c3176a = c3176a2;
                c3107g0 = c3107g1;
            }
            return enumC2577a;
        }
        c3107g0.f10640C = c3176a;
        long j6 = c3128r.f10735a;
        return C2246m.f7694a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H0 */
    public static final Object m5756H0(C3107g0 c3107g0, C3130s c3130s, AbstractC2666c abstractC2666c) throws Throwable {
        C3074F c3074f;
        if (abstractC2666c instanceof C3074F) {
            c3074f = (C3074F) abstractC2666c;
            int i4 = c3074f.f10553p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3074f.f10553p = i4 - Integer.MIN_VALUE;
            } else {
                c3074f = new C3074F(c3107g0, abstractC2666c);
            }
        } else {
            c3074f = new C3074F(c3107g0, abstractC2666c);
        }
        Object obj = c3074f.f10551n;
        int i5 = c3074f.f10553p;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            if (c3107g0.f10640C != null) {
                C3182g c3182g = c3107g0.f10638A;
                if (c3182g != null) {
                    C3176a c3176a = new C3176a();
                    c3074f.f10549l = c3107g0;
                    c3074f.f10550m = c3130s;
                    c3074f.f10553p = 1;
                    Object objM5808a = c3182g.m5808a(c3176a, c3074f);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objM5808a == enumC2577a) {
                        return enumC2577a;
                    }
                }
            }
            c3107g0.m5758J0(c3130s.f10740a);
            return C2246m.f7694a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c3130s = c3074f.f10550m;
        c3107g0 = c3074f.f10549l;
        AbstractC3457a.m6026U(obj);
        c3107g0.f10640C = null;
        c3107g0.m5758J0(c3130s.f10740a);
        return C2246m.f7694a;
    }

    @Override // p186q0.InterfaceC2786m0
    /* JADX INFO: renamed from: C */
    public final void mo136C(C3248i c3248i) {
        if (this.f10656z && (this.f10652O == null || this.f10653P == null)) {
            this.f10652O = new C0654A0(12, this);
            this.f10653P = new C3105f0(this, null);
        }
        C0654A0 c0654a0 = this.f10652O;
        if (c0654a0 != null) {
            InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
            c3248i.m5836d(AbstractC3247h.f11008d, new C3240a(null, c0654a0));
        }
        C3105f0 c3105f0 = this.f10653P;
        if (c3105f0 != null) {
            InterfaceC0144e[] interfaceC0144eArr2 = AbstractC3258s.f11091a;
            c3248i.m5836d(AbstractC3247h.f11009e, c3105f0);
        }
    }

    @Override // p103Y.InterfaceC1470l
    /* JADX INFO: renamed from: G */
    public final void mo2596G(InterfaceC1467i interfaceC1467i) {
        interfaceC1467i.mo2595b(false);
    }

    @Override // p186q0.InterfaceC2764b0
    /* JADX INFO: renamed from: H */
    public final void mo2546H() {
        AbstractC2739D.m5293q(this, new C3069B(this, 2));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m5757I0() {
        if (this.f10640C != null) {
            C3182g c3182g = this.f10638A;
            if (c3182g != null) {
                c3182g.m5809b(new C3176a());
            }
            this.f10640C = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [v3.a, w3.i] */
    /* JADX INFO: renamed from: J0 */
    public final void m5758J0(long j4) {
        InterfaceC0620v interfaceC0620v = (InterfaceC0620v) ((AbstractC3285i) this.f10645H.f99k).mo135a();
        if (interfaceC0620v == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        AbstractC0624y.m1215r(interfaceC0620v, null, new C3093Z(this, j4, null), 3);
    }

    @Override // p149i0.InterfaceC2160c
    /* JADX INFO: renamed from: M */
    public final boolean mo4375M(KeyEvent keyEvent) {
        if (!this.f10656z) {
            return false;
        }
        if ((!C2158a.m4374a(AbstractC3457a.m6042f(keyEvent.getKeyCode()), C2158a.f7441l) && !C2158a.m4374a(AbstractC3457a.m6042f(keyEvent.getKeyCode()), C2158a.f7440k)) || AbstractC2686a.m5210y(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        this.f10648K.getClass();
        int i4 = (int) (this.f10650M.f10686C >> 32);
        AbstractC0624y.m1215r(m2418q0(), null, new C3097b0(this, AbstractC2686a.m5193e(C2158a.m4374a(AbstractC3457a.m6042f(keyEvent.getKeyCode()), C2158a.f7440k) ? i4 : -i4, 0.0f), null), 3);
        return true;
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: a0 */
    public final void mo4728a0() {
        C2403v c2403v = this.f10642E;
        if (c2403v != null) {
            c2403v.mo4728a0();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.List] */
    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: e0 */
    public final void mo4729e0(C2388g c2388g, EnumC2389h enumC2389h, long j4) {
        long j5;
        ?? r4 = c2388g.f8298a;
        int size = r4.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((Boolean) this.f10655y.mo64h((C2394m) r4.get(i4))).booleanValue()) {
                if (this.f10656z && this.f10642E == null) {
                    C3071C c3071c = new C3071C(this, null);
                    C2388g c2388g2 = AbstractC2399r.f8337a;
                    C2403v c2403v = new C2403v(null, null, c3071c);
                    m5421C0(c2403v);
                    this.f10642E = c2403v;
                }
                C2403v c2403v2 = this.f10642E;
                if (c2403v2 == null) {
                    break;
                }
                c2403v2.mo4729e0(c2388g, enumC2389h, j4);
                break;
            }
        }
        if (enumC2389h == EnumC2389h.f8301j && c2388g.f8299b == 6) {
            ?? r10 = c2388g.f8298a;
            int size2 = r10.size();
            for (int i5 = 0; i5 < size2; i5++) {
                if (((C2394m) r10.get(i5)).m4712b()) {
                    return;
                }
            }
            AbstractC3284h.m5895b(this.f10651N);
            InterfaceC0906b interfaceC0906b = AbstractC2739D.m5296t(this).f9335x;
            C1506c c1506c = new C1506c(0L);
            int size3 = r10.size();
            int i6 = 0;
            while (true) {
                j5 = c1506c.f5254a;
                if (i6 >= size3) {
                    break;
                }
                c1506c = new C1506c(C1506c.m2726h(j5, ((C2394m) r10.get(i6)).f8316j));
                i6++;
            }
            AbstractC0624y.m1215r(m2418q0(), null, new C3101d0(this, C1506c.m2727i(-interfaceC0906b.mo1711r(64), j5), null), 3);
            int size4 = r10.size();
            for (int i7 = 0; i7 < size4; i7++) {
                ((C2394m) r10.get(i7)).m4711a();
            }
        }
    }

    @Override // p149i0.InterfaceC2160c
    /* JADX INFO: renamed from: i */
    public final boolean mo4376i(KeyEvent keyEvent) {
        return false;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: u0 */
    public final void mo2422u0() {
        AbstractC2739D.m5293q(this, new C3069B(this, 2));
        this.f10651N = C3094a.f10608a;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: v0 */
    public final void mo2423v0() {
        this.f10641D = false;
        m5757I0();
    }
}
