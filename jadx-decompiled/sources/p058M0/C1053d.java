package p058M0;

import androidx.lifecycle.AbstractC1750N;
import p035H.InterfaceC0673K;
import p159k1.C2412i;
import p190r.C2861g0;
import p191r0.C2933V0;
import p191r0.C2947d0;
import p217x.C3320m;
import p217x.C3327t;
import p217x.C3330w;

/* JADX INFO: renamed from: M0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1053d implements InterfaceC0673K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3923a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3924b;

    public /* synthetic */ C1053d(int i4, Object obj) {
        this.f3923a = i4;
        this.f3924b = obj;
    }

    @Override // p035H.InterfaceC0673K
    /* JADX INFO: renamed from: a */
    public final void mo1308a() {
        switch (this.f3923a) {
            case 0:
                C1071v c1071v = (C1071v) this.f3924b;
                C2933V0 c2933v0 = c1071v.f10060k;
                if (c2933v0 != null) {
                    c2933v0.m5584e();
                }
                c1071v.f10060k = null;
                c1071v.requestLayout();
                AbstractC1750N.m3582g(c1071v, null);
                c1071v.f3983v.removeViewImmediate(c1071v);
                break;
            case 1:
                ((C2861g0) this.f3924b).m5498h();
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((C2947d0) this.f3924b).f10098a.mo135a();
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((C3320m) this.f3924b).f11223c = null;
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((C3330w) this.f3924b).f11256b = null;
                break;
            default:
                C3327t c3327t = (C3327t) this.f3924b;
                int iM1412g = c3327t.f11251d.m1412g();
                for (int i4 = 0; i4 < iM1412g; i4++) {
                    c3327t.m5927b();
                }
                break;
        }
    }
}
