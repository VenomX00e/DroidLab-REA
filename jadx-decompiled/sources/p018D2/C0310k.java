package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0310k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0335p f1323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1324b;

    public C0310k(C0335p c0335p, int i4) {
        this.f1323a = c0335p;
        this.f1324b = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC3284h.m5898e(animator, "animation");
        C0335p c0335p = this.f1323a;
        if (c0335p.f1494B) {
            return;
        }
        int i4 = this.f1324b;
        c0335p.f1518U = i4;
        ArrayList arrayListM730w = c0335p.f1521a0;
        if (arrayListM730w == null) {
            arrayListM730w = c0335p.m730w(i4);
        }
        c0335p.f1540n0 = arrayListM730w;
        c0335p.f1520W = null;
        c0335p.f1521a0 = null;
        c0335p.f1515R = false;
        c0335p.f1516S = 1.0f;
        c0335p.m723o(8L, 35);
        c0335p.invalidate();
    }
}
