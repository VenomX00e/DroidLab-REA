package p018D2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p013C2.C0126n;
import p028F2.C0546w0;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.W0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0245W0 extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public final C0295h f935i;

    /* JADX INFO: renamed from: j */
    public final C0202L0 f936j;

    /* JADX INFO: renamed from: k */
    public final C0206M0 f937k;

    /* JADX INFO: renamed from: l */
    public final C0158A0 f938l;

    /* JADX INFO: renamed from: m */
    public final C0126n f939m;

    /* JADX INFO: renamed from: n */
    public final C0546w0 f940n;

    /* JADX INFO: renamed from: o */
    public float f941o;

    /* JADX INFO: renamed from: p */
    public float f942p;

    /* JADX INFO: renamed from: q */
    public boolean f943q;

    /* JADX INFO: renamed from: r */
    public final float f944r;

    /* JADX INFO: renamed from: s */
    public boolean f945s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0245W0(Context context, C0295h c0295h, C0202L0 c0202l0, C0206M0 c0206m0, C0158A0 c0158a0, C0126n c0126n, C0546w0 c0546w0) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        this.f935i = c0295h;
        this.f936j = c0202l0;
        this.f937k = c0206m0;
        this.f938l = c0158a0;
        this.f939m = c0126n;
        this.f940n = c0546w0;
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 1.1f;
        this.f944r = scaledTouchSlop < 12.0f ? 12.0f : scaledTouchSlop;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "ev");
        if (motionEvent.getActionMasked() == 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                int i4 = layoutParams2.flags;
                if ((i4 & 8) != 0) {
                    layoutParams2.flags = i4 & (-9);
                    try {
                        Object systemService = getContext().getSystemService("window");
                        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                        ((WindowManager) systemService).updateViewLayout(this, layoutParams2);
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        if (r1 == false) goto L29;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "ev");
        int actionMasked = motionEvent.getActionMasked();
        boolean z4 = true;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f943q = false;
                this.f945s = false;
            } else {
                if (actionMasked == 2) {
                    if (this.f945s) {
                        if (Math.hypot(motionEvent.getRawX() - this.f941o, motionEvent.getRawY() - this.f942p) > this.f944r) {
                            this.f943q = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f935i.mo135a();
                            return true;
                        }
                    }
                    return false;
                }
                if (actionMasked == 3) {
                    this.f943q = false;
                    this.f945s = false;
                }
            }
            return this.f943q;
        }
        this.f941o = motionEvent.getRawX();
        this.f942p = motionEvent.getRawY();
        this.f943q = false;
        if (!((Boolean) this.f939m.mo135a()).booleanValue()) {
            if (!((Boolean) this.f940n.mo63f(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()))).booleanValue()) {
                z4 = false;
            }
        }
        this.f945s = z4;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "ev");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f941o = motionEvent.getRawX();
            this.f942p = motionEvent.getRawY();
            this.f943q = false;
            return true;
        }
        if (actionMasked == 1) {
            if (this.f943q) {
                this.f943q = false;
                this.f937k.mo135a();
                return true;
            }
            if (((Boolean) this.f939m.mo135a()).booleanValue()) {
                this.f938l.mo135a();
            }
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            if (this.f943q) {
                this.f943q = false;
                this.f937k.mo135a();
                return true;
            }
            if (((Boolean) this.f939m.mo135a()).booleanValue()) {
                this.f938l.mo135a();
            }
        } else {
            int rawX = (int) (motionEvent.getRawX() - this.f941o);
            int rawY = (int) (motionEvent.getRawY() - this.f942p);
            if (!this.f943q && Math.hypot(rawX, rawY) > this.f944r) {
                this.f943q = true;
                this.f935i.mo135a();
            }
            if (this.f943q) {
                this.f936j.mo63f(Integer.valueOf(rawX), Integer.valueOf(rawY));
                return true;
            }
        }
        return true;
    }
}
