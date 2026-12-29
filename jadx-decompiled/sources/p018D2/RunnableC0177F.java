package p018D2;

import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: D2.F */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0177F implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f503i;

    public /* synthetic */ RunnableC0177F(boolean z4) {
        this.f503i = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = C0205M.f661e;
        if (frameLayout == null) {
            return;
        }
        boolean z4 = C0205M.f662f;
        boolean z5 = this.f503i;
        if (!z4 || z5) {
            C0205M.f662f = true;
            if (!z5) {
                frameLayout.animate().alpha(0.0f).setDuration(180L).setInterpolator(new DecelerateInterpolator()).withEndAction(new RunnableC0181G(frameLayout, 0)).start();
            } else {
                int i4 = C0205M.f657a;
                C0205M.m513g(frameLayout);
            }
        }
    }
}
