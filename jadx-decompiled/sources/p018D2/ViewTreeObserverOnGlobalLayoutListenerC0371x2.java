package p018D2;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.lightsourcelabs.droidlab.ambient.SnapTextRefineActivity;

/* JADX INFO: renamed from: D2.x2 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0371x2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: i */
    public int f1849i;

    /* JADX INFO: renamed from: j */
    public int f1850j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ FrameLayout f1851k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ LinearLayout f1852l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ SnapTextRefineActivity f1853m;

    public ViewTreeObserverOnGlobalLayoutListenerC0371x2(FrameLayout frameLayout, LinearLayout linearLayout, SnapTextRefineActivity snapTextRefineActivity) {
        this.f1851k = frameLayout;
        this.f1852l = linearLayout;
        this.f1853m = snapTextRefineActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i4 = this.f1849i;
        FrameLayout frameLayout = this.f1851k;
        if (i4 == 0 && frameLayout.getHeight() > 0) {
            this.f1849i = frameLayout.getHeight();
        }
        Rect rect = new Rect();
        frameLayout.getWindowVisibleDisplayFrame(rect);
        int height = frameLayout.getRootView().getHeight();
        int i5 = height - rect.bottom;
        int height2 = frameLayout.getHeight();
        int i6 = this.f1849i;
        boolean z4 = i6 > 0 && ((double) height2) < ((double) i6) * 0.9d;
        if (i5 != this.f1850j) {
            this.f1850j = i5;
            double d3 = i5;
            double d4 = ((double) height) * 0.15d;
            LinearLayout linearLayout = this.f1852l;
            if (d3 <= d4) {
                linearLayout.setTranslationY(0.0f);
            } else if (z4) {
                linearLayout.setTranslationY(0.0f);
            } else {
                int i7 = SnapTextRefineActivity.f6899B;
                linearLayout.setTranslationY((-i5) + this.f1853m.m4174h(48.0f));
            }
        }
    }
}
