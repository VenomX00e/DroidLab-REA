package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0327n1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0307j1 f1443a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FrameLayout f1444b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ImageView f1445c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ WindowManager.LayoutParams f1446d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f1447e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1448f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f1449g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f1450h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ WindowManager f1451i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0312k1 f1452j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Context f1453k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AppWidgetHostView f1454l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ AppWidgetManager f1455m;

    public C0327n1(C0307j1 c0307j1, FrameLayout frameLayout, ImageView imageView, WindowManager.LayoutParams layoutParams, int i4, int i5, int i6, int i7, WindowManager windowManager, C0312k1 c0312k1, Context context, AppWidgetHostView appWidgetHostView, AppWidgetManager appWidgetManager) {
        this.f1443a = c0307j1;
        this.f1444b = frameLayout;
        this.f1445c = imageView;
        this.f1446d = layoutParams;
        this.f1447e = i4;
        this.f1448f = i5;
        this.f1449g = i6;
        this.f1450h = i7;
        this.f1451i = windowManager;
        this.f1452j = c0312k1;
        this.f1453k = context;
        this.f1454l = appWidgetHostView;
        this.f1455m = appWidgetManager;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC3284h.m5898e(animator, "animation");
        C0307j1 c0307j1 = this.f1443a;
        c0307j1.f1306q = null;
        try {
            this.f1444b.removeView(this.f1445c);
        } catch (Exception unused) {
        }
        int i4 = this.f1447e;
        WindowManager.LayoutParams layoutParams = this.f1446d;
        layoutParams.x = i4;
        layoutParams.y = this.f1448f;
        int i5 = this.f1449g;
        layoutParams.width = i5;
        int i6 = this.f1450h;
        layoutParams.height = i6;
        try {
            this.f1451i.updateViewLayout(this.f1452j, layoutParams);
        } catch (Exception unused2) {
        }
        AppWidgetHost appWidgetHost = C0337p1.f1581a;
        Context context = this.f1453k;
        int iM737D = (int) C0337p1.m737D(context, i5);
        int iM737D2 = (int) C0337p1.m737D(context, i6);
        Bundle bundle = new Bundle();
        bundle.putInt("appWidgetMinWidth", iM737D);
        bundle.putInt("appWidgetMaxWidth", iM737D);
        bundle.putInt("appWidgetMinHeight", iM737D2);
        bundle.putInt("appWidgetMaxHeight", iM737D2);
        try {
            this.f1454l.updateAppWidgetSize(bundle, iM737D, iM737D2, iM737D, iM737D2);
            this.f1455m.updateAppWidgetOptions(c0307j1.f1291b, bundle);
        } catch (Exception unused3) {
        }
        c0307j1.f1305p = EnumC0317l1.f1401j;
        if (c0307j1.f1304o) {
            AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
            C0337p1.m751R(context);
        }
        AppWidgetHost appWidgetHost3 = C0337p1.f1581a;
        C0337p1.m745L(context, c0307j1);
    }
}
