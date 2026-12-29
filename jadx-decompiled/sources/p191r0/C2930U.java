package p191r0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Iterator;
import p156j3.AbstractC2350m;
import p186q0.C2736A;

/* JADX INFO: renamed from: r0.U */
/* JADX INFO: loaded from: classes.dex */
public final class C2930U extends ViewGroup {

    /* JADX INFO: renamed from: i */
    public final HashMap f10039i;

    /* JADX INFO: renamed from: j */
    public final HashMap f10040j;

    public C2930U(Context context) {
        super(context);
        setClipChildren(false);
        this.f10039i = new HashMap();
        this.f10040j = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<Object, C2736A> getHolderToLayoutNode() {
        return this.f10039i;
    }

    public final HashMap<C2736A, Object> getLayoutNodeToHolder() {
        return this.f10040j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        Iterator it = this.f10039i.keySet().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        if (View.MeasureSpec.getMode(i4) != 1073741824) {
            AbstractC2350m.m4565C("widthMeasureSpec should be EXACTLY");
            throw null;
        }
        if (View.MeasureSpec.getMode(i5) != 1073741824) {
            AbstractC2350m.m4565C("heightMeasureSpec should be EXACTLY");
            throw null;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i4), View.MeasureSpec.getSize(i5));
        Iterator it = this.f10039i.keySet().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            C2736A c2736a = (C2736A) this.f10039i.get(childAt);
            if (childAt.isLayoutRequested() && c2736a != null) {
                C2736A.m5223P(c2736a, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
