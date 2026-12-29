package p018D2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ScrollView;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.C3295s;

/* JADX INFO: renamed from: D2.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0328n2 extends ScrollView {

    /* JADX INFO: renamed from: i */
    public float f1456i;

    /* JADX INFO: renamed from: j */
    public float f1457j;

    /* JADX INFO: renamed from: k */
    public boolean f1458k;

    /* JADX INFO: renamed from: l */
    public final int f1459l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f1460m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0343q2 f1461n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3295s f1462o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0328n2(Context context, int i4, C0343q2 c0343q2, C3295s c3295s) {
        super(context);
        this.f1460m = i4;
        this.f1461n = c0343q2;
        this.f1462o = c3295s;
        this.f1459l = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "ev");
        if (this.f1460m <= 1) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1456i = motionEvent.getRawX();
            this.f1457j = motionEvent.getRawY();
            this.f1458k = false;
        } else if (actionMasked == 2) {
            float rawX = motionEvent.getRawX() - this.f1456i;
            float rawY = motionEvent.getRawY() - this.f1457j;
            if (Math.abs(rawX) > this.f1459l && Math.abs(rawX) > Math.abs(rawY) * 1.1f) {
                this.f1458k = true;
                requestDisallowInterceptTouchEvent(true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float rawX;
        C3295s c3295s;
        InterfaceC3204c interfaceC3204c;
        InterfaceC3204c interfaceC3204c2;
        AbstractC3284h.m5898e(motionEvent, "ev");
        if (this.f1460m <= 1) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1456i = motionEvent.getRawX();
            this.f1457j = motionEvent.getRawY();
            this.f1458k = false;
        } else if (actionMasked == 1) {
            rawX = motionEvent.getRawX() - this.f1456i;
            motionEvent.getRawY();
            if (this.f1458k && Math.abs(rawX) > this.f1461n.m813e(24.0f)) {
                c3295s = this.f1462o;
                if (rawX < 0.0f) {
                    interfaceC3204c2 = (InterfaceC3204c) c3295s.f11164i;
                    if (interfaceC3204c2 != null) {
                        interfaceC3204c2.mo64h(1);
                        return true;
                    }
                } else if (rawX > 0.0f) {
                    interfaceC3204c = (InterfaceC3204c) c3295s.f11164i;
                    if (interfaceC3204c != null) {
                        interfaceC3204c.mo64h(-1);
                    }
                }
                return true;
            }
        } else if (actionMasked == 2) {
            float rawX2 = motionEvent.getRawX() - this.f1456i;
            float rawY = motionEvent.getRawY() - this.f1457j;
            if (Math.abs(rawX2) > this.f1459l && Math.abs(rawX2) > Math.abs(rawY) * 1.1f) {
                this.f1458k = true;
                requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 3) {
            rawX = motionEvent.getRawX() - this.f1456i;
            motionEvent.getRawY();
            if (this.f1458k) {
                c3295s = this.f1462o;
                if (rawX < 0.0f) {
                    interfaceC3204c2 = (InterfaceC3204c) c3295s.f11164i;
                    if (interfaceC3204c2 != null) {
                        interfaceC3204c2.mo64h(1);
                        return true;
                    }
                } else if (rawX > 0.0f) {
                    interfaceC3204c = (InterfaceC3204c) c3295s.f11164i;
                    if (interfaceC3204c != null) {
                        interfaceC3204c.mo64h(-1);
                    }
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
