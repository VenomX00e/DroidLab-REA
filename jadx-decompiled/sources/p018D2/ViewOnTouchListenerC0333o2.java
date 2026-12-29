package p018D2;

import android.os.SystemClock;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: renamed from: D2.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC0333o2 implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public float f1483i;

    /* JADX INFO: renamed from: j */
    public float f1484j;

    /* JADX INFO: renamed from: k */
    public long f1485k;

    /* JADX INFO: renamed from: l */
    public boolean f1486l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0343q2 f1487m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f1488n;

    public ViewOnTouchListenerC0333o2(C0343q2 c0343q2, String str) {
        this.f1487m = c0343q2;
        this.f1488n = str;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Display defaultDisplay;
        int rotation = 0;
        if (motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1483i = motionEvent.getRawX();
            this.f1484j = motionEvent.getRawY();
            this.f1485k = SystemClock.uptimeMillis();
            this.f1486l = false;
            return true;
        }
        if (actionMasked == 1) {
            if (!this.f1486l && view != null) {
                view.performClick();
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (!this.f1486l) {
                    view.performClick();
                }
            }
        } else if (!this.f1486l) {
            float rawX = motionEvent.getRawX() - this.f1483i;
            float rawY = motionEvent.getRawY() - this.f1484j;
            if (SystemClock.uptimeMillis() - this.f1485k < 500) {
                C0343q2 c0343q2 = this.f1487m;
                int iM813e = c0343q2.m813e(24.0f);
                WindowManager windowManager = c0343q2.f1669c;
                if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                    rotation = defaultDisplay.getRotation();
                }
                if (rotation == 1 ? rawX < (-iM813e) : !(rotation == 2 ? rawY <= iM813e : rotation == 3 ? rawX <= iM813e : rawY >= (-iM813e))) {
                    this.f1486l = true;
                    c0343q2.m825x();
                    c0343q2.m818o(this.f1488n, true);
                    return true;
                }
            }
        }
        return true;
    }
}
