package p018D2;

import android.animation.ValueAnimator;
import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.F0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC0178F0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f504i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3292p f505j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3292p f506k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C3293q f507l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3293q f508m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3291o f509n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f510o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Context f511p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f512q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ViewManager f513r;

    public /* synthetic */ ViewOnTouchListenerC0178F0(C0214O0 c0214o0, C3293q c3293q, C3293q c3293q2, C3292p c3292p, C3292p c3292p2, C3291o c3291o, Context context, int i4, WindowManager windowManager) {
        this.f512q = c0214o0;
        this.f507l = c3293q;
        this.f508m = c3293q2;
        this.f505j = c3292p;
        this.f506k = c3292p2;
        this.f509n = c3291o;
        this.f511p = context;
        this.f510o = i4;
        this.f513r = windowManager;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0134  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x014d  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d4, code lost:
    
        if (r15 != 3) goto L95;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4;
        boolean z5;
        FrameLayout frameLayout;
        WindowManager.LayoutParams layoutParams;
        int i4;
        int i5;
        long j4;
        float f;
        long j5;
        float f4;
        int i6 = this.f504i;
        ViewManager viewManager = this.f513r;
        Context context = this.f511p;
        int i7 = this.f510o;
        C3291o c3291o = this.f509n;
        C3293q c3293q = this.f508m;
        C3293q c3293q2 = this.f507l;
        C3292p c3292p = this.f506k;
        C3292p c3292p2 = this.f505j;
        Object obj = this.f512q;
        int i8 = 3;
        switch (i6) {
            case 0:
                C0214O0 c0214o0 = (C0214O0) obj;
                WindowManager windowManager = (WindowManager) viewManager;
                WindowManager windowManager2 = AbstractC0225R0.f807a;
                C0210N0 c0210n0 = c0214o0.f745l;
                if (c0210n0 != null) {
                    ViewGroup.LayoutParams layoutParams2 = c0210n0.getLayoutParams();
                    WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
                    if (layoutParams3 != null) {
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked == 0) {
                            c3293q2.f11162i = layoutParams3.width;
                            c3293q.f11162i = layoutParams3.height;
                            c3292p2.f11161i = motionEvent.getRawX();
                            c3292p.f11161i = motionEvent.getRawY();
                            z4 = true;
                            c3291o.f11160i = true;
                            ViewParent parent = c0210n0.getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        } else if (actionMasked == 1) {
                            if (c3291o.f11160i) {
                                c3291o.f11160i = false;
                                AbstractC0225R0.m538n(c0214o0, context);
                                return true;
                            }
                            z4 = true;
                        } else if (actionMasked == 2) {
                            if (c3291o.f11160i) {
                                int rawX = (int) (motionEvent.getRawX() - c3292p2.f11161i);
                                int rawY = (int) (motionEvent.getRawY() - c3292p.f11161i);
                                int i9 = i7 * 2;
                                int iM530f = AbstractC0225R0.m530f(context, 180.0f) + i9;
                                int iM530f2 = AbstractC0225R0.m530f(context, 160.0f) + i9;
                                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                                int i10 = displayMetrics.widthPixels - layoutParams3.x;
                                int iM530f3 = AbstractC0225R0.m530f(context, 420.0f) + i9;
                                if (i10 > iM530f3) {
                                    i10 = iM530f3;
                                }
                                int i11 = displayMetrics.heightPixels - layoutParams3.y;
                                int iM530f4 = AbstractC0225R0.m530f(context, 560.0f) + i9;
                                if (i11 > iM530f4) {
                                    i11 = iM530f4;
                                }
                                int i12 = c3293q2.f11162i + rawX;
                                if (i10 < iM530f) {
                                    i10 = iM530f;
                                }
                                int iM6059p = AbstractC3457a.m6059p(i12, iM530f, i10);
                                int i13 = c3293q.f11162i + rawY;
                                if (i11 < iM530f2) {
                                    i11 = iM530f2;
                                }
                                int iM6059p2 = AbstractC3457a.m6059p(i13, iM530f2, i11);
                                layoutParams3.width = iM6059p;
                                layoutParams3.height = iM6059p2;
                                c0214o0.f742i = iM6059p - i9;
                                c0214o0.f743j = iM6059p2 - i9;
                                c0214o0.f744k = false;
                                TextView textView = c0214o0.f753t;
                                if (textView != null) {
                                    textView.setText("↗");
                                }
                                try {
                                    windowManager.updateViewLayout(c0210n0, layoutParams3);
                                    break;
                                } catch (Exception unused) {
                                }
                                return true;
                            }
                            z4 = true;
                        }
                        return z4;
                    }
                }
                return false;
            default:
                C0307j1 c0307j1 = (C0307j1) obj;
                String str = c0307j1.f1290a;
                FrameLayout frameLayout2 = (FrameLayout) viewManager;
                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    C0337p1.f1584d = str;
                    c0307j1.m675a();
                    c3292p2.f11161i = motionEvent.getRawX();
                    c3292p.f11161i = motionEvent.getRawY();
                    WindowManager.LayoutParams layoutParams4 = c0307j1.f1313x;
                    c3293q2.f11162i = layoutParams4 != null ? layoutParams4.x : 0;
                    c3293q.f11162i = layoutParams4 != null ? layoutParams4.y : 0;
                    c3291o.f11160i = false;
                } else if (actionMasked2 == 1) {
                    if (c3291o.f11160i) {
                        c3291o.f11160i = false;
                        if (C0337p1.m777y(context) && (C0337p1.f1589i || C0337p1.m778z(context, motionEvent.getRawX(), motionEvent.getRawY(), c0307j1))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        C0337p1.f1589i = false;
                        C0337p1.m774v(context);
                        c3292p2.f11161i = 0.0f;
                        c3292p.f11161i = 0.0f;
                        c3293q2.f11162i = 0;
                        c3293q.f11162i = 0;
                        if (z5) {
                            if (c0307j1.f1304o) {
                                C0337p1.m751R(context);
                            }
                            ViewPropertyAnimator viewPropertyAnimatorAlpha = frameLayout2.animate().scaleX(0.3f).scaleY(0.3f).alpha(0.0f);
                            try {
                                f4 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                                if (f4 <= 0.05f) {
                                    j5 = 0;
                                } else {
                                    j5 = (long) (120 * f4);
                                }
                            } catch (Exception unused2) {
                                j5 = 120;
                            }
                            viewPropertyAnimatorAlpha.setDuration(j5).withEndAction(new RunnableC0267b1(context, c0307j1, 1)).start();
                        } else {
                            frameLayout = c0307j1.f1312w;
                            if (frameLayout != null && (layoutParams = c0307j1.f1313x) != null) {
                                int i14 = context.getResources().getDisplayMetrics().widthPixels;
                                int iM762j = C0337p1.m762j(context, 36.0f);
                                i4 = layoutParams.x;
                                i5 = (iM762j / 2) + i4 >= i14 / 2 ? i14 - iM762j : 0;
                                if (i5 == i4) {
                                    C0337p1.m745L(context, c0307j1);
                                } else {
                                    j4 = 200;
                                    try {
                                        f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                                        if (f <= 0.05f) {
                                            j4 = 0;
                                        } else {
                                            j4 = (long) (200 * f);
                                        }
                                    } catch (Exception unused3) {
                                    }
                                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i4, i5);
                                    valueAnimatorOfInt.setDuration(j4);
                                    valueAnimatorOfInt.setInterpolator(new OvershootInterpolator(0.4f));
                                    valueAnimatorOfInt.addUpdateListener(new C0280e(layoutParams, context, frameLayout, i8));
                                    valueAnimatorOfInt.addListener(new C0320m(c0307j1, 5, context));
                                    valueAnimatorOfInt.start();
                                }
                            }
                        }
                    } else {
                        c3292p2.f11161i = 0.0f;
                        c3292p.f11161i = 0.0f;
                        c3293q2.f11162i = 0;
                        c3293q.f11162i = 0;
                        C0337p1.m744K(context, str);
                    }
                } else if (actionMasked2 != 2) {
                    if (actionMasked2 != 3) {
                        return false;
                    }
                    if (c3291o.f11160i) {
                        c3291o.f11160i = false;
                        if (C0337p1.m777y(context)) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        C0337p1.f1589i = false;
                        C0337p1.m774v(context);
                        c3292p2.f11161i = 0.0f;
                        c3292p.f11161i = 0.0f;
                        c3293q2.f11162i = 0;
                        c3293q.f11162i = 0;
                        if (z5) {
                            if (c0307j1.f1304o) {
                                C0337p1.m751R(context);
                            }
                            ViewPropertyAnimator viewPropertyAnimatorAlpha2 = frameLayout2.animate().scaleX(0.3f).scaleY(0.3f).alpha(0.0f);
                            f4 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                            if (f4 <= 0.05f) {
                                j5 = 0;
                            } else {
                                j5 = (long) (120 * f4);
                            }
                            viewPropertyAnimatorAlpha2.setDuration(j5).withEndAction(new RunnableC0267b1(context, c0307j1, 1)).start();
                        } else {
                            frameLayout = c0307j1.f1312w;
                            if (frameLayout != null) {
                                int i15 = context.getResources().getDisplayMetrics().widthPixels;
                                int iM762j2 = C0337p1.m762j(context, 36.0f);
                                i4 = layoutParams.x;
                                if ((iM762j2 / 2) + i4 >= i15 / 2) {
                                }
                                if (i5 == i4) {
                                    C0337p1.m745L(context, c0307j1);
                                } else {
                                    j4 = 200;
                                    f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
                                    if (f <= 0.05f) {
                                        j4 = 0;
                                    } else {
                                        j4 = (long) (200 * f);
                                    }
                                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i4, i5);
                                    valueAnimatorOfInt2.setDuration(j4);
                                    valueAnimatorOfInt2.setInterpolator(new OvershootInterpolator(0.4f));
                                    valueAnimatorOfInt2.addUpdateListener(new C0280e(layoutParams, context, frameLayout, i8));
                                    valueAnimatorOfInt2.addListener(new C0320m(c0307j1, 5, context));
                                    valueAnimatorOfInt2.start();
                                }
                            }
                        }
                    } else {
                        c3292p2.f11161i = 0.0f;
                        c3292p.f11161i = 0.0f;
                        c3293q2.f11162i = 0;
                        c3293q.f11162i = 0;
                        C0337p1.m744K(context, str);
                    }
                } else {
                    int rawX2 = (int) (motionEvent.getRawX() - c3292p2.f11161i);
                    int rawY2 = (int) (motionEvent.getRawY() - c3292p.f11161i);
                    if (!c3291o.f11160i && Math.hypot(rawX2, rawY2) > i7) {
                        c3291o.f11160i = true;
                        c0307j1.f1305p = EnumC0317l1.f1403l;
                        if (!C0337p1.m777y(context)) {
                            C0337p1.m747N(context, false);
                        }
                    }
                    if (c3291o.f11160i) {
                        int i16 = c3293q2.f11162i + rawX2;
                        int i17 = c3293q.f11162i + rawY2;
                        WindowManager.LayoutParams layoutParams5 = c0307j1.f1313x;
                        if (layoutParams5 != null) {
                            layoutParams5.x = i16;
                            layoutParams5.y = i17;
                            try {
                                ((WindowManager) C0337p1.m773u(context).f7683i).updateViewLayout(frameLayout2, layoutParams5);
                                break;
                            } catch (Exception unused4) {
                            }
                        }
                        if (!C0337p1.m777y(context)) {
                            C0337p1.m756d(context, motionEvent.getRawX(), motionEvent.getRawY(), c0307j1);
                        }
                    }
                }
                return true;
        }
    }

    public /* synthetic */ ViewOnTouchListenerC0178F0(C0307j1 c0307j1, C3292p c3292p, C3292p c3292p2, C3293q c3293q, C3293q c3293q2, C3291o c3291o, int i4, Context context, FrameLayout frameLayout) {
        this.f512q = c0307j1;
        this.f505j = c3292p;
        this.f506k = c3292p2;
        this.f507l = c3293q;
        this.f508m = c3293q2;
        this.f509n = c3291o;
        this.f510o = i4;
        this.f511p = context;
        this.f513r = frameLayout;
    }
}
