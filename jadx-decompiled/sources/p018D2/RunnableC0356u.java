package p018D2;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.util.Log;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import p005B.AbstractC0025a;
import p159k1.C2412i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.u */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0356u implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1784i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0376z f1785j;

    public /* synthetic */ RunnableC0356u(C0376z c0376z, int i4) {
        this.f1784i = i4;
        this.f1785j = c0376z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        int i4 = this.f1784i;
        C0376z c0376z = this.f1785j;
        switch (i4) {
            case 0:
                RunnableC0356u runnableC0356u = c0376z.f1885o;
                Handler handler = c0376z.f1872b;
                FrameLayout frameLayout2 = c0376z.f1876f;
                if (frameLayout2 != null && frameLayout2.getVisibility() == 0 && c0376z.f1881k) {
                    handler.removeCallbacks(c0376z.f1884n);
                    handler.removeCallbacks(runnableC0356u);
                    ValueAnimator valueAnimator = c0376z.f1882l;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        valueAnimator.removeAllUpdateListeners();
                        valueAnimator.cancel();
                    }
                    c0376z.f1882l = null;
                    boolean zEquals = c0376z.m878j().equals("bottom");
                    float fM873d = c0376z.m873d(32.0f);
                    if (!zEquals) {
                        fM873d = -fM873d;
                    }
                    long jM6060q = AbstractC3457a.m6060q((long) (c0376z.m881m() * 0.18f), 180L, 350L);
                    handler.postDelayed(runnableC0356u, 120 + jM6060q);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(jM6060q);
                    valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator(1.5f));
                    valueAnimatorOfFloat.addUpdateListener(new C0352t(frameLayout2, fM873d, 1));
                    valueAnimatorOfFloat.addListener(new C0325n(1, c0376z));
                    c0376z.f1882l = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                } else {
                    c0376z.m871b();
                }
                break;
            case 1:
                c0376z.m871b();
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                c0376z.m871b();
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                try {
                    c0376z.m870a();
                    c0376z.m871b();
                    if (c0376z.f1880j && (frameLayout = c0376z.f1874d) != null) {
                        try {
                            WindowManager windowManager = c0376z.f1873c;
                            if (windowManager != null) {
                                windowManager.removeViewImmediate(frameLayout);
                            }
                        } catch (Exception e2) {
                            Log.w("DroidLab.ActionPulseHud", "Error removing root view: " + e2.getMessage());
                        }
                        c0376z.f1880j = false;
                    }
                    c0376z.f1874d = null;
                    c0376z.f1875e = null;
                    c0376z.f1876f = null;
                    c0376z.f1877g = null;
                    c0376z.f1878h = null;
                    c0376z.f1879i = null;
                } catch (Exception e4) {
                    AbstractC0025a.m53o("Error disposing ActionPulseHud: ", e4.getMessage(), "DroidLab.ActionPulseHud");
                    return;
                }
                break;
            default:
                c0376z.m871b();
                break;
        }
    }
}
