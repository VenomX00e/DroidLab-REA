package p018D2;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.D2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnApplyWindowInsetsListenerC0172D2 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f492a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f493b;

    public /* synthetic */ ViewOnApplyWindowInsetsListenerC0172D2(View view, int i4) {
        this.f492a = i4;
        this.f493b = view;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        switch (this.f492a) {
            case 0:
                RelativeLayout relativeLayout = (RelativeLayout) this.f493b;
                AbstractC3284h.m5898e(view, "<unused var>");
                AbstractC3284h.m5898e(windowInsets, "insets");
                int systemWindowInsetBottom = Build.VERSION.SDK_INT >= 30 ? windowInsets.getInsets(WindowInsets.Type.ime()).bottom : windowInsets.getSystemWindowInsetBottom();
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.bottomMargin = systemWindowInsetBottom;
                    relativeLayout.setLayoutParams(layoutParams2);
                }
                break;
            default:
                C0228S c0228s = (C0228S) this.f493b;
                AbstractC3284h.m5898e(view, "<unused var>");
                AbstractC3284h.m5898e(windowInsets, "insets");
                c0228s.invalidate();
                break;
        }
        return windowInsets;
    }
}
