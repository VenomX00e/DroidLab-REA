package p047J2;

import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import p005B.AbstractC0025a;
import p018D2.ViewOnTouchListenerC0161B;

/* JADX INFO: renamed from: J2.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0923d implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3572i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0924e f3573j;

    public /* synthetic */ RunnableC0923d(C0924e c0924e, int i4) {
        this.f3572i = i4;
        this.f3573j = c0924e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WindowManager windowManager;
        switch (this.f3572i) {
            case 0:
                C0924e c0924e = this.f3573j;
                try {
                    if (c0924e.f3576k == null) {
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 776, -3);
                        layoutParams.gravity = 8388659;
                        View view = new View(c0924e.f3574i);
                        view.setBackgroundColor(Color.argb(80, 0, 0, 0));
                        view.setOnTouchListener(new ViewOnTouchListenerC0161B(6, c0924e));
                        c0924e.f3576k = view;
                        WindowManager windowManager2 = c0924e.f3575j;
                        if (windowManager2 != null) {
                            windowManager2.addView(view, layoutParams);
                        }
                        c0924e.f3580o = true;
                        Log.d("DroidLab.PocketShield", "Pocket Shield activated - touch input blocked.");
                    }
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Failed to apply Pocket Shield: ", e2.getMessage(), "DroidLab.PocketShield");
                    return;
                }
                break;
            default:
                C0924e c0924e2 = this.f3573j;
                try {
                    View view2 = c0924e2.f3576k;
                    if (view2 != null && (windowManager = c0924e2.f3575j) != null) {
                        windowManager.removeView(view2);
                    }
                    break;
                } catch (Exception unused) {
                }
                c0924e2.f3576k = null;
                c0924e2.f3580o = false;
                Log.d("DroidLab.PocketShield", "Pocket Shield deactivated - touch input unlocked.");
                break;
        }
    }
}
