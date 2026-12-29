package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.OverScroller;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p018D2.C0325n;
import p068O1.C1146j;
import p113a1.AbstractC1583A;
import p113a1.AbstractC1622p;
import p113a1.InterfaceC1614h;
import p113a1.InterfaceC1615i;
import p143h.AbstractC2135a;
import p162l.AbstractC2506s0;
import p162l.C2473c;
import p162l.C2500p0;
import p162l.InterfaceC2471b;
import p162l.InterfaceC2509v;
import p162l.RunnableC2469a;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1614h, InterfaceC1615i {

    /* JADX INFO: renamed from: G */
    public static final int[] f5564G = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A */
    public OverScroller f5565A;

    /* JADX INFO: renamed from: B */
    public ViewPropertyAnimator f5566B;

    /* JADX INFO: renamed from: C */
    public final C0325n f5567C;

    /* JADX INFO: renamed from: D */
    public final RunnableC2469a f5568D;

    /* JADX INFO: renamed from: E */
    public final RunnableC2469a f5569E;

    /* JADX INFO: renamed from: F */
    public final C1146j f5570F;

    /* JADX INFO: renamed from: i */
    public int f5571i;

    /* JADX INFO: renamed from: j */
    public ContentFrameLayout f5572j;

    /* JADX INFO: renamed from: k */
    public ActionBarContainer f5573k;

    /* JADX INFO: renamed from: l */
    public InterfaceC2509v f5574l;

    /* JADX INFO: renamed from: m */
    public Drawable f5575m;

    /* JADX INFO: renamed from: n */
    public boolean f5576n;

    /* JADX INFO: renamed from: o */
    public boolean f5577o;

    /* JADX INFO: renamed from: p */
    public boolean f5578p;

    /* JADX INFO: renamed from: q */
    public boolean f5579q;

    /* JADX INFO: renamed from: r */
    public boolean f5580r;

    /* JADX INFO: renamed from: s */
    public int f5581s;

    /* JADX INFO: renamed from: t */
    public final Rect f5582t;

    /* JADX INFO: renamed from: u */
    public final Rect f5583u;

    /* JADX INFO: renamed from: v */
    public final Rect f5584v;

    /* JADX INFO: renamed from: w */
    public final Rect f5585w;

    /* JADX INFO: renamed from: x */
    public final Rect f5586x;

    /* JADX INFO: renamed from: y */
    public final Rect f5587y;

    /* JADX INFO: renamed from: z */
    public final Rect f5588z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5582t = new Rect();
        this.f5583u = new Rect();
        this.f5584v = new Rect();
        this.f5585w = new Rect();
        this.f5586x = new Rect();
        this.f5587y = new Rect();
        this.f5588z = new Rect();
        this.f5567C = new C0325n(2, this);
        this.f5568D = new RunnableC2469a(this, 0);
        this.f5569E = new RunnableC2469a(this, 1);
        m3224i(context);
        this.f5570F = new C1146j();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m3222g(View view, Rect rect, boolean z4) {
        boolean z5;
        C2473c c2473c = (C2473c) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) c2473c).leftMargin;
        int i5 = rect.left;
        if (i4 != i5) {
            ((ViewGroup.MarginLayoutParams) c2473c).leftMargin = i5;
            z5 = true;
        } else {
            z5 = false;
        }
        int i6 = ((ViewGroup.MarginLayoutParams) c2473c).topMargin;
        int i7 = rect.top;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) c2473c).topMargin = i7;
            z5 = true;
        }
        int i8 = ((ViewGroup.MarginLayoutParams) c2473c).rightMargin;
        int i9 = rect.right;
        if (i8 != i9) {
            ((ViewGroup.MarginLayoutParams) c2473c).rightMargin = i9;
            z5 = true;
        }
        if (z4) {
            int i10 = ((ViewGroup.MarginLayoutParams) c2473c).bottomMargin;
            int i11 = rect.bottom;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) c2473c).bottomMargin = i11;
                return true;
            }
        }
        return z5;
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: a */
    public final void mo3122a(View view, View view2, int i4, int i5) {
        if (i5 == 0) {
            onNestedScrollAccepted(view, view2, i4);
        }
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: b */
    public final void mo3123b(ViewGroup viewGroup, int i4, int i5, int i6, int i7, int i8) {
        if (i8 == 0) {
            onNestedScroll(viewGroup, i4, i5, i6, i7);
        }
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: c */
    public final void mo3124c(View view, int i4) {
        if (i4 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2473c;
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: d */
    public final void mo3125d(int i4, int i5, int[] iArr, int i6) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f5575m == null || this.f5576n) {
            return;
        }
        if (this.f5573k.getVisibility() == 0) {
            translationY = (int) (this.f5573k.getTranslationY() + this.f5573k.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f5575m.setBounds(0, translationY, getWidth(), this.f5575m.getIntrinsicHeight() + translationY);
        this.f5575m.draw(canvas);
    }

    @Override // p113a1.InterfaceC1615i
    /* JADX INFO: renamed from: e */
    public final void mo3127e(ViewGroup viewGroup, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        mo3123b(viewGroup, i4, i5, i6, i7, i8);
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: f */
    public final boolean mo3126f(View view, View view2, int i4, int i5) {
        return i5 == 0 && onStartNestedScroll(view, view2, i4);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        m3225j();
        Field field = AbstractC1583A.f5416a;
        getWindowSystemUiVisibility();
        boolean zM3222g = m3222g(this.f5573k, rect, false);
        Rect rect2 = this.f5585w;
        rect2.set(rect);
        Method method = AbstractC2506s0.f8689a;
        Rect rect3 = this.f5582t;
        if (method != null) {
            try {
                method.invoke(this, rect2, rect3);
            } catch (Exception e2) {
                Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
            }
        }
        Rect rect4 = this.f5586x;
        if (!rect4.equals(rect2)) {
            rect4.set(rect2);
            zM3222g = true;
        }
        Rect rect5 = this.f5583u;
        if (!rect5.equals(rect3)) {
            rect5.set(rect3);
            zM3222g = true;
        }
        if (zM3222g) {
            requestLayout();
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2473c(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2473c(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f5573k;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C1146j c1146j = this.f5570F;
        return c1146j.f4271c | c1146j.f4270b;
    }

    public CharSequence getTitle() {
        m3225j();
        return ((C2500p0) this.f5574l).f8655a.getTitle();
    }

    /* JADX INFO: renamed from: h */
    public final void m3223h() {
        removeCallbacks(this.f5568D);
        removeCallbacks(this.f5569E);
        ViewPropertyAnimator viewPropertyAnimator = this.f5566B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3224i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f5564G);
        this.f5571i = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f5575m = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f5576n = context.getApplicationInfo().targetSdkVersion < 19;
        this.f5565A = new OverScroller(context);
    }

    /* JADX INFO: renamed from: j */
    public final void m3225j() {
        InterfaceC2509v wrapper;
        if (this.f5572j == null) {
            this.f5572j = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f5573k = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC2509v) {
                wrapper = (InterfaceC2509v) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f5574l = wrapper;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m3224i(getContext());
        Field field = AbstractC1583A.f5416a;
        AbstractC1622p.m3133c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m3223h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C2473c c2473c = (C2473c) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = ((ViewGroup.MarginLayoutParams) c2473c).leftMargin + paddingLeft;
                int i10 = ((ViewGroup.MarginLayoutParams) c2473c).topMargin + paddingTop;
                childAt.layout(i9, i10, measuredWidth + i9, measuredHeight + i10);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        m3225j();
        measureChildWithMargins(this.f5573k, i4, 0, i5, 0);
        C2473c c2473c = (C2473c) this.f5573k.getLayoutParams();
        int measuredHeight = 0;
        int iMax = Math.max(0, this.f5573k.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c2473c).leftMargin + ((ViewGroup.MarginLayoutParams) c2473c).rightMargin);
        int iMax2 = Math.max(0, this.f5573k.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2473c).topMargin + ((ViewGroup.MarginLayoutParams) c2473c).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f5573k.getMeasuredState());
        Field field = AbstractC1583A.f5416a;
        boolean z4 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z4) {
            measuredHeight = this.f5571i;
            if (this.f5578p && this.f5573k.getTabContainer() != null) {
                measuredHeight += this.f5571i;
            }
        } else if (this.f5573k.getVisibility() != 8) {
            measuredHeight = this.f5573k.getMeasuredHeight();
        }
        Rect rect = this.f5582t;
        Rect rect2 = this.f5584v;
        rect2.set(rect);
        Rect rect3 = this.f5585w;
        Rect rect4 = this.f5587y;
        rect4.set(rect3);
        if (this.f5577o || z4) {
            rect4.top += measuredHeight;
            rect4.bottom = rect4.bottom;
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
        }
        m3222g(this.f5572j, rect2, true);
        Rect rect5 = this.f5588z;
        if (!rect5.equals(rect4)) {
            rect5.set(rect4);
            this.f5572j.m3233a(rect4);
        }
        measureChildWithMargins(this.f5572j, i4, 0, i5, 0);
        C2473c c2473c2 = (C2473c) this.f5572j.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f5572j.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c2473c2).leftMargin + ((ViewGroup.MarginLayoutParams) c2473c2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f5572j.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2473c2).topMargin + ((ViewGroup.MarginLayoutParams) c2473c2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f5572j.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i4, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f4, boolean z4) {
        if (!this.f5579q || !z4) {
            return false;
        }
        this.f5565A.fling(0, 0, 0, (int) f4, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f5565A.getFinalY() > this.f5573k.getHeight()) {
            m3223h();
            this.f5569E.run();
        } else {
            m3223h();
            this.f5568D.run();
        }
        this.f5580r = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        int i8 = this.f5581s + i5;
        this.f5581s = i8;
        setActionBarHideOffset(i8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        this.f5570F.f4270b = i4;
        this.f5581s = getActionBarHideOffset();
        m3223h();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        if ((i4 & 2) == 0 || this.f5573k.getVisibility() != 0) {
            return false;
        }
        return this.f5579q;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f5579q || this.f5580r) {
            return;
        }
        if (this.f5581s <= this.f5573k.getHeight()) {
            m3223h();
            postDelayed(this.f5568D, 600L);
        } else {
            m3223h();
            postDelayed(this.f5569E, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i4) {
        super.onWindowSystemUiVisibilityChanged(i4);
        m3225j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        super.onWindowVisibilityChanged(i4);
    }

    public void setActionBarHideOffset(int i4) {
        m3223h();
        this.f5573k.setTranslationY(-Math.max(0, Math.min(i4, this.f5573k.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC2471b interfaceC2471b) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z4) {
        this.f5578p = z4;
    }

    public void setHideOnContentScrollEnabled(boolean z4) {
        if (z4 != this.f5579q) {
            this.f5579q = z4;
            if (z4) {
                return;
            }
            m3223h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i4) {
        m3225j();
        C2500p0 c2500p0 = (C2500p0) this.f5574l;
        c2500p0.f8658d = i4 != 0 ? AbstractC2135a.m4324a(c2500p0.f8655a.getContext(), i4) : null;
        c2500p0.m4846c();
    }

    public void setLogo(int i4) {
        m3225j();
        C2500p0 c2500p0 = (C2500p0) this.f5574l;
        c2500p0.f8659e = i4 != 0 ? AbstractC2135a.m4324a(c2500p0.f8655a.getContext(), i4) : null;
        c2500p0.m4846c();
    }

    public void setOverlayMode(boolean z4) {
        this.f5577o = z4;
        this.f5576n = z4 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z4) {
    }

    public void setUiOptions(int i4) {
    }

    public void setWindowCallback(Window.Callback callback) {
        m3225j();
        ((C2500p0) this.f5574l).f8665k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        m3225j();
        C2500p0 c2500p0 = (C2500p0) this.f5574l;
        if (c2500p0.f8661g) {
            return;
        }
        c2500p0.f8662h = charSequence;
        if ((c2500p0.f8656b & 8) != 0) {
            c2500p0.f8655a.setTitle(charSequence);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C2473c(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m3225j();
        C2500p0 c2500p0 = (C2500p0) this.f5574l;
        c2500p0.f8658d = drawable;
        c2500p0.m4846c();
    }
}
