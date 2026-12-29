package p113a1;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p080R0.AbstractC1312d;
import p106Y2.C1496k;

/* JADX INFO: renamed from: a1.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C1606Y extends AbstractC1312d {

    /* JADX INFO: renamed from: e */
    public final WindowInsetsController f5450e;

    /* JADX INFO: renamed from: f */
    public final Window f5451f;

    public C1606Y(Window window, C1496k c1496k) {
        this.f5450e = window.getInsetsController();
        this.f5451f = window;
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: M */
    public final void mo2394M(boolean z4) {
        Window window = this.f5451f;
        if (z4) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f5450e.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f5450e.setSystemBarsAppearance(0, 16);
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: N */
    public final void mo2395N(boolean z4) {
        Window window = this.f5451f;
        if (z4) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f5450e.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f5450e.setSystemBarsAppearance(0, 8);
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: Q */
    public final void mo2396Q() {
        this.f5450e.setSystemBarsBehavior(2);
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: x */
    public final void mo2401x() {
        this.f5450e.hide(7);
    }
}
