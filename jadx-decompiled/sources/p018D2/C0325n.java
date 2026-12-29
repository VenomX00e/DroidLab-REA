package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0325n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1439a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1440b;

    public /* synthetic */ C0325n(int i4, Object obj) {
        this.f1439a = i4;
        this.f1440b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f1439a) {
            case 1:
                AbstractC3284h.m5898e(animator, "animation");
                ((C0376z) this.f1440b).m871b();
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1440b;
                actionBarOverlayLayout.f5566B = null;
                actionBarOverlayLayout.f5580r = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1439a) {
            case 0:
                AbstractC3284h.m5898e(animator, "animation");
                C0335p c0335p = (C0335p) this.f1440b;
                if (!c0335p.f1494B) {
                    c0335p.f1563z = false;
                    c0335p.f1496C = 1.0f;
                    c0335p.invalidate();
                }
                break;
            case 1:
                AbstractC3284h.m5898e(animator, "animation");
                ((C0376z) this.f1440b).m871b();
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1440b;
                actionBarOverlayLayout.f5566B = null;
                actionBarOverlayLayout.f5580r = false;
                break;
        }
    }
}
