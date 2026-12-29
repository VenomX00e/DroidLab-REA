package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import p013C2.RunnableC0104c;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.I1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0191I1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0195J1 f569b;

    public /* synthetic */ C0191I1(C0195J1 c0195j1, int i4) {
        this.f568a = i4;
        this.f569b = c0195j1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f568a) {
            case 0:
                AbstractC3284h.m5898e(animator, "animation");
                C0195J1 c0195j1 = this.f569b;
                RunnableC0104c runnableC0104c = c0195j1.f598O;
                if (!c0195j1.f613w) {
                    int i4 = c0195j1.f616z + 1;
                    c0195j1.f616z = i4;
                    if (i4 >= c0195j1.f605o) {
                        InterfaceC3202a interfaceC3202a = c0195j1.f614x;
                        if (interfaceC3202a != null) {
                            interfaceC3202a.mo135a();
                        }
                    } else {
                        c0195j1.postDelayed(runnableC0104c, 300L);
                    }
                } else {
                    c0195j1.postDelayed(runnableC0104c, 300L);
                }
                break;
            default:
                AbstractC3284h.m5898e(animator, "animation");
                C0195J1 c0195j2 = this.f569b;
                RunnableC0104c runnableC0104c2 = c0195j2.f598O;
                if (!c0195j2.f613w) {
                    int i5 = c0195j2.f616z + 1;
                    c0195j2.f616z = i5;
                    if (i5 >= c0195j2.f605o) {
                        InterfaceC3202a interfaceC3202a2 = c0195j2.f614x;
                        if (interfaceC3202a2 != null) {
                            interfaceC3202a2.mo135a();
                        }
                    } else {
                        c0195j2.postDelayed(runnableC0104c2, 400L);
                    }
                } else {
                    c0195j2.postDelayed(runnableC0104c2, 400L);
                }
                break;
        }
    }
}
