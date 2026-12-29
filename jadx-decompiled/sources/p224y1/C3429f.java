package p224y1;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import p013C2.RunnableC0136w;
import p113a1.AbstractC1583A;

/* JADX INFO: renamed from: y1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3429f {

    /* JADX INFO: renamed from: x */
    public static final int[] f11665x = {R.attr.state_pressed};

    /* JADX INFO: renamed from: y */
    public static final int[] f11666y = new int[0];

    /* JADX INFO: renamed from: a */
    public final int f11667a;

    /* JADX INFO: renamed from: b */
    public final StateListDrawable f11668b;

    /* JADX INFO: renamed from: c */
    public final Drawable f11669c;

    /* JADX INFO: renamed from: d */
    public final int f11670d;

    /* JADX INFO: renamed from: e */
    public final int f11671e;

    /* JADX INFO: renamed from: f */
    public final StateListDrawable f11672f;

    /* JADX INFO: renamed from: g */
    public final Drawable f11673g;

    /* JADX INFO: renamed from: h */
    public final int f11674h;

    /* JADX INFO: renamed from: i */
    public final int f11675i;

    /* JADX INFO: renamed from: j */
    public float f11676j;

    /* JADX INFO: renamed from: k */
    public float f11677k;

    /* JADX INFO: renamed from: n */
    public final RecyclerView f11680n;

    /* JADX INFO: renamed from: u */
    public final ValueAnimator f11687u;

    /* JADX INFO: renamed from: v */
    public int f11688v;

    /* JADX INFO: renamed from: w */
    public final RunnableC0136w f11689w;

    /* JADX INFO: renamed from: l */
    public int f11678l = 0;

    /* JADX INFO: renamed from: m */
    public int f11679m = 0;

    /* JADX INFO: renamed from: o */
    public final boolean f11681o = false;

    /* JADX INFO: renamed from: p */
    public final boolean f11682p = false;

    /* JADX INFO: renamed from: q */
    public int f11683q = 0;

    /* JADX INFO: renamed from: r */
    public int f11684r = 0;

    /* JADX INFO: renamed from: s */
    public final int[] f11685s = new int[2];

    /* JADX INFO: renamed from: t */
    public final int[] f11686t = new int[2];

    public C3429f(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i4, int i5, int i6) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f11687u = valueAnimatorOfFloat;
        this.f11688v = 0;
        RunnableC0136w runnableC0136w = new RunnableC0136w(17, this);
        this.f11689w = runnableC0136w;
        C3426c c3426c = new C3426c();
        this.f11668b = stateListDrawable;
        this.f11669c = drawable;
        this.f11672f = stateListDrawable2;
        this.f11673g = drawable2;
        this.f11670d = Math.max(i4, stateListDrawable.getIntrinsicWidth());
        this.f11671e = Math.max(i4, drawable.getIntrinsicWidth());
        this.f11674h = Math.max(i4, stateListDrawable2.getIntrinsicWidth());
        this.f11675i = Math.max(i4, drawable2.getIntrinsicWidth());
        this.f11667a = i6;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new C3427d(this));
        valueAnimatorOfFloat.addUpdateListener(new C3428e(this));
        RecyclerView recyclerView2 = this.f11680n;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f6223r;
            AbstractC3443t abstractC3443t = recyclerView2.f6222q;
            if (abstractC3443t != null) {
                abstractC3443t.mo3629a("Cannot remove item decoration during a scroll  or layout");
            }
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m3652m();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f11680n;
            recyclerView3.f6224s.remove(this);
            if (recyclerView3.f6225t == this) {
                recyclerView3.f6225t = null;
            }
            ArrayList arrayList2 = this.f11680n.f6205g0;
            if (arrayList2 != null) {
                arrayList2.remove(c3426c);
            }
            this.f11680n.removeCallbacks(runnableC0136w);
        }
        this.f11680n = recyclerView;
        ArrayList arrayList3 = recyclerView.f6223r;
        AbstractC3443t abstractC3443t2 = recyclerView.f6222q;
        if (abstractC3443t2 != null) {
            abstractC3443t2.mo3629a("Cannot add item decoration during a scroll  or layout");
        }
        if (arrayList3.isEmpty()) {
            recyclerView.setWillNotDraw(false);
        }
        arrayList3.add(this);
        recyclerView.m3652m();
        recyclerView.requestLayout();
        this.f11680n.f6224s.add(this);
        RecyclerView recyclerView4 = this.f11680n;
        if (recyclerView4.f6205g0 == null) {
            recyclerView4.f6205g0 = new ArrayList();
        }
        recyclerView4.f6205g0.add(c3426c);
    }

    /* JADX INFO: renamed from: d */
    public static int m5983d(float f, float f4, int[] iArr, int i4, int i5, int i6) {
        int i7 = iArr[1] - iArr[0];
        if (i7 != 0) {
            int i8 = i4 - i6;
            int i9 = (int) (((f4 - f) / i7) * i8);
            int i10 = i5 + i9;
            if (i10 < i8 && i10 >= 0) {
                return i9;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5984a(float f, float f4) {
        return f4 >= ((float) (this.f11679m - this.f11674h)) && f >= ((float) (0 - (0 / 2))) && f <= ((float) ((0 / 2) + 0));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5985b(float f, float f4) {
        Field field = AbstractC1583A.f5416a;
        int layoutDirection = this.f11680n.getLayoutDirection();
        int i4 = this.f11670d;
        if (layoutDirection != 1 ? f >= this.f11678l - i4 : f <= i4 / 2) {
            int i5 = 0 / 2;
            if (f4 >= 0 - i5 && f4 <= i5 + 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5986c(MotionEvent motionEvent) {
        int i4 = this.f11683q;
        if (i4 != 1) {
            return i4 == 2;
        }
        boolean zM5985b = m5985b(motionEvent.getX(), motionEvent.getY());
        boolean zM5984a = m5984a(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zM5985b && !zM5984a) {
            return false;
        }
        if (zM5984a) {
            this.f11684r = 1;
            this.f11677k = (int) motionEvent.getX();
        } else if (zM5985b) {
            this.f11684r = 2;
            this.f11676j = (int) motionEvent.getY();
        }
        m5987e(2);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m5987e(int i4) {
        RunnableC0136w runnableC0136w = this.f11689w;
        StateListDrawable stateListDrawable = this.f11668b;
        if (i4 == 2 && this.f11683q != 2) {
            stateListDrawable.setState(f11665x);
            this.f11680n.removeCallbacks(runnableC0136w);
        }
        if (i4 == 0) {
            this.f11680n.invalidate();
        } else {
            m5988f();
        }
        if (this.f11683q == 2 && i4 != 2) {
            stateListDrawable.setState(f11666y);
            this.f11680n.removeCallbacks(runnableC0136w);
            this.f11680n.postDelayed(runnableC0136w, 1200);
        } else if (i4 == 1) {
            this.f11680n.removeCallbacks(runnableC0136w);
            this.f11680n.postDelayed(runnableC0136w, 1500);
        }
        this.f11683q = i4;
    }

    /* JADX INFO: renamed from: f */
    public final void m5988f() {
        int i4 = this.f11688v;
        ValueAnimator valueAnimator = this.f11687u;
        if (i4 != 0) {
            if (i4 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f11688v = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
