package p018D2;

import android.animation.ValueAnimator;
import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p005B.AbstractC0025a;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0280e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1119a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WindowManager.LayoutParams f1120b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1121c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ View f1122d;

    public /* synthetic */ C0280e(C0340q c0340q, C0335p c0335p, WindowManager.LayoutParams layoutParams) {
        this.f1119a = 0;
        this.f1121c = c0340q;
        this.f1122d = c0335p;
        this.f1120b = layoutParams;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i4 = this.f1119a;
        View view = this.f1122d;
        Object obj = this.f1121c;
        WindowManager.LayoutParams layoutParams = this.f1120b;
        switch (i4) {
            case 0:
                C0340q c0340q = (C0340q) obj;
                C0335p c0335p = (C0335p) view;
                AbstractC3284h.m5898e(valueAnimator, "animator");
                if (c0340q.f1655f == c0335p && c0340q.f1656g == layoutParams && c0335p.isAttachedToWindow() && !c0335p.m724p()) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    AbstractC3284h.m5896c(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    layoutParams.y = ((Integer) animatedValue).intValue();
                    c0335p.m709F(layoutParams);
                    break;
                }
                break;
            case 1:
                C0291g0 c0291g0 = (C0291g0) obj;
                FrameLayout frameLayout = (FrameLayout) view;
                layoutParams.x = ((Integer) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                try {
                    c0291g0.f1172c.updateViewLayout(frameLayout, layoutParams);
                } catch (Exception unused) {
                    return;
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0357u0 c0357u0 = (C0357u0) obj;
                FrameLayout frameLayout2 = (FrameLayout) view;
                layoutParams.x = ((Integer) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                try {
                    ((WindowManager) c0357u0.f1791m).updateViewLayout(frameLayout2, layoutParams);
                } catch (Exception unused2) {
                    return;
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                Context context = (Context) obj;
                FrameLayout frameLayout3 = (FrameLayout) view;
                layoutParams.x = ((Integer) AbstractC0025a.m44f(valueAnimator, "va", "null cannot be cast to non-null type kotlin.Int")).intValue();
                try {
                    AppWidgetHost appWidgetHost = C0337p1.f1581a;
                    ((WindowManager) C0337p1.m773u(context).f7683i).updateViewLayout(frameLayout3, layoutParams);
                } catch (Exception unused3) {
                    return;
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C0279d3 c0279d3 = (C0279d3) obj;
                FrameLayout frameLayout4 = (FrameLayout) view;
                layoutParams.x = ((Integer) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                try {
                    c0279d3.f1099c.updateViewLayout(frameLayout4, layoutParams);
                } catch (Exception unused4) {
                    return;
                }
                break;
            default:
                WindowManager windowManager = (WindowManager) obj;
                FrameLayout frameLayout5 = (FrameLayout) view;
                layoutParams.x = ((Integer) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                try {
                    windowManager.updateViewLayout(frameLayout5, layoutParams);
                } catch (Exception unused5) {
                    return;
                }
                break;
        }
    }

    public /* synthetic */ C0280e(WindowManager.LayoutParams layoutParams, Object obj, FrameLayout frameLayout, int i4) {
        this.f1119a = i4;
        this.f1120b = layoutParams;
        this.f1121c = obj;
        this.f1122d = frameLayout;
    }
}
