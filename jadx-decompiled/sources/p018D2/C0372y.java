package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0372y extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1854a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0376z f1855b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FrameLayout f1856c;

    public /* synthetic */ C0372y(C0376z c0376z, FrameLayout frameLayout, int i4) {
        this.f1854a = i4;
        this.f1855b = c0376z;
        this.f1856c = frameLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1854a) {
            case 0:
                AbstractC3284h.m5898e(animator, "animation");
                C0376z c0376z = this.f1855b;
                if (AbstractC3284h.m5894a(c0376z.f1882l, animator)) {
                    FrameLayout frameLayout = this.f1856c;
                    frameLayout.setScaleX(1.0f);
                    frameLayout.setScaleY(1.0f);
                    c0376z.f1882l = null;
                }
                break;
            default:
                AbstractC3284h.m5898e(animator, "animation");
                C0376z c0376z2 = this.f1855b;
                if (AbstractC3284h.m5894a(c0376z2.f1882l, animator)) {
                    FrameLayout frameLayout2 = this.f1856c;
                    frameLayout2.setScaleX(1.0f);
                    frameLayout2.setScaleY(1.0f);
                    frameLayout2.setTranslationY(0.0f);
                    frameLayout2.setAlpha(1.0f);
                    c0376z2.f1882l = null;
                }
                break;
        }
    }
}
