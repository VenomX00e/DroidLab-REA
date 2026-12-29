package p131e0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p112a0.AbstractC1561e;
import p112a0.InterfaceC1571o;

/* JADX INFO: renamed from: e0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2024a extends ViewGroup {
    /* JADX INFO: renamed from: a */
    public final void m4263a(InterfaceC1571o interfaceC1571o, View view, long j4) {
        super.drawChild(AbstractC1561e.m2948a(interfaceC1571o), view, j4);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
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
