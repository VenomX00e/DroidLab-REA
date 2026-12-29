package p018D2;

import android.view.WindowManager;
import android.widget.FrameLayout;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.T1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0234T1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f875i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0246W1 f876j;

    public /* synthetic */ RunnableC0234T1(C0246W1 c0246w1, int i4) {
        this.f875i = i4;
        this.f876j = c0246w1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f875i) {
            case 0:
                C0246W1 c0246w1 = this.f876j;
                c0246w1.f953g.post(new RunnableC0234T1(c0246w1, 1));
                break;
            default:
                C0246W1 c0246w2 = this.f876j;
                try {
                    FrameLayout frameLayout = c0246w2.f954h;
                    if (frameLayout != null) {
                        Object systemService = frameLayout.getContext().getSystemService("window");
                        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                        ((WindowManager) systemService).removeView(frameLayout);
                    }
                    break;
                } catch (Exception unused) {
                }
                c0246w2.f954h = null;
                break;
        }
    }
}
