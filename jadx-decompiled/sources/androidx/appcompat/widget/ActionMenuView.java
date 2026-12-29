package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p155j2.C2316a;
import p157k.InterfaceC2370h;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;
import p158k0.C2396o;
import p162l.AbstractC2447D;
import p162l.AbstractC2506s0;
import p162l.C2446C;
import p162l.C2475d;
import p162l.C2479f;
import p162l.C2481g;
import p162l.C2485i;
import p162l.InterfaceC2483h;
import p162l.InterfaceC2487j;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends AbstractC2447D implements InterfaceC2370h {

    /* JADX INFO: renamed from: A */
    public C2481g f5589A;

    /* JADX INFO: renamed from: B */
    public boolean f5590B;

    /* JADX INFO: renamed from: C */
    public int f5591C;

    /* JADX INFO: renamed from: D */
    public final int f5592D;

    /* JADX INFO: renamed from: E */
    public final int f5593E;

    /* JADX INFO: renamed from: F */
    public InterfaceC2487j f5594F;

    /* JADX INFO: renamed from: x */
    public MenuC2371i f5595x;

    /* JADX INFO: renamed from: y */
    public Context f5596y;

    /* JADX INFO: renamed from: z */
    public int f5597z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f5592D = (int) (56.0f * f);
        this.f5593E = (int) (f * 4.0f);
        this.f5596y = context;
        this.f5597z = 0;
    }

    /* JADX INFO: renamed from: h */
    public static C2485i m3226h() {
        C2485i c2485i = new C2485i(-2);
        c2485i.f8620c = false;
        c2485i.f8474b = 16;
        return c2485i;
    }

    /* JADX INFO: renamed from: i */
    public static C2485i m3227i(ViewGroup.LayoutParams layoutParams) {
        C2485i c2485i;
        if (layoutParams == null) {
            return m3226h();
        }
        if (layoutParams instanceof C2485i) {
            C2485i c2485i2 = (C2485i) layoutParams;
            c2485i = new C2485i(c2485i2);
            c2485i.f8620c = c2485i2.f8620c;
        } else {
            c2485i = new C2485i(layoutParams);
        }
        if (c2485i.f8474b <= 0) {
            c2485i.f8474b = 16;
        }
        return c2485i;
    }

    @Override // p157k.InterfaceC2370h
    /* JADX INFO: renamed from: a */
    public final boolean mo3218a(MenuItemC2372j menuItemC2372j) {
        return this.f5595x.m4681p(menuItemC2372j, null, 0);
    }

    @Override // p162l.AbstractC2447D, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2485i;
    }

    @Override // p162l.AbstractC2447D
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ C2446C generateDefaultLayoutParams() {
        return m3226h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // p162l.AbstractC2447D
    /* JADX INFO: renamed from: e */
    public final C2446C generateLayoutParams(AttributeSet attributeSet) {
        return new C2485i(getContext(), attributeSet);
    }

    @Override // p162l.AbstractC2447D
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ C2446C generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m3227i(layoutParams);
    }

    @Override // p162l.AbstractC2447D, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m3226h();
    }

    @Override // p162l.AbstractC2447D, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m3227i(layoutParams);
    }

    public Menu getMenu() {
        if (this.f5595x == null) {
            Context context = getContext();
            MenuC2371i menuC2371i = new MenuC2371i(context);
            this.f5595x = menuC2371i;
            menuC2371i.f8199e = new C2396o(2, this);
            C2481g c2481g = new C2481g(context);
            this.f5589A = c2481g;
            c2481g.f8607s = true;
            c2481g.f8608t = true;
            c2481g.f8601m = new C2316a(1);
            this.f5595x.m4667b(c2481g, this.f5596y);
            C2481g c2481g2 = this.f5589A;
            c2481g2.f8603o = this;
            this.f5595x = c2481g2.f8599k;
        }
        return this.f5595x;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C2481g c2481g = this.f5589A;
        C2479f c2479f = c2481g.f8604p;
        if (c2479f != null) {
            return c2479f.getDrawable();
        }
        if (c2481g.f8606r) {
            return c2481g.f8605q;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f5597z;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3231j(int i4) {
        boolean zMo3214b = false;
        if (i4 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i4 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i4);
        if (i4 < getChildCount() && (childAt instanceof InterfaceC2483h)) {
            zMo3214b = ((InterfaceC2483h) childAt).mo3214b();
        }
        return (i4 <= 0 || !(childAt2 instanceof InterfaceC2483h)) ? zMo3214b : ((InterfaceC2483h) childAt2).mo3215c() | zMo3214b;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C2481g c2481g = this.f5589A;
        if (c2481g != null) {
            c2481g.mo4650f();
            C2475d c2475d = this.f5589A.f8614z;
            if (c2475d == null || !c2475d.m4695b()) {
                return;
            }
            this.f5589A.m4816g();
            this.f5589A.m4817k();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2481g c2481g = this.f5589A;
        if (c2481g != null) {
            c2481g.m4816g();
            C2475d c2475d = c2481g.f8593A;
            if (c2475d == null || !c2475d.m4695b()) {
                return;
            }
            c2475d.f8253i.dismiss();
        }
    }

    @Override // p162l.AbstractC2447D, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int width;
        int paddingLeft;
        if (!this.f5590B) {
            super.onLayout(z4, i4, i5, i6, i7);
            return;
        }
        int childCount = getChildCount();
        int i8 = (i7 - i5) / 2;
        int dividerWidth = getDividerWidth();
        int i9 = i6 - i4;
        int paddingRight = (i9 - getPaddingRight()) - getPaddingLeft();
        boolean zM4855a = AbstractC2506s0.m4855a(this);
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C2485i c2485i = (C2485i) childAt.getLayoutParams();
                if (c2485i.f8620c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m3231j(i12)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM4855a) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c2485i).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c2485i).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i13 = i8 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i13, width, measuredHeight + i13);
                    paddingRight -= measuredWidth;
                    i10 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c2485i).leftMargin) + ((ViewGroup.MarginLayoutParams) c2485i).rightMargin;
                    m3231j(i12);
                    i11++;
                }
            }
        }
        if (childCount == 1 && i10 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i14 = (i9 / 2) - (measuredWidth2 / 2);
            int i15 = i8 - (measuredHeight2 / 2);
            childAt2.layout(i14, i15, measuredWidth2 + i14, measuredHeight2 + i15);
            return;
        }
        int i16 = i11 - (i10 ^ 1);
        int iMax = Math.max(0, i16 > 0 ? paddingRight / i16 : 0);
        if (zM4855a) {
            int width2 = getWidth() - getPaddingRight();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt3 = getChildAt(i17);
                C2485i c2485i2 = (C2485i) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c2485i2.f8620c) {
                    int i18 = width2 - ((ViewGroup.MarginLayoutParams) c2485i2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i19 = i8 - (measuredHeight3 / 2);
                    childAt3.layout(i18 - measuredWidth3, i19, i18, measuredHeight3 + i19);
                    width2 = i18 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) c2485i2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt4 = getChildAt(i20);
            C2485i c2485i3 = (C2485i) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c2485i3.f8620c) {
                int i21 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) c2485i3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i22 = i8 - (measuredHeight4 / 2);
                childAt4.layout(i21, i22, i21 + measuredWidth4, measuredHeight4 + i22);
                paddingLeft2 = measuredWidth4 + ((ViewGroup.MarginLayoutParams) c2485i3).rightMargin + iMax + i21;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // p162l.AbstractC2447D, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        ?? r11;
        int i8;
        int i9;
        MenuC2371i menuC2371i;
        boolean z4 = this.f5590B;
        boolean z5 = View.MeasureSpec.getMode(i4) == 1073741824;
        this.f5590B = z5;
        if (z4 != z5) {
            this.f5591C = 0;
        }
        int size = View.MeasureSpec.getSize(i4);
        if (this.f5590B && (menuC2371i = this.f5595x) != null && size != this.f5591C) {
            this.f5591C = size;
            menuC2371i.m4680o(true);
        }
        int childCount = getChildCount();
        if (!this.f5590B || childCount <= 0) {
            for (int i10 = 0; i10 < childCount; i10++) {
                C2485i c2485i = (C2485i) getChildAt(i10).getLayoutParams();
                ((ViewGroup.MarginLayoutParams) c2485i).rightMargin = 0;
                ((ViewGroup.MarginLayoutParams) c2485i).leftMargin = 0;
            }
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i4);
        int size3 = View.MeasureSpec.getSize(i5);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, paddingBottom, -2);
        int i11 = size2 - paddingRight;
        int i12 = this.f5592D;
        int i13 = i11 / i12;
        int i14 = i11 % i12;
        if (i13 == 0) {
            setMeasuredDimension(i11, 0);
            return;
        }
        int i15 = (i14 / i13) + i12;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i16 = 0;
        int iMax2 = 0;
        int i17 = 0;
        boolean z6 = false;
        int i18 = 0;
        long j4 = 0;
        while (true) {
            i6 = this.f5593E;
            if (i17 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i17);
            int i19 = size3;
            int i20 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i8 = i15;
            } else {
                boolean z7 = childAt instanceof ActionMenuItemView;
                i16++;
                if (z7) {
                    childAt.setPadding(i6, 0, i6, 0);
                }
                C2485i c2485i2 = (C2485i) childAt.getLayoutParams();
                c2485i2.f8625h = false;
                c2485i2.f8622e = 0;
                c2485i2.f8621d = 0;
                c2485i2.f8623f = false;
                ((ViewGroup.MarginLayoutParams) c2485i2).leftMargin = 0;
                ((ViewGroup.MarginLayoutParams) c2485i2).rightMargin = 0;
                c2485i2.f8624g = z7 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i21 = c2485i2.f8620c ? 1 : i13;
                C2485i c2485i3 = (C2485i) childAt.getLayoutParams();
                int i22 = i13;
                i8 = i15;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i20, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z7 ? (ActionMenuItemView) childAt : null;
                boolean z8 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z9 = z8;
                if (i21 <= 0 || (z8 && i21 < 2)) {
                    i9 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8 * i21, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i9 = measuredWidth / i8;
                    if (measuredWidth % i8 != 0) {
                        i9++;
                    }
                    if (z9 && i9 < 2) {
                        i9 = 2;
                    }
                }
                c2485i3.f8623f = !c2485i3.f8620c && z9;
                c2485i3.f8621d = i9;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i9 * i8, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i9);
                if (c2485i2.f8623f) {
                    i18++;
                }
                if (c2485i2.f8620c) {
                    z6 = true;
                }
                i13 = i22 - i9;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i9 == 1) {
                    j4 |= (long) (1 << i17);
                }
            }
            i17++;
            size3 = i19;
            paddingBottom = i20;
            i15 = i8;
        }
        int i23 = size3;
        int i24 = i13;
        int i25 = i15;
        boolean z10 = z6 && i16 == 2;
        int i26 = i24;
        boolean z11 = false;
        while (true) {
            if (i18 <= 0 || i26 <= 0) {
                i7 = iMax;
                break;
            }
            int i27 = Integer.MAX_VALUE;
            long j5 = 0;
            int i28 = 0;
            int i29 = 0;
            while (i29 < childCount2) {
                int i30 = iMax;
                C2485i c2485i4 = (C2485i) getChildAt(i29).getLayoutParams();
                boolean z12 = z10;
                if (c2485i4.f8623f) {
                    int i31 = c2485i4.f8621d;
                    if (i31 < i27) {
                        j5 = 1 << i29;
                        i27 = i31;
                        i28 = 1;
                    } else if (i31 == i27) {
                        j5 |= 1 << i29;
                        i28++;
                    }
                }
                i29++;
                z10 = z12;
                iMax = i30;
            }
            i7 = iMax;
            boolean z13 = z10;
            j4 |= j5;
            if (i28 > i26) {
                break;
            }
            int i32 = i27 + 1;
            int i33 = 0;
            while (i33 < childCount2) {
                View childAt2 = getChildAt(i33);
                C2485i c2485i5 = (C2485i) childAt2.getLayoutParams();
                boolean z14 = z6;
                long j6 = 1 << i33;
                if ((j5 & j6) != 0) {
                    if (z13 && c2485i5.f8624g) {
                        r11 = 1;
                        r11 = 1;
                        if (i26 == 1) {
                            childAt2.setPadding(i6 + i25, 0, i6, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c2485i5.f8621d += r11;
                    c2485i5.f8625h = r11;
                    i26--;
                } else if (c2485i5.f8621d == i32) {
                    j4 |= j6;
                }
                i33++;
                z6 = z14;
            }
            z10 = z13;
            iMax = i7;
            z11 = true;
        }
        boolean z15 = !z6 && i16 == 1;
        if (i26 > 0 && j4 != 0 && (i26 < i16 - 1 || z15 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j4);
            if (!z15) {
                if ((j4 & 1) != 0 && !((C2485i) getChildAt(0).getLayoutParams()).f8624g) {
                    fBitCount -= 0.5f;
                }
                int i34 = childCount2 - 1;
                if ((j4 & ((long) (1 << i34))) != 0 && !((C2485i) getChildAt(i34).getLayoutParams()).f8624g) {
                    fBitCount -= 0.5f;
                }
            }
            int i35 = fBitCount > 0.0f ? (int) ((i26 * i25) / fBitCount) : 0;
            boolean z16 = z11;
            for (int i36 = 0; i36 < childCount2; i36++) {
                if ((j4 & ((long) (1 << i36))) != 0) {
                    View childAt3 = getChildAt(i36);
                    C2485i c2485i6 = (C2485i) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c2485i6.f8622e = i35;
                        c2485i6.f8625h = true;
                        if (i36 == 0 && !c2485i6.f8624g) {
                            ((ViewGroup.MarginLayoutParams) c2485i6).leftMargin = (-i35) / 2;
                        }
                        z16 = true;
                    } else if (c2485i6.f8620c) {
                        c2485i6.f8622e = i35;
                        c2485i6.f8625h = true;
                        ((ViewGroup.MarginLayoutParams) c2485i6).rightMargin = (-i35) / 2;
                        z16 = true;
                    } else {
                        if (i36 != 0) {
                            ((ViewGroup.MarginLayoutParams) c2485i6).leftMargin = i35 / 2;
                        }
                        if (i36 != childCount2 - 1) {
                            ((ViewGroup.MarginLayoutParams) c2485i6).rightMargin = i35 / 2;
                        }
                    }
                }
            }
            z11 = z16;
        }
        if (z11) {
            for (int i37 = 0; i37 < childCount2; i37++) {
                View childAt4 = getChildAt(i37);
                C2485i c2485i7 = (C2485i) childAt4.getLayoutParams();
                if (c2485i7.f8625h) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c2485i7.f8621d * i25) + c2485i7.f8622e, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i11, mode != 1073741824 ? i7 : i23);
    }

    public void setExpandedActionViewsExclusive(boolean z4) {
        this.f5589A.f8612x = z4;
    }

    public void setOnMenuItemClickListener(InterfaceC2487j interfaceC2487j) {
        this.f5594F = interfaceC2487j;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C2481g c2481g = this.f5589A;
        C2479f c2479f = c2481g.f8604p;
        if (c2479f != null) {
            c2479f.setImageDrawable(drawable);
        } else {
            c2481g.f8606r = true;
            c2481g.f8605q = drawable;
        }
    }

    public void setOverflowReserved(boolean z4) {
    }

    public void setPopupTheme(int i4) {
        if (this.f5597z != i4) {
            this.f5597z = i4;
            if (i4 == 0) {
                this.f5596y = getContext();
            } else {
                this.f5596y = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setPresenter(C2481g c2481g) {
        this.f5589A = c2481g;
        c2481g.f8603o = this;
        this.f5595x = c2481g.f8599k;
    }

    @Override // p162l.AbstractC2447D, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2485i(getContext(), attributeSet);
    }
}
