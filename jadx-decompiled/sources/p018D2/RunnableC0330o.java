package p018D2;

import android.animation.ValueAnimator;
import android.view.WindowManager;
import android.widget.OverScroller;
import p152i3.C2239f;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.o */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0330o implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0340q f1466i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0335p f1467j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2239f f1468k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f1469l;

    public RunnableC0330o(C0340q c0340q, C0335p c0335p, C2239f c2239f, int i4) {
        this.f1466i = c0340q;
        this.f1467j = c0335p;
        this.f1468k = c2239f;
        this.f1469l = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f1468k.f7684j;
        C0335p c0335p = this.f1467j;
        OverScroller overScroller = c0335p.f1545q;
        C0340q c0340q = this.f1466i;
        WindowManager.LayoutParams layoutParams = c0340q.f1656g;
        if (layoutParams == null) {
            return;
        }
        if (overScroller.computeScrollOffset()) {
            C2239f c2239fM790b = c0340q.m790b();
            int iIntValue = ((Number) c2239fM790b.f7683i).intValue();
            int iMax = Math.max(iIntValue, (((Number) obj).intValue() - c0340q.m789a(((Number) obj).intValue(), ((Number) c2239fM790b.f7684j).intValue())) - c0335p.f1535l);
            layoutParams.x = AbstractC3457a.m6059p(overScroller.getCurrX(), 0, this.f1469l);
            layoutParams.y = AbstractC3457a.m6059p(overScroller.getCurrY(), iIntValue, iMax);
            c0335p.m709F(layoutParams);
            c0335p.postOnAnimation(this);
            return;
        }
        C0340q c0340q2 = c0335p.f1503F0;
        WindowManager.LayoutParams layoutParams2 = c0340q2.f1656g;
        if (layoutParams2 == null) {
            return;
        }
        Number number = (Number) c0340q2.m797i().f7683i;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams2.x, (c0335p.f1535l / 2) + layoutParams2.x >= number.intValue() / 2 ? Math.max(0, number.intValue() - c0335p.f1535l) : 0);
        valueAnimatorOfInt.setDuration(330L);
        valueAnimatorOfInt.setInterpolator(c0335p.f1547r);
        int i4 = 0;
        valueAnimatorOfInt.addUpdateListener(new C0305j(c0340q2, i4, c0335p));
        valueAnimatorOfInt.addListener(new C0320m(c0340q2, i4, c0335p));
        valueAnimatorOfInt.start();
    }
}
