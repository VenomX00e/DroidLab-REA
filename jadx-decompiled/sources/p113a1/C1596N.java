package p113a1;

import android.view.WindowInsets;
import p088T0.C1369c;

/* JADX INFO: renamed from: a1.N */
/* JADX INFO: loaded from: classes.dex */
public class C1596N extends AbstractC1595M {

    /* JADX INFO: renamed from: m */
    public C1369c f5440m;

    public C1596N(C1603V c1603v, WindowInsets windowInsets) {
        super(c1603v, windowInsets);
        this.f5440m = null;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: b */
    public C1603V mo3028b() {
        return C1603V.m3069a(this.f5435c.consumeStableInsets(), null);
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: c */
    public C1603V mo3029c() {
        return C1603V.m3069a(this.f5435c.consumeSystemWindowInsets(), null);
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: g */
    public final C1369c mo3030g() {
        if (this.f5440m == null) {
            WindowInsets windowInsets = this.f5435c;
            this.f5440m = C1369c.m2434a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f5440m;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: k */
    public boolean mo3031k() {
        return this.f5435c.isConsumed();
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: p */
    public void mo3032p(C1369c c1369c) {
        this.f5440m = c1369c;
    }
}
