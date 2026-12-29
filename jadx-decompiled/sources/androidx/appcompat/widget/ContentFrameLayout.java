package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import p162l.InterfaceC2508u;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public TypedValue f5601i;

    /* JADX INFO: renamed from: j */
    public TypedValue f5602j;

    /* JADX INFO: renamed from: k */
    public TypedValue f5603k;

    /* JADX INFO: renamed from: l */
    public TypedValue f5604l;

    /* JADX INFO: renamed from: m */
    public TypedValue f5605m;

    /* JADX INFO: renamed from: n */
    public TypedValue f5606n;

    /* JADX INFO: renamed from: o */
    public final Rect f5607o;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f5607o = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final void m3233a(Rect rect) {
        fitSystemWindows(rect);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f5605m == null) {
            this.f5605m = new TypedValue();
        }
        return this.f5605m;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f5606n == null) {
            this.f5606n = new TypedValue();
        }
        return this.f5606n;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f5603k == null) {
            this.f5603k = new TypedValue();
        }
        return this.f5603k;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f5604l == null) {
            this.f5604l = new TypedValue();
        }
        return this.f5604l;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f5601i == null) {
            this.f5601i = new TypedValue();
        }
        return this.f5601i;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f5602j == null) {
            this.f5602j = new TypedValue();
        }
        return this.f5602j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        int iMakeMeasureSpec;
        boolean z4;
        int iMakeMeasureSpec2;
        int i6;
        int i7;
        float fraction;
        int i8;
        int i9;
        float fraction2;
        int i10;
        int i11;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z5 = true;
        boolean z6 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        Rect rect = this.f5607o;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i4;
            z4 = false;
        } else {
            TypedValue typedValue = z6 ? this.f5604l : this.f5603k;
            if (typedValue == null || (i10 = typedValue.type) == 0) {
                iMakeMeasureSpec = i4;
                z4 = false;
            } else {
                if (i10 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i10 == 6) {
                        int i12 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i12, i12);
                    } else {
                        i11 = 0;
                    }
                    if (i11 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect.left + rect.right), View.MeasureSpec.getSize(i4)), 1073741824);
                        z4 = true;
                    } else {
                        iMakeMeasureSpec = i4;
                        z4 = false;
                    }
                }
                i11 = (int) fraction3;
                if (i11 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect.left + rect.right), View.MeasureSpec.getSize(i4)), 1073741824);
                    z4 = true;
                } else {
                    iMakeMeasureSpec = i4;
                    z4 = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i5;
        } else {
            TypedValue typedValue2 = z6 ? this.f5605m : this.f5606n;
            if (typedValue2 == null || (i8 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i5;
            } else {
                if (i8 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i8 == 6) {
                        int i13 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i13, i13);
                    } else {
                        i9 = 0;
                    }
                    if (i9 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i5)), 1073741824);
                    } else {
                        iMakeMeasureSpec2 = i5;
                    }
                }
                i9 = (int) fraction2;
                if (i9 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i5)), 1073741824);
                } else {
                    iMakeMeasureSpec2 = i5;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z4 || mode != Integer.MIN_VALUE) {
            z5 = false;
        } else {
            TypedValue typedValue3 = z6 ? this.f5602j : this.f5601i;
            if (typedValue3 == null || (i6 = typedValue3.type) == 0) {
                z5 = false;
            } else {
                if (i6 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i6 == 6) {
                        int i14 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i14, i14);
                    } else {
                        i7 = 0;
                    }
                    if (i7 > 0) {
                        i7 -= rect.left + rect.right;
                    }
                    if (measuredWidth < i7) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                    } else {
                        z5 = false;
                    }
                }
                i7 = (int) fraction;
                if (i7 > 0) {
                    i7 -= rect.left + rect.right;
                }
                if (measuredWidth < i7) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                } else {
                    z5 = false;
                }
            }
        }
        if (z5) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(InterfaceC2508u interfaceC2508u) {
    }
}
