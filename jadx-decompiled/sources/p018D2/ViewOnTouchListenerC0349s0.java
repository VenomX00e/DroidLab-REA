package p018D2;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.s0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC0349s0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1752i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3292p f1753j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3292p f1754k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C3293q f1755l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ WindowManager.LayoutParams f1756m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3293q f1757n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3291o f1758o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f1759p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f1760q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f1761r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ FrameLayout f1762s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f1763t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f1764u;

    public /* synthetic */ ViewOnTouchListenerC0349s0(C3292p c3292p, C3292p c3292p2, C3293q c3293q, WindowManager.LayoutParams layoutParams, C3293q c3293q2, C3291o c3291o, C0357u0 c0357u0, int i4, int i5, int i6, FrameLayout frameLayout, C0353t0 c0353t0) {
        this.f1753j = c3292p;
        this.f1754k = c3292p2;
        this.f1755l = c3293q;
        this.f1756m = layoutParams;
        this.f1757n = c3293q2;
        this.f1758o = c3291o;
        this.f1763t = c0357u0;
        this.f1759p = i4;
        this.f1760q = i5;
        this.f1761r = i6;
        this.f1762s = frameLayout;
        this.f1764u = c0353t0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f1752i) {
            case 0:
                C0357u0 c0357u0 = (C0357u0) this.f1763t;
                C0353t0 c0353t0 = (C0353t0) this.f1764u;
                int actionMasked = motionEvent.getActionMasked();
                C3292p c3292p = this.f1753j;
                C3292p c3292p2 = this.f1754k;
                C3293q c3293q = this.f1755l;
                WindowManager.LayoutParams layoutParams = this.f1756m;
                C3293q c3293q2 = this.f1757n;
                C3291o c3291o = this.f1758o;
                if (actionMasked != 0) {
                    int i4 = this.f1759p;
                    int i5 = this.f1760q;
                    int i6 = this.f1761r;
                    FrameLayout frameLayout = this.f1762s;
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            float rawX = motionEvent.getRawX() - c3292p.f11161i;
                            float rawY = motionEvent.getRawY() - c3292p2.f11161i;
                            if (Math.abs(rawY) + Math.abs(rawX) > c0357u0.m842b(8)) {
                                c3291o.f11160i = true;
                            }
                            layoutParams.x = AbstractC3457a.m6059p(c3293q.f11162i + ((int) rawX), 0, i4);
                            layoutParams.y = AbstractC3457a.m6059p(c3293q2.f11162i + ((int) rawY), i5, i6);
                            try {
                                ((WindowManager) c0357u0.f1791m).updateViewLayout(frameLayout, layoutParams);
                                break;
                            } catch (Exception unused) {
                            }
                        } else {
                            if (actionMasked != 3) {
                                return false;
                            }
                            c0357u0.m845e(c0353t0, frameLayout, layoutParams, i4, i5, i6);
                        }
                    } else if (c3291o.f11160i) {
                        c0357u0.m845e(c0353t0, frameLayout, layoutParams, i4, i5, i6);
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
                ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = (ComponentCallbacks2C0314k3) this.f1763t;
                WindowManager windowManager = (WindowManager) this.f1764u;
                int actionMasked2 = motionEvent.getActionMasked();
                C3292p c3292p3 = this.f1753j;
                C3292p c3292p4 = this.f1754k;
                C3293q c3293q3 = this.f1755l;
                WindowManager.LayoutParams layoutParams2 = this.f1756m;
                C3293q c3293q4 = this.f1757n;
                C3291o c3291o2 = this.f1758o;
                if (actionMasked2 != 0) {
                    int i7 = this.f1759p;
                    int i8 = this.f1760q;
                    int i9 = this.f1761r;
                    FrameLayout frameLayout2 = this.f1762s;
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            float rawX2 = motionEvent.getRawX() - c3292p3.f11161i;
                            float rawY2 = motionEvent.getRawY() - c3292p4.f11161i;
                            if (Math.abs(rawY2) + Math.abs(rawX2) > componentCallbacks2C0314k3.m678a(8.0f)) {
                                c3291o2.f11160i = true;
                            }
                            layoutParams2.x = AbstractC3457a.m6059p(c3293q3.f11162i + ((int) rawX2), 0, i7);
                            layoutParams2.y = AbstractC3457a.m6059p(c3293q4.f11162i + ((int) rawY2), i8, i9);
                            try {
                                windowManager.updateViewLayout(frameLayout2, layoutParams2);
                                break;
                            } catch (Exception unused2) {
                            }
                        } else {
                            if (actionMasked2 != 3) {
                                return false;
                            }
                            componentCallbacks2C0314k3.m685i(frameLayout2, layoutParams2, i7, i8, i9);
                        }
                    } else if (c3291o2.f11160i) {
                        componentCallbacks2C0314k3.m685i(frameLayout2, layoutParams2, i7, i8, i9);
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

    public /* synthetic */ ViewOnTouchListenerC0349s0(C3292p c3292p, C3292p c3292p2, C3293q c3293q, WindowManager.LayoutParams layoutParams, C3293q c3293q2, C3291o c3291o, ComponentCallbacks2C0314k3 componentCallbacks2C0314k3, int i4, int i5, int i6, WindowManager windowManager, FrameLayout frameLayout) {
        this.f1753j = c3292p;
        this.f1754k = c3292p2;
        this.f1755l = c3293q;
        this.f1756m = layoutParams;
        this.f1757n = c3293q2;
        this.f1758o = c3291o;
        this.f1763t = componentCallbacks2C0314k3;
        this.f1759p = i4;
        this.f1760q = i5;
        this.f1761r = i6;
        this.f1764u = windowManager;
        this.f1762s = frameLayout;
    }
}
