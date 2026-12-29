package p018D2;

import android.os.SystemClock;
import android.util.Log;
import android.widget.Toast;
import p159k1.C2412i;

/* JADX INFO: renamed from: D2.q0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0341q0 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1664i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ViewOnTouchListenerC0345r0 f1665j;

    public /* synthetic */ RunnableC0341q0(ViewOnTouchListenerC0345r0 viewOnTouchListenerC0345r0, int i4) {
        this.f1664i = i4;
        this.f1665j = viewOnTouchListenerC0345r0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1664i) {
            case 0:
                ViewOnTouchListenerC0345r0 viewOnTouchListenerC0345r0 = this.f1665j;
                boolean z4 = viewOnTouchListenerC0345r0.f1699E;
                String str = viewOnTouchListenerC0345r0.f1734s;
                if (!z4 && !viewOnTouchListenerC0345r0.f1698D && !str.equals("NONE")) {
                    viewOnTouchListenerC0345r0.f1699E = true;
                    Runnable runnable = viewOnTouchListenerC0345r0.f1712R;
                    if (runnable != null) {
                        viewOnTouchListenerC0345r0.f1707M.removeCallbacks(runnable);
                    }
                    viewOnTouchListenerC0345r0.f1712R = null;
                    ViewOnTouchListenerC0345r0.f1694h0 = 0;
                    ViewOnTouchListenerC0345r0.f1690d0 = 0L;
                    ViewOnTouchListenerC0345r0.f1693g0 = "";
                    viewOnTouchListenerC0345r0.m833g();
                    viewOnTouchListenerC0345r0.m828b(str, "long_press");
                    break;
                }
                break;
            case 1:
                ViewOnTouchListenerC0345r0 viewOnTouchListenerC0345r1 = this.f1665j;
                String str2 = viewOnTouchListenerC0345r1.f1722b0;
                if (str2 != null) {
                    Toast toast = viewOnTouchListenerC0345r1.f1720Z;
                    if (toast != null) {
                        toast.cancel();
                    }
                    Toast toastMakeText = Toast.makeText(viewOnTouchListenerC0345r1.f1724i, str2, 0);
                    viewOnTouchListenerC0345r1.f1720Z = toastMakeText;
                    if (toastMakeText != null) {
                        toastMakeText.show();
                    }
                    viewOnTouchListenerC0345r1.f1721a0 = SystemClock.uptimeMillis();
                    viewOnTouchListenerC0345r1.f1722b0 = null;
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ViewOnTouchListenerC0345r0 viewOnTouchListenerC0345r2 = this.f1665j;
                boolean z5 = viewOnTouchListenerC0345r2.f1699E;
                String str3 = viewOnTouchListenerC0345r2.f1731p;
                if (!z5 && !viewOnTouchListenerC0345r2.f1698D) {
                    viewOnTouchListenerC0345r2.f1699E = true;
                    ViewOnTouchListenerC0345r0.f1694h0 = 0;
                    ViewOnTouchListenerC0345r0.f1690d0 = 0L;
                    ViewOnTouchListenerC0345r0.f1693g0 = "";
                    viewOnTouchListenerC0345r2.f1712R = null;
                    if (!str3.equals("NONE")) {
                        Log.d("SideSense.Touch", "[" + viewOnTouchListenerC0345r2.f1726k + "] Single-tap window expired. Triggering: " + str3);
                        viewOnTouchListenerC0345r2.m833g();
                        viewOnTouchListenerC0345r2.m828b(str3, "single_tap");
                    }
                    break;
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ViewOnTouchListenerC0345r0 viewOnTouchListenerC0345r3 = this.f1665j;
                boolean z6 = viewOnTouchListenerC0345r3.f1699E;
                String str4 = viewOnTouchListenerC0345r3.f1732q;
                if (!z6 && !viewOnTouchListenerC0345r3.f1698D) {
                    viewOnTouchListenerC0345r3.f1699E = true;
                    ViewOnTouchListenerC0345r0.f1694h0 = 0;
                    ViewOnTouchListenerC0345r0.f1690d0 = 0L;
                    ViewOnTouchListenerC0345r0.f1693g0 = "";
                    viewOnTouchListenerC0345r3.f1712R = null;
                    if (!str4.equals("NONE")) {
                        Log.d("SideSense.Touch", "[" + viewOnTouchListenerC0345r3.f1726k + "] Double-tap window expired. Triggering: " + str4);
                        viewOnTouchListenerC0345r3.m833g();
                        viewOnTouchListenerC0345r3.m828b(str4, "double_tap");
                    }
                    break;
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                Toast.makeText(this.f1665j.f1724i, "No active media playing to scrub", 0).show();
                break;
            default:
                Toast.makeText(this.f1665j.f1724i, "Media track duration unavailable for scrubbing", 0).show();
                break;
        }
    }
}
