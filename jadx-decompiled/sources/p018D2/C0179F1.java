package p018D2;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.F1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0179F1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f514a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FrameLayout f515b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f516c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f517d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f518e;

    public /* synthetic */ C0179F1(FrameLayout frameLayout, float f, float f4, float f5, int i4) {
        this.f514a = i4;
        this.f515b = frameLayout;
        this.f516c = f;
        this.f517d = f4;
        this.f518e = f5;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f514a) {
            case 0:
                AbstractC3284h.m5898e(valueAnimator, "anim");
                float animatedFraction = valueAnimator.getAnimatedFraction();
                float f = this.f517d;
                float f4 = this.f516c;
                float f5 = ((f - f4) * animatedFraction) + f4;
                FrameLayout frameLayout = this.f515b;
                frameLayout.setTranslationY(f5);
                frameLayout.setAlpha((1.0f - animatedFraction) * this.f518e);
                break;
            default:
                AbstractC3284h.m5898e(valueAnimator, "anim");
                float animatedFraction2 = valueAnimator.getAnimatedFraction();
                float f6 = this.f517d;
                float f7 = this.f516c;
                float f8 = ((f6 - f7) * animatedFraction2) + f7;
                FrameLayout frameLayout2 = this.f515b;
                frameLayout2.setTranslationX(f8);
                frameLayout2.setAlpha((1.0f - animatedFraction2) * this.f518e);
                break;
        }
    }
}
