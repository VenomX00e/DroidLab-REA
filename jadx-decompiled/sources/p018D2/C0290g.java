package p018D2;

import android.animation.ValueAnimator;
import p005B.AbstractC0025a;
import p159k1.C2412i;

/* JADX INFO: renamed from: D2.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0290g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0335p f1160b;

    public /* synthetic */ C0290g(C0335p c0335p, int i4) {
        this.f1159a = i4;
        this.f1160b = c0335p;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f1159a) {
            case 0:
                this.f1160b.setAlpha(((Float) AbstractC0025a.m44f(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                C0335p c0335p = this.f1160b;
                c0335p.f1496C = fFloatValue;
                c0335p.invalidate();
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                C0335p c0335p2 = this.f1160b;
                c0335p2.f1496C = fFloatValue2;
                c0335p2.invalidate();
                break;
            default:
                float fFloatValue3 = ((Float) AbstractC0025a.m44f(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                C0335p c0335p3 = this.f1160b;
                c0335p3.f1516S = fFloatValue3;
                c0335p3.invalidate();
                break;
        }
    }
}
