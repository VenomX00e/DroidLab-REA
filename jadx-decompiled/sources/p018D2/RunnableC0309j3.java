package p018D2;

import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: D2.j3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0309j3 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1320i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ WindowManager f1321j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ FrameLayout f1322k;

    public /* synthetic */ RunnableC0309j3(WindowManager windowManager, FrameLayout frameLayout, int i4) {
        this.f1320i = i4;
        this.f1321j = windowManager;
        this.f1322k = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        switch (this.f1320i) {
            case 0:
                WindowManager windowManager = this.f1321j;
                if (windowManager != null && (frameLayout = this.f1322k) != null) {
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        layoutParams2.flags &= -17;
                        try {
                            windowManager.updateViewLayout(frameLayout, layoutParams2);
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    break;
                }
                break;
            default:
                WindowManager windowManager2 = this.f1321j;
                if (windowManager2 != null && (frameLayout2 = this.f1322k) != null) {
                    ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
                    WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                    if (layoutParams4 != null) {
                        layoutParams4.flags &= -17;
                        try {
                            windowManager2.updateViewLayout(frameLayout2, layoutParams4);
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
