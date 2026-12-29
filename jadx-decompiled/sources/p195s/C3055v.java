package p195s;

import android.view.KeyEvent;
import java.util.LinkedHashMap;
import p010C.C0051g;
import p014C3.InterfaceC0144e;
import p029F3.AbstractC0624y;
import p103Y.EnumC1474p;
import p103Y.InterfaceC1460b;
import p149i0.C2158a;
import p149i0.InterfaceC2160c;
import p152i3.C2246m;
import p158k0.AbstractC2399r;
import p158k0.C2388g;
import p158k0.C2403v;
import p158k0.EnumC2389h;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2779j;
import p186q0.InterfaceC2782k0;
import p186q0.InterfaceC2786m0;
import p186q0.InterfaceC2792p0;
import p207v.C3179d;
import p207v.C3180e;
import p207v.C3182g;
import p207v.C3183h;
import p207v.C3184i;
import p211v3.InterfaceC3202a;
import p213w0.AbstractC3247h;
import p213w0.AbstractC3258s;
import p213w0.C3240a;
import p213w0.C3248i;
import p213w0.C3255p;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.v */
/* JADX INFO: loaded from: classes.dex */
public final class C3055v extends AbstractC2779j implements InterfaceC2782k0, InterfaceC2160c, InterfaceC1460b, InterfaceC2786m0, InterfaceC2792p0 {

    /* JADX INFO: renamed from: L */
    public static final C3029X f10484L = new C3029X(1);

    /* JADX INFO: renamed from: A */
    public InterfaceC3202a f10485A;

    /* JADX INFO: renamed from: C */
    public final C3015I f10487C;

    /* JADX INFO: renamed from: D */
    public C2403v f10488D;

    /* JADX INFO: renamed from: E */
    public C3059z f10489E;

    /* JADX INFO: renamed from: F */
    public C3184i f10490F;

    /* JADX INFO: renamed from: G */
    public C3179d f10491G;

    /* JADX INFO: renamed from: I */
    public C3182g f10493I;

    /* JADX INFO: renamed from: J */
    public boolean f10494J;

    /* JADX INFO: renamed from: K */
    public final C3029X f10495K;

    /* JADX INFO: renamed from: x */
    public C3182g f10496x;

    /* JADX INFO: renamed from: y */
    public C3007A f10497y;

    /* JADX INFO: renamed from: z */
    public boolean f10498z = true;

    /* JADX INFO: renamed from: B */
    public final C3011E f10486B = new C3011E();

    /* JADX INFO: renamed from: H */
    public final LinkedHashMap f10492H = new LinkedHashMap();

    public C3055v(C3182g c3182g, C3007A c3007a, InterfaceC3202a interfaceC3202a) {
        this.f10496x = c3182g;
        this.f10497y = c3007a;
        this.f10485A = interfaceC3202a;
        this.f10487C = new C3015I(c3182g);
        C3182g c3182g2 = this.f10496x;
        this.f10493I = c3182g2;
        this.f10494J = c3182g2 == null && this.f10497y != null;
        this.f10495K = f10484L;
    }

