package p113a1;

import android.view.WindowInsets;
import p088T0.C1369c;

/* JADX INFO: renamed from: a1.Q */
/* JADX INFO: loaded from: classes.dex */
public class C1599Q extends C1597O {

    /* JADX INFO: renamed from: n */
    public C1369c f5441n;

    /* JADX INFO: renamed from: o */
    public C1369c f5442o;

    /* JADX INFO: renamed from: p */
    public C1369c f5443p;

    public C1599Q(C1603V c1603v, WindowInsets windowInsets) {
        super(c1603v, windowInsets);
        this.f5441n = null;
        this.f5442o = null;
        this.f5443p = null;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: f */
    public C1369c mo3065f() {
        if (this.f5442o == null) {
            this.f5442o = C1369c.m2435b(this.f5435c.getMandatorySystemGestureInsets());
        }
        return this.f5442o;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: h */
    public C1369c mo3066h() {
        if (this.f5441n == null) {
            this.f5441n = C1369c.m2435b(this.f5435c.getSystemGestureInsets());
        }
        return this.f5441n;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: j */
    public C1369c mo3067j() {
        if (this.f5443p == null) {
            this.f5443p = C1369c.m2435b(this.f5435c.getTappableElementInsets());
        }
        return this.f5443p;
    }

    @Override // p113a1.C1596N, p113a1.C1601T
    /* JADX INFO: renamed from: p */
    public void mo3032p(C1369c c1369c) {
    }
}
