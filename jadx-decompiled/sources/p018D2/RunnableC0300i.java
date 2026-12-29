package p018D2;

import android.view.VelocityTracker;

/* JADX INFO: renamed from: D2.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0300i implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1238i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0335p f1239j;

    public /* synthetic */ RunnableC0300i(C0335p c0335p, int i4) {
        this.f1238i = i4;
        this.f1239j = c0335p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1238i) {
            case 0:
                C0335p c0335p = this.f1239j;
                if (!c0335p.f1494B && !c0335p.f1561y && !c0335p.f1563z && !c0335p.f1509L) {
                    c0335p.f1511N = true;
                    VelocityTracker velocityTracker = c0335p.f1504G;
                    if (velocityTracker != null) {
                        velocityTracker.clear();
                    }
                    c0335p.m719k(false);
                    break;
                }
                break;
            case 1:
                C0335p c0335p2 = this.f1239j;
                c0335p2.m711b(c0335p2.f1546q0);
                break;
            default:
                C0335p c0335p3 = this.f1239j;
                if (!c0335p3.f1494B && c0335p3.isAttachedToWindow() && !c0335p3.f1561y && !c0335p3.f1563z) {
                    c0335p3.m719k(false);
                    break;
                }
                break;
        }
    }
}
