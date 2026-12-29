package p013C2;

import android.util.Log;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.TapAccessibilityService;

/* JADX INFO: renamed from: C2.j0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0119j0 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f348i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ TapAccessibilityService f349j;

    public /* synthetic */ RunnableC0119j0(TapAccessibilityService tapAccessibilityService, int i4) {
        this.f348i = i4;
        this.f349j = tapAccessibilityService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f348i;
        TapAccessibilityService tapAccessibilityService = this.f349j;
        switch (i4) {
            case 0:
                TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                try {
                    tapAccessibilityService.performGlobalAction(1);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            default:
                TapAccessibilityService tapAccessibilityService3 = TapAccessibilityService.f6868F;
                Log.d("DroidLab.CallAnswered", "Posting Toast: Call answered");
                Toast.makeText(tapAccessibilityService.getApplicationContext(), "Call answered", 0).show();
                break;
        }
    }
}
