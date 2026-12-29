package p018D2;

import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.X */
/* JADX INFO: loaded from: classes.dex */
public final class C0248X extends HorizontalScrollView {

    /* JADX INFO: renamed from: i */
    public int f961i;

    /* JADX INFO: renamed from: j */
    public int f962j;

    /* JADX INFO: renamed from: k */
    public int f963k;

    /* JADX INFO: renamed from: l */
    public InterfaceC3204c f964l;

    /* JADX INFO: renamed from: m */
    public float f965m;

    /* JADX INFO: renamed from: n */
    public boolean f966n;

    /* JADX INFO: renamed from: a */
    public final void m605a(int i4) {
        int iM6059p = AbstractC3457a.m6059p(i4, 0, this.f962j - 1);
        this.f963k = iM6059p;
        smoothScrollTo(this.f961i * iM6059p, 0);
        InterfaceC3204c interfaceC3204c = this.f964l;
        if (interfaceC3204c != null) {
            interfaceC3204c.mo64h(Integer.valueOf(iM6059p));
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i4) {
        int i5;
        int iM6059p;
        if (this.f961i <= 0 || (i5 = this.f962j) <= 1) {
            super.fling(i4);
            return;
        }
        this.f966n = true;
        if (i4 > 150) {
            iM6059p = this.f963k + 1;
            int i6 = i5 - 1;
            if (iM6059p > i6) {
                iM6059p = i6;
            }
        } else if (i4 < -150) {
            iM6059p = this.f963k - 1;
            if (iM6059p < 0) {
                iM6059p = 0;
            }
        } else {
            iM6059p = AbstractC3457a.m6059p(Math.round(getScrollX() / this.f961i), 0, this.f962j - 1);
        }
        m605a(iM6059p);
    }

    public final int getCurrentPage() {
        return this.f963k;
    }

    public final InterfaceC3204c getOnPageSelected() {
        return this.f964l;
    }

    public final int getPageWidth() {
        return this.f961i;
    }

    public final int getTotalPages() {
        return this.f962j;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "ev");
        if (motionEvent.getAction() == 0) {
            this.f965m = motionEvent.getX();
            this.f966n = false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i4, int i5, int i6, int i7) {
        int iM6059p;
        super.onScrollChanged(i4, i5, i6, i7);
        int i8 = this.f961i;
        if (i8 <= 0 || this.f962j <= 1 || (iM6059p = AbstractC3457a.m6059p(Math.round(i4 / i8), 0, this.f962j - 1)) == this.f963k) {
            return;
        }
        this.f963k = iM6059p;
        InterfaceC3204c interfaceC3204c = this.f964l;
        if (interfaceC3204c != null) {
            interfaceC3204c.mo64h(Integer.valueOf(iM6059p));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int iM6059p;
        AbstractC3284h.m5898e(motionEvent, "ev");
        int i4 = 0;
        if (motionEvent.getAction() == 0) {
            this.f965m = motionEvent.getX();
            this.f966n = false;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.f961i > 0 && this.f962j > 1 && !this.f966n) {
            float x4 = motionEvent.getX() - this.f965m;
            float fApplyDimension = TypedValue.applyDimension(1, 18.0f, getResources().getDisplayMetrics());
            if (x4 < (-fApplyDimension)) {
                iM6059p = this.f963k + 1;
                i4 = this.f962j - 1;
                if (iM6059p > i4) {
                    iM6059p = i4;
                }
            } else if (x4 > fApplyDimension) {
                int i5 = this.f963k - 1;
                if (i5 >= 0) {
                    i4 = i5;
                }
                iM6059p = i4;
            } else {
                iM6059p = AbstractC3457a.m6059p(Math.round(getScrollX() / this.f961i), 0, this.f962j - 1);
            }
            m605a(iM6059p);
        }
        return zOnTouchEvent;
    }

    public final void setCurrentPage(int i4) {
        this.f963k = i4;
    }

    public final void setOnPageSelected(InterfaceC3204c interfaceC3204c) {
        this.f964l = interfaceC3204c;
    }

    public final void setPageWidth(int i4) {
        this.f961i = i4;
    }

    public final void setTotalPages(int i4) {
        this.f962j = i4;
    }
}
