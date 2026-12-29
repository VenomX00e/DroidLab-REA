package p018D2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.MainActivity;
import p019D3.AbstractC0388i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.Q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0222Q0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f792a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f793b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f794c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f795d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f796e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f797f;

    public /* synthetic */ C0222Q0(Object obj, int i4, int i5, int i6, Context context, int i7) {
        this.f792a = i7;
        this.f797f = obj;
        this.f793b = i4;
        this.f794c = i5;
        this.f795d = i6;
        this.f796e = context;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i4 = this.f792a;
        Context context = this.f796e;
        int i5 = this.f795d;
        int i6 = this.f794c;
        int i7 = this.f793b;
        Object obj = this.f797f;
        AbstractC3284h.m5898e(animator, "animation");
        switch (i4) {
            case 0:
                C0214O0 c0214o0 = (C0214O0) obj;
                int i8 = i6 * 2;
                c0214o0.f742i = i7 - i8;
                c0214o0.f743j = i5 - i8;
                WindowManager windowManager = AbstractC0225R0.f807a;
                AbstractC0225R0.m538n(c0214o0, context);
                MainActivity mainActivity = MainActivity.f6823T;
                AbstractC0388i.m913L();
                break;
            default:
                C0249X0 c0249x0 = (C0249X0) obj;
                int i9 = i6 * 2;
                c0249x0.f973g = i7 - i9;
                c0249x0.f974h = i5 - i9;
                WindowManager windowManager2 = AbstractC0262a1.f1031a;
                AbstractC0262a1.m621p(context, c0249x0);
                break;
        }
    }
}
