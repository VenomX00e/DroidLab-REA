package p224y1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: y1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3427d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f11662a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3429f f11663b;

    public C3427d(C3429f c3429f) {
        this.f11663b = c3429f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f11662a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f11662a) {
            this.f11662a = false;
            return;
        }
        C3429f c3429f = this.f11663b;
        if (((Float) c3429f.f11687u.getAnimatedValue()).floatValue() == 0.0f) {
            c3429f.f11688v = 0;
            c3429f.m5987e(0);
        } else {
            c3429f.f11688v = 2;
            c3429f.f11680n.invalidate();
        }
    }
}
