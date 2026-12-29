package androidx.recyclerview.widget;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import p072P0.AbstractC1223s;
import p106Y2.AbstractC1489d;
import p155j2.C2316a;
import p156j3.AbstractC2362y;
import p224y1.AbstractC3443t;
import p224y1.C3412B;
import p224y1.C3434k;
import p224y1.C3435l;
import p224y1.C3444u;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends AbstractC3443t {

    /* JADX INFO: renamed from: h */
    public final int f6164h;

    /* JADX INFO: renamed from: i */
    public C2316a f6165i;

    /* JADX INFO: renamed from: j */
    public final AbstractC1223s f6166j;

    /* JADX INFO: renamed from: k */
    public final boolean f6167k;

    /* JADX INFO: renamed from: l */
    public final boolean f6168l = false;

    /* JADX INFO: renamed from: m */
    public boolean f6169m = false;

    /* JADX INFO: renamed from: n */
    public final boolean f6170n = true;

    /* JADX INFO: renamed from: o */
    public C3435l f6171o = null;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f6164h = 1;
        this.f6167k = false;
        C3434k c3434k = new C3434k(0);
        c3434k.f11705b = -1;
        c3434k.f11706c = Integer.MIN_VALUE;
        c3434k.f11707d = false;
        c3434k.f11708e = false;
        C3434k c3434kM5993w = AbstractC3443t.m5993w(context, attributeSet, i4, i5);
        int i6 = c3434kM5993w.f11705b;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i6, "invalid orientation:"));
        }
        mo3629a(null);
        if (i6 != this.f6164h || this.f6166j == null) {
            this.f6166j = AbstractC1223s.m2189c(this, i6);
            this.f6164h = i6;
            m5997H();
        }
        boolean z4 = c3434kM5993w.f11707d;
        mo3629a(null);
        if (z4 != this.f6167k) {
            this.f6167k = z4;
            m5997H();
        }
        mo3611Q(c3434kM5993w.f11708e);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: A */
    public final void mo3619A(AccessibilityEvent accessibilityEvent) {
        super.mo3619A(accessibilityEvent);
        if (m6000p() > 0) {
            View viewM3628P = m3628P(0, m6000p(), false);
            if (viewM3628P != null) {
                ((C3444u) viewM3628P.getLayoutParams()).getClass();
                throw null;
            }
            accessibilityEvent.setFromIndex(-1);
            View viewM3628P2 = m3628P(m6000p() - 1, -1, false);
            if (viewM3628P2 == null) {
                accessibilityEvent.setToIndex(-1);
            } else {
                ((C3444u) viewM3628P2.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: B */
    public final void mo3620B(Parcelable parcelable) {
        if (parcelable instanceof C3435l) {
            this.f6171o = (C3435l) parcelable;
            m5997H();
        }
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: C */
    public final Parcelable mo3621C() {
        C3435l c3435l = this.f6171o;
        if (c3435l != null) {
            C3435l c3435l2 = new C3435l();
            c3435l2.f11709i = c3435l.f11709i;
            c3435l2.f11710j = c3435l.f11710j;
            c3435l2.f11711k = c3435l.f11711k;
            return c3435l2;
        }
        C3435l c3435l3 = new C3435l();
        if (m6000p() <= 0) {
            c3435l3.f11709i = -1;
            return c3435l3;
        }
        m3625M();
        boolean z4 = this.f6168l;
        c3435l3.f11711k = z4;
        if (!z4) {
            AbstractC3443t.m5992v(m5999o(z4 ? m6000p() - 1 : 0));
            throw null;
        }
        View viewM5999o = m5999o(z4 ? 0 : m6000p() - 1);
        c3435l3.f11710j = this.f6166j.mo2192f() - this.f6166j.mo2190d(viewM5999o);
        AbstractC3443t.m5992v(viewM5999o);
        throw null;
    }

    /* JADX INFO: renamed from: J */
    public final int m3622J(C3412B c3412b) {
        if (m6000p() == 0) {
            return 0;
        }
        m3625M();
        boolean z4 = !this.f6170n;
        return AbstractC2362y.m4634e(c3412b, this.f6166j, m3627O(z4), m3626N(z4), this, this.f6170n);
    }

    /* JADX INFO: renamed from: K */
    public final void m3623K(C3412B c3412b) {
        if (m6000p() == 0) {
            return;
        }
        m3625M();
        boolean z4 = !this.f6170n;
        View viewM3627O = m3627O(z4);
        View viewM3626N = m3626N(z4);
        if (m6000p() == 0 || c3412b.m5975a() == 0 || viewM3627O == null || viewM3626N == null) {
            return;
        }
        ((C3444u) viewM3627O.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: L */
    public final int m3624L(C3412B c3412b) {
        if (m6000p() == 0) {
            return 0;
        }
        m3625M();
        boolean z4 = !this.f6170n;
        return AbstractC2362y.m4635f(c3412b, this.f6166j, m3627O(z4), m3626N(z4), this, this.f6170n);
    }

    /* JADX INFO: renamed from: M */
    public final void m3625M() {
        if (this.f6165i == null) {
            this.f6165i = new C2316a(17);
        }
    }

    /* JADX INFO: renamed from: N */
    public final View m3626N(boolean z4) {
        return this.f6168l ? m3628P(0, m6000p(), z4) : m3628P(m6000p() - 1, -1, z4);
    }

    /* JADX INFO: renamed from: O */
    public final View m3627O(boolean z4) {
        return this.f6168l ? m3628P(m6000p() - 1, -1, z4) : m3628P(0, m6000p(), z4);
    }

    /* JADX INFO: renamed from: P */
    public final View m3628P(int i4, int i5, boolean z4) {
        m3625M();
        int i6 = z4 ? 24579 : 320;
        return this.f6164h == 0 ? this.f11721c.m5979a(i4, i5, i6, 320) : this.f11722d.m5979a(i4, i5, i6, 320);
    }

    /* JADX INFO: renamed from: Q */
    public void mo3611Q(boolean z4) {
        mo3629a(null);
        if (this.f6169m == z4) {
            return;
        }
        this.f6169m = z4;
        m5997H();
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: a */
    public final void mo3629a(String str) {
        RecyclerView recyclerView;
        if (this.f6171o != null || (recyclerView = this.f11720b) == null) {
            return;
        }
        recyclerView.m3642b(str);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: b */
    public final boolean mo3630b() {
        return this.f6164h == 0;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: c */
    public final boolean mo3631c() {
        return this.f6164h == 1;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: f */
    public final int mo3632f(C3412B c3412b) {
        return m3622J(c3412b);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: g */
    public final void mo3633g(C3412B c3412b) {
        m3623K(c3412b);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: h */
    public final int mo3634h(C3412B c3412b) {
        return m3624L(c3412b);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: i */
    public final int mo3635i(C3412B c3412b) {
        return m3622J(c3412b);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: j */
    public final void mo3636j(C3412B c3412b) {
        m3623K(c3412b);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: k */
    public final int mo3637k(C3412B c3412b) {
        return m3624L(c3412b);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: l */
    public C3444u mo3614l() {
        return new C3444u(-2, -2);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: y */
    public final boolean mo3638y() {
        return true;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: z */
    public final void mo3639z(RecyclerView recyclerView) {
    }
}
