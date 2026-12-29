package p018D2;

import android.animation.ValueAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: D2.I0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0190I0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f560a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WindowManager.LayoutParams f561b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f562c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f563d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f564e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f565f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ WindowManager f566g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ FrameLayout f567h;

    public /* synthetic */ C0190I0(WindowManager.LayoutParams layoutParams, int i4, int i5, int i6, int i7, WindowManager windowManager, FrameLayout frameLayout, int i8) {
        this.f560a = i8;
        this.f561b = layoutParams;
        this.f562c = i4;
        this.f563d = i5;
        this.f564e = i6;
        this.f565f = i7;
        this.f566g = windowManager;
        this.f567h = frameLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f560a) {
            case 0:
                WindowManager windowManager = this.f566g;
                FrameLayout frameLayout = this.f567h;
                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                int i4 = this.f562c;
                int i5 = (int) (((this.f563d - i4) * fFloatValue) + i4);
                WindowManager.LayoutParams layoutParams = this.f561b;
                layoutParams.width = i5;
                int i6 = this.f564e;
                layoutParams.height = (int) (((this.f565f - i6) * fFloatValue) + i6);
                try {
                    windowManager.updateViewLayout(frameLayout, layoutParams);
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                WindowManager windowManager2 = this.f566g;
                FrameLayout frameLayout2 = this.f567h;
                float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                int i7 = this.f562c;
                int i8 = (int) (((this.f563d - i7) * fFloatValue2) + i7);
                WindowManager.LayoutParams layoutParams2 = this.f561b;
                layoutParams2.width = i8;
                int i9 = this.f564e;
                layoutParams2.height = (int) (((this.f565f - i9) * fFloatValue2) + i9);
                try {
                    windowManager2.updateViewLayout(frameLayout2, layoutParams2);
                } catch (Exception unused2) {
                    return;
                }
                break;
        }
    }
}
