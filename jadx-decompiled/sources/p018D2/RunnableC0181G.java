package p018D2;

import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: D2.G */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0181G implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f520i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ FrameLayout f521j;

    public /* synthetic */ RunnableC0181G(FrameLayout frameLayout, int i4) {
        this.f520i = i4;
        this.f521j = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f520i;
        FrameLayout frameLayout = this.f521j;
        switch (i4) {
            case 0:
                int i5 = C0205M.f657a;
                C0205M.m513g(frameLayout);
                break;
            case 1:
                WindowInsetsController windowInsetsController = frameLayout.getWindowInsetsController();
                if (windowInsetsController != null) {
                    windowInsetsController.hide(WindowInsets.Type.systemBars());
                    windowInsetsController.setSystemBarsBehavior(2);
                }
                break;
            default:
                frameLayout.setVisibility(8);
                C0337p1.f1590j = false;
                break;
        }
    }
}
