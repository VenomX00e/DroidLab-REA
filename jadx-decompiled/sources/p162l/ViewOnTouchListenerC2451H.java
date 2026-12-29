package p162l;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: l.H */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC2451H implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractC2452I f8495i;

    public ViewOnTouchListenerC2451H(AbstractC2452I abstractC2452I) {
        this.f8495i = abstractC2452I;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C2499p c2499p;
        AbstractC2452I abstractC2452I = this.f8495i;
        RunnableC2449F runnableC2449F = abstractC2452I.f8515v;
        Handler handler = abstractC2452I.f8519z;
        int action = motionEvent.getAction();
        int x4 = (int) motionEvent.getX();
        int y4 = (int) motionEvent.getY();
        if (action == 0 && (c2499p = abstractC2452I.f8501D) != null && c2499p.isShowing() && x4 >= 0 && x4 < abstractC2452I.f8501D.getWidth() && y4 >= 0 && y4 < abstractC2452I.f8501D.getHeight()) {
            handler.postDelayed(runnableC2449F, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(runnableC2449F);
        return false;
    }
}
