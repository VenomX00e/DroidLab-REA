package p018D2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import p013C2.C0126n;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.N0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0210N0 extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public final C0295h f717i;

    /* JADX INFO: renamed from: j */
    public final C0202L0 f718j;

    /* JADX INFO: renamed from: k */
    public final C0206M0 f719k;

    /* JADX INFO: renamed from: l */
    public final C0158A0 f720l;

    /* JADX INFO: renamed from: m */
    public final C0126n f721m;

    /* JADX INFO: renamed from: n */
    public final C0162B0 f722n;

    /* JADX INFO: renamed from: o */
    public float f723o;

    /* JADX INFO: renamed from: p */
    public float f724p;

    /* JADX INFO: renamed from: q */
    public boolean f725q;

    /* JADX INFO: renamed from: r */
    public final float f726r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0210N0(Context context, C0295h c0295h, C0202L0 c0202l0, C0206M0 c0206m0, C0158A0 c0158a0, C0126n c0126n, C0162B0 c0162b0) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        this.f717i = c0295h;
        this.f718j = c0202l0;
        this.f719k = c0206m0;
        this.f720l = c0158a0;
        this.f721m = c0126n;
        this.f722n = c0162b0;
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 1.2f;
        this.f726r = scaledTouchSlop < 14.0f ? 14.0f : scaledTouchSlop;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0091, code lost:
    
        if (((java.lang.Boolean) r1.mo63f(java.lang.Float.valueOf(r7.getX()), java.lang.Float.valueOf(r7.getY()))).booleanValue() != false) goto L26;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "ev");
        int actionMasked = motionEvent.getActionMasked();
        C0162B0 c0162b0 = this.f722n;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f725q = false;
            } else {
                if (actionMasked == 2) {
                    if (!((Boolean) c0162b0.mo63f(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()))).booleanValue() || this.f725q) {
                        if (Math.hypot(motionEvent.getRawX() - this.f723o, motionEvent.getRawY() - this.f724p) > this.f726r) {
                            this.f725q = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f717i.mo135a();
                            return true;
                        }
                    }
                    return false;
                }
                if (actionMasked == 3) {
                    this.f725q = false;
                }
            }
            return this.f725q;
        }
        this.f723o = motionEvent.getRawX();
        this.f724p = motionEvent.getRawY();
        this.f725q = false;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "ev");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f723o = motionEvent.getRawX();
            this.f724p = motionEvent.getRawY();
            this.f725q = false;
            return true;
        }
        if (actionMasked == 1) {
            if (this.f725q) {
                this.f725q = false;
                this.f719k.mo135a();
                return true;
            }
            if (((Boolean) this.f721m.mo135a()).booleanValue()) {
                this.f720l.mo135a();
            }
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            if (this.f725q) {
                this.f725q = false;
                this.f719k.mo135a();
                return true;
            }
            if (((Boolean) this.f721m.mo135a()).booleanValue()) {
                this.f720l.mo135a();
            }
        } else {
            int rawX = (int) (motionEvent.getRawX() - this.f723o);
            int rawY = (int) (motionEvent.getRawY() - this.f724p);
            if (!this.f725q && Math.hypot(rawX, rawY) > this.f726r) {
                this.f725q = true;
                this.f717i.mo135a();
            }
            if (this.f725q) {
                this.f718j.mo63f(Integer.valueOf(rawX), Integer.valueOf(rawY));
                return true;
            }
        }
        return true;
    }
}
