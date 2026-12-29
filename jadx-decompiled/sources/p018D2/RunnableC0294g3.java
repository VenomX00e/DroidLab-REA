package p018D2;

import android.content.SharedPreferences;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p013C2.RunnableC0095V;
import p159k1.C2412i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.g3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0294g3 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1203i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ComponentCallbacks2C0314k3 f1204j;

    public /* synthetic */ RunnableC0294g3(ComponentCallbacks2C0314k3 componentCallbacks2C0314k3, int i4) {
        this.f1203i = i4;
        this.f1204j = componentCallbacks2C0314k3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f1203i;
        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f1204j;
        switch (i4) {
            case 0:
                if (!componentCallbacks2C0314k3.f1363H && !componentCallbacks2C0314k3.f1374S) {
                    componentCallbacks2C0314k3.f1364I = true;
                    componentCallbacks2C0314k3.f1365J = componentCallbacks2C0314k3.f1357B;
                    componentCallbacks2C0314k3.f1366K = componentCallbacks2C0314k3.f1358C;
                    componentCallbacks2C0314k3.m688l();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout = componentCallbacks2C0314k3.f1379l;
                if (frameLayout != null && frameLayout.getVisibility() == 0) {
                    componentCallbacks2C0314k3.m688l();
                    componentCallbacks2C0314k3.m681d();
                } else {
                    FrameLayout frameLayout2 = componentCallbacks2C0314k3.f1372Q;
                    if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
                        componentCallbacks2C0314k3.m688l();
                        FrameLayout frameLayout3 = componentCallbacks2C0314k3.f1372Q;
                        if (frameLayout3 == null) {
                            componentCallbacks2C0314k3.f1371P = false;
                            componentCallbacks2C0314k3.f1373R = true;
                            componentCallbacks2C0314k3.m684g(true);
                        } else {
                            frameLayout3.setClickable(false);
                            frameLayout3.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(160L).setInterpolator(new AccelerateInterpolator()).withEndAction(new RunnableC0095V(componentCallbacks2C0314k3, 20, frameLayout3)).start();
                        }
                    } else {
                        componentCallbacks2C0314k3.m688l();
                        componentCallbacks2C0314k3.f1371P = false;
                        componentCallbacks2C0314k3.f1373R = true;
                        componentCallbacks2C0314k3.m684g(true);
                    }
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                componentCallbacks2C0314k3.m690n();
                WindowManager windowManager = componentCallbacks2C0314k3.f1378k;
                SharedPreferences sharedPreferences = componentCallbacks2C0314k3.f1376i.getSharedPreferences("droidlab_prefs", 0);
                boolean z4 = sharedPreferences.getBoolean("feature_config_touchpad_floating_button", false);
                if (sharedPreferences.getBoolean("feature_config_touchpad_visualize", false) || (componentCallbacks2C0314k3.f1373R && !componentCallbacks2C0314k3.f1371P)) {
                    componentCallbacks2C0314k3.m684g(true);
                } else if (z4 || componentCallbacks2C0314k3.f1371P) {
                    FrameLayout frameLayout4 = componentCallbacks2C0314k3.f1372Q;
                    if (frameLayout4 != null) {
                        try {
                            frameLayout4.animate().cancel();
                            frameLayout4.clearAnimation();
                            if (windowManager != null) {
                                windowManager.removeViewImmediate(frameLayout4);
                            }
                            break;
                        } catch (Exception unused) {
                            if (windowManager != null) {
                                try {
                                    windowManager.removeView(frameLayout4);
                                    break;
                                } catch (Exception unused2) {
                                }
                            }
                        }
                        componentCallbacks2C0314k3.f1372Q = null;
                    }
                    componentCallbacks2C0314k3.m683f();
                }
                break;
            default:
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                if (!AbstractC3457a.m6011F()) {
                    componentCallbacks2C0314k3.f1391x = false;
                } else {
                    componentCallbacks2C0314k3.m686j();
                }
                break;
        }
    }
}
