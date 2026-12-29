package p162l;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import p157k.ViewOnTouchListenerC2363a;

/* JADX INFO: renamed from: l.B */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2445B implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8471i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ViewOnTouchListenerC2363a f8472j;

    public /* synthetic */ RunnableC2445B(ViewOnTouchListenerC2363a viewOnTouchListenerC2363a, int i4) {
        this.f8471i = i4;
        this.f8472j = viewOnTouchListenerC2363a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8471i) {
            case 0:
                ViewParent parent = this.f8472j.f8146l.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                ViewOnTouchListenerC2363a viewOnTouchListenerC2363a = this.f8472j;
                viewOnTouchListenerC2363a.m4644a();
                View view = viewOnTouchListenerC2363a.f8146l;
                if (view.isEnabled() && !view.isLongClickable() && viewOnTouchListenerC2363a.m4646c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    viewOnTouchListenerC2363a.f8149o = true;
                    break;
                }
                break;
        }
    }
}
