package p103Y;

import p029F3.C0577Z;
import p176o.AbstractC2589H;
import p176o.C2585D;

/* JADX INFO: renamed from: Y.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1463e {

    /* JADX INFO: renamed from: a */
    public final C0577Z f5115a;

    /* JADX INFO: renamed from: b */
    public final C1462d f5116b;

    /* JADX INFO: renamed from: c */
    public final C2585D f5117c;

    /* JADX INFO: renamed from: d */
    public final C2585D f5118d;

    /* JADX INFO: renamed from: e */
    public final C2585D f5119e;

    /* JADX INFO: renamed from: f */
    public final C2585D f5120f;

    public C1463e(C0577Z c0577z, C1462d c1462d) {
        this.f5115a = c0577z;
        this.f5116b = c1462d;
        int i4 = AbstractC2589H.f8885a;
        this.f5117c = new C2585D();
        this.f5118d = new C2585D();
        this.f5119e = new C2585D();
        this.f5120f = new C2585D();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2592a() {
        return this.f5117c.m4992h() || this.f5119e.m4992h() || this.f5118d.m4992h();
    }

    /* JADX INFO: renamed from: b */
    public final void m2593b(C2585D c2585d, Object obj) {
        if (c2585d.m4985a(obj) && this.f5117c.f8880d + this.f5118d.f8880d + this.f5119e.f8880d == 1) {
            this.f5115a.mo64h(new C1462d(0, this, C1463e.class, "invalidateNodes", "invalidateNodes()V", 0, 0, 0));
        }
    }
}
