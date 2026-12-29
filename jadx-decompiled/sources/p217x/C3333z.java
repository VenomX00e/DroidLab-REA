package p217x;

import p029F3.AbstractC0624y;
import p106Y2.AbstractC1489d;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p222y.C3376u;

/* JADX INFO: renamed from: x.z */
/* JADX INFO: loaded from: classes.dex */
public final class C3333z extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11260j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3300B f11261k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3333z(C3300B c3300b, int i4) {
        super(1);
        this.f11260j = i4;
        this.f11261k = c3300b;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f11260j) {
            case 0:
                C3376u c3376u = (C3376u) this.f11261k.f11170v.mo135a();
                int iM5952c = c3376u.m5952c();
                int i4 = 0;
                while (i4 < iM5952c) {
                    if (c3376u.m5953d(i4).equals(obj)) {
                        return Integer.valueOf(i4);
                    }
                    i4++;
                }
                i4 = -1;
                return Integer.valueOf(i4);
            default:
                int iIntValue = ((Number) obj).intValue();
                C3300B c3300b = this.f11261k;
                C3376u c3376u2 = (C3376u) c3300b.f11170v.mo135a();
                if (iIntValue >= 0 && iIntValue < c3376u2.m5952c()) {
                    AbstractC0624y.m1215r(c3300b.m2418q0(), null, new C3299A(c3300b, iIntValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder sbM2668r = AbstractC1489d.m2668r(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                sbM2668r.append(c3376u2.m5952c());
                sbM2668r.append(')');
                throw new IllegalArgumentException(sbM2668r.toString().toString());
        }
    }
}
