package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.MainActivity;
import p019D3.AbstractC0388i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0315l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1394a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1395b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1396c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1397d;

    public /* synthetic */ C0315l(Object obj, Object obj2, Object obj3, int i4) {
        this.f1394a = i4;
        this.f1395b = obj;
        this.f1396c = obj2;
        this.f1397d = obj3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i4 = this.f1394a;
        Object obj = this.f1397d;
        Object obj2 = this.f1396c;
        Object obj3 = this.f1395b;
        switch (i4) {
            case 0:
                C0340q c0340q = (C0340q) obj2;
                AbstractC3284h.m5898e(animator, "animation");
                C0335p c0335p = (C0335p) obj3;
                if (!c0335p.f1494B) {
                    WindowManager.LayoutParams layoutParams = c0340q.f1656g;
                    if (layoutParams != null) {
                        int i5 = c0335p.f1535l;
                        layoutParams.width = i5;
                        layoutParams.height = i5;
                        PointF pointF = c0335p.f1524d0;
                        layoutParams.x = (int) pointF.x;
                        layoutParams.y = (int) pointF.y;
                        c0335p.f1561y = false;
                        c0335p.f1563z = false;
                        c0335p.f1492A = false;
                        c0335p.f1496C = 0.0f;
                        c0335p.f1518U = 0;
                        c0335p.f1540n0 = c0335p.m728u(0);
                        c0335p.m709F(layoutParams);
                        c0340q.m794f(layoutParams, c0335p.f1535l);
                        c0335p.setAlpha(c0335p.f1546q0);
                        c0335p.m707C();
                    }
                    InterfaceC3202a interfaceC3202a = (InterfaceC3202a) obj;
                    if (interfaceC3202a != null) {
                        interfaceC3202a.mo135a();
                    }
                }
                break;
            case 1:
                AbstractC3284h.m5898e(animator, "animation");
                View view = (View) obj3;
                view.setScaleX(0.92f);
                view.setScaleY(0.92f);
                view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
                WindowManager windowManager = AbstractC0225R0.f807a;
                AbstractC0225R0.m538n((C0214O0) obj, (Context) obj2);
                MainActivity mainActivity = MainActivity.f6823T;
                AbstractC0388i.m913L();
                break;
            default:
                AbstractC3284h.m5898e(animator, "animation");
                WindowManager windowManager2 = AbstractC0262a1.f1031a;
                C0249X0 c0249x0 = (C0249X0) obj2;
                AbstractC0262a1.m621p((Context) obj3, c0249x0);
                ((ViewGroup) obj).animate().alpha(c0249x0.f970d ? 1.0f : c0249x0.f975i).setDuration(120L).start();
                break;
        }
    }
}
