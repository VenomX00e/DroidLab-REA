package p113a1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: a1.q */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC1623q implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public C1603V f5478a = null;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f5479b;

    public ViewOnApplyWindowInsetsListenerC1623q(View view, InterfaceC1616j interfaceC1616j) {
        this.f5479b = view;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C1603V c1603vM3069a = C1603V.m3069a(windowInsets, view);
        if (Build.VERSION.SDK_INT < 30) {
            AbstractC1624r.m3134a(windowInsets, this.f5479b);
            if (c1603vM3069a.equals(this.f5478a)) {
                throw null;
            }
        }
        this.f5478a = c1603vM3069a;
        throw null;
    }
}
