package p224y1;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import p113a1.AbstractC1583A;

/* JADX INFO: renamed from: y1.D */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3414D implements Runnable {

    /* JADX INFO: renamed from: i */
    public int f11615i;

    /* JADX INFO: renamed from: j */
    public int f11616j;

    /* JADX INFO: renamed from: k */
    public OverScroller f11617k;

    /* JADX INFO: renamed from: l */
    public Interpolator f11618l;

    /* JADX INFO: renamed from: m */
    public boolean f11619m;

    /* JADX INFO: renamed from: n */
    public boolean f11620n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ RecyclerView f11621o;

    public RunnableC3414D(RecyclerView recyclerView) {
        this.f11621o = recyclerView;
        InterpolatorC3437n interpolatorC3437n = RecyclerView.f6175s0;
        this.f11618l = interpolatorC3437n;
        this.f11619m = false;
        this.f11620n = false;
        this.f11617k = new OverScroller(recyclerView.getContext(), interpolatorC3437n);
    }

    /* JADX INFO: renamed from: a */
    public final void m5976a() {
        if (this.f11619m) {
            this.f11620n = true;
            return;
        }
        RecyclerView recyclerView = this.f11621o;
        recyclerView.removeCallbacks(this);
        Field field = AbstractC1583A.f5416a;
        recyclerView.postOnAnimation(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4;
        int i5;
        RecyclerView recyclerView = this.f11621o;
        if (recyclerView.f6222q == null) {
            recyclerView.removeCallbacks(this);
            this.f11617k.abortAnimation();
            return;
        }
        this.f11620n = false;
        this.f11619m = true;
        recyclerView.m3644d();
        OverScroller overScroller = this.f11617k;
        recyclerView.f6222q.getClass();
        if (overScroller.computeScrollOffset()) {
            int[] iArr = recyclerView.f6214l0;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.f11615i;
            int i7 = currY - this.f11616j;
            this.f11615i = currX;
            this.f11616j = currY;
            if (recyclerView.m3646f(i6, i7, 1, iArr, null)) {
                i4 = i6 - iArr[0];
                i5 = i7 - iArr[1];
            } else {
                i4 = i6;
                i5 = i7;
            }
            if (!recyclerView.f6223r.isEmpty()) {
                recyclerView.invalidate();
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.m3643c(i4, i5);
            }
            recyclerView.m3647g(null, 1);
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z4 = (i4 == 0 && i5 == 0) || (i4 != 0 && recyclerView.f6222q.mo3630b() && i4 == 0) || (i5 != 0 && recyclerView.f6222q.mo3631c() && i5 == 0);
            if (overScroller.isFinished() || !(z4 || recyclerView.m3650k())) {
                recyclerView.setScrollState(0);
                C3430g c3430g = recyclerView.f6203e0;
                c3430g.getClass();
                c3430g.f11692c = 0;
                recyclerView.m3658s(1);
            } else {
                m5976a();
                RunnableC3432i runnableC3432i = recyclerView.f6202d0;
                if (runnableC3432i != null) {
                    runnableC3432i.m5989a(recyclerView, i4, i5);
                }
            }
        }
        this.f11619m = false;
        if (this.f11620n) {
            m5976a();
        }
    }
}
