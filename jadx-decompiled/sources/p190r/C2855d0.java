package p190r;

import p035H.C0684P0;
import p035H.C0728j0;
import p035H.C0732l0;
import p079R.AbstractC1298p;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2855d0 extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2861g0 f9762j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f9763k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2855d0(C2861g0 c2861g0, float f) {
        super(1);
        this.f9762j = c2861g0;
        this.f9763k = f;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        C2861g0 c2861g0 = this.f9762j;
        boolean zM5496f = c2861g0.m5496f();
        C0728j0 c0728j0 = c2861g0.f9787g;
        if (!zM5496f) {
            if (((C0684P0) AbstractC1298p.m2321t(c0728j0.f2955j, c0728j0)).f2861c == Long.MIN_VALUE) {
                c0728j0.m1414g(jLongValue);
                ((C0732l0) c2861g0.f9781a.f5312j).setValue(Boolean.TRUE);
            }
            long jM6022Q = jLongValue - ((C0684P0) AbstractC1298p.m2321t(c0728j0.f2955j, c0728j0)).f2861c;
            float f = this.f9763k;
            if (f != 0.0f) {
                jM6022Q = AbstractC3457a.m6022Q(jM6022Q / ((double) f));
            }
            if (c2861g0.f9782b == null) {
                c2861g0.f9786f.m1414g(jM6022Q);
            }
            c2861g0.m5497g(jM6022Q, f == 0.0f);
        }
        return C2246m.f7694a;
    }
}
