package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.K1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0199K1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FrameLayout f635b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0203L1 f636c;

    public /* synthetic */ C0199K1(FrameLayout frameLayout, C0203L1 c0203l1, int i4) {
        this.f634a = i4;
        this.f635b = frameLayout;
        this.f636c = c0203l1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f634a) {
            case 0:
                AbstractC3284h.m5898e(animator, "animation");
                FrameLayout frameLayout = this.f635b;
                frameLayout.setVisibility(8);
                frameLayout.setTranslationY(0.0f);
                frameLayout.setTranslationX(0.0f);
                frameLayout.setAlpha(1.0f);
                C0203L1 c0203l1 = this.f636c;
                c0203l1.f651f = null;
                C0195J1 c0195j1 = c0203l1.f650e;
                if (c0195j1 != null) {
                    c0195j1.m481i();
                }
                break;
            default:
                AbstractC3284h.m5898e(animator, "animation");
                FrameLayout frameLayout2 = this.f635b;
                frameLayout2.setVisibility(8);
                frameLayout2.setTranslationX(0.0f);
                frameLayout2.setTranslationY(0.0f);
                frameLayout2.setAlpha(1.0f);
                C0203L1 c0203l2 = this.f636c;
                c0203l2.f651f = null;
                C0195J1 c0195j2 = c0203l2.f650e;
                if (c0195j2 != null) {
                    c0195j2.m481i();
                }
                break;
        }
    }
}
