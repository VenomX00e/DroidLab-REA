package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p033G2.C0647p;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.C3291o;

/* JADX INFO: renamed from: D2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0320m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1416a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1417b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1418c;

    public /* synthetic */ C0320m(Object obj, int i4, Object obj2) {
        this.f1416a = i4;
        this.f1417b = obj;
        this.f1418c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f1416a) {
            case 1:
                AbstractC3284h.m5898e(animator, "animation");
                ((C0360v) this.f1417b).m850e(0.0f);
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                AbstractC3284h.m5898e(animator, "animation");
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i4 = this.f1416a;
        Object obj = this.f1418c;
        Object obj2 = this.f1417b;
        switch (i4) {
            case 0:
                C0335p c0335p = (C0335p) obj;
                AbstractC3284h.m5898e(animator, "animation");
                C0340q c0340q = (C0340q) obj2;
                WindowManager.LayoutParams layoutParams = c0340q.f1656g;
                if (layoutParams != null) {
                    c0340q.m794f(layoutParams, c0335p.f1535l);
                    c0335p.m723o(12L, 45);
                    c0335p.m707C();
                }
                break;
            case 1:
                AbstractC3284h.m5898e(animator, "animation");
                C0360v c0360v = (C0360v) obj2;
                c0360v.setVisibility(8);
                c0360v.m850e(0.0f);
                C0376z c0376z = (C0376z) obj;
                c0376z.f1883m = null;
                if (!c0376z.m879k("action_pulse_pill_enabled")) {
                    c0376z.m871b();
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC3284h.m5898e(animator, "animation");
                ((C0236U) obj2).f886h = false;
                ((FrameLayout) obj).setVisibility(8);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC3284h.m5898e(animator, "animation");
                WindowManager windowManager = AbstractC0225R0.f807a;
                AbstractC0225R0.m538n((C0214O0) obj, (Context) obj2);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                AbstractC3284h.m5898e(animator, "animation");
                WindowManager windowManager2 = AbstractC0262a1.f1031a;
                AbstractC0262a1.m621p((Context) obj2, (C0249X0) obj);
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                Context context = (Context) obj;
                AbstractC3284h.m5898e(animator, "animation");
                C0307j1 c0307j1 = (C0307j1) obj2;
                if (c0307j1.f1304o) {
                    AppWidgetHost appWidgetHost = C0337p1.f1581a;
                    C0337p1.m751R(context);
                }
                AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
                C0337p1.m745L(context, c0307j1);
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC3284h.m5898e(animator, "animation");
                FrameLayout frameLayout = (FrameLayout) obj2;
                frameLayout.setTranslationY(0.0f);
                frameLayout.setTranslationX(0.0f);
                frameLayout.setAlpha(1.0f);
                ((C0195J1) obj).m480h();
                break;
            default:
                AbstractC3284h.m5898e(animator, "animation");
                C0647p c0647p = (C0647p) obj2;
                c0647p.f2708o = 1.0f;
                C3291o c3291o = (C3291o) obj;
                if (!c3291o.f11160i) {
                    c3291o.f11160i = true;
                    InterfaceC3202a interfaceC3202a = c0647p.f2704k;
                    if (interfaceC3202a != null) {
                        interfaceC3202a.mo135a();
                    }
                }
                c0647p.invalidate();
                c0647p.f2705l.mo135a();
                break;
        }
    }
}
