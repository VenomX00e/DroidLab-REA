package p195s;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import p011C0.C0058e;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p045J0.C0918n;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p152i3.C2246m;
import p158k0.AbstractC2399r;
import p158k0.C2393l;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p183p2.AbstractC2686a;
import p199t.C3117l0;
import p199t.C3121n0;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3046m implements InterfaceC3035b0 {

    /* JADX INFO: renamed from: i */
    public C1506c f10439i;

    /* JADX INFO: renamed from: j */
    public final C3010D f10440j;

    /* JADX INFO: renamed from: k */
    public final C0732l0 f10441k;

    /* JADX INFO: renamed from: l */
    public final boolean f10442l;

    /* JADX INFO: renamed from: m */
    public boolean f10443m;

    /* JADX INFO: renamed from: n */
    public long f10444n;

    /* JADX INFO: renamed from: o */
    public C2393l f10445o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC1364l f10446p;

    public C3046m(Context context, C3031Z c3031z) {
        C3010D c3010d = new C3010D(context, AbstractC1570n.m2977r(c3031z.f10396a));
        this.f10440j = c3010d;
        C0702Z c0702z = C0702Z.f2911k;
        C2246m c2246m = C2246m.f7694a;
        this.f10441k = C0713d.m1369G(c2246m, c0702z);
        this.f10442l = true;
        this.f10444n = 0L;
        this.f10446p = AbstractC2399r.m4717a(C1361i.f4901a, c2246m, new C3045l(this, null)).mo2415d(Build.VERSION.SDK_INT >= 31 ? new C3008B(this, c3010d) : new C3008B(this, c3010d, c3031z));
    }

    @Override // p195s.InterfaceC3035b0
    /* JADX INFO: renamed from: a */
    public final boolean mo5726a() {
        C3010D c3010d = this.f10440j;
        EdgeEffect edgeEffect = c3010d.f10340d;
        C3047n c3047n = C3047n.f10447a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c3047n.m5742b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = c3010d.f10341e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c3047n.m5742b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = c3010d.f10342f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c3047n.m5742b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = c3010d.f10343g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? c3047n.m5742b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    @Override // p195s.InterfaceC3035b0
    /* JADX INFO: renamed from: b */
    public final long mo5727b(long j4, int i4, C0058e c0058e) {
        float fM5736h;
        float fM5738j;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (C1509f.m2740e(this.f10444n)) {
            c0058e.getClass();
            C3121n0 c3121n0 = (C3121n0) c0058e.f166k;
            return new C1506c(C3121n0.m5764a(c3121n0, c3121n0.f10722g, j4, c3121n0.f10721f)).f5254a;
        }
        boolean z8 = this.f10443m;
        boolean z9 = true;
        C3010D c3010d = this.f10440j;
        if (!z8) {
            if (C3010D.m5716g(c3010d.f10342f)) {
                m5737i(0L);
            }
            if (C3010D.m5716g(c3010d.f10343g)) {
                m5738j(0L);
            }
            if (C3010D.m5716g(c3010d.f10340d)) {
                m5739k(0L);
            }
            if (C3010D.m5716g(c3010d.f10341e)) {
                m5736h(0L);
            }
            this.f10443m = true;
        }
        if (C1506c.m2723e(j4) == 0.0f) {
            fM5736h = 0.0f;
        } else if (C3010D.m5716g(c3010d.f10340d)) {
            fM5736h = m5739k(j4);
            if (!C3010D.m5716g(c3010d.f10340d)) {
                c3010d.m5721e().onRelease();
            }
        } else if (C3010D.m5716g(c3010d.f10341e)) {
            fM5736h = m5736h(j4);
            if (!C3010D.m5716g(c3010d.f10341e)) {
                c3010d.m5718b().onRelease();
            }
        } else {
            fM5736h = 0.0f;
        }
        if (C1506c.m2722d(j4) == 0.0f) {
            fM5738j = 0.0f;
        } else if (C3010D.m5716g(c3010d.f10342f)) {
            fM5738j = m5737i(j4);
            if (!C3010D.m5716g(c3010d.f10342f)) {
                c3010d.m5719c().onRelease();
            }
        } else if (C3010D.m5716g(c3010d.f10343g)) {
            fM5738j = m5738j(j4);
            if (!C3010D.m5716g(c3010d.f10343g)) {
                c3010d.m5720d().onRelease();
            }
        } else {
            fM5738j = 0.0f;
        }
        long jM5193e = AbstractC2686a.m5193e(fM5738j, fM5736h);
        if (!C1506c.m2720b(jM5193e, 0L)) {
            m5735g();
        }
        long jM2725g = C1506c.m2725g(j4, jM5193e);
        c0058e.getClass();
        C3121n0 c3121n1 = (C3121n0) c0058e.f166k;
        long j5 = new C1506c(C3121n0.m5764a(c3121n1, c3121n1.f10722g, jM2725g, c3121n1.f10721f)).f5254a;
        long jM2725g2 = C1506c.m2725g(jM2725g, j5);
        if (i4 != 1) {
            z4 = false;
        } else {
            if (C1506c.m2722d(jM2725g2) > 0.5f) {
                m5737i(jM2725g2);
            } else {
                if (C1506c.m2722d(jM2725g2) < -0.5f) {
                    m5738j(jM2725g2);
                } else {
                    z6 = false;
                }
                if (C1506c.m2723e(jM2725g2) > 0.5f) {
                    m5739k(jM2725g2);
                } else {
                    if (C1506c.m2723e(jM2725g2) < -0.5f) {
                        m5736h(jM2725g2);
                    } else {
                        z7 = false;
                    }
                    if (!z6 || z7) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                z7 = true;
                if (z6) {
                }
                z4 = true;
            }
            z6 = true;
            if (C1506c.m2723e(jM2725g2) > 0.5f) {
                m5739k(jM2725g2);
            } else {
                if (C1506c.m2723e(jM2725g2) < -0.5f) {
                    m5736h(jM2725g2);
                } else {
                    z7 = false;
                }
                if (z6) {
                }
                z4 = true;
            }
            z7 = true;
            if (z6) {
            }
            z4 = true;
        }
        if (!C3010D.m5715f(c3010d.f10342f) || C1506c.m2722d(j4) >= 0.0f) {
            z5 = false;
        } else {
            EdgeEffect edgeEffectM5719c = c3010d.m5719c();
            float fM2722d = C1506c.m2722d(j4);
            if (edgeEffectM5719c instanceof C3019M) {
                C3019M c3019m = (C3019M) edgeEffectM5719c;
                float f = c3019m.f10368b + fM2722d;
                c3019m.f10368b = f;
                if (Math.abs(f) > c3019m.f10367a) {
                    c3019m.onRelease();
                }
            } else {
                edgeEffectM5719c.onRelease();
            }
            z5 = !C3010D.m5715f(c3010d.f10342f);
        }
        if (C3010D.m5715f(c3010d.f10343g) && C1506c.m2722d(j4) > 0.0f) {
            EdgeEffect edgeEffectM5720d = c3010d.m5720d();
            float fM2722d2 = C1506c.m2722d(j4);
            if (edgeEffectM5720d instanceof C3019M) {
                C3019M c3019m2 = (C3019M) edgeEffectM5720d;
                float f4 = c3019m2.f10368b + fM2722d2;
                c3019m2.f10368b = f4;
                if (Math.abs(f4) > c3019m2.f10367a) {
                    c3019m2.onRelease();
                }
            } else {
                edgeEffectM5720d.onRelease();
            }
            z5 = z5 || !C3010D.m5715f(c3010d.f10343g);
        }
        if (C3010D.m5715f(c3010d.f10340d) && C1506c.m2723e(j4) < 0.0f) {
            EdgeEffect edgeEffectM5721e = c3010d.m5721e();
            float fM2723e = C1506c.m2723e(j4);
            if (edgeEffectM5721e instanceof C3019M) {
                C3019M c3019m3 = (C3019M) edgeEffectM5721e;
                float f5 = c3019m3.f10368b + fM2723e;
                c3019m3.f10368b = f5;
                if (Math.abs(f5) > c3019m3.f10367a) {
                    c3019m3.onRelease();
                }
            } else {
                edgeEffectM5721e.onRelease();
            }
            z5 = z5 || !C3010D.m5715f(c3010d.f10340d);
        }
        if (C3010D.m5715f(c3010d.f10341e) && C1506c.m2723e(j4) > 0.0f) {
            EdgeEffect edgeEffectM5718b = c3010d.m5718b();
            float fM2723e2 = C1506c.m2723e(j4);
            if (edgeEffectM5718b instanceof C3019M) {
                C3019M c3019m4 = (C3019M) edgeEffectM5718b;
                float f6 = c3019m4.f10368b + fM2723e2;
                c3019m4.f10368b = f6;
                if (Math.abs(f6) > c3019m4.f10367a) {
                    c3019m4.onRelease();
                }
            } else {
                edgeEffectM5718b.onRelease();
            }
            z5 = z5 || !C3010D.m5715f(c3010d.f10341e);
        }
        if (!z5 && !z4) {
            z9 = false;
        }
        if (z9) {
            m5735g();
        }
        return C1506c.m2726h(jM5193e, j5);
    }

    @Override // p195s.InterfaceC3035b0
    /* JADX INFO: renamed from: c */
    public final InterfaceC1364l mo5728c() {
        return this.f10446p;
    }

    /* JADX INFO: renamed from: d */
    public final void m5733d() {
        boolean zIsFinished;
        C3010D c3010d = this.f10440j;
        EdgeEffect edgeEffect = c3010d.f10340d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = c3010d.f10341e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = c3010d.f10342f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = c3010d.f10343g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            m5735g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p195s.InterfaceC3035b0
    /* JADX INFO: renamed from: e */
    public final Object mo5729e(long j4, C3117l0 c3117l0, InterfaceC2542c interfaceC2542c) {
        C3043j c3043j;
        float fM1728b;
        float fM1729c;
        long jM1730d;
        C3046m c3046m;
        if (interfaceC2542c instanceof C3043j) {
            c3043j = (C3043j) interfaceC2542c;
            int i4 = c3043j.f10432p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3043j.f10432p = i4 - Integer.MIN_VALUE;
            } else {
                c3043j = new C3043j(this, (AbstractC2666c) interfaceC2542c);
            }
        } else {
            c3043j = new C3043j(this, (AbstractC2666c) interfaceC2542c);
        }
        Object objMo585n = c3043j.f10430n;
        int i5 = c3043j.f10432p;
        C2246m c2246m = C2246m.f7694a;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objMo585n);
            boolean zM2740e = C1509f.m2740e(this.f10444n);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (zM2740e) {
                c3043j.f10432p = 1;
                c3117l0.getClass();
                C3117l0 c3117l1 = new C3117l0(c3117l0.f10703p, c3043j);
                c3117l1.f10702o = j4;
                if (c3117l1.mo585n(c2246m) != enumC2577a) {
                    return c2246m;
                }
            } else {
                float fM1728b2 = C0918n.m1728b(j4);
                C3010D c3010d = this.f10440j;
                if (fM1728b2 > 0.0f && C3010D.m5716g(c3010d.f10342f)) {
                    EdgeEffect edgeEffectM5719c = c3010d.m5719c();
                    int iM6021P = AbstractC3457a.m6021P(C0918n.m1728b(j4));
                    if (Build.VERSION.SDK_INT >= 31 || edgeEffectM5719c.isFinished()) {
                        edgeEffectM5719c.onAbsorb(iM6021P);
                    }
                    fM1728b = C0918n.m1728b(j4);
                } else if (C0918n.m1728b(j4) >= 0.0f || !C3010D.m5716g(c3010d.f10343g)) {
                    fM1728b = 0.0f;
                } else {
                    EdgeEffect edgeEffectM5720d = c3010d.m5720d();
                    int i6 = -AbstractC3457a.m6021P(C0918n.m1728b(j4));
                    if (Build.VERSION.SDK_INT >= 31 || edgeEffectM5720d.isFinished()) {
                        edgeEffectM5720d.onAbsorb(i6);
                    }
                    fM1728b = C0918n.m1728b(j4);
                }
                if (C0918n.m1729c(j4) > 0.0f && C3010D.m5716g(c3010d.f10340d)) {
                    EdgeEffect edgeEffectM5721e = c3010d.m5721e();
                    int iM6021P2 = AbstractC3457a.m6021P(C0918n.m1729c(j4));
                    if (Build.VERSION.SDK_INT >= 31 || edgeEffectM5721e.isFinished()) {
                        edgeEffectM5721e.onAbsorb(iM6021P2);
                    }
                    fM1729c = C0918n.m1729c(j4);
                } else if (C0918n.m1729c(j4) >= 0.0f || !C3010D.m5716g(c3010d.f10341e)) {
                    fM1729c = 0.0f;
                } else {
                    EdgeEffect edgeEffectM5718b = c3010d.m5718b();
                    int i7 = -AbstractC3457a.m6021P(C0918n.m1729c(j4));
                    if (Build.VERSION.SDK_INT >= 31 || edgeEffectM5718b.isFinished()) {
                        edgeEffectM5718b.onAbsorb(i7);
                    }
                    fM1729c = C0918n.m1729c(j4);
                }
                long jM2834n = AbstractC1541a.m2834n(fM1728b, fM1729c);
                if (jM2834n != 0) {
                    m5735g();
                }
                jM1730d = C0918n.m1730d(j4, jM2834n);
                c3043j.f10428l = this;
                c3043j.f10429m = jM1730d;
                c3043j.f10432p = 2;
                c3117l0.getClass();
                C3117l0 c3117l2 = new C3117l0(c3117l0.f10703p, c3043j);
                c3117l2.f10702o = jM1730d;
                objMo585n = c3117l2.mo585n(c2246m);
                if (objMo585n != enumC2577a) {
                    c3046m = this;
                }
            }
            return enumC2577a;
        }
        if (i5 == 1) {
            AbstractC3457a.m6026U(objMo585n);
            return c2246m;
        }
        if (i5 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jM1730d = c3043j.f10429m;
        c3046m = c3043j.f10428l;
        AbstractC3457a.m6026U(objMo585n);
        long jM1730d2 = C0918n.m1730d(jM1730d, ((C0918n) objMo585n).f3554a);
        c3046m.f10443m = false;
        C3010D c3010d2 = c3046m.f10440j;
        if (C0918n.m1728b(jM1730d2) > 0.0f) {
            EdgeEffect edgeEffectM5719c2 = c3010d2.m5719c();
            int iM6021P3 = AbstractC3457a.m6021P(C0918n.m1728b(jM1730d2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectM5719c2.isFinished()) {
                edgeEffectM5719c2.onAbsorb(iM6021P3);
            }
        } else if (C0918n.m1728b(jM1730d2) < 0.0f) {
            EdgeEffect edgeEffectM5720d2 = c3010d2.m5720d();
            int i8 = -AbstractC3457a.m6021P(C0918n.m1728b(jM1730d2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectM5720d2.isFinished()) {
                edgeEffectM5720d2.onAbsorb(i8);
            }
        }
        if (C0918n.m1729c(jM1730d2) > 0.0f) {
            EdgeEffect edgeEffectM5721e2 = c3010d2.m5721e();
            int iM6021P4 = AbstractC3457a.m6021P(C0918n.m1729c(jM1730d2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectM5721e2.isFinished()) {
                edgeEffectM5721e2.onAbsorb(iM6021P4);
            }
        } else if (C0918n.m1729c(jM1730d2) < 0.0f) {
            EdgeEffect edgeEffectM5718b2 = c3010d2.m5718b();
            int i9 = -AbstractC3457a.m6021P(C0918n.m1729c(jM1730d2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectM5718b2.isFinished()) {
                edgeEffectM5718b2.onAbsorb(i9);
            }
        }
        if (jM1730d2 != 0) {
            c3046m.m5735g();
        }
        c3046m.m5733d();
        return c2246m;
    }

    /* JADX INFO: renamed from: f */
    public final long m5734f() {
        C1506c c1506c = this.f10439i;
        long jM2802H = c1506c != null ? c1506c.f5254a : AbstractC1541a.m2802H(this.f10444n);
        return AbstractC2686a.m5193e(C1506c.m2722d(jM2802H) / C1509f.m2739d(this.f10444n), C1506c.m2723e(jM2802H) / C1509f.m2737b(this.f10444n));
    }

    /* JADX INFO: renamed from: g */
    public final void m5735g() {
        if (this.f10442l) {
            this.f10441k.setValue(C2246m.f7694a);
        }
    }

    /* JADX INFO: renamed from: h */
    public final float m5736h(long j4) {
        float fM2722d = C1506c.m2722d(m5734f());
        float fM2723e = C1506c.m2723e(j4) / C1509f.m2737b(this.f10444n);
        EdgeEffect edgeEffectM5718b = this.f10440j.m5718b();
        float fM5743c = -fM2723e;
        float f = 1 - fM2722d;
        int i4 = Build.VERSION.SDK_INT;
        C3047n c3047n = C3047n.f10447a;
        if (i4 >= 31) {
            fM5743c = c3047n.m5743c(edgeEffectM5718b, fM5743c, f);
        } else {
            edgeEffectM5718b.onPull(fM5743c, f);
        }
        return (i4 >= 31 ? c3047n.m5742b(edgeEffectM5718b) : 0.0f) == 0.0f ? C1509f.m2737b(this.f10444n) * (-fM5743c) : C1506c.m2723e(j4);
    }

    /* JADX INFO: renamed from: i */
    public final float m5737i(long j4) {
        float fM2723e = C1506c.m2723e(m5734f());
        float fM2722d = C1506c.m2722d(j4) / C1509f.m2739d(this.f10444n);
        EdgeEffect edgeEffectM5719c = this.f10440j.m5719c();
        float f = 1 - fM2723e;
        int i4 = Build.VERSION.SDK_INT;
        C3047n c3047n = C3047n.f10447a;
        if (i4 >= 31) {
            fM2722d = c3047n.m5743c(edgeEffectM5719c, fM2722d, f);
        } else {
            edgeEffectM5719c.onPull(fM2722d, f);
        }
        return (i4 >= 31 ? c3047n.m5742b(edgeEffectM5719c) : 0.0f) == 0.0f ? C1509f.m2739d(this.f10444n) * fM2722d : C1506c.m2722d(j4);
    }

    /* JADX INFO: renamed from: j */
    public final float m5738j(long j4) {
        float fM2723e = C1506c.m2723e(m5734f());
        float fM2722d = C1506c.m2722d(j4) / C1509f.m2739d(this.f10444n);
        EdgeEffect edgeEffectM5720d = this.f10440j.m5720d();
        float fM5743c = -fM2722d;
        int i4 = Build.VERSION.SDK_INT;
        C3047n c3047n = C3047n.f10447a;
        if (i4 >= 31) {
            fM5743c = c3047n.m5743c(edgeEffectM5720d, fM5743c, fM2723e);
        } else {
            edgeEffectM5720d.onPull(fM5743c, fM2723e);
        }
        return (i4 >= 31 ? c3047n.m5742b(edgeEffectM5720d) : 0.0f) == 0.0f ? C1509f.m2739d(this.f10444n) * (-fM5743c) : C1506c.m2722d(j4);
    }

    /* JADX INFO: renamed from: k */
    public final float m5739k(long j4) {
        float fM2722d = C1506c.m2722d(m5734f());
        float fM2723e = C1506c.m2723e(j4) / C1509f.m2737b(this.f10444n);
        EdgeEffect edgeEffectM5721e = this.f10440j.m5721e();
        int i4 = Build.VERSION.SDK_INT;
        C3047n c3047n = C3047n.f10447a;
        if (i4 >= 31) {
            fM2723e = c3047n.m5743c(edgeEffectM5721e, fM2723e, fM2722d);
        } else {
            edgeEffectM5721e.onPull(fM2723e, fM2722d);
        }
        return (i4 >= 31 ? c3047n.m5742b(edgeEffectM5721e) : 0.0f) == 0.0f ? C1509f.m2737b(this.f10444n) * fM2723e : C1506c.m2723e(j4);
    }

    /* JADX INFO: renamed from: l */
    public final void m5740l(long j4) {
        boolean zM2736a = C1509f.m2736a(this.f10444n, 0L);
        boolean zM2736a2 = C1509f.m2736a(j4, this.f10444n);
        this.f10444n = j4;
        if (!zM2736a2) {
            long jM6040e = AbstractC3457a.m6040e(AbstractC3457a.m6021P(C1509f.m2739d(j4)), AbstractC3457a.m6021P(C1509f.m2737b(j4)));
            C3010D c3010d = this.f10440j;
            c3010d.f10339c = jM6040e;
            EdgeEffect edgeEffect = c3010d.f10340d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jM6040e >> 32), (int) (jM6040e & 4294967295L));
            }
            EdgeEffect edgeEffect2 = c3010d.f10341e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jM6040e >> 32), (int) (jM6040e & 4294967295L));
            }
            EdgeEffect edgeEffect3 = c3010d.f10342f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jM6040e & 4294967295L), (int) (jM6040e >> 32));
            }
            EdgeEffect edgeEffect4 = c3010d.f10343g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jM6040e & 4294967295L), (int) (jM6040e >> 32));
            }
            EdgeEffect edgeEffect5 = c3010d.f10344h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jM6040e >> 32), (int) (jM6040e & 4294967295L));
            }
            EdgeEffect edgeEffect6 = c3010d.f10345i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jM6040e >> 32), (int) (jM6040e & 4294967295L));
            }
            EdgeEffect edgeEffect7 = c3010d.f10346j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jM6040e & 4294967295L), (int) (jM6040e >> 32));
            }
            EdgeEffect edgeEffect8 = c3010d.f10347k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jM6040e & 4294967295L), (int) (jM6040e >> 32));
            }
        }
        if (zM2736a || zM2736a2) {
            return;
        }
        m5735g();
        m5733d();
    }
}
