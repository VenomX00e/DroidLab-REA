package p018D2;

import android.animation.ValueAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p005B.AbstractC0025a;
import p216w3.C3293q;

/* JADX INFO: renamed from: D2.J0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0194J0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f571a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WindowManager.LayoutParams f572b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f573c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f574d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f575e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f576f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f577g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C3293q f578h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f579i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3293q f580j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ WindowManager f581k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ FrameLayout f582l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f583m;

    public /* synthetic */ C0194J0(WindowManager.LayoutParams layoutParams, int i4, int i5, int i6, int i7, int i8, C3293q c3293q, int i9, C3293q c3293q2, Object obj, WindowManager windowManager, FrameLayout frameLayout, int i10) {
        this.f571a = i10;
        this.f572b = layoutParams;
        this.f573c = i4;
        this.f574d = i5;
        this.f575e = i6;
        this.f576f = i7;
        this.f577g = i8;
        this.f578h = c3293q;
        this.f579i = i9;
        this.f580j = c3293q2;
        this.f583m = obj;
        this.f581k = windowManager;
        this.f582l = frameLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f571a) {
            case 0:
                C0214O0 c0214o0 = (C0214O0) this.f583m;
                WindowManager windowManager = this.f581k;
                FrameLayout frameLayout = this.f582l;
                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                int i4 = this.f573c;
                int i5 = (int) (((this.f574d - i4) * fFloatValue) + i4);
                WindowManager.LayoutParams layoutParams = this.f572b;
                layoutParams.width = i5;
                int i6 = this.f575e;
                layoutParams.height = (int) (((this.f576f - i6) * fFloatValue) + i6);
                int i7 = this.f577g;
                int i8 = (int) (((this.f578h.f11162i - i7) * fFloatValue) + i7);
                layoutParams.x = i8;
                int i9 = this.f579i;
                int i10 = (int) (((this.f580j.f11162i - i9) * fFloatValue) + i9);
                layoutParams.y = i10;
                c0214o0.f738e = i8;
                c0214o0.f739f = i10;
                try {
                    windowManager.updateViewLayout(frameLayout, layoutParams);
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                C0249X0 c0249x0 = (C0249X0) this.f583m;
                WindowManager windowManager2 = this.f581k;
                FrameLayout frameLayout2 = this.f582l;
                float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                int i11 = this.f573c;
                int i12 = (int) (((this.f574d - i11) * fFloatValue2) + i11);
                WindowManager.LayoutParams layoutParams2 = this.f572b;
                layoutParams2.width = i12;
                int i13 = this.f575e;
                layoutParams2.height = (int) (((this.f576f - i13) * fFloatValue2) + i13);
                int i14 = this.f577g;
                int i15 = (int) (((this.f578h.f11162i - i14) * fFloatValue2) + i14);
                layoutParams2.x = i15;
                int i16 = this.f579i;
                int i17 = (int) (((this.f580j.f11162i - i16) * fFloatValue2) + i16);
                layoutParams2.y = i17;
                c0249x0.f971e = i15;
                c0249x0.f972f = i17;
                try {
                    windowManager2.updateViewLayout(frameLayout2, layoutParams2);
                } catch (Exception unused2) {
                    return;
                }
                break;
        }
    }
}
