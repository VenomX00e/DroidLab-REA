package p018D2;

import android.os.Handler;
import android.util.Log;
import android.view.OrientationEventListener;
import com.lightsourcelabs.droidlab.GestureDetectionService;

/* JADX INFO: renamed from: D2.A1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0159A1 extends OrientationEventListener {

    /* JADX INFO: renamed from: a */
    public int f432a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0171D1 f433b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0159A1(C0171D1 c0171d1, GestureDetectionService gestureDetectionService) {
        super(gestureDetectionService, 3);
        this.f433b = c0171d1;
        this.f432a = -1;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i4) {
        int i5;
        C0171D1 c0171d1 = this.f433b;
        Handler handler = c0171d1.f474f;
        if (i4 == -1) {
            return;
        }
        if (45 <= i4 && i4 < 135) {
            i5 = 1;
        } else if (135 > i4 || i4 >= 225) {
            i5 = (225 > i4 || i4 >= 315) ? 0 : 3;
        } else {
            i5 = 2;
        }
        if (i5 != this.f432a) {
            this.f432a = i5;
            Log.d(c0171d1.f471c, "Hardware orientation quadrant changed: " + i5 + " (angle: " + i4 + "°)");
            handler.post(new RunnableC0374y1(c0171d1, 3));
            handler.postDelayed(new RunnableC0374y1(c0171d1, 4), 150L);
            handler.postDelayed(new RunnableC0374y1(c0171d1, 5), 350L);
        }
    }
}
