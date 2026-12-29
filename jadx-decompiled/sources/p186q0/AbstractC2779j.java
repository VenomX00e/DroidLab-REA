package p186q0;

import p035H.C0751v;
import p087T.AbstractC1363k;
import p156j3.AbstractC2350m;
import p176o.C2615x;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2779j extends AbstractC1363k {

    /* JADX INFO: renamed from: v */
    public final int f9541v = AbstractC2762a0.m5401f(this);

    /* JADX INFO: renamed from: w */
    public AbstractC1363k f9542w;

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: A0 */
    public final void mo2416A0(AbstractC1363k abstractC1363k) {
        this.f4902i = abstractC1363k;
        for (AbstractC1363k abstractC1363k2 = this.f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
            abstractC1363k2.mo2416A0(abstractC1363k);
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: B0 */
    public final void mo2417B0(AbstractC2760Z abstractC2760Z) {
        this.f4909p = abstractC2760Z;
        for (AbstractC1363k abstractC1363k = this.f9542w; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
            abstractC1363k.mo2417B0(abstractC2760Z);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m5421C0(InterfaceC2777i interfaceC2777i) {
        AbstractC1363k abstractC1363k = ((AbstractC1363k) interfaceC2777i).f4902i;
        if (abstractC1363k != interfaceC2777i) {
            AbstractC1363k abstractC1363k2 = interfaceC2777i instanceof AbstractC1363k ? (AbstractC1363k) interfaceC2777i : null;
            AbstractC1363k abstractC1363k3 = abstractC1363k2 != null ? abstractC1363k2.f4906m : null;
            if (abstractC1363k != this.f4902i || !AbstractC3284h.m5894a(abstractC1363k3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (abstractC1363k.f4914u) {
            AbstractC2350m.m4566D("Cannot delegate to an already attached node");
            throw null;
        }
        abstractC1363k.mo2416A0(this.f4902i);
        int i4 = this.f4904k;
        int iM5402g = AbstractC2762a0.m5402g(abstractC1363k);
        abstractC1363k.f4904k = iM5402g;
        int i5 = this.f4904k;
        int i6 = iM5402g & 2;
        if (i6 != 0 && (i5 & 2) != 0 && !(this instanceof InterfaceC2797t)) {
            AbstractC2350m.m4566D("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + abstractC1363k);
            throw null;
        }
        abstractC1363k.f4907n = this.f9542w;
        this.f9542w = abstractC1363k;
        abstractC1363k.f4906m = this;
        m5423E0(iM5402g | i5, false);
        if (this.f4914u) {
            if (i6 == 0 || (i4 & 2) != 0) {
                mo2417B0(this.f4909p);
            } else {
                C0751v c0751v = AbstractC2739D.m5296t(this).f9309C;
                this.f4902i.mo2417B0(null);
                c0751v.m1499k();
            }
            abstractC1363k.mo2420s0();
            abstractC1363k.mo2426y0();
            AbstractC2762a0.m5396a(abstractC1363k);
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m5422D0(InterfaceC2777i interfaceC2777i) {
        AbstractC1363k abstractC1363k = null;
        for (AbstractC1363k abstractC1363k2 = this.f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
            if (abstractC1363k2 == interfaceC2777i) {
                boolean z4 = abstractC1363k2.f4914u;
                if (z4) {
                    C2615x c2615x = AbstractC2762a0.f9499a;
                    if (!z4) {
                        AbstractC2350m.m4566D("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    AbstractC2762a0.m5397b(abstractC1363k2, -1, 2);
                    abstractC1363k2.mo2427z0();
                    abstractC1363k2.mo2421t0();
                }
                abstractC1363k2.mo2416A0(abstractC1363k2);
                abstractC1363k2.f4905l = 0;
                if (abstractC1363k == null) {
                    this.f9542w = abstractC1363k2.f4907n;
                } else {
                    abstractC1363k.f4907n = abstractC1363k2.f4907n;
                }
                abstractC1363k2.f4907n = null;
                abstractC1363k2.f4906m = null;
                int i4 = this.f4904k;
                int iM5402g = AbstractC2762a0.m5402g(this);
                m5423E0(iM5402g, true);
                if (this.f4914u && (i4 & 2) != 0 && (iM5402g & 2) == 0) {
                    C0751v c0751v = AbstractC2739D.m5296t(this).f9309C;
                    this.f4902i.mo2417B0(null);
                    c0751v.m1499k();
                    return;
                }
                return;
            }
            abstractC1363k = abstractC1363k2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC2777i).toString());
    }

    /* JADX INFO: renamed from: E0 */
    public final void m5423E0(int i4, boolean z4) {
        AbstractC1363k abstractC1363k;
        int i5 = this.f4904k;
        this.f4904k = i4;
        if (i5 != i4) {
            AbstractC1363k abstractC1363k2 = this.f4902i;
            if (abstractC1363k2 == this) {
                this.f4905l = i4;
            }
            if (this.f4914u) {
                AbstractC1363k abstractC1363k3 = this;
                while (abstractC1363k3 != null) {
                    i4 |= abstractC1363k3.f4904k;
                    abstractC1363k3.f4904k = i4;
                    if (abstractC1363k3 == abstractC1363k2) {
                        break;
                    } else {
                        abstractC1363k3 = abstractC1363k3.f4906m;
                    }
                }
                if (z4 && abstractC1363k3 == abstractC1363k2) {
                    i4 = AbstractC2762a0.m5402g(abstractC1363k2);
                    abstractC1363k2.f4904k = i4;
                }
                int i6 = i4 | ((abstractC1363k3 == null || (abstractC1363k = abstractC1363k3.f4907n) == null) ? 0 : abstractC1363k.f4905l);
                while (abstractC1363k3 != null) {
                    i6 |= abstractC1363k3.f4904k;
                    abstractC1363k3.f4905l = i6;
                    abstractC1363k3 = abstractC1363k3.f4906m;
                }
            }
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: s0 */
    public final void mo2420s0() {
        super.mo2420s0();
        for (AbstractC1363k abstractC1363k = this.f9542w; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
            abstractC1363k.mo2417B0(this.f4909p);
            if (!abstractC1363k.f4914u) {
                abstractC1363k.mo2420s0();
            }
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: t0 */
    public final void mo2421t0() {
        for (AbstractC1363k abstractC1363k = this.f9542w; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
            abstractC1363k.mo2421t0();
        }
        super.mo2421t0();
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: x0 */
    public final void mo2425x0() {
        super.mo2425x0();
        for (AbstractC1363k abstractC1363k = this.f9542w; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
            abstractC1363k.mo2425x0();
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: y0 */
    public final void mo2426y0() {
        for (AbstractC1363k abstractC1363k = this.f9542w; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
            abstractC1363k.mo2426y0();
        }
        super.mo2426y0();
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: z0 */
    public final void mo2427z0() {
        super.mo2427z0();
        for (AbstractC1363k abstractC1363k = this.f9542w; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
            abstractC1363k.mo2427z0();
        }
    }
}
