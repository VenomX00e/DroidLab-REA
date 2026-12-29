package p018D2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import p005B.AbstractC0025a;
import p013C2.RunnableC0131r;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: D2.M0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0206M0 implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f683i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f684j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f685k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ WindowManager f686l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f687m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Runnable f688n;

    public /* synthetic */ C0206M0(Object obj, Runnable runnable, Context context, int i4, WindowManager windowManager, int i5) {
        this.f683i = i5;
        this.f687m = obj;
        this.f688n = runnable;
        this.f684j = context;
        this.f685k = i4;
        this.f686l = windowManager;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        int i4;
        int i5;
        switch (this.f683i) {
            case 0:
                final C0214O0 c0214o0 = (C0214O0) this.f687m;
                RunnableC0131r runnableC0131r = (RunnableC0131r) this.f688n;
                final C0210N0 c0210n0 = c0214o0.f745l;
                if (c0210n0 != null) {
                    ViewGroup.LayoutParams layoutParams = c0210n0.getLayoutParams();
                    final WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        c0214o0.f747n = false;
                        c0214o0.f748o = false;
                        c0210n0.removeCallbacks(runnableC0131r);
                        Context context = this.f684j;
                        int i6 = context.getResources().getDisplayMetrics().widthPixels;
                        int iM530f = AbstractC0225R0.m530f(context, 80.0f);
                        int i7 = layoutParams2.width;
                        int i8 = layoutParams2.x;
                        int i9 = this.f685k;
                        if (i8 < iM530f) {
                            i4 = -i9;
                        } else {
                            i4 = i6 - (i8 + i7) < iM530f ? (i6 - i7) + i9 : i8;
                        }
                        if (i4 != i8) {
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i8, i4);
                            valueAnimatorOfInt.setDuration(260L);
                            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator(1.6f));
                            final int i10 = 0;
                            final WindowManager windowManager = this.f686l;
                            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: D2.G0
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    switch (i10) {
                                        case 0:
                                            C0214O0 c0214o1 = (C0214O0) c0214o0;
                                            WindowManager windowManager2 = windowManager;
                                            FrameLayout frameLayout = c0210n0;
                                            int iIntValue = ((Integer) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                                            WindowManager.LayoutParams layoutParams3 = layoutParams2;
                                            layoutParams3.x = iIntValue;
                                            c0214o1.f738e = iIntValue;
                                            try {
                                                windowManager2.updateViewLayout(frameLayout, layoutParams3);
                                            } catch (Exception unused) {
                                                return;
                                            }
                                            break;
                                        default:
                                            C0249X0 c0249x0 = (C0249X0) c0214o0;
                                            WindowManager windowManager3 = windowManager;
                                            FrameLayout frameLayout2 = c0210n0;
                                            int iIntValue2 = ((Integer) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                                            WindowManager.LayoutParams layoutParams4 = layoutParams2;
                                            layoutParams4.x = iIntValue2;
                                            c0249x0.f971e = iIntValue2;
                                            try {
                                                windowManager3.updateViewLayout(frameLayout2, layoutParams4);
                                            } catch (Exception unused2) {
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                            valueAnimatorOfInt.addListener(new C0320m(context, 3, c0214o0));
                            valueAnimatorOfInt.start();
                        } else {
                            c0214o0.f738e = i8;
                            c0214o0.f739f = layoutParams2.y;
                            AbstractC0225R0.m538n(c0214o0, context);
                        }
                    }
                }
                break;
            default:
                final C0249X0 c0249x0 = (C0249X0) this.f687m;
                RunnableC0131r runnableC0131r2 = (RunnableC0131r) this.f688n;
                final C0245W0 c0245w0 = c0249x0.f978l;
                if (c0245w0 != null) {
                    ViewGroup.LayoutParams layoutParams3 = c0245w0.getLayoutParams();
                    final WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                    if (layoutParams4 != null) {
                        c0249x0.f985s = false;
                        c0249x0.f986t = false;
                        c0245w0.removeCallbacks(runnableC0131r2);
                        Context context2 = this.f684j;
                        int i11 = context2.getResources().getDisplayMetrics().widthPixels;
                        int iM612g = AbstractC0262a1.m612g(context2, 70.0f);
                        int i12 = layoutParams4.width;
                        int i13 = layoutParams4.x;
                        int i14 = this.f685k;
                        if (i13 < iM612g) {
                            i5 = -i14;
                        } else {
                            i5 = i11 - (i13 + i12) < iM612g ? (i11 - i12) + i14 : i13;
                        }
                        if (i5 != i13) {
                            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i13, i5);
                            valueAnimatorOfInt2.setDuration(260L);
                            valueAnimatorOfInt2.setInterpolator(new DecelerateInterpolator(1.6f));
                            final int i15 = 1;
                            final WindowManager windowManager2 = this.f686l;
                            valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: D2.G0
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    switch (i15) {
                                        case 0:
                                            C0214O0 c0214o1 = (C0214O0) c0249x0;
                                            WindowManager windowManager3 = windowManager2;
                                            FrameLayout frameLayout = c0245w0;
                                            int iIntValue = ((Integer) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                                            WindowManager.LayoutParams layoutParams5 = layoutParams4;
                                            layoutParams5.x = iIntValue;
                                            c0214o1.f738e = iIntValue;
                                            try {
                                                windowManager3.updateViewLayout(frameLayout, layoutParams5);
                                            } catch (Exception unused) {
                                                return;
                                            }
                                            break;
                                        default:
                                            C0249X0 c0249x1 = (C0249X0) c0249x0;
                                            WindowManager windowManager4 = windowManager2;
                                            FrameLayout frameLayout2 = c0245w0;
                                            int iIntValue2 = ((Integer) AbstractC0025a.m44f(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                                            WindowManager.LayoutParams layoutParams6 = layoutParams4;
                                            layoutParams6.x = iIntValue2;
                                            c0249x1.f971e = iIntValue2;
                                            try {
                                                windowManager4.updateViewLayout(frameLayout2, layoutParams6);
                                            } catch (Exception unused2) {
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                            valueAnimatorOfInt2.addListener(new C0320m(context2, 4, c0249x0));
                            valueAnimatorOfInt2.start();
                        } else {
                            c0249x0.f971e = i13;
                            c0249x0.f972f = layoutParams4.y;
                            AbstractC0262a1.m621p(context2, c0249x0);
                        }
                    }
                }
                break;
        }
        return C2246m.f7694a;
    }
}
