package p186q0;

import android.graphics.Paint;
import p068O1.C1122A;
import p087T.AbstractC1363k;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p112a0.InterfaceC1571o;
import p127d0.C2003b;
import p177o0.AbstractC2624G;
import p177o0.C2643i;
import p191r0.C2974r;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2799v extends AbstractC2760Z {

    /* JADX INFO: renamed from: R */
    public static final C1122A f9570R;

    /* JADX INFO: renamed from: P */
    public InterfaceC2797t f9571P;

    /* JADX INFO: renamed from: Q */
    public C2798u f9572Q;

    static {
        C1122A c1122aM2963c = AbstractC1570n.m2963c();
        c1122aM2963c.m2008e(C1574r.f5401e);
        ((Paint) c1122aM2963c.f4139b).setStrokeWidth(1.0f);
        c1122aM2963c.m2013j(1);
        f9570R = c1122aM2963c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2799v(C2736A c2736a, InterfaceC2797t interfaceC2797t) {
        super(c2736a);
        this.f9571P = interfaceC2797t;
        this.f9572Q = c2736a.f9322k != null ? new C2798u(this) : null;
        if ((((AbstractC1363k) interfaceC2797t).f4902i.f4904k & 512) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: B0 */
    public final void mo5364B0() {
        if (this.f9572Q == null) {
            this.f9572Q = new C2798u(this);
        }
    }

    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: E0 */
    public final AbstractC2748M mo5367E0() {
        return this.f9572Q;
    }

    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: G0 */
    public final AbstractC1363k mo5369G0() {
        return ((AbstractC1363k) this.f9571P).f4902i;
    }

    @Override // p177o0.AbstractC2624G
    /* JADX INFO: renamed from: T */
    public final void mo5085T(long j4, float f, InterfaceC3204c interfaceC3204c) {
        m5383U0(j4, f, interfaceC3204c);
        if (this.f9427n) {
            return;
        }
        m5381S0();
        mo5337j0().mo5113c();
        AbstractC3284h.m5895b(this.f9492t);
    }

    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: T0 */
    public final void mo5382T0(InterfaceC1571o interfaceC1571o, C2003b c2003b) {
        AbstractC2760Z abstractC2760Z = this.f9492t;
        AbstractC3284h.m5895b(abstractC2760Z);
        abstractC2760Z.m5394y0(interfaceC1571o, c2003b);
        if (((C2974r) AbstractC2739D.m5298v(this.f9491s)).getShowLayoutBounds()) {
            m5395z0(interfaceC1571o, f9570R);
        }
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: a0 */
    public final int mo5330a0(C2643i c2643i) {
        C2798u c2798u = this.f9572Q;
        if (c2798u == null) {
            return AbstractC2739D.m5279c(this, c2643i);
        }
        Integer num = (Integer) c2798u.f9437x.get(c2643i);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b1 */
    public final void m5429b1(InterfaceC2797t interfaceC2797t) {
        if (!interfaceC2797t.equals(this.f9571P) && (((AbstractC1363k) interfaceC2797t).f4902i.f4904k & 512) != 0) {
            throw new ClassCastException();
        }
        this.f9571P = interfaceC2797t;
    }

    @Override // p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: d */
    public final AbstractC2624G mo5123d(long j4) {
        m5087X(j4);
        InterfaceC2797t interfaceC2797t = this.f9571P;
        AbstractC2760Z abstractC2760Z = this.f9492t;
        AbstractC3284h.m5895b(abstractC2760Z);
        m5385W0(interfaceC2797t.mo139v(this, abstractC2760Z, j4));
        m5380R0();
        return this;
    }
}
