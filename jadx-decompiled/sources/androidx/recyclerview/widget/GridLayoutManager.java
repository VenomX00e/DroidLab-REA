package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import p106Y2.AbstractC1489d;
import p158k0.C2396o;
import p163l0.C2515b;
import p224y1.AbstractC3443t;
import p224y1.C3412B;
import p224y1.C3433j;
import p224y1.C3444u;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: p */
    public final int f6162p;

    /* JADX INFO: renamed from: q */
    public final C2396o f6163q;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        super(context, attributeSet, i4, i5);
        this.f6162p = -1;
        new SparseIntArray();
        new SparseIntArray();
        C2396o c2396o = new C2396o(20);
        this.f6163q = c2396o;
        new Rect();
        int i6 = AbstractC3443t.m5993w(context, attributeSet, i4, i5).f11706c;
        if (i6 == this.f6162p) {
            return;
        }
        if (i6 < 1) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i6, "Span count should be at least 1. Provided "));
        }
        this.f6162p = i6;
        ((SparseIntArray) c2396o.f8324j).clear();
        m5997H();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: Q */
    public final void mo3611Q(boolean z4) {
        if (z4) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo3611Q(false);
    }

    /* JADX INFO: renamed from: R */
    public final int m3612R(C2515b c2515b, C3412B c3412b, int i4) {
        boolean z4 = c3412b.f11612c;
        C2396o c2396o = this.f6163q;
        if (!z4) {
            c2396o.getClass();
            return C2396o.m4713m(i4, this.f6162p);
        }
        RecyclerView recyclerView = (RecyclerView) c2515b.f8726f;
        C3412B c3412b2 = recyclerView.f6204f0;
        if (i4 < 0 || i4 >= c3412b2.m5975a()) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "invalid position ", ". State item count is ");
            sbM2668r.append(c3412b2.m5975a());
            sbM2668r.append(recyclerView.m3648h());
            throw new IndexOutOfBoundsException(sbM2668r.toString());
        }
        int iM4822c = !c3412b2.f11612c ? i4 : recyclerView.f6211k.m4822c(i4, 0);
        if (iM4822c != -1) {
            c2396o.getClass();
            return C2396o.m4713m(iM4822c, this.f6162p);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i4);
        return 0;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: d */
    public final boolean mo3613d(C3444u c3444u) {
        return c3444u instanceof C3433j;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p224y1.AbstractC3443t
    /* JADX INFO: renamed from: l */
    public final C3444u mo3614l() {
        return this.f6164h == 0 ? new C3433j(-2, -1) : new C3433j(-1, -2);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: m */
    public final C3444u mo3615m(Context context, AttributeSet attributeSet) {
        return new C3433j(context, attributeSet);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: n */
    public final C3444u mo3616n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3433j((ViewGroup.MarginLayoutParams) layoutParams) : new C3433j(layoutParams);
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: q */
    public final int mo3617q(C2515b c2515b, C3412B c3412b) {
        if (this.f6164h == 1) {
            return this.f6162p;
        }
        if (c3412b.m5975a() < 1) {
            return 0;
        }
        return m3612R(c2515b, c3412b, c3412b.m5975a() - 1) + 1;
    }

    @Override // p224y1.AbstractC3443t
    /* JADX INFO: renamed from: x */
    public final int mo3618x(C2515b c2515b, C3412B c3412b) {
        if (this.f6164h == 0) {
            return this.f6162p;
        }
        if (c3412b.m5975a() < 1) {
            return 0;
        }
        return m3612R(c2515b, c3412b, c3412b.m5975a() - 1) + 1;
    }
}
