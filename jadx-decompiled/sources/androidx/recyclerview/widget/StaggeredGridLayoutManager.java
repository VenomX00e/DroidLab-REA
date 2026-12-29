package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.lang.reflect.Field;
import java.util.BitSet;
import p013C2.RunnableC0136w;
import p035H.C0742q0;
import p072P0.AbstractC1223s;
import p113a1.AbstractC1583A;
import p155j2.C2316a;
import p156j3.AbstractC2362y;
import p163l0.C2515b;
import p224y1.AbstractC3443t;
import p224y1.C3412B;
import p224y1.C3417G;
import p224y1.C3419I;
import p224y1.C3420J;
import p224y1.C3434k;
import p224y1.C3444u;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends AbstractC3443t {

    /* JADX INFO: renamed from: h */
    public final int f6232h;

    /* JADX INFO: renamed from: i */
    public final C3420J[] f6233i;

    /* JADX INFO: renamed from: j */
    public final AbstractC1223s f6234j;

    /* JADX INFO: renamed from: k */
    public final AbstractC1223s f6235k;

    /* JADX INFO: renamed from: l */
    public final int f6236l;

    /* JADX INFO: renamed from: m */
    public final boolean f6237m;

    /* JADX INFO: renamed from: n */
    public final boolean f6238n = false;

    /* JADX INFO: renamed from: o */
    public final C0742q0 f6239o;

    /* JADX INFO: renamed from: p */
    public final int f6240p;

    /* JADX INFO: renamed from: q */
    public C3419I f6241q;

    /* JADX INFO: renamed from: r */
    public final boolean f6242r;

    /* JADX INFO: renamed from: s */
    public final RunnableC0136w f6243s;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f6232h = -1;
        this.f6237m = false;
        C0742q0 c0742q0 = new C0742q0();
        this.f6239o = c0742q0;
        this.f6240p = 2;
        new Rect();
        new C2316a(21, this);
        this.f6242r = true;
        this.f6243s = new RunnableC0136w(19, this);
        C3434k c3434kM5993w = AbstractC3443t.m5993w(context, attributeSet, i4, i5);
        int i6 = c3434kM5993w.f11705b;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo3629a(null);
        if (i6 != this.f6236l) {
            this.f6236l = i6;
            AbstractC1223s abstractC1223s = this.f6234j;
            this.f6234j = this.f6235k;
            this.f6235k = abstractC1223s;
            m5997H();
        }
        int i7 = c3434kM5993w.f11706c;
        mo3629a(null);
        if (i7 != this.f6232h) {
            c0742q0.f3026i = null;
            m5997H();
            this.f6232h = i7;
            new BitSet(this.f6232h);
            this.f6233i = new C3420J[this.f6232h];
            for (int i8 = 0; i8 < this.f6232h; i8++) {
                this.f6233i[i8] = new C3420J(this, i8);
            }
            m5997H();
        }
        boolean z4 = c3434kM5993w.f11707d;
        mo3629a(null);
        C3419I c3419i = this.f6241q;
        if (c3419i != null && c3419i.f11635p != z4) {
            c3419i.f11635p = z4;
        }
        this.f6237m = z4;
        m5997H();
        this.f6234j = AbstractC1223s.m2189c(this, this.f6236l);
        this.f6235k = AbstractC1223s.m2189c(this, 1 - this.f6236l);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: A */
    public final void mo3619A(AccessibilityEvent accessibilityEvent) {
        super.mo3619A(accessibilityEvent);
        if (m6000p() > 0) {
            View viewM3663M = m3663M(false);
            View viewM3662L = m3662L(false);
            if (viewM3663M == null || viewM3662L == null) {
                return;
            }
            ((C3444u) viewM3663M.getLayoutParams()).getClass();
            throw null;
        }
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: B */
    public final void mo3620B(Parcelable parcelable) {
        if (parcelable instanceof C3419I) {
            this.f6241q = (C3419I) parcelable;
            m5997H();
        }
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: C */
    public final Parcelable mo3621C() {
        C3419I c3419i = this.f6241q;
        if (c3419i != null) {
            C3419I c3419i2 = new C3419I();
            c3419i2.f11630k = c3419i.f11630k;
            c3419i2.f11628i = c3419i.f11628i;
            c3419i2.f11629j = c3419i.f11629j;
            c3419i2.f11631l = c3419i.f11631l;
            c3419i2.f11632m = c3419i.f11632m;
            c3419i2.f11633n = c3419i.f11633n;
            c3419i2.f11635p = c3419i.f11635p;
            c3419i2.f11636q = c3419i.f11636q;
            c3419i2.f11637r = c3419i.f11637r;
            c3419i2.f11634o = c3419i.f11634o;
            return c3419i2;
        }
        C3419I c3419i3 = new C3419I();
        c3419i3.f11635p = this.f6237m;
        c3419i3.f11636q = false;
        c3419i3.f11637r = false;
        c3419i3.f11632m = 0;
        if (m6000p() <= 0) {
            c3419i3.f11628i = -1;
            c3419i3.f11629j = -1;
            c3419i3.f11630k = 0;
            return c3419i3;
        }
        m3664N();
        c3419i3.f11628i = 0;
        View viewM3662L = this.f6238n ? m3662L(true) : m3663M(true);
        if (viewM3662L != null) {
            ((C3444u) viewM3662L.getLayoutParams()).getClass();
            throw null;
        }
        c3419i3.f11629j = -1;
        int i4 = this.f6232h;
        c3419i3.f11630k = i4;
        c3419i3.f11631l = new int[i4];
        for (int i5 = 0; i5 < this.f6232h; i5++) {
            C3420J c3420j = this.f6233i[i5];
            int iMo2193g = c3420j.f11639b;
            if (iMo2193g == Integer.MIN_VALUE) {
                if (c3420j.f11638a.size() == 0) {
                    iMo2193g = Integer.MIN_VALUE;
                } else {
                    View view = (View) c3420j.f11638a.get(0);
                    C3417G c3417g = (C3417G) view.getLayoutParams();
                    c3420j.f11639b = c3420j.f11642e.f6234j.mo2191e(view);
                    c3417g.getClass();
                    iMo2193g = c3420j.f11639b;
                }
            }
            if (iMo2193g != Integer.MIN_VALUE) {
                iMo2193g -= this.f6234j.mo2193g();
            }
            c3419i3.f11631l[i5] = iMo2193g;
        }
        return c3419i3;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: D */
    public final void mo3659D(int i4) {
        if (i4 == 0) {
            m3660J();
        }
    }

    /* JADX INFO: renamed from: J */
    public final boolean m3660J() {
        if (m6000p() == 0 || this.f6240p == 0 || !this.f11723e) {
            return false;
        }
        boolean z4 = this.f6238n;
        if (z4) {
            m3665O();
            m3664N();
        } else {
            m3664N();
            m3665O();
        }
        int iM6000p = m6000p();
        int i4 = iM6000p - 1;
        int i5 = this.f6232h;
        new BitSet(i5).set(0, i5, true);
        if (this.f6236l == 1) {
            RecyclerView recyclerView = this.f11720b;
            Field field = AbstractC1583A.f5416a;
            if (recyclerView.getLayoutDirection() != 1) {
            }
        }
        if (z4) {
            iM6000p = -1;
        } else {
            i4 = 0;
        }
        if (i4 == iM6000p) {
            return false;
        }
        ((C3417G) m5999o(i4).getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: K */
    public final void m3661K(C3412B c3412b) {
        if (m6000p() == 0) {
            return;
        }
        boolean z4 = !this.f6242r;
        View viewM3663M = m3663M(z4);
        View viewM3662L = m3662L(z4);
        if (m6000p() == 0 || c3412b.m5975a() == 0 || viewM3663M == null || viewM3662L == null) {
            return;
        }
        ((C3444u) viewM3663M.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: L */
    public final View m3662L(boolean z4) {
        int iMo2193g = this.f6234j.mo2193g();
        int iMo2192f = this.f6234j.mo2192f();
        View view = null;
        for (int iM6000p = m6000p() - 1; iM6000p >= 0; iM6000p--) {
            View viewM5999o = m5999o(iM6000p);
            int iMo2191e = this.f6234j.mo2191e(viewM5999o);
            int iMo2190d = this.f6234j.mo2190d(viewM5999o);
            if (iMo2190d > iMo2193g && iMo2191e < iMo2192f) {
                if (iMo2190d <= iMo2192f || !z4) {
                    return viewM5999o;
                }
                if (view == null) {
                    view = viewM5999o;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: M */
    public final View m3663M(boolean z4) {
        int iMo2193g = this.f6234j.mo2193g();
        int iMo2192f = this.f6234j.mo2192f();
        int iM6000p = m6000p();
        View view = null;
        for (int i4 = 0; i4 < iM6000p; i4++) {
            View viewM5999o = m5999o(i4);
            int iMo2191e = this.f6234j.mo2191e(viewM5999o);
            if (this.f6234j.mo2190d(viewM5999o) > iMo2193g && iMo2191e < iMo2192f) {
                if (iMo2191e >= iMo2193g || !z4) {
                    return viewM5999o;
                }
                if (view == null) {
                    view = viewM5999o;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: N */
    public final void m3664N() {
        if (m6000p() == 0) {
            return;
        }
        AbstractC3443t.m5992v(m5999o(0));
        throw null;
    }

    /* JADX INFO: renamed from: O */
    public final void m3665O() {
        int iM6000p = m6000p();
        if (iM6000p == 0) {
            return;
        }
        AbstractC3443t.m5992v(m5999o(iM6000p - 1));
        throw null;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: a */
    public final void mo3629a(String str) {
        RecyclerView recyclerView;
        if (this.f6241q != null || (recyclerView = this.f11720b) == null) {
            return;
        }
        recyclerView.m3642b(str);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: b */
    public final boolean mo3630b() {
        return this.f6236l == 0;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: c */
    public final boolean mo3631c() {
        return this.f6236l == 1;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: d */
    public final boolean mo3613d(C3444u c3444u) {
        return c3444u instanceof C3417G;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: f */
    public final int mo3632f(C3412B c3412b) {
        if (m6000p() == 0) {
            return 0;
        }
        boolean z4 = !this.f6242r;
        return AbstractC2362y.m4634e(c3412b, this.f6234j, m3663M(z4), m3662L(z4), this, this.f6242r);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: g */
    public final void mo3633g(C3412B c3412b) {
        m3661K(c3412b);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: h */
    public final int mo3634h(C3412B c3412b) {
        if (m6000p() == 0) {
            return 0;
        }
        boolean z4 = !this.f6242r;
        return AbstractC2362y.m4635f(c3412b, this.f6234j, m3663M(z4), m3662L(z4), this, this.f6242r);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: i */
    public final int mo3635i(C3412B c3412b) {
        if (m6000p() == 0) {
            return 0;
        }
        boolean z4 = !this.f6242r;
        return AbstractC2362y.m4634e(c3412b, this.f6234j, m3663M(z4), m3662L(z4), this, this.f6242r);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: j */
    public final void mo3636j(C3412B c3412b) {
        m3661K(c3412b);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: k */
    public final int mo3637k(C3412B c3412b) {
        if (m6000p() == 0) {
            return 0;
        }
        boolean z4 = !this.f6242r;
        return AbstractC2362y.m4635f(c3412b, this.f6234j, m3663M(z4), m3662L(z4), this, this.f6242r);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: l */
    public final C3444u mo3614l() {
        return this.f6236l == 0 ? new C3417G(-2, -1) : new C3417G(-1, -2);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: m */
    public final C3444u mo3615m(Context context, AttributeSet attributeSet) {
        return new C3417G(context, attributeSet);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: n */
    public final C3444u mo3616n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3417G((ViewGroup.MarginLayoutParams) layoutParams) : new C3417G(layoutParams);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: q */
    public final int mo3617q(C2515b c2515b, C3412B c3412b) {
        if (this.f6236l == 1) {
            return this.f6232h;
        }
        super.mo3617q(c2515b, c3412b);
        return 1;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: x */
    public final int mo3618x(C2515b c2515b, C3412B c3412b) {
        if (this.f6236l == 0) {
            return this.f6232h;
        }
        super.mo3618x(c2515b, c3412b);
        return 1;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: y */
    public final boolean mo3638y() {
        return this.f6240p != 0;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: z */
    public final void mo3639z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f11720b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f6243s);
        }
        for (int i4 = 0; i4 < this.f6232h; i4++) {
            C3420J c3420j = this.f6233i[i4];
            c3420j.f11638a.clear();
            c3420j.f11639b = Integer.MIN_VALUE;
            c3420j.f11640c = Integer.MIN_VALUE;
        }
        recyclerView.requestLayout();
    }
}
