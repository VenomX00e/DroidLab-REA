package p018D2;

import android.util.DisplayMetrics;
import android.util.Log;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p013C2.EnumC0123l0;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.R1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0226R1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f810i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0230S1 f811j;

    public /* synthetic */ RunnableC0226R1(C0230S1 c0230s1, int i4) {
        this.f810i = i4;
        this.f811j = c0230s1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f810i) {
            case 0:
                C0230S1 c0230s1 = this.f811j;
                if (c0230s1.f845t) {
                    TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                    if (tapAccessibilityService != null) {
                        EnumC0123l0 enumC0123l0M4164e = tapAccessibilityService.m4164e();
                        if (enumC0123l0M4164e == EnumC0123l0.f364j || enumC0123l0M4164e == EnumC0123l0.f366l) {
                            Log.d("ScrollAssistManager", "Bottom of scrollable view reached. Stopping auto-scroll.");
                            c0230s1.m556j(30L, 220);
                            c0230s1.m555i();
                        } else {
                            DisplayMetrics displayMetrics = tapAccessibilityService.getResources().getDisplayMetrics();
                            float f = displayMetrics.widthPixels / 2.0f;
                            float f4 = 0.65f * displayMetrics.heightPixels;
                            float fM551d = c0230s1.m551d(35.0f);
                            float f5 = c0230s1.f839n;
                            long jM6060q = AbstractC3457a.m6060q((long) (80 / f5), 40L, 120L);
                            c0230s1.f841p = System.currentTimeMillis();
                            tapAccessibilityService.m4156G(f, f4, f, f4 - (fM551d * f5), jM6060q);
                            if (c0230s1.f838m) {
                                c0230s1.m556j(8L, 60);
                            }
                        }
                    }
                    c0230s1.f849x.postDelayed(this, AbstractC3457a.m6060q((long) (250 / c0230s1.f839n), 60L, 600L));
                    break;
                }
                break;
            default:
                C0230S1 c0230s2 = this.f811j;
                if (c0230s2.f843r) {
                    TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                    if (tapAccessibilityService2 != null) {
                        float f6 = c0230s2.f844s;
                        EnumC0123l0 enumC0123l0M4164e2 = tapAccessibilityService2.m4164e();
                        EnumC0123l0 enumC0123l0 = EnumC0123l0.f366l;
                        boolean z4 = false;
                        boolean z5 = f6 > 0.0f && (enumC0123l0M4164e2 == EnumC0123l0.f364j || enumC0123l0M4164e2 == enumC0123l0);
                        if (f6 < 0.0f && (enumC0123l0M4164e2 == EnumC0123l0.f363i || enumC0123l0M4164e2 == enumC0123l0)) {
                            z4 = true;
                        }
                        if (z5 || z4) {
                            if (c0230s2.f838m) {
                                c0230s2.m556j(6L, 60);
                            }
                        } else if (Math.abs(f6) > 0.05f) {
                            DisplayMetrics displayMetrics2 = tapAccessibilityService2.getResources().getDisplayMetrics();
                            float f7 = displayMetrics2.widthPixels / 2.0f;
                            float f8 = displayMetrics2.heightPixels * (f6 > 0.0f ? 0.75f : 0.25f);
                            float fAbs = Math.abs(f6) * c0230s2.m551d(100.0f);
                            float f9 = f6 > 0.0f ? f8 - fAbs : f8 + fAbs;
                            long jM6060q2 = AbstractC3457a.m6060q((long) (120 / Math.abs(f6)), 50L, 180L);
                            c0230s2.f841p = System.currentTimeMillis();
                            tapAccessibilityService2.m4156G(f7, f8, f7, AbstractC3457a.m6058o(f9, 0.0f, displayMetrics2.heightPixels), jM6060q2);
                            if (c0230s2.f838m) {
                                c0230s2.m556j(5L, 50);
                            }
                        }
                    }
                    c0230s2.f849x.postDelayed(this, AbstractC3457a.m6060q((long) (180 / AbstractC3457a.m6058o(Math.abs(c0230s2.f844s), 0.01f, 1.0f)), 60L, 450L));
                    break;
                }
                break;
        }
    }
}