    @Override // p186q0.InterfaceC2786m0
    /* JADX INFO: renamed from: C */
    public final void mo136C(C3248i c3248i) {
        C0051g c0051g = new C0051g(26, this);
        InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
        c3248i.m5836d(AbstractC3247h.f11006b, new C3240a(null, c0051g));
        if (this.f10498z) {
            this.f10487C.mo136C(c3248i);
        } else {
            c3248i.m5836d(C3255p.f11070i, C2246m.f7694a);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m5744F0() {
        C3182g c3182g = this.f10496x;
        LinkedHashMap linkedHashMap = this.f10492H;
        if (c3182g != null) {
            if (this.f10490F != null) {
                c3182g.m5809b(new C3183h());
            }
            if (this.f10491G != null) {
                c3182g.m5809b(new C3180e());
            }
            for (C3184i c3184i : linkedHashMap.values()) {
                c3182g.m5809b(new C3183h());
            }
        }
        this.f10490F = null;
        this.f10491G = null;
        linkedHashMap.clear();
    }

    /* JADX INFO: renamed from: G0 */
    public final void m5745G0() {
        if (this.f10489E == null && this.f10497y != null) {
            if (this.f10496x == null) {
                this.f10496x = new C3182g();
            }
            this.f10487C.m5723F0(this.f10496x);
            C3182g c3182g = this.f10496x;
            AbstractC3284h.m5895b(c3182g);
            C3059z c3059z = new C3059z(c3182g);
            m5421C0(c3059z);
            this.f10489E = c3059z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    @Override // p149i0.InterfaceC2160c
    /* JADX INFO: renamed from: M */
    public final boolean mo4375M(KeyEvent keyEvent) {
        int iM6042f;
        C3184i c3184i;
        int iM6042f2;
        m5745G0();
        boolean z4 = this.f10498z;
        LinkedHashMap linkedHashMap = this.f10492H;
        if (z4) {
            int i4 = AbstractC3056w.f10500b;
            if (AbstractC2686a.m5210y(keyEvent) == 2 && ((iM6042f2 = (int) (AbstractC3457a.m6042f(keyEvent.getKeyCode()) >> 32)) == 23 || iM6042f2 == 66 || iM6042f2 == 160)) {
                if (!linkedHashMap.containsKey(new C2158a(AbstractC3457a.m6042f(keyEvent.getKeyCode())))) {
                    C3184i c3184i2 = new C3184i();
                    linkedHashMap.put(new C2158a(AbstractC3457a.m6042f(keyEvent.getKeyCode())), c3184i2);
                    if (this.f10496x != null) {
                        AbstractC0624y.m1215r(m2418q0(), null, new C3038e(this, c3184i2, null), 3);
                    }
                    return true;
                }
            } else if (this.f10498z) {
                int i5 = AbstractC3056w.f10500b;
                if (AbstractC2686a.m5210y(keyEvent) == 1) {
                    iM6042f = (int) (AbstractC3457a.m6042f(keyEvent.getKeyCode()) >> 32);
                    if (iM6042f == 23 && iM6042f != 66 && iM6042f != 160) {
                        return false;
                    }
                    c3184i = (C3184i) linkedHashMap.remove(new C2158a(AbstractC3457a.m6042f(keyEvent.getKeyCode())));
                    if (c3184i != null && this.f10496x != null) {
                        AbstractC0624y.m1215r(m2418q0(), null, new C3039f(this, c3184i, null), 3);
                    }
                    this.f10485A.mo135a();
                    return true;
                }
            }
        } else if (this.f10498z) {
            int i6 = AbstractC3056w.f10500b;
            if (AbstractC2686a.m5210y(keyEvent) == 1) {
                iM6042f = (int) (AbstractC3457a.m6042f(keyEvent.getKeyCode()) >> 32);
                if (iM6042f == 23) {
                }
                c3184i = (C3184i) linkedHashMap.remove(new C2158a(AbstractC3457a.m6042f(keyEvent.getKeyCode())));
                if (c3184i != null) {
                    AbstractC0624y.m1215r(m2418q0(), null, new C3039f(this, c3184i, null), 3);
                }
                this.f10485A.mo135a();
                return true;
            }
        }
        return false;
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: a0 */
    public final void mo4728a0() {
        C3182g c3182g = this.f10496x;
        if (c3182g != null && this.f10491G != null) {
            c3182g.m5809b(new C3180e());
        }
        this.f10491G = null;
        C2403v c2403v = this.f10488D;
        if (c2403v != null) {
            c2403v.mo4728a0();
        }
    }

    @Override // p186q0.InterfaceC2786m0
    /* JADX INFO: renamed from: c0 */
    public final boolean mo5425c0() {
        return true;
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: e0 */
    public final void mo4729e0(C2388g c2388g, EnumC2389h enumC2389h, long j4) {
        long j5 = ((j4 >> 33) << 32) | (((j4 << 32) >> 33) & 4294967295L);
        AbstractC2686a.m5193e((int) (j5 >> 32), (int) (j5 & 4294967295L));
        m5745G0();
        if (this.f10498z && enumC2389h == EnumC2389h.f8301j) {
            int i4 = c2388g.f8299b;
            if (i4 == 4) {
                AbstractC0624y.m1215r(m2418q0(), null, new C3040g(this, null), 3);
            } else if (i4 == 5) {
                AbstractC0624y.m1215r(m2418q0(), null, new C3041h(this, null), 3);
            }
        }
        if (this.f10488D == null) {
            C3042i c3042i = new C3042i(this, null);
            C2388g c2388g2 = AbstractC2399r.f8337a;
            C2403v c2403v = new C2403v(null, null, c3042i);
            m5421C0(c2403v);
            this.f10488D = c2403v;
        }
        C2403v c2403v2 = this.f10488D;
        if (c2403v2 != null) {
            c2403v2.mo4729e0(c2388g, enumC2389h, j4);
        }
    }

    @Override // p149i0.InterfaceC2160c
    /* JADX INFO: renamed from: i */
    public final boolean mo4376i(KeyEvent keyEvent) {
        return false;
    }

    @Override // p103Y.InterfaceC1460b
    /* JADX INFO: renamed from: i0 */
    public final void mo2555i0(EnumC1474p enumC1474p) {
        if (enumC1474p.m2597a()) {
            m5745G0();
        }
        if (this.f10498z) {
            this.f10487C.mo2555i0(enumC1474p);
        }
    }

    @Override // p186q0.InterfaceC2792p0
    /* JADX INFO: renamed from: l */
    public final Object mo2529l() {
        return this.f10495K;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: u0 */
    public final void mo2422u0() {
        if (!this.f10494J) {
            m5745G0();
        }
        if (this.f10498z) {
            m5421C0(this.f10486B);
            m5421C0(this.f10487C);
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: v0 */
    public final void mo2423v0() {
        m5744F0();
        if (this.f10493I == null) {
            this.f10496x = null;
        }
        C3059z c3059z = this.f10489E;
        if (c3059z != null) {
            m5422D0(c3059z);
        }
        this.f10489E = null;
    }
}
