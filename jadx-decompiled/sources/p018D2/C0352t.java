package p018D2;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import p005B.AbstractC0025a;
import p159k1.C2412i;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0352t implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1769a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FrameLayout f1770b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f1771c;

    public /* synthetic */ C0352t(FrameLayout frameLayout, float f, int i4) {
        this.f1769a = i4;
        this.f1770b = frameLayout;
        this.f1771c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f1769a) {
            case 0:
                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "a", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                float f = (0.3f * fFloatValue) + 0.7f;
                FrameLayout frameLayout = this.f1770b;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                frameLayout.setTranslationY((1.0f - fFloatValue) * this.f1771c);
                frameLayout.setAlpha(AbstractC3457a.m6058o(fFloatValue, 0.0f, 1.0f));
                break;
            case 1:
                float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "a", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                float f4 = 1.0f - (0.2f * fFloatValue2);
                FrameLayout frameLayout2 = this.f1770b;
                frameLayout2.setScaleX(f4);
                frameLayout2.setScaleY(f4);
                frameLayout2.setTranslationY(this.f1771c * fFloatValue2);
                frameLayout2.setAlpha(AbstractC3457a.m6058o(1.0f - fFloatValue2, 0.0f, 1.0f));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                float fFloatValue3 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                float f5 = (-this.f1771c) * fFloatValue3;
                FrameLayout frameLayout3 = this.f1770b;
                frameLayout3.setTranslationX(f5);
                frameLayout3.setAlpha(AbstractC3457a.m6058o(1.0f - fFloatValue3, 0.0f, 1.0f));
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                float fFloatValue4 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                float f6 = (1.0f - fFloatValue4) * (-this.f1771c);
                FrameLayout frameLayout4 = this.f1770b;
                frameLayout4.setTranslationX(f6);
                frameLayout4.setAlpha(AbstractC3457a.m6058o(fFloatValue4, 0.0f, 1.0f));
                break;
            default:
                AbstractC3284h.m5898e(valueAnimator, "anim");
                float animatedFraction = valueAnimator.getAnimatedFraction();
                float f7 = (1.0f - animatedFraction) * this.f1771c;
                FrameLayout frameLayout5 = this.f1770b;
                frameLayout5.setTranslationY(f7);
                frameLayout5.setAlpha(Math.min(1.0f, animatedFraction * 1.4f));
                break;
        }
    }
}
