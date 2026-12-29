package p157k;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p162l.AbstractC2513z;
import p162l.C2475d;
import p162l.C2477e;
import p162l.C2479f;
import p162l.C2481g;
import p162l.RunnableC2445B;

/* JADX INFO: renamed from: k.a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC2363a implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: i */
    public final float f8143i;

    /* JADX INFO: renamed from: j */
    public final int f8144j;

    /* JADX INFO: renamed from: k */
    public final int f8145k;

    /* JADX INFO: renamed from: l */
    public final View f8146l;

    /* JADX INFO: renamed from: m */
    public RunnableC2445B f8147m;

    /* JADX INFO: renamed from: n */
    public RunnableC2445B f8148n;

    /* JADX INFO: renamed from: o */
    public boolean f8149o;

    /* JADX INFO: renamed from: p */
    public int f8150p;

    /* JADX INFO: renamed from: q */
    public final int[] f8151q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f8152r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ View f8153s;

    public ViewOnTouchListenerC2363a(View view) {
        this.f8151q = new int[2];
        this.f8146l = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f8143i = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f8144j = tapTimeout;
        this.f8145k = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m4644a() {
        RunnableC2445B runnableC2445B = this.f8148n;
        View view = this.f8146l;
        if (runnableC2445B != null) {
            view.removeCallbacks(runnableC2445B);
        }
        RunnableC2445B runnableC2445B2 = this.f8147m;
        if (runnableC2445B2 != null) {
            view.removeCallbacks(runnableC2445B2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC2373k m4645b() {
        C2475d c2475d;
        switch (this.f8152r) {
            case 0:
                AbstractC2364b abstractC2364b = ((ActionMenuItemView) this.f8153s).f5519r;
                if (abstractC2364b == null || (c2475d = ((C2477e) abstractC2364b).f8584a.f8593A) == null) {
                    return null;
                }
                return c2475d.m4694a();
            default:
                C2475d c2475d2 = ((C2479f) this.f8153s).f8585k.f8614z;
                if (c2475d2 == null) {
                    return null;
                }
                return c2475d2.m4694a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4646c() {
        AbstractC2373k abstractC2373kM4645b;
        switch (this.f8152r) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f8153s;
                InterfaceC2370h interfaceC2370h = actionMenuItemView.f5517p;
                return interfaceC2370h != null && interfaceC2370h.mo3218a(actionMenuItemView.f5514m) && (abstractC2373kM4645b = m4645b()) != null && abstractC2373kM4645b.mo4654k();
            default:
                ((C2479f) this.f8153s).f8585k.m4817k();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4;
        C2481g c2481g;
        boolean z5;
        AbstractC2373k abstractC2373kM4645b;
        AbstractC2513z abstractC2513z;
        boolean z6 = this.f8149o;
        View view2 = this.f8146l;
        if (z6) {
            AbstractC2373k abstractC2373kM4645b2 = m4645b();
            if (abstractC2373kM4645b2 == null || !abstractC2373kM4645b2.mo4654k() || (abstractC2513z = (AbstractC2513z) abstractC2373kM4645b2.mo4651g()) == null || !abstractC2513z.isShown()) {
                switch (this.f8152r) {
                    case 1:
                        c2481g = ((C2479f) this.f8153s).f8585k;
                        if (c2481g.f8594B != null) {
                            c2481g.m4816g();
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        break;
                    default:
                        abstractC2373kM4645b = m4645b();
                        if (abstractC2373kM4645b != null && abstractC2373kM4645b.mo4654k()) {
                            abstractC2373kM4645b.dismiss();
                        }
                        z5 = true;
                        break;
                }
                if (z5) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f8151q;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                abstractC2513z.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zM4903b = abstractC2513z.m4903b(motionEventObtainNoHistory, this.f8150p);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z7 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zM4903b && z7) {
                    z4 = true;
                } else {
                    switch (this.f8152r) {
                        case 1:
                            c2481g = ((C2479f) this.f8153s).f8585k;
                            if (c2481g.f8594B != null) {
                                c2481g.m4816g();
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            break;
                        default:
                            abstractC2373kM4645b = m4645b();
                            if (abstractC2373kM4645b != null) {
                                abstractC2373kM4645b.dismiss();
                            }
                            z5 = true;
                            break;
                    }
                    if (z5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f8150p = motionEvent.getPointerId(0);
                    if (this.f8147m == null) {
                        this.f8147m = new RunnableC2445B(this, 0);
                    }
                    view2.postDelayed(this.f8147m, this.f8144j);
                    if (this.f8148n == null) {
                        this.f8148n = new RunnableC2445B(this, 1);
                    }
                    view2.postDelayed(this.f8148n, this.f8145k);
                } else if (actionMasked2 == 1) {
                    m4644a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f8150p);
                    if (iFindPointerIndex >= 0) {
                        float x4 = motionEvent.getX(iFindPointerIndex);
                        float y4 = motionEvent.getY(iFindPointerIndex);
                        float f = this.f8143i;
                        float f4 = -f;
                        if (x4 < f4 || y4 < f4 || x4 >= (view2.getRight() - view2.getLeft()) + f || y4 >= (view2.getBottom() - view2.getTop()) + f) {
                            m4644a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            z4 = m4646c();
                        }
                    }
                } else if (actionMasked2 == 3) {
                    m4644a();
                }
            }
            if (z4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f8149o = z4;
        return z4 || z6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f8149o = false;
        this.f8150p = -1;
        RunnableC2445B runnableC2445B = this.f8147m;
        if (runnableC2445B != null) {
            this.f8146l.removeCallbacks(runnableC2445B);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC2363a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.f8152r = 0;
        this.f8153s = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC2363a(C2479f c2479f, C2479f c2479f2) {
        this(c2479f2);
        this.f8152r = 1;
        this.f8153s = c2479f;
    }
}
