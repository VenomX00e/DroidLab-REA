package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0322m1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0307j1 f1425a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WindowManager f1426b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FrameLayout f1427c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f1428d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f1429e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1430f;

    public C0322m1(C0307j1 c0307j1, WindowManager windowManager, FrameLayout frameLayout, Context context, int i4, int i5) {
        this.f1425a = c0307j1;
        this.f1426b = windowManager;
        this.f1427c = frameLayout;
        this.f1428d = context;
        this.f1429e = i4;
        this.f1430f = i5;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC3284h.m5898e(animator, "animation");
        C0307j1 c0307j1 = this.f1425a;
        c0307j1.f1306q = null;
        try {
            this.f1426b.removeView(this.f1427c);
        } catch (Exception unused) {
        }
        c0307j1.f1308s = null;
        c0307j1.f1311v = null;
        c0307j1.f1309t = null;
        AppWidgetHost appWidgetHost = C0337p1.f1581a;
        Integer numValueOf = Integer.valueOf(this.f1429e);
        Integer numValueOf2 = Integer.valueOf(this.f1430f);
        Context context = this.f1428d;
        C0337p1.m746M(context, c0307j1, numValueOf, numValueOf2);
        c0307j1.f1305p = EnumC0317l1.f1407p;
        if (c0307j1.f1304o) {
            C0337p1.m751R(context);
        }
        C0337p1.m745L(context, c0307j1);
    }
}
