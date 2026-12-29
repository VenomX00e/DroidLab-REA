package p018D2;

import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: D2.K0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0198K0 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f631i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ TextView f632j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ FrameLayout f633k;

    public /* synthetic */ RunnableC0198K0(FrameLayout frameLayout, TextView textView) {
        this.f631i = 2;
        this.f633k = frameLayout;
        this.f632j = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f631i) {
            case 0:
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0198K0(this.f632j, this.f633k, 1), 1000L);
                break;
            case 1:
                TextView textView = this.f632j;
                textView.animate().alpha(0.0f).setDuration(180L).withEndAction(new RunnableC0198K0(this.f633k, textView)).start();
                break;
            default:
                this.f633k.removeView(this.f632j);
                break;
        }
    }

    public /* synthetic */ RunnableC0198K0(TextView textView, FrameLayout frameLayout, int i4) {
        this.f631i = i4;
        this.f632j = textView;
        this.f633k = frameLayout;
    }
}
