package p113a1;

import android.view.WindowInsets;
import p088T0.C1369c;
import p112a0.AbstractC1558b;

/* JADX INFO: renamed from: a1.J */
/* JADX INFO: loaded from: classes.dex */
public class C1592J extends AbstractC1594L {

    /* JADX INFO: renamed from: a */
    public final WindowInsets.Builder f5429a = AbstractC1558b.m2910g();

    @Override // p113a1.AbstractC1594L
    /* JADX INFO: renamed from: b */
    public C1603V mo3012b() {
        m3015a();
        C1603V c1603vM3069a = C1603V.m3069a(this.f5429a.build(), null);
        c1603vM3069a.f5447a.mo3023n(null);
        return c1603vM3069a;
    }

    @Override // p113a1.AbstractC1594L
    /* JADX INFO: renamed from: c */
    public void mo3013c(C1369c c1369c) {
        this.f5429a.setStableInsets(c1369c.m2436c());
    }

    @Override // p113a1.AbstractC1594L
    /* JADX INFO: renamed from: d */
    public void mo3014d(C1369c c1369c) {
        this.f5429a.setSystemWindowInsets(c1369c.m2436c());
    }
}
