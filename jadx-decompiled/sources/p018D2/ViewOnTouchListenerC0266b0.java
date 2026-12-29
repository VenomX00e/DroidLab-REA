package p018D2;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.b0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC0266b0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1044i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3292p f1045j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3292p f1046k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C3293q f1047l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ WindowManager.LayoutParams f1048m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3293q f1049n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3291o f1050o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f1051p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f1052q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f1053r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ FrameLayout f1054s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f1055t;

    public /* synthetic */ ViewOnTouchListenerC0266b0(C3292p c3292p, C3292p c3292p2, C3293q c3293q, WindowManager.LayoutParams layoutParams, C3293q c3293q2, C3291o c3291o, Object obj, int i4, int i5, int i6, FrameLayout frameLayout, int i7) {
        this.f1044i = i7;
        this.f1045j = c3292p;
        this.f1046k = c3292p2;
        this.f1047l = c3293q;
        this.f1048m = layoutParams;
        this.f1049n = c3293q2;
        this.f1050o = c3291o;
        this.f1055t = obj;
        this.f1051p = i4;
        this.f1052q = i5;
        this.f1053r = i6;
        this.f1054s = frameLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f1044i) {
            case 0:
                C0291g0 c0291g0 = (C0291g0) this.f1055t;
                int actionMasked = motionEvent.getActionMasked();
                C3292p c3292p = this.f1045j;
                C3292p c3292p2 = this.f1046k;
                C3293q c3293q = this.f1047l;
                WindowManager.LayoutParams layoutParams = this.f1048m;
                C3293q c3293q2 = this.f1049n;
                C3291o c3291o = this.f1050o;
                if (actionMasked != 0) {
                    int i4 = this.f1051p;
                    int i5 = this.f1052q;
                    int i6 = this.f1053r;
                    FrameLayout frameLayout = this.f1054s;
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            float rawX = motionEvent.getRawX() - c3292p.f11161i;
                            float rawY = motionEvent.getRawY() - c3292p2.f11161i;
                            if (Math.abs(rawY) + Math.abs(rawX) > c0291g0.m663a(8)) {
                                c3291o.f11160i = true;
                            }
                            layoutParams.x = AbstractC3457a.m6059p(c3293q.f11162i + ((int) rawX), 0, i4);
                            layoutParams.y = AbstractC3457a.m6059p(c3293q2.f11162i + ((int) rawY), i5, i6);
                            try {
                                c0291g0.f1172c.updateViewLayout(frameLayout, layoutParams);
                                break;
                            } catch (Exception unused) {
                            }
                        } else {
                            if (actionMasked != 3) {
                                return false;
                            }
                            c0291g0.m672j(frameLayout, layoutParams, i4, i5, i6);
                        }
                    } else if (c3291o.f11160i) {
                        c0291g0.m672j(frameLayout, layoutParams, i4, i5, i6);
                    } else {
                        frameLayout.performClick();
                    }
                } else {
                    c3292p.f11161i = motionEvent.getRawX();
                    c3292p2.f11161i = motionEvent.getRawY();
                    c3293q.f11162i = layoutParams.x;
                    c3293q2.f11162i = layoutParams.y;
                    c3291o.f11160i = false;
                }
                return true;
            default:
                C0279d3 c0279d3 = (C0279d3) this.f1055t;
                int actionMasked2 = motionEvent.getActionMasked();
                C3292p c3292p3 = this.f1045j;
                C3292p c3292p4 = this.f1046k;
                C3293q c3293q3 = this.f1047l;
                WindowManager.LayoutParams layoutParams2 = this.f1048m;
                C3293q c3293q4 = this.f1049n;
                C3291o c3291o2 = this.f1050o;
                if (actionMasked2 != 0) {
                    int i7 = this.f1051p;
                    int i8 = this.f1052q;
                    int i9 = this.f1053r;
                    FrameLayout frameLayout2 = this.f1054s;
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            float rawX2 = motionEvent.getRawX() - c3292p3.f11161i;
                            float rawY2 = motionEvent.getRawY() - c3292p4.f11161i;
                            if (Math.abs(rawY2) + Math.abs(rawX2) > c0279d3.m645c(8.0f)) {
                                c3291o2.f11160i = true;
                            }
                            layoutParams2.x = AbstractC3457a.m6059p(c3293q3.f11162i + ((int) rawX2), 0, i7);
                            layoutParams2.y = AbstractC3457a.m6059p(c3293q4.f11162i + ((int) rawY2), i8, i9);
                            try {
                                c0279d3.f1099c.updateViewLayout(frameLayout2, layoutParams2);
                                break;
                            } catch (Exception unused2) {
                            }
                        } else {
                            if (actionMasked2 != 3) {
                                return false;
                            }
                            c0279d3.m640K(frameLayout2, layoutParams2, i7, i8, i9);
                        }
                    } else if (c3291o2.f11160i) {
                        c0279d3.m640K(frameLayout2, layoutParams2, i7, i8, i9);
                    } else {
                        frameLayout2.performClick();
                    }
                } else {
                    c3292p3.f11161i = motionEvent.getRawX();
                    c3292p4.f11161i = motionEvent.getRawY();
                    c3293q3.f11162i = layoutParams2.x;
                    c3293q4.f11162i = layoutParams2.y;
                    c3291o2.f11160i = false;
                }
                return true;
        }
    }
}
