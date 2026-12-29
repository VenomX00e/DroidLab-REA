package p162l;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.reflect.Field;
import p113a1.AbstractC1583A;
import p138g.AbstractC2126a;

/* JADX INFO: renamed from: l.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2447D extends ViewGroup {

    /* JADX INFO: renamed from: i */
    public boolean f8475i;

    /* JADX INFO: renamed from: j */
    public int f8476j;

    /* JADX INFO: renamed from: k */
    public int f8477k;

    /* JADX INFO: renamed from: l */
    public int f8478l;

    /* JADX INFO: renamed from: m */
    public int f8479m;

    /* JADX INFO: renamed from: n */
    public int f8480n;

    /* JADX INFO: renamed from: o */
    public float f8481o;

    /* JADX INFO: renamed from: p */
    public boolean f8482p;

    /* JADX INFO: renamed from: q */
    public int[] f8483q;

    /* JADX INFO: renamed from: r */
    public int[] f8484r;

    /* JADX INFO: renamed from: s */
    public Drawable f8485s;

    /* JADX INFO: renamed from: t */
    public int f8486t;

    /* JADX INFO: renamed from: u */
    public int f8487u;

    /* JADX INFO: renamed from: v */
    public int f8488v;

    /* JADX INFO: renamed from: w */
    public int f8489w;

    public AbstractC2447D(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f8475i = true;
        this.f8476j = -1;
        this.f8477k = 0;
        this.f8479m = 8388659;
        C2488j0 c2488j0M4819k = C2488j0.m4819k(context, attributeSet, AbstractC2126a.f7369i, i4);
        TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
        int i5 = typedArray.getInt(1, -1);
        if (i5 >= 0) {
            setOrientation(i5);
        }
        int i6 = typedArray.getInt(0, -1);
        if (i6 >= 0) {
            setGravity(i6);
        }
        boolean z4 = typedArray.getBoolean(2, true);
        if (!z4) {
            setBaselineAligned(z4);
        }
        this.f8481o = typedArray.getFloat(4, -1.0f);
        this.f8476j = typedArray.getInt(3, -1);
        this.f8482p = typedArray.getBoolean(7, false);
        setDividerDrawable(c2488j0M4819k.m4825f(5));
        this.f8488v = typedArray.getInt(8, 0);
        this.f8489w = typedArray.getDimensionPixelSize(6, 0);
        c2488j0M4819k.m4832n();
    }

    /* JADX INFO: renamed from: b */
    public final void m4794b(Canvas canvas, int i4) {
        this.f8485s.setBounds(getPaddingLeft() + this.f8489w, i4, (getWidth() - getPaddingRight()) - this.f8489w, this.f8487u + i4);
        this.f8485s.draw(canvas);
    }

    /* JADX INFO: renamed from: c */
    public final void m4795c(Canvas canvas, int i4) {
        this.f8485s.setBounds(i4, getPaddingTop() + this.f8489w, this.f8486t + i4, (getHeight() - getPaddingBottom()) - this.f8489w);
        this.f8485s.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2446C;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2446C generateDefaultLayoutParams() {
        int i4 = this.f8478l;
        if (i4 == 0) {
            return new C2446C(-2);
        }
        if (i4 == 1) {
            return new C2446C(-1);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C2446C generateLayoutParams(AttributeSet attributeSet) {
        return new C2446C(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C2446C generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C2446C(layoutParams);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4796g(int i4) {
        if (i4 == 0) {
            return (this.f8488v & 1) != 0;
        }
        if (i4 == getChildCount()) {
            return (this.f8488v & 4) != 0;
        }
        if ((this.f8488v & 2) != 0) {
            for (int i5 = i4 - 1; i5 >= 0; i5--) {
                if (getChildAt(i5).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i4;
        if (this.f8476j < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i5 = this.f8476j;
        if (childCount <= i5) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i5);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f8476j == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f8477k;
        if (this.f8478l == 1 && (i4 = this.f8479m & 112) != 48) {
            if (i4 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f8480n) / 2;
            } else if (i4 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f8480n;
            }
        }
        return bottom + ((ViewGroup.MarginLayoutParams) ((C2446C) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f8476j;
    }

    public Drawable getDividerDrawable() {
        return this.f8485s;
    }

    public int getDividerPadding() {
        return this.f8489w;
    }

    public int getDividerWidth() {
        return this.f8486t;
    }

    public int getGravity() {
        return this.f8479m;
    }

    public int getOrientation() {
        return this.f8478l;
    }

    public int getShowDividers() {
        return this.f8488v;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f8481o;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i4;
        int bottom;
        if (this.f8485s == null) {
            return;
        }
        int i5 = 0;
        if (this.f8478l == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i5 < virtualChildCount) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8 && m4796g(i5)) {
                    m4794b(canvas, (childAt.getTop() - ((ViewGroup.MarginLayoutParams) ((C2446C) childAt.getLayoutParams())).topMargin) - this.f8487u);
                }
                i5++;
            }
            if (m4796g(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.f8487u;
                } else {
                    bottom = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) ((C2446C) childAt2.getLayoutParams())).bottomMargin;
                }
                m4794b(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zM4855a = AbstractC2506s0.m4855a(this);
        while (i5 < virtualChildCount2) {
            View childAt3 = getChildAt(i5);
            if (childAt3 != null && childAt3.getVisibility() != 8 && m4796g(i5)) {
                C2446C c2446c = (C2446C) childAt3.getLayoutParams();
                m4795c(canvas, zM4855a ? childAt3.getRight() + ((ViewGroup.MarginLayoutParams) c2446c).rightMargin : (childAt3.getLeft() - ((ViewGroup.MarginLayoutParams) c2446c).leftMargin) - this.f8486t);
            }
            i5++;
        }
        if (m4796g(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C2446C c2446c2 = (C2446C) childAt4.getLayoutParams();
                if (zM4855a) {
                    left = childAt4.getLeft() - ((ViewGroup.MarginLayoutParams) c2446c2).leftMargin;
                    i4 = this.f8486t;
                    right = left - i4;
                } else {
                    right = childAt4.getRight() + ((ViewGroup.MarginLayoutParams) c2446c2).rightMargin;
                }
            } else if (zM4855a) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i4 = this.f8486t;
                right = left - i4;
            }
            m4795c(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:61:0x0160  */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:73:0x018e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int paddingLeft;
        int i8;
        int i9;
        int i10;
        int i11;
        int baseline;
        int i12;
        int i13;
        int i14;
        int measuredHeight;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19 = 8;
        char c2 = 2;
        if (this.f8478l == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i20 = i6 - i4;
            int paddingRight = i20 - getPaddingRight();
            int paddingRight2 = (i20 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i21 = this.f8479m;
            int i22 = i21 & 112;
            int i23 = 8388615 & i21;
            if (i22 != 16) {
                paddingTop = i22 != 80 ? getPaddingTop() : ((getPaddingTop() + i7) - i5) - this.f8480n;
            } else {
                paddingTop = getPaddingTop() + (((i7 - i5) - this.f8480n) / 2);
            }
            int i24 = 0;
            while (i24 < virtualChildCount) {
                View childAt = getChildAt(i24);
                if (childAt != null && childAt.getVisibility() != i19) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    C2446C c2446c = (C2446C) childAt.getLayoutParams();
                    int i25 = c2446c.f8474b;
                    if (i25 < 0) {
                        i25 = i23;
                    }
                    Field field = AbstractC1583A.f5416a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i25, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i18 = ((ViewGroup.MarginLayoutParams) c2446c).leftMargin + paddingLeft2;
                        } else {
                            i16 = paddingRight - measuredWidth;
                            i17 = ((ViewGroup.MarginLayoutParams) c2446c).rightMargin;
                        }
                        if (m4796g(i24)) {
                            paddingTop += this.f8487u;
                        }
                        int i26 = paddingTop + ((ViewGroup.MarginLayoutParams) c2446c).topMargin;
                        childAt.layout(i18, i26, measuredWidth + i18, i26 + measuredHeight2);
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c2446c).bottomMargin + i26;
                    } else {
                        i16 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((ViewGroup.MarginLayoutParams) c2446c).leftMargin;
                        i17 = ((ViewGroup.MarginLayoutParams) c2446c).rightMargin;
                    }
                    i18 = i16 - i17;
                    if (m4796g(i24)) {
                        paddingTop += this.f8487u;
                    }
                    int i27 = paddingTop + ((ViewGroup.MarginLayoutParams) c2446c).topMargin;
                    childAt.layout(i18, i27, measuredWidth + i18, i27 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c2446c).bottomMargin + i27;
                }
                i24++;
                c2 = c2;
                i19 = 8;
            }
            return;
        }
        boolean zM4855a = AbstractC2506s0.m4855a(this);
        int paddingTop2 = getPaddingTop();
        int i28 = i7 - i5;
        int paddingBottom = i28 - getPaddingBottom();
        int paddingBottom2 = (i28 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i29 = this.f8479m;
        int i30 = 8388615 & i29;
        int i31 = i29 & 112;
        boolean z5 = this.f8475i;
        int[] iArr = this.f8483q;
        int[] iArr2 = this.f8484r;
        Field field2 = AbstractC1583A.f5416a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i30, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i6) - i4) - this.f8480n;
        } else {
            paddingLeft = getPaddingLeft() + (((i6 - i4) - this.f8480n) / 2);
        }
        if (zM4855a) {
            i9 = virtualChildCount2 - 1;
            i8 = -1;
        } else {
            i8 = 1;
            i9 = 0;
        }
        int i32 = 0;
        while (i32 < virtualChildCount2) {
            int i33 = (i8 * i32) + i9;
            View childAt2 = getChildAt(i33);
            if (childAt2 == null) {
                i10 = i9;
            } else {
                i10 = i9;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    C2446C c2446c2 = (C2446C) childAt2.getLayoutParams();
                    int i34 = paddingLeft;
                    if (z5) {
                        i11 = paddingTop2;
                        baseline = ((ViewGroup.MarginLayoutParams) c2446c2).height != -1 ? childAt2.getBaseline() : -1;
                        i12 = c2446c2.f8474b;
                        if (i12 < 0) {
                            i12 = i31;
                        }
                        i13 = i12 & 112;
                        if (i13 != 16) {
                            if (i13 != 48) {
                                i14 = i11 + ((ViewGroup.MarginLayoutParams) c2446c2).topMargin;
                                if (baseline != -1) {
                                    i14 = (iArr[1] - baseline) + i14;
                                }
                            } else if (i13 != 80) {
                                i14 = i11;
                            } else {
                                i14 = (paddingBottom - measuredHeight3) - ((ViewGroup.MarginLayoutParams) c2446c2).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                                }
                            }
                            if (m4796g(i33)) {
                                i15 = i34 + this.f8486t;
                            } else {
                                i15 = i34;
                            }
                            int i35 = i15 + ((ViewGroup.MarginLayoutParams) c2446c2).leftMargin;
                            childAt2.layout(i35, i14, i35 + measuredWidth2, i14 + measuredHeight3);
                            paddingLeft = measuredWidth2 + ((ViewGroup.MarginLayoutParams) c2446c2).rightMargin + i35;
                        } else {
                            i14 = ((paddingBottom2 - measuredHeight3) / 2) + i11 + ((ViewGroup.MarginLayoutParams) c2446c2).topMargin;
                            measuredHeight = ((ViewGroup.MarginLayoutParams) c2446c2).bottomMargin;
                        }
                        i14 -= measuredHeight;
                        if (m4796g(i33)) {
                            i15 = i34 + this.f8486t;
                        } else {
                            i15 = i34;
                        }
                        int i36 = i15 + ((ViewGroup.MarginLayoutParams) c2446c2).leftMargin;
                        childAt2.layout(i36, i14, i36 + measuredWidth2, i14 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((ViewGroup.MarginLayoutParams) c2446c2).rightMargin + i36;
                    } else {
                        i11 = paddingTop2;
                    }
                    i12 = c2446c2.f8474b;
                    if (i12 < 0) {
                        i12 = i31;
                    }
                    i13 = i12 & 112;
                    if (i13 != 16) {
                        if (i13 != 48) {
                            i14 = i11 + ((ViewGroup.MarginLayoutParams) c2446c2).topMargin;
                            if (baseline != -1) {
                                i14 = (iArr[1] - baseline) + i14;
                            }
                        } else if (i13 != 80) {
                            i14 = i11;
                        } else {
                            i14 = (paddingBottom - measuredHeight3) - ((ViewGroup.MarginLayoutParams) c2446c2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (m4796g(i33)) {
                            i15 = i34 + this.f8486t;
                        } else {
                            i15 = i34;
                        }
                        int i37 = i15 + ((ViewGroup.MarginLayoutParams) c2446c2).leftMargin;
                        childAt2.layout(i37, i14, i37 + measuredWidth2, i14 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((ViewGroup.MarginLayoutParams) c2446c2).rightMargin + i37;
                    } else {
                        i14 = ((paddingBottom2 - measuredHeight3) / 2) + i11 + ((ViewGroup.MarginLayoutParams) c2446c2).topMargin;
                        measuredHeight = ((ViewGroup.MarginLayoutParams) c2446c2).bottomMargin;
                    }
                    i14 -= measuredHeight;
                    if (m4796g(i33)) {
                        i15 = i34 + this.f8486t;
                    } else {
                        i15 = i34;
                    }
                    int i38 = i15 + ((ViewGroup.MarginLayoutParams) c2446c2).leftMargin;
                    childAt2.layout(i38, i14, i38 + measuredWidth2, i14 + measuredHeight3);
                    paddingLeft = measuredWidth2 + ((ViewGroup.MarginLayoutParams) c2446c2).rightMargin + i38;
                }
                i32++;
                i9 = i10;
                paddingTop2 = i11;
            }
            i11 = paddingTop2;
            i32++;
            i9 = i10;
            paddingTop2 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:227:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:230:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:232:0x0502  */
    /* JADX WARN: Code duplicated, block: B:234:0x0506  */
    /* JADX WARN: Code duplicated, block: B:236:0x0527  */
    /* JADX WARN: Code duplicated, block: B:242:0x0537  */
    /* JADX WARN: Code duplicated, block: B:245:0x053e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x0541  */
    /* JADX WARN: Code duplicated, block: B:249:0x0548 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x054b  */
    /* JADX WARN: Code duplicated, block: B:365:0x079d  */
    @Override // android.view.View
    public void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int iMax;
        int i9;
        int baseline;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        boolean z4;
        boolean z5;
        C2446C c2446c;
        View view;
        int i14;
        int[] iArr2;
        int i15;
        int i16;
        boolean z6;
        int i17;
        int measuredHeight;
        boolean z7;
        boolean z8;
        int iMax2;
        int i18;
        int baseline2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        float f;
        int i25;
        int i26;
        boolean z9;
        View view2;
        boolean z10;
        AbstractC2447D abstractC2447D = this;
        int iMax3 = 0;
        int i27 = 1073741824;
        int i28 = 8;
        if (abstractC2447D.f8478l == 1) {
            abstractC2447D.f8480n = 0;
            int virtualChildCount = abstractC2447D.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i4);
            int mode2 = View.MeasureSpec.getMode(i5);
            int i29 = abstractC2447D.f8476j;
            boolean z11 = abstractC2447D.f8482p;
            int i30 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z12 = false;
            int i31 = 0;
            boolean z13 = false;
            boolean z14 = true;
            float f4 = 0.0f;
            int iMax6 = 0;
            while (i30 < virtualChildCount) {
                int i32 = mode;
                View childAt = abstractC2447D.getChildAt(i30);
                if (childAt == null) {
                    abstractC2447D.f8480n = abstractC2447D.f8480n;
                } else {
                    if (childAt.getVisibility() != i28) {
                        if (abstractC2447D.m4796g(i30)) {
                            abstractC2447D.f8480n += abstractC2447D.f8487u;
                        }
                        C2446C c2446c2 = (C2446C) childAt.getLayoutParams();
                        float f5 = c2446c2.f8473a;
                        f4 += f5;
                        if (mode2 == i27 && ((ViewGroup.MarginLayoutParams) c2446c2).height == 0 && f5 > 0.0f) {
                            int i33 = abstractC2447D.f8480n;
                            abstractC2447D.f8480n = Math.max(i33, ((ViewGroup.MarginLayoutParams) c2446c2).topMargin + i33 + ((ViewGroup.MarginLayoutParams) c2446c2).bottomMargin);
                            view2 = childAt;
                            i26 = mode2;
                            z9 = z11;
                            i23 = i30;
                            z12 = true;
                            i24 = i32;
                            f = f5;
                            i25 = i29;
                        } else {
                            if (((ViewGroup.MarginLayoutParams) c2446c2).height != 0 || f5 <= 0.0f) {
                                i22 = Integer.MIN_VALUE;
                            } else {
                                ((ViewGroup.MarginLayoutParams) c2446c2).height = -2;
                                i22 = 0;
                            }
                            i23 = i30;
                            i24 = i32;
                            f = f5;
                            i25 = i29;
                            i26 = mode2;
                            z9 = z11;
                            abstractC2447D.measureChildWithMargins(childAt, i4, 0, i5, f4 == 0.0f ? abstractC2447D.f8480n : 0);
                            if (i22 != Integer.MIN_VALUE) {
                                ((ViewGroup.MarginLayoutParams) c2446c2).height = i22;
                            }
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            int i34 = abstractC2447D.f8480n;
                            view2 = childAt;
                            abstractC2447D.f8480n = Math.max(i34, i34 + measuredHeight2 + ((ViewGroup.MarginLayoutParams) c2446c2).topMargin + ((ViewGroup.MarginLayoutParams) c2446c2).bottomMargin);
                            if (z9) {
                                iMax6 = Math.max(measuredHeight2, iMax6);
                            }
                        }
                        if (i25 >= 0 && i25 == i23 + 1) {
                            abstractC2447D.f8477k = abstractC2447D.f8480n;
                        }
                        if (i23 < i25 && f > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        if (i24 == 1073741824 || ((ViewGroup.MarginLayoutParams) c2446c2).width != -1) {
                            z10 = false;
                        } else {
                            z10 = true;
                            z13 = true;
                        }
                        int i35 = ((ViewGroup.MarginLayoutParams) c2446c2).leftMargin + ((ViewGroup.MarginLayoutParams) c2446c2).rightMargin;
                        int measuredWidth = view2.getMeasuredWidth() + i35;
                        int iMax7 = Math.max(iMax3, measuredWidth);
                        int measuredState = view2.getMeasuredState();
                        boolean z15 = z10;
                        int iCombineMeasuredStates = View.combineMeasuredStates(i31, measuredState);
                        boolean z16 = z14 && ((ViewGroup.MarginLayoutParams) c2446c2).width == -1;
                        if (f > 0.0f) {
                            if (!z15) {
                                i35 = measuredWidth;
                            }
                            iMax5 = Math.max(iMax5, i35);
                        } else {
                            if (!z15) {
                                i35 = measuredWidth;
                            }
                            iMax4 = Math.max(iMax4, i35);
                        }
                        i31 = iCombineMeasuredStates;
                        z14 = z16;
                        iMax3 = iMax7;
                    }
                    i30 = i23 + 1;
                    mode = i24;
                    i29 = i25;
                    z11 = z9;
                    mode2 = i26;
                    i27 = 1073741824;
                    i28 = 8;
                }
                i26 = mode2;
                i25 = i29;
                z9 = z11;
                i23 = i30;
                i24 = i32;
                i30 = i23 + 1;
                mode = i24;
                i29 = i25;
                z11 = z9;
                mode2 = i26;
                i27 = 1073741824;
                i28 = 8;
            }
            int i36 = mode;
            int i37 = mode2;
            boolean z17 = z11;
            int i38 = i31;
            int i39 = i5;
            if (abstractC2447D.f8480n > 0 && abstractC2447D.m4796g(virtualChildCount)) {
                abstractC2447D.f8480n += abstractC2447D.f8487u;
            }
            if (z17 && (i37 == Integer.MIN_VALUE || i37 == 0)) {
                abstractC2447D.f8480n = 0;
                for (int i40 = 0; i40 < virtualChildCount; i40++) {
                    View childAt2 = abstractC2447D.getChildAt(i40);
                    if (childAt2 == null) {
                        abstractC2447D.f8480n = abstractC2447D.f8480n;
                    } else if (childAt2.getVisibility() != 8) {
                        C2446C c2446c3 = (C2446C) childAt2.getLayoutParams();
                        int i41 = abstractC2447D.f8480n;
                        abstractC2447D.f8480n = Math.max(i41, i41 + iMax6 + ((ViewGroup.MarginLayoutParams) c2446c3).topMargin + ((ViewGroup.MarginLayoutParams) c2446c3).bottomMargin);
                    }
                }
            }
            int paddingBottom = abstractC2447D.getPaddingBottom() + abstractC2447D.getPaddingTop() + abstractC2447D.f8480n;
            abstractC2447D.f8480n = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, abstractC2447D.getSuggestedMinimumHeight()), i39, 0);
            int i42 = (iResolveSizeAndState & 16777215) - abstractC2447D.f8480n;
            if (z12 || (i42 != 0 && f4 > 0.0f)) {
                float f6 = abstractC2447D.f8481o;
                if (f6 > 0.0f) {
                    f4 = f6;
                }
                abstractC2447D.f8480n = 0;
                int iCombineMeasuredStates2 = i38;
                int i43 = 0;
                while (i43 < virtualChildCount) {
                    View childAt3 = abstractC2447D.getChildAt(i43);
                    if (childAt3.getVisibility() == 8) {
                        i43 = i43;
                    } else {
                        C2446C c2446c4 = (C2446C) childAt3.getLayoutParams();
                        float f7 = c2446c4.f8473a;
                        if (f7 > 0.0f) {
                            int i44 = (int) ((i42 * f7) / f4);
                            f4 -= f7;
                            i42 -= i44;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, abstractC2447D.getPaddingRight() + abstractC2447D.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c2446c4).leftMargin + ((ViewGroup.MarginLayoutParams) c2446c4).rightMargin, ((ViewGroup.MarginLayoutParams) c2446c4).width);
                            if (((ViewGroup.MarginLayoutParams) c2446c4).height == 0) {
                                i21 = 1073741824;
                                if (i37 == 1073741824) {
                                    if (i44 <= 0) {
                                        i44 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i44, 1073741824));
                                }
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                            } else {
                                i21 = 1073741824;
                            }
                            int measuredHeight3 = childAt3.getMeasuredHeight() + i44;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i21));
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                        }
                        int i45 = ((ViewGroup.MarginLayoutParams) c2446c4).leftMargin + ((ViewGroup.MarginLayoutParams) c2446c4).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i45;
                        iMax3 = Math.max(iMax3, measuredWidth2);
                        if (i36 != 1073741824) {
                            i20 = -1;
                            if (((ViewGroup.MarginLayoutParams) c2446c4).width == -1) {
                                measuredWidth2 = i45;
                            }
                        } else {
                            i20 = -1;
                        }
                        iMax4 = Math.max(iMax4, measuredWidth2);
                        boolean z18 = z14 && ((ViewGroup.MarginLayoutParams) c2446c4).width == i20;
                        int i46 = abstractC2447D.f8480n;
                        abstractC2447D.f8480n = Math.max(i46, childAt3.getMeasuredHeight() + i46 + ((ViewGroup.MarginLayoutParams) c2446c4).topMargin + ((ViewGroup.MarginLayoutParams) c2446c4).bottomMargin);
                        z14 = z18;
                    }
                    i43++;
                }
                abstractC2447D.f8480n = abstractC2447D.getPaddingBottom() + abstractC2447D.getPaddingTop() + abstractC2447D.f8480n;
                i38 = iCombineMeasuredStates2;
            } else {
                iMax4 = Math.max(iMax4, iMax5);
                if (z17 && i37 != 1073741824) {
                    for (int i47 = 0; i47 < virtualChildCount; i47++) {
                        View childAt4 = abstractC2447D.getChildAt(i47);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((C2446C) childAt4.getLayoutParams()).f8473a > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(iMax6, 1073741824));
                        }
                    }
                }
            }
            if (z14 || i36 == 1073741824) {
                iMax4 = iMax3;
            }
            abstractC2447D.setMeasuredDimension(View.resolveSizeAndState(Math.max(abstractC2447D.getPaddingRight() + abstractC2447D.getPaddingLeft() + iMax4, abstractC2447D.getSuggestedMinimumWidth()), i4, i38), iResolveSizeAndState);
            if (z13) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(abstractC2447D.getMeasuredWidth(), 1073741824);
                int i48 = 0;
                while (i48 < virtualChildCount) {
                    View childAt5 = abstractC2447D.getChildAt(i48);
                    if (childAt5.getVisibility() != 8) {
                        C2446C c2446c5 = (C2446C) childAt5.getLayoutParams();
                        if (((ViewGroup.MarginLayoutParams) c2446c5).width == -1) {
                            int i49 = ((ViewGroup.MarginLayoutParams) c2446c5).height;
                            ((ViewGroup.MarginLayoutParams) c2446c5).height = childAt5.getMeasuredHeight();
                            abstractC2447D.measureChildWithMargins(childAt5, iMakeMeasureSpec, 0, i39, 0);
                            ((ViewGroup.MarginLayoutParams) c2446c5).height = i49;
                        }
                    }
                    i48++;
                    i39 = i5;
                }
                return;
            }
            return;
        }
        int i50 = i4;
        abstractC2447D.f8480n = 0;
        int virtualChildCount2 = abstractC2447D.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i50);
        int mode4 = View.MeasureSpec.getMode(i5);
        if (abstractC2447D.f8483q == null || abstractC2447D.f8484r == null) {
            abstractC2447D.f8483q = new int[4];
            abstractC2447D.f8484r = new int[4];
        }
        int[] iArr3 = abstractC2447D.f8483q;
        int[] iArr4 = abstractC2447D.f8484r;
        iArr3[3] = -1;
        char c2 = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z19 = abstractC2447D.f8475i;
        boolean z20 = abstractC2447D.f8482p;
        boolean z21 = mode3 == 1073741824;
        float f8 = 0.0f;
        boolean z22 = true;
        int i51 = 0;
        int i52 = 0;
        int i53 = 0;
        int iMax8 = 0;
        int iMax9 = 0;
        int iCombineMeasuredStates3 = 0;
        boolean z23 = false;
        boolean z24 = false;
        while (i51 < virtualChildCount2) {
            char c4 = c2;
            View childAt6 = abstractC2447D.getChildAt(i51);
            if (childAt6 == null) {
                abstractC2447D.f8480n = abstractC2447D.f8480n;
                i13 = i51;
                i18 = i53;
                iArr2 = iArr3;
                iArr = iArr4;
                z4 = z19;
                z5 = z20;
            } else {
                int i54 = i52;
                if (childAt6.getVisibility() == 8) {
                    i50 = i4;
                    i13 = i51;
                    i18 = i53;
                    iArr = iArr4;
                    z4 = z19;
                    z5 = z20;
                    i52 = i54;
                    iArr2 = iArr3;
                } else {
                    if (abstractC2447D.m4796g(i51)) {
                        abstractC2447D.f8480n += abstractC2447D.f8486t;
                    }
                    C2446C c2446c6 = (C2446C) childAt6.getLayoutParams();
                    float f9 = c2446c6.f8473a;
                    f8 += f9;
                    int i55 = i51;
                    if (mode3 == 1073741824 && ((ViewGroup.MarginLayoutParams) c2446c6).width == 0 && f9 > 0.0f) {
                        if (z21) {
                            abstractC2447D.f8480n = ((ViewGroup.MarginLayoutParams) c2446c6).leftMargin + ((ViewGroup.MarginLayoutParams) c2446c6).rightMargin + abstractC2447D.f8480n;
                        } else {
                            int i56 = abstractC2447D.f8480n;
                            abstractC2447D.f8480n = Math.max(i56, ((ViewGroup.MarginLayoutParams) c2446c6).leftMargin + i56 + ((ViewGroup.MarginLayoutParams) c2446c6).rightMargin);
                        }
                        if (z19) {
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                            view = childAt6;
                            z4 = z19;
                            z5 = z20;
                            i14 = i54;
                            i13 = i55;
                            c2446c = c2446c6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i50 = i4;
                            i15 = i53;
                            i12 = iMax8;
                        } else {
                            view = childAt6;
                            z4 = z19;
                            z5 = z20;
                            z24 = true;
                            i14 = i54;
                            i13 = i55;
                            i16 = 1073741824;
                            c2446c = c2446c6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i50 = i4;
                            i15 = i53;
                            i12 = iMax8;
                        }
                        if (mode4 == i16 && ((ViewGroup.MarginLayoutParams) c2446c).height == -1) {
                            z6 = true;
                            z23 = true;
                        } else {
                            z6 = false;
                        }
                        i17 = ((ViewGroup.MarginLayoutParams) c2446c).topMargin + ((ViewGroup.MarginLayoutParams) c2446c).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i17;
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                        if (z4) {
                            baseline2 = view.getBaseline();
                            z7 = z6;
                            if (baseline2 != -1) {
                                i19 = c2446c.f8474b;
                                if (i19 < 0) {
                                    i19 = abstractC2447D.f8479m;
                                }
                                int i57 = (((i19 & 112) >> 4) & (-2)) >> 1;
                                iArr2[i57] = Math.max(iArr2[i57], baseline2);
                                iArr[i57] = Math.max(iArr[i57], measuredHeight - baseline2);
                            }
                        } else {
                            z7 = z6;
                        }
                        int iMax10 = Math.max(i14, measuredHeight);
                        if (z22 || ((ViewGroup.MarginLayoutParams) c2446c).height != -1) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (c2446c.f8473a > 0.0f) {
                            if (!z7) {
                                i17 = measuredHeight;
                            }
                            iMax8 = Math.max(i12, i17);
                            iMax2 = i15;
                        } else {
                            if (!z7) {
                                i17 = measuredHeight;
                            }
                            iMax2 = Math.max(i15, i17);
                            iMax8 = i12;
                        }
                        int i58 = iMax2;
                        i52 = iMax10;
                        i18 = i58;
                        z22 = z8;
                    } else {
                        if (((ViewGroup.MarginLayoutParams) c2446c6).width != 0 || f9 <= 0.0f) {
                            i11 = Integer.MIN_VALUE;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c2446c6).width = -2;
                            i11 = 0;
                        }
                        iArr = iArr4;
                        i12 = iMax8;
                        i13 = i55;
                        z4 = z19;
                        z5 = z20;
                        int i59 = i11;
                        c2446c = c2446c6;
                        view = childAt6;
                        i14 = i54;
                        i50 = i4;
                        iArr2 = iArr3;
                        i15 = i53;
                        abstractC2447D.measureChildWithMargins(view, i50, f8 == 0.0f ? abstractC2447D.f8480n : 0, i5, 0);
                        if (i59 != Integer.MIN_VALUE) {
                            ((ViewGroup.MarginLayoutParams) c2446c).width = i59;
                        }
                        int measuredWidth3 = view.getMeasuredWidth();
                        if (z21) {
                            abstractC2447D.f8480n = ((ViewGroup.MarginLayoutParams) c2446c).leftMargin + measuredWidth3 + ((ViewGroup.MarginLayoutParams) c2446c).rightMargin + abstractC2447D.f8480n;
                        } else {
                            int i60 = abstractC2447D.f8480n;
                            abstractC2447D.f8480n = Math.max(i60, i60 + measuredWidth3 + ((ViewGroup.MarginLayoutParams) c2446c).leftMargin + ((ViewGroup.MarginLayoutParams) c2446c).rightMargin);
                        }
                        if (z5) {
                            iMax9 = Math.max(measuredWidth3, iMax9);
                        }
                    }
                    i16 = 1073741824;
                    if (mode4 == i16) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    i17 = ((ViewGroup.MarginLayoutParams) c2446c).topMargin + ((ViewGroup.MarginLayoutParams) c2446c).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i17;
                    iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                    if (z4) {
                        baseline2 = view.getBaseline();
                        z7 = z6;
                        if (baseline2 != -1) {
                            i19 = c2446c.f8474b;
                            if (i19 < 0) {
                                i19 = abstractC2447D.f8479m;
                            }
                            int i510 = (((i19 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i510] = Math.max(iArr2[i510], baseline2);
                            iArr[i510] = Math.max(iArr[i510], measuredHeight - baseline2);
                        }
                    } else {
                        z7 = z6;
                    }
                    int iMax11 = Math.max(i14, measuredHeight);
                    if (z22) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (c2446c.f8473a > 0.0f) {
                        if (!z7) {
                            i17 = measuredHeight;
                        }
                        iMax8 = Math.max(i12, i17);
                        iMax2 = i15;
                    } else {
                        if (!z7) {
                            i17 = measuredHeight;
                        }
                        iMax2 = Math.max(i15, i17);
                        iMax8 = i12;
                    }
                    int i511 = iMax2;
                    i52 = iMax11;
                    i18 = i511;
                    z22 = z8;
                }
            }
            i53 = i18;
            i51 = i13 + 1;
            c2 = c4;
            iArr3 = iArr2;
            iArr4 = iArr;
            z19 = z4;
            z20 = z5;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c5 = c2;
        boolean z25 = z19;
        boolean z26 = z20;
        int i61 = i52;
        int i62 = i53;
        int i63 = iMax8;
        if (abstractC2447D.f8480n > 0 && abstractC2447D.m4796g(virtualChildCount2)) {
            abstractC2447D.f8480n += abstractC2447D.f8486t;
        }
        int i64 = iArr5[1];
        int iMax12 = (i64 == -1 && iArr5[0] == -1 && iArr5[c5] == -1 && iArr5[3] == -1) ? i61 : Math.max(i61, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c5]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i64, iArr5[c5]))));
        if (z26 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            abstractC2447D.f8480n = 0;
            for (int i65 = 0; i65 < virtualChildCount2; i65++) {
                View childAt7 = abstractC2447D.getChildAt(i65);
                if (childAt7 == null) {
                    abstractC2447D.f8480n = abstractC2447D.f8480n;
                } else if (childAt7.getVisibility() != 8) {
                    C2446C c2446c7 = (C2446C) childAt7.getLayoutParams();
                    if (z21) {
                        abstractC2447D.f8480n = ((ViewGroup.MarginLayoutParams) c2446c7).leftMargin + iMax9 + ((ViewGroup.MarginLayoutParams) c2446c7).rightMargin + abstractC2447D.f8480n;
                    } else {
                        int i66 = abstractC2447D.f8480n;
                        abstractC2447D.f8480n = Math.max(i66, i66 + iMax9 + ((ViewGroup.MarginLayoutParams) c2446c7).leftMargin + ((ViewGroup.MarginLayoutParams) c2446c7).rightMargin);
                    }
                }
            }
        }
        int paddingRight = abstractC2447D.getPaddingRight() + abstractC2447D.getPaddingLeft() + abstractC2447D.f8480n;
        abstractC2447D.f8480n = paddingRight;
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, abstractC2447D.getSuggestedMinimumWidth()), i50, 0);
        int i67 = (iResolveSizeAndState2 & 16777215) - abstractC2447D.f8480n;
        if (z24 || (i67 != 0 && f8 > 0.0f)) {
            float f10 = abstractC2447D.f8481o;
            if (f10 > 0.0f) {
                f8 = f10;
            }
            iArr5[3] = -1;
            iArr5[c5] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c5] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            abstractC2447D.f8480n = 0;
            iMax12 = -1;
            int i68 = 0;
            while (i68 < virtualChildCount2) {
                View childAt8 = abstractC2447D.getChildAt(i68);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    iResolveSizeAndState2 = iResolveSizeAndState2;
                } else {
                    C2446C c2446c8 = (C2446C) childAt8.getLayoutParams();
                    float f11 = c2446c8.f8473a;
                    if (f11 > 0.0f) {
                        int i69 = (int) ((i67 * f11) / f8);
                        f8 -= f11;
                        i67 -= i69;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i5, abstractC2447D.getPaddingBottom() + abstractC2447D.getPaddingTop() + ((ViewGroup.MarginLayoutParams) c2446c8).topMargin + ((ViewGroup.MarginLayoutParams) c2446c8).bottomMargin, ((ViewGroup.MarginLayoutParams) c2446c8).height);
                        if (((ViewGroup.MarginLayoutParams) c2446c8).width == 0) {
                            i10 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i69 <= 0) {
                                    i69 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i69, 1073741824), childMeasureSpec2);
                            }
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                        } else {
                            i10 = 1073741824;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i69;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i10), childMeasureSpec2);
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                    }
                    if (z21) {
                        abstractC2447D.f8480n = childAt8.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c2446c8).leftMargin + ((ViewGroup.MarginLayoutParams) c2446c8).rightMargin + abstractC2447D.f8480n;
                    } else {
                        int i70 = abstractC2447D.f8480n;
                        abstractC2447D.f8480n = Math.max(i70, childAt8.getMeasuredWidth() + i70 + ((ViewGroup.MarginLayoutParams) c2446c8).leftMargin + ((ViewGroup.MarginLayoutParams) c2446c8).rightMargin);
                    }
                    boolean z27 = mode4 != 1073741824 && ((ViewGroup.MarginLayoutParams) c2446c8).height == -1;
                    int i71 = ((ViewGroup.MarginLayoutParams) c2446c8).topMargin + ((ViewGroup.MarginLayoutParams) c2446c8).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i71;
                    iMax12 = Math.max(iMax12, measuredHeight4);
                    if (!z27) {
                        i71 = measuredHeight4;
                    }
                    int iMax13 = Math.max(i62, i71);
                    if (z22) {
                        i9 = -1;
                        boolean z28 = ((ViewGroup.MarginLayoutParams) c2446c8).height == -1;
                        if (!z25 && (baseline = childAt8.getBaseline()) != i9) {
                            int i72 = c2446c8.f8474b;
                            if (i72 < 0) {
                                i72 = abstractC2447D.f8479m;
                            }
                            int i73 = (((i72 & 112) >> 4) & (-2)) >> 1;
                            iArr5[i73] = Math.max(iArr5[i73], baseline);
                            iArr6[i73] = Math.max(iArr6[i73], measuredHeight4 - baseline);
                        }
                        z22 = z28;
                        i62 = iMax13;
                    } else {
                        i9 = -1;
                    }
                    if (!z25) {
                    }
                    z22 = z28;
                    i62 = iMax13;
                }
                i68++;
                iResolveSizeAndState2 = iResolveSizeAndState2;
            }
            i6 = iResolveSizeAndState2;
            i7 = -16777216;
            abstractC2447D.f8480n = abstractC2447D.getPaddingRight() + abstractC2447D.getPaddingLeft() + abstractC2447D.f8480n;
            int i74 = iArr5[1];
            if (i74 == -1 && iArr5[0] == -1 && iArr5[c5] == -1 && iArr5[3] == -1) {
                i8 = 0;
            } else {
                i8 = 0;
                iMax12 = Math.max(iMax12, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c5]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i74, iArr5[c5]))));
            }
            iMax = i62;
        } else {
            iMax = Math.max(i62, i63);
            if (z26 && mode3 != 1073741824) {
                for (int i75 = 0; i75 < virtualChildCount2; i75++) {
                    View childAt9 = abstractC2447D.getChildAt(i75);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((C2446C) childAt9.getLayoutParams()).f8473a > 0.0f) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(iMax9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = iResolveSizeAndState2;
            i7 = -16777216;
            i8 = 0;
        }
        if (!z22 && mode4 != 1073741824) {
            iMax12 = iMax;
        }
        abstractC2447D.setMeasuredDimension(i6 | (iCombineMeasuredStates3 & i7), View.resolveSizeAndState(Math.max(abstractC2447D.getPaddingBottom() + abstractC2447D.getPaddingTop() + iMax12, abstractC2447D.getSuggestedMinimumHeight()), i5, iCombineMeasuredStates3 << 16));
        if (z23) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(abstractC2447D.getMeasuredHeight(), 1073741824);
            int i76 = i8;
            while (i76 < virtualChildCount2) {
                View childAt10 = abstractC2447D.getChildAt(i76);
                if (childAt10.getVisibility() != 8) {
                    C2446C c2446c9 = (C2446C) childAt10.getLayoutParams();
                    if (((ViewGroup.MarginLayoutParams) c2446c9).height == -1) {
                        int i77 = ((ViewGroup.MarginLayoutParams) c2446c9).width;
                        ((ViewGroup.MarginLayoutParams) c2446c9).width = childAt10.getMeasuredWidth();
                        abstractC2447D.measureChildWithMargins(childAt10, i50, 0, iMakeMeasureSpec3, 0);
                        ((ViewGroup.MarginLayoutParams) c2446c9).width = i77;
                    }
                }
                i76++;
                abstractC2447D = this;
                i50 = i4;
            }
        }
    }

    public void setBaselineAligned(boolean z4) {
        this.f8475i = z4;
    }

    public void setBaselineAlignedChildIndex(int i4) {
        if (i4 >= 0 && i4 < getChildCount()) {
            this.f8476j = i4;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f8485s) {
            return;
        }
        this.f8485s = drawable;
        if (drawable != null) {
            this.f8486t = drawable.getIntrinsicWidth();
            this.f8487u = drawable.getIntrinsicHeight();
        } else {
            this.f8486t = 0;
            this.f8487u = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i4) {
        this.f8489w = i4;
    }

    public void setGravity(int i4) {
        if (this.f8479m != i4) {
            if ((8388615 & i4) == 0) {
                i4 |= 8388611;
            }
            if ((i4 & 112) == 0) {
                i4 |= 48;
            }
            this.f8479m = i4;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i4) {
        int i5 = i4 & 8388615;
        int i6 = this.f8479m;
        if ((8388615 & i6) != i5) {
            this.f8479m = i5 | ((-8388616) & i6);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z4) {
        this.f8482p = z4;
    }

    public void setOrientation(int i4) {
        if (this.f8478l != i4) {
            this.f8478l = i4;
            requestLayout();
        }
    }

    public void setShowDividers(int i4) {
        if (i4 != this.f8488v) {
            requestLayout();
        }
        this.f8488v = i4;
    }

    public void setVerticalGravity(int i4) {
        int i5 = i4 & 112;
        int i6 = this.f8479m;
        if ((i6 & 112) != i5) {
            this.f8479m = i5 | (i6 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f8481o = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
