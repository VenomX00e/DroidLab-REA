package p018D2;

import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p013C2.RunnableC0104c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.N1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC0211N1 implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f727i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0230S1 f728j;

    public /* synthetic */ ViewOnTouchListenerC0211N1(C0230S1 c0230s1) {
        this.f728j = c0230s1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f727i) {
            case 0:
                C0230S1 c0230s1 = this.f728j;
                AbstractC3284h.m5895b(motionEvent);
                RunnableC0226R1 runnableC0226R1 = c0230s1.f824B;
                Handler handler = c0230s1.f849x;
                int action = motionEvent.getAction();
                if (action == 0) {
                    c0230s1.f851z = motionEvent.getRawX();
                    c0230s1.f823A = motionEvent.getRawY();
                    System.currentTimeMillis();
                    c0230s1.f846u = true;
                    c0230s1.m558l();
                    c0230s1.f843r = false;
                    c0230s1.f844s = 0.0f;
                    c0230s1.m557k();
                    if (c0230s1.f845t) {
                        c0230s1.m556j(20L, 200);
                        c0230s1.m555i();
                        RunnableC0104c runnableC0104c = c0230s1.f850y;
                        if (runnableC0104c != null) {
                            handler.removeCallbacks(runnableC0104c);
                        }
                    } else {
                        RunnableC0104c runnableC0104c2 = c0230s1.f850y;
                        if (runnableC0104c2 != null) {
                            handler.removeCallbacks(runnableC0104c2);
                        }
                        RunnableC0104c runnableC0104c3 = new RunnableC0104c(10, c0230s1);
                        c0230s1.f850y = runnableC0104c3;
                        handler.postDelayed(runnableC0104c3, 500L);
                    }
                } else if (action == 1) {
                    RunnableC0104c runnableC0104c4 = c0230s1.f850y;
                    if (runnableC0104c4 != null) {
                        handler.removeCallbacks(runnableC0104c4);
                    }
                    float rawY = motionEvent.getRawY() - c0230s1.f823A;
                    c0230s1.f846u = false;
                    c0230s1.m558l();
                    if (c0230s1.f843r) {
                        c0230s1.f843r = false;
                        handler.removeCallbacks(runnableC0226R1);
                        Log.d("ScrollAssistManager", "Joystick scrolling stopped.");
                    } else if (!c0230s1.f845t) {
                        if (rawY > c0230s1.m551d(80.0f)) {
                            c0230s1.m556j(15L, 180);
                            final TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                            if (tapAccessibilityService != null) {
                                DisplayMetrics displayMetrics = tapAccessibilityService.getResources().getDisplayMetrics();
                                float f = displayMetrics.widthPixels;
                                float f4 = displayMetrics.heightPixels;
                                final float f5 = f / 2.0f;
                                final float f6 = f4 * 0.85f;
                                final float f7 = f4 * 0.15f;
                                tapAccessibilityService.m4156G(f5, f6, f5, f7, 150L);
                                final int i4 = 1;
                                handler.postDelayed(new Runnable() { // from class: D2.P1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i4) {
                                            case 0:
                                                tapAccessibilityService.m4156G(f5, f6, f5, f7, 150L);
                                                break;
                                            default:
                                                tapAccessibilityService.m4156G(f5, f6, f5, f7, 150L);
                                                break;
                                        }
                                    }
                                }, 180L);
                            }
                        } else if (rawY < (-c0230s1.m551d(80.0f))) {
                            c0230s1.m556j(15L, 180);
                            final TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                            if (tapAccessibilityService2 != null) {
                                DisplayMetrics displayMetrics2 = tapAccessibilityService2.getResources().getDisplayMetrics();
                                float f8 = displayMetrics2.widthPixels;
                                float f9 = displayMetrics2.heightPixels;
                                final float f10 = f8 / 2.0f;
                                final float f11 = f9 * 0.15f;
                                final float f12 = f9 * 0.85f;
                                tapAccessibilityService2.m4156G(f10, f11, f10, f12, 150L);
                                final int i5 = 0;
                                handler.postDelayed(new Runnable() { // from class: D2.P1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i5) {
                                            case 0:
                                                tapAccessibilityService2.m4156G(f10, f11, f10, f12, 150L);
                                                break;
                                            default:
                                                tapAccessibilityService2.m4156G(f10, f11, f10, f12, 150L);
                                                break;
                                        }
                                    }
                                }, 180L);
                            }
                        }
                    }
                    c0230s1.m557k();
                } else if (action == 2) {
                    float fAbs = Math.abs(motionEvent.getRawX() - c0230s1.f851z);
                    float rawY2 = motionEvent.getRawY() - c0230s1.f823A;
                    if (fAbs > c0230s1.m551d(10.0f) || Math.abs(rawY2) > c0230s1.m551d(10.0f)) {
                        RunnableC0104c runnableC0104c5 = c0230s1.f850y;
                        if (runnableC0104c5 != null) {
                            handler.removeCallbacks(runnableC0104c5);
                        }
                        if (!c0230s1.f845t) {
                            float fM6058o = AbstractC3457a.m6058o(rawY2 / c0230s1.m551d(c0230s1.f834i), -1.0f, 1.0f);
                            float f13 = c0230s1.f844s;
                            c0230s1.f844s = fM6058o;
                            if (!c0230s1.f843r) {
                                c0230s1.f843r = true;
                                handler.post(runnableC0226R1);
                                Log.d("ScrollAssistManager", "Joystick scrolling started.");
                            }
                            if (f13 != fM6058o) {
                                c0230s1.m557k();
                            }
                        }
                    } else {
                        float f14 = c0230s1.f844s;
                        c0230s1.f844s = 0.0f;
                        if (f14 != 0.0f) {
                            c0230s1.m557k();
                        }
                    }
                } else if (action == 3) {
                    RunnableC0104c runnableC0104c6 = c0230s1.f850y;
                    if (runnableC0104c6 != null) {
                        handler.removeCallbacks(runnableC0104c6);
                    }
                    c0230s1.f846u = false;
                    c0230s1.m558l();
                    if (c0230s1.f843r) {
                        c0230s1.f843r = false;
                        handler.removeCallbacks(runnableC0226R1);
                    }
                    c0230s1.m557k();
                }
                return true;
            default:
                C0230S1 c0230s2 = this.f728j;
                if (motionEvent.getAction() != 4) {
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                        c0230s2.f842q = System.currentTimeMillis();
                    }
                    return false;
                }
                if (System.currentTimeMillis() - c0230s2.f841p <= 130 || c0230s2.f846u) {
                    return true;
                }
                c0230s2.m555i();
                return true;
        }
    }

    public /* synthetic */ ViewOnTouchListenerC0211N1(C0230S1 c0230s1, FrameLayout frameLayout) {
        this.f728j = c0230s1;
    }
}
