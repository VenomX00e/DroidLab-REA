package p222y;

import p029F3.AbstractC0624y;
import p053K3.C0983c;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: y.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3371p extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11396j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3359d f11397k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0983c f11398l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3371p(C3359d c3359d, C0983c c0983c, int i4) {
        super(0);
        this.f11396j = i4;
        this.f11397k = c3359d;
        this.f11398l = c0983c;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        switch (this.f11396j) {
            case 0:
                C3359d c3359d = this.f11397k;
                if (c3359d.m5936e()) {
                    AbstractC0624y.m1215r(this.f11398l, null, new C3373r(c3359d, null), 3);
                    z4 = true;
                } else {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 1:
                C3359d c3359d2 = this.f11397k;
                if (c3359d2.m5937f()) {
                    AbstractC0624y.m1215r(this.f11398l, null, new C3374s(c3359d2, null), 3);
                    z5 = true;
                } else {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C3359d c3359d3 = this.f11397k;
                if (c3359d3.m5936e()) {
                    AbstractC0624y.m1215r(this.f11398l, null, new C3373r(c3359d3, null), 3);
                    z6 = true;
                } else {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            default:
                C3359d c3359d4 = this.f11397k;
                if (c3359d4.m5937f()) {
                    AbstractC0624y.m1215r(this.f11398l, null, new C3374s(c3359d4, null), 3);
                    z7 = true;
                } else {
                    z7 = false;
                }
                return Boolean.valueOf(z7);
        }
    }
}
