package p191r0;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.lightsourcelabs.droidlab.R;
import p112a0.AbstractC1561e;
import p112a0.InterfaceC1571o;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r0.g0 */
/* JADX INFO: loaded from: classes.dex */
public class C2953g0 extends ViewGroup {

    /* JADX INFO: renamed from: i */
    public boolean f10107i;

    public C2953g0(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public final void m5639a(InterfaceC1571o interfaceC1571o, C2898D0 c2898d0, long j4) {
        super.drawChild(AbstractC1561e.m2948a(interfaceC1571o), c2898d0, j4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            AbstractC3284h.m5896c(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((C2898D0) childAt).f9933p) {
                this.f10107i = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f10107i = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f10107i) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
