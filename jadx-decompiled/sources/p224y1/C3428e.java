package p224y1;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: y1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3428e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3429f f11664a;

    public C3428e(C3429f c3429f) {
        this.f11664a = c3429f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C3429f c3429f = this.f11664a;
        c3429f.f11668b.setAlpha(iFloatValue);
        c3429f.f11669c.setAlpha(iFloatValue);
        c3429f.f11680n.invalidate();
    }
}
