package p018D2;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p080R0.AbstractC1312d;
import p159k1.C2412i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.T2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0235T2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f877i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0279d3 f878j;

    public /* synthetic */ RunnableC0235T2(C0279d3 c0279d3, int i4) {
        this.f877i = i4;
        this.f878j = c0279d3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f877i;
        C0279d3 c0279d3 = this.f878j;
        switch (i4) {
            case 0:
                c0279d3.m635F(true);
                break;
            case 1:
                if (c0279d3.f1117u) {
                    TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                    if (!AbstractC3457a.m6011F()) {
                        c0279d3.m641L(false);
                    }
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                c0279d3.m657t();
                if (!c0279d3.m661x()) {
                    c0279d3.m656s();
                } else {
                    c0279d3.f1115s = true;
                    c0279d3.m638I();
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                c0279d3.m658u();
                c0279d3.f1115s = false;
                c0279d3.f1116t = true;
                c0279d3.m637H();
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                boolean zM661x = c0279d3.m661x();
                if (c0279d3.f1116t && !c0279d3.f1115s) {
                    if (!c0279d3.f1117u) {
                        c0279d3.m658u();
                        c0279d3.m637H();
                    } else {
                        FrameLayout frameLayout = c0279d3.f1102f;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(8);
                        }
                        LinearLayout linearLayout = c0279d3.f1103g;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        FrameLayout frameLayout2 = c0279d3.f1110n;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(8);
                        }
                    }
                } else if (!zM661x) {
                    c0279d3.m656s();
                } else {
                    c0279d3.m657t();
                    c0279d3.f1115s = true;
                    if (!c0279d3.f1117u) {
                        c0279d3.m638I();
                    } else {
                        FrameLayout frameLayout3 = c0279d3.f1102f;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(8);
                        }
                        LinearLayout linearLayout2 = c0279d3.f1103g;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        FrameLayout frameLayout4 = c0279d3.f1110n;
                        if (frameLayout4 != null) {
                            frameLayout4.setVisibility(8);
                        }
                    }
                }
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                c0279d3.m644b(false);
                c0279d3.m657t();
                c0279d3.m658u();
                c0279d3.f1116t = false;
                c0279d3.f1115s = false;
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!c0279d3.m661x()) {
                    c0279d3.m656s();
                } else if (!c0279d3.m660w()) {
                    c0279d3.m638I();
                } else {
                    c0279d3.m633D();
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                if (c0279d3.f1117u) {
                    TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                    if (!AbstractC3457a.m6011F()) {
                        c0279d3.m641L(false);
                    }
                }
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                boolean zM660w = c0279d3.m660w();
                Context context = c0279d3.f1097a;
                if (!zM660w) {
                    FrameLayout frameLayout5 = c0279d3.f1110n;
                    if (frameLayout5 != null && frameLayout5.getVisibility() == 0) {
                        AbstractC1312d.m2360F(context);
                        c0279d3.f1115s = false;
                        c0279d3.f1116t = true;
                        c0279d3.m650i().edit().putBoolean("feature_config_taskbar_is_minimized", false).apply();
                        c0279d3.m647f().edit().putBoolean("flutter.feature_config_taskbar_is_minimized", false).apply();
                        c0279d3.m658u();
                        c0279d3.m637H();
                    } else {
                        AbstractC1312d.m2360F(context);
                        c0279d3.f1116t = true;
                        c0279d3.f1115s = false;
                        c0279d3.m658u();
                        c0279d3.m637H();
                    }
                } else {
                    AbstractC1312d.m2360F(context);
                    c0279d3.m633D();
                }
                break;
            default:
                c0279d3.f1116t = true;
                c0279d3.f1115s = false;
                c0279d3.m658u();
                c0279d3.m637H();
                break;
        }
    }
}
