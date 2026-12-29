package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.view.WindowManager;
import p216w3.AbstractC3284h;
import p216w3.C3293q;

/* JADX INFO: renamed from: D2.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0332o1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0307j1 f1479a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3293q f1480b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3293q f1481c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f1482d;

    public C0332o1(C0307j1 c0307j1, C3293q c3293q, C3293q c3293q2, Context context) {
        this.f1479a = c0307j1;
        this.f1480b = c3293q;
        this.f1481c = c3293q2;
        this.f1482d = context;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC3284h.m5898e(animator, "animation");
        C0307j1 c0307j1 = this.f1479a;
        c0307j1.f1306q = null;
        int i4 = this.f1480b.f11162i;
        c0307j1.f1295f = i4;
        int i5 = this.f1481c.f11162i;
        c0307j1.f1296g = i5;
        WindowManager.LayoutParams layoutParams = c0307j1.f1311v;
        if (layoutParams != null) {
            layoutParams.x = i4;
        }
        if (layoutParams != null) {
            layoutParams.y = i5;
        }
        c0307j1.f1305p = EnumC0317l1.f1401j;
        boolean z4 = c0307j1.f1304o;
        Context context = this.f1482d;
        if (z4) {
            AppWidgetHost appWidgetHost = C0337p1.f1581a;
            C0337p1.m751R(context);
        }
        AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
        C0337p1.m745L(context, c0307j1);
    }
}
