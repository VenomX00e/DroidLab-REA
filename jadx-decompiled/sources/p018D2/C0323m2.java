package p018D2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.C3295s;

/* JADX INFO: renamed from: D2.m2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0323m2 extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public float f1431i;

    /* JADX INFO: renamed from: j */
    public float f1432j;

    /* JADX INFO: renamed from: k */
    public final int f1433k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f1434l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0343q2 f1435m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3295s f1436n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0323m2(Context context, int i4, C0343q2 c0343q2, C3295s c3295s) {
        super(context);
        this.f1434l = i4;
        this.f1435m = c0343q2;
        this.f1436n = c3295s;
        this.f1433k = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "ev");
        if (this.f1434l <= 1) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1431i = motionEvent.getRawX();
            this.f1432j = motionEvent.getRawY();
        } else if (actionMasked == 2) {
            float rawX = motionEvent.getRawX() - this.f1431i;
            float rawY = motionEvent.getRawY() - this.f1432j;
            if (Math.abs(rawX) > this.f1433k && Math.abs(rawX) > Math.abs(rawY) * 1.1f) {
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float rawX;
        C3295s c3295s;
        InterfaceC3204c interfaceC3204c;
        InterfaceC3204c interfaceC3204c2;
        ViewParent parent;
        AbstractC3284h.m5898e(motionEvent, "ev");
        if (this.f1434l <= 1) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            return true;
        }
        if (actionMasked == 1) {
            rawX = motionEvent.getRawX() - this.f1431i;
            float rawY = motionEvent.getRawY() - this.f1432j;
            if (Math.abs(rawX) > this.f1435m.m813e(24.0f) && Math.abs(rawX) > Math.abs(rawY)) {
                c3295s = this.f1436n;
                if (rawX < 0.0f) {
                    interfaceC3204c2 = (InterfaceC3204c) c3295s.f11164i;
                    if (interfaceC3204c2 != null) {
                        interfaceC3204c2.mo64h(1);
                    }
                    return true;
                }
                if (rawX > 0.0f) {
                    interfaceC3204c = (InterfaceC3204c) c3295s.f11164i;
                    if (interfaceC3204c != null) {
                        interfaceC3204c.mo64h(-1);
                    }
                    return true;
                }
            }
        } else {
            if (actionMasked == 2) {
                float rawX2 = motionEvent.getRawX() - this.f1431i;
                float rawY2 = motionEvent.getRawY() - this.f1432j;
                if (Math.abs(rawX2) > this.f1433k && Math.abs(rawX2) > Math.abs(rawY2) * 1.1f && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return true;
            }
            if (actionMasked == 3) {
                rawX = motionEvent.getRawX() - this.f1431i;
                float rawY3 = motionEvent.getRawY() - this.f1432j;
                if (Math.abs(rawX) > this.f1435m.m813e(24.0f)) {
                    c3295s = this.f1436n;
                    if (rawX < 0.0f) {
                        interfaceC3204c2 = (InterfaceC3204c) c3295s.f11164i;
                        if (interfaceC3204c2 != null) {
                            interfaceC3204c2.mo64h(1);
                        }
                        return true;
                    }
                    if (rawX > 0.0f) {
                        interfaceC3204c = (InterfaceC3204c) c3295s.f11164i;
                        if (interfaceC3204c != null) {
                            interfaceC3204c.mo64h(-1);
                        }
                        return true;
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
