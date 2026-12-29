package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import p068O1.C1146j;
import p106Y2.C1496k;
import p113a1.AbstractC1583A;
import p113a1.AbstractC1586D;
import p113a1.AbstractC1619m;
import p113a1.AbstractC1620n;
import p113a1.AbstractC1624r;
import p113a1.C1609c;
import p113a1.C1613g;
import p113a1.C1621o;
import p113a1.InterfaceC1615i;
import p132e1.AbstractC2029d;
import p132e1.AbstractC2033h;
import p132e1.C2032g;
import p132e1.C2035j;
import p132e1.InterfaceC2034i;
import p226y3.AbstractC3457a;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC1615i {

    /* JADX INFO: renamed from: J */
    public static final float f5858J = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: K */
    public static final C2032g f5859K = new C2032g();

    /* JADX INFO: renamed from: L */
    public static final int[] f5860L = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A */
    public final int[] f5861A;

    /* JADX INFO: renamed from: B */
    public final int[] f5862B;

    /* JADX INFO: renamed from: C */
    public int f5863C;

    /* JADX INFO: renamed from: D */
    public int f5864D;

    /* JADX INFO: renamed from: E */
    public C2035j f5865E;

    /* JADX INFO: renamed from: F */
    public final C1146j f5866F;

    /* JADX INFO: renamed from: G */
    public final C1613g f5867G;

    /* JADX INFO: renamed from: H */
    public float f5868H;

    /* JADX INFO: renamed from: I */
    public final C1609c f5869I;

    /* JADX INFO: renamed from: i */
    public final float f5870i;

    /* JADX INFO: renamed from: j */
    public long f5871j;

    /* JADX INFO: renamed from: k */
    public final Rect f5872k;

    /* JADX INFO: renamed from: l */
    public final OverScroller f5873l;

    /* JADX INFO: renamed from: m */
    public final EdgeEffect f5874m;

    /* JADX INFO: renamed from: n */
    public final EdgeEffect f5875n;

    /* JADX INFO: renamed from: o */
    public int f5876o;

    /* JADX INFO: renamed from: p */
    public boolean f5877p;

    /* JADX INFO: renamed from: q */
    public boolean f5878q;

    /* JADX INFO: renamed from: r */
    public View f5879r;

    /* JADX INFO: renamed from: s */
    public boolean f5880s;

    /* JADX INFO: renamed from: t */
    public VelocityTracker f5881t;

    /* JADX INFO: renamed from: u */
    public boolean f5882u;

    /* JADX INFO: renamed from: v */
    public boolean f5883v;

    /* JADX INFO: renamed from: w */
    public final int f5884w;

    /* JADX INFO: renamed from: x */
    public final int f5885x;

    /* JADX INFO: renamed from: y */
    public final int f5886y;

    /* JADX INFO: renamed from: z */
    public int f5887z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.lightsourcelabs.droidlab.R.attr.nestedScrollViewStyle);
        this.f5872k = new Rect();
        this.f5877p = true;
        this.f5878q = false;
        this.f5879r = null;
        this.f5880s = false;
        this.f5883v = true;
        this.f5887z = -1;
        this.f5861A = new int[2];
        this.f5862B = new int[2];
        this.f5869I = new C1609c(getContext(), new C1496k(18, this));
        int i4 = Build.VERSION.SDK_INT;
        this.f5874m = i4 >= 31 ? AbstractC2029d.m4266a(context, attributeSet) : new EdgeEffect(context);
        this.f5875n = i4 >= 31 ? AbstractC2029d.m4266a(context, attributeSet) : new EdgeEffect(context);
        this.f5870i = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f5873l = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f5884w = viewConfiguration.getScaledTouchSlop();
        this.f5885x = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5886y = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5860L, com.lightsourcelabs.droidlab.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f5866F = new C1146j();
        this.f5867G = new C1613g(this);
        setNestedScrollingEnabled(true);
        AbstractC1583A.m2996a(this, f5859K);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m3309k(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m3309k((View) parent, nestedScrollView);
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: a */
    public final void mo3122a(View view, View view2, int i4, int i5) {
        C1146j c1146j = this.f5866F;
        if (i5 == 1) {
            c1146j.f4271c = i4;
        } else {
            c1146j.f4270b = i4;
        }
        m3323u(2, i5);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: b */
    public final void mo3123b(ViewGroup viewGroup, int i4, int i5, int i6, int i7, int i8) {
        m3315m(i7, i8, null);
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: c */
    public final void mo3124c(View view, int i4) {
        C1146j c1146j = this.f5866F;
        if (i4 == 1) {
            c1146j.f4271c = 0;
        } else {
            c1146j.f4270b = 0;
        }
        m3325w(i4);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i4;
        int scrollRange;
        int overScrollMode;
        if (this.f5873l.isFinished()) {
            return;
        }
        this.f5873l.computeScrollOffset();
        int currY = this.f5873l.getCurrY();
        int i5 = currY - this.f5864D;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f5874m;
        EdgeEffect edgeEffect2 = this.f5875n;
        if (i5 <= 0 || AbstractC3457a.m6009D(edgeEffect) == 0.0f) {
            if (i5 < 0 && AbstractC3457a.m6009D(edgeEffect2) != 0.0f) {
                float f = height;
                iRound = Math.round(AbstractC3457a.m6014I(edgeEffect2, (i5 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (iRound != i5) {
                    edgeEffect2.finish();
                }
            }
            int i6 = i5;
            this.f5864D = currY;
            iArr = this.f5862B;
            iArr[1] = 0;
            this.f5867G.m3116c(0, i6, 1, iArr, null);
            i4 = i6 - iArr[1];
            scrollRange = getScrollRange();
            if (i4 != 0) {
                int scrollY = getScrollY();
                m3317o(i4, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i7 = i4 - scrollY2;
                iArr[1] = 0;
                this.f5867G.m3117d(0, scrollY2, 0, i7, this.f5861A, 1, iArr);
                i4 = i7 - iArr[1];
            }
            if (i4 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i4 < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) this.f5873l.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.f5873l.getCurrVelocity());
                    }
                }
                this.f5873l.abortAnimation();
                m3325w(1);
            }
            if (this.f5873l.isFinished()) {
                m3325w(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(AbstractC3457a.m6014I(edgeEffect, ((-i5) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i5) {
            edgeEffect.finish();
        }
        i5 -= iRound;
        int i8 = i5;
        this.f5864D = currY;
        iArr = this.f5862B;
        iArr[1] = 0;
        this.f5867G.m3116c(0, i8, 1, iArr, null);
        i4 = i8 - iArr[1];
        scrollRange = getScrollRange();
        if (i4 != 0) {
            int scrollY3 = getScrollY();
            m3317o(i4, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i9 = i4 - scrollY4;
            iArr[1] = 0;
            this.f5867G.m3117d(0, scrollY4, 0, i9, this.f5861A, 1, iArr);
            i4 = i9 - iArr[1];
        }
        if (i4 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i4 < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f5873l.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.f5873l.getCurrVelocity());
                }
            } else if (i4 < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.f5873l.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) this.f5873l.getCurrVelocity());
            }
            this.f5873l.abortAnimation();
            m3325w(1);
        }
        if (this.f5873l.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            m3325w(1);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: d */
    public final void mo3125d(int i4, int i5, int[] iArr, int i6) {
        this.f5867G.m3116c(i4, i5, i6, iArr, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM3313j;
        if (!super.dispatchKeyEvent(keyEvent)) {
            this.f5872k.setEmpty();
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                    if (keyEvent.getAction() != 0) {
                        zM3313j = false;
                    } else {
                        int keyCode = keyEvent.getKeyCode();
                        if (keyCode == 19) {
                            zM3313j = keyEvent.isAltPressed() ? m3313j(33) : m3310g(33);
                        } else if (keyCode != 20) {
                            if (keyCode == 62) {
                                m3318p(keyEvent.isShiftPressed() ? 33 : 130);
                            } else if (keyCode == 92) {
                                zM3313j = m3313j(33);
                            } else if (keyCode == 93) {
                                zM3313j = m3313j(130);
                            } else if (keyCode == 122) {
                                m3318p(33);
                            } else if (keyCode == 123) {
                                m3318p(130);
                            }
                            zM3313j = false;
                        } else {
                            zM3313j = keyEvent.isAltPressed() ? m3313j(130) : m3310g(130);
                        }
                    }
                } else if (isFocused() || keyEvent.getKeyCode() == 4) {
                    zM3313j = false;
                } else {
                    View viewFindFocus = findFocus();
                    if (viewFindFocus == this) {
                        viewFindFocus = null;
                    }
                    View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                    if (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) {
                        zM3313j = false;
                    } else {
                        zM3313j = true;
                    }
                }
            } else if (isFocused()) {
                zM3313j = false;
            } else {
                zM3313j = false;
            }
            if (!zM3313j) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f4, boolean z4) {
        return this.f5867G.m3114a(f, f4, z4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f4) {
        return this.f5867G.m3115b(f, f4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i4, int i5, int[] iArr, int[] iArr2) {
        return this.f5867G.m3116c(i4, i5, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i4, int i5, int i6, int i7, int[] iArr) {
        return this.f5867G.m3117d(i4, i5, i6, i7, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f5874m;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (AbstractC2033h.m4278a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (AbstractC2033h.m4278a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f5875n;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (AbstractC2033h.m4278a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (AbstractC2033h.m4278a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // p113a1.InterfaceC1615i
    /* JADX INFO: renamed from: e */
    public final void mo3127e(ViewGroup viewGroup, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        m3315m(i7, i8, iArr);
    }

    @Override // p113a1.InterfaceC1614h
    /* JADX INFO: renamed from: f */
    public final boolean mo3126f(View view, View view2, int i4, int i5) {
        return (i4 & 2) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3310g(int i4) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i4);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m3314l(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i4 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i4 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i4 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m3320r(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f5872k;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            m3320r(m3311h(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i4);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && !m3314l(viewFindFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C1146j c1146j = this.f5866F;
        return c1146j.f4271c | c1146j.f4270b;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f5868H == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f5868H = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f5868H;
    }

    /* JADX INFO: renamed from: h */
    public final int m3311h(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i5 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i4 - verticalFadingEdgeLength : i4;
        int i6 = rect.bottom;
        if (i6 > i5 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i5, (childAt.getBottom() + layoutParams.bottomMargin) - i4);
        }
        if (rect.top >= scrollY || i6 >= i5) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i5 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f5867G.m3119f(0);
    }

    /* JADX INFO: renamed from: i */
    public final void m3312i(int i4) {
        if (getChildCount() > 0) {
            this.f5873l.fling(getScrollX(), getScrollY(), 0, i4, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m3323u(2, 1);
            this.f5864D = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f5867G.f5468d;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3313j(int i4) {
        int childCount;
        boolean z4 = i4 == 130;
        int height = getHeight();
        Rect rect = this.f5872k;
        rect.top = 0;
        rect.bottom = height;
        if (z4 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m3319q(i4, rect.top, rect.bottom);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m3314l(View view, int i4, int i5) {
        Rect rect = this.f5872k;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i4 >= getScrollY() && rect.top - i4 <= getScrollY() + i5;
    }

    /* JADX INFO: renamed from: m */
    public final void m3315m(int i4, int i5, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i4);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f5867G.m3117d(0, scrollY2, 0, i4 - scrollY2, null, i5, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i4, int i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* JADX INFO: renamed from: n */
    public final void m3316n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5887z) {
            int i4 = actionIndex == 0 ? 1 : 0;
            this.f5876o = (int) motionEvent.getY(i4);
            this.f5887z = motionEvent.getPointerId(i4);
            VelocityTracker velocityTracker = this.f5881t;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m3317o(int i4, int i5, int i6, int i7) {
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i10 = i6 + i4;
        if (i5 <= 0 && i5 >= 0) {
            i8 = i5;
            z4 = false;
        } else {
            i8 = 0;
            z4 = true;
        }
        if (i10 <= i7) {
            if (i10 < 0) {
                i9 = 0;
            } else {
                i9 = i10;
                z5 = false;
            }
            if (z5 && !this.f5867G.m3119f(1)) {
                this.f5873l.springBack(i8, i9, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i8, i9);
            return !z4 || z5;
        }
        i9 = i7;
        z5 = true;
        if (z5) {
            this.f5873l.springBack(i8, i9, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i8, i9);
        if (z4) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5878q = false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x0120  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int i4;
        int width;
        int i5;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z4;
        int i6;
        float yVelocity;
        float f;
        long j4;
        float fSqrt;
        int i7;
        if (motionEvent.getAction() != 8 || this.f5880s) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            i4 = 9;
            axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            axisValue = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            i4 = 26;
        } else {
            axisValue = 0.0f;
            i4 = 0;
            width = 0;
        }
        if (axisValue == 0.0f) {
            return false;
        }
        m3320r(-((int) (getVerticalScrollFactorCompat() * axisValue)), width, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i4 == 0) {
            return true;
        }
        C1609c c1609c = this.f5869I;
        NestedScrollView nestedScrollView = (NestedScrollView) c1609c.f5457b.f5212j;
        int[] iArr = c1609c.f5463h;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i8 = 1;
        if (c1609c.f5461f == source && c1609c.f5462g == deviceId && c1609c.f5460e == i4) {
            z4 = false;
            i5 = 0;
        } else {
            Context context = c1609c.f5456a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            i5 = 0;
            int source2 = motionEvent.getSource();
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 34) {
                scaledMinimumFlingVelocity = AbstractC1586D.m3002b(viewConfiguration, deviceId2, i4, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device == null || device.getMotionRange(i4, source2) == null) {
                    scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                } else {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i4 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    }
                }
            }
            iArr[0] = scaledMinimumFlingVelocity;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i9 >= 34) {
                scaledMaximumFlingVelocity = AbstractC1586D.m3001a(viewConfiguration, deviceId3, i4, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                if (device2 == null || device2.getMotionRange(i4, source3) == null) {
                    scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                } else {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i4 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 == -1) {
                        scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                    } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    }
                }
            }
            iArr[1] = scaledMaximumFlingVelocity;
            c1609c.f5461f = source;
            c1609c.f5462g = deviceId;
            c1609c.f5460e = i4;
            z4 = true;
        }
        if (iArr[i5] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = c1609c.f5458c;
            if (velocityTracker == null) {
                return true;
            }
            velocityTracker.recycle();
            c1609c.f5458c = null;
            return true;
        }
        if (c1609c.f5458c == null) {
            c1609c.f5458c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = c1609c.f5458c;
        Map map = AbstractC1620n.f5472a;
        velocityTracker2.addMovement(motionEvent);
        int i10 = 20;
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            Map map2 = AbstractC1620n.f5472a;
            if (!map2.containsKey(velocityTracker2)) {
                map2.put(velocityTracker2, new C1621o());
            }
            C1621o c1621o = (C1621o) map2.get(velocityTracker2);
            long[] jArr = c1621o.f5474b;
            long eventTime = motionEvent.getEventTime();
            if (c1621o.f5476d != 0 && eventTime - jArr[c1621o.f5477e] > 40) {
                c1621o.f5476d = i5;
                c1621o.f5475c = 0.0f;
            }
            int i11 = (c1621o.f5477e + 1) % 20;
            c1621o.f5477e = i11;
            int i12 = c1621o.f5476d;
            if (i12 != 20) {
                c1621o.f5476d = i12 + 1;
            }
            c1621o.f5473a[i11] = motionEvent.getAxisValue(26);
            jArr[c1621o.f5477e] = eventTime;
        }
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        C1621o c1621o2 = (C1621o) AbstractC1620n.f5472a.get(velocityTracker2);
        if (c1621o2 != null) {
            float[] fArr = c1621o2.f5473a;
            long[] jArr2 = c1621o2.f5474b;
            int i13 = c1621o2.f5476d;
            if (i13 < 2) {
                i6 = i4;
                i7 = 1000;
                fSqrt = 0.0f;
            } else {
                int i14 = c1621o2.f5477e;
                int i15 = ((i14 + 20) - (i13 - 1)) % 20;
                long j5 = jArr2[i14];
                while (true) {
                    j4 = jArr2[i15];
                    if (j5 - j4 <= 100) {
                        break;
                    }
                    c1621o2.f5476d--;
                    i15 = (i15 + 1) % 20;
                }
                int i16 = c1621o2.f5476d;
                if (i16 < 2) {
                    i6 = i4;
                    i7 = 1000;
                    fSqrt = 0.0f;
                } else if (i16 == 2) {
                    int i17 = (i15 + 1) % 20;
                    long j6 = jArr2[i17];
                    if (j4 == j6) {
                        i6 = i4;
                        i7 = 1000;
                        fSqrt = 0.0f;
                    } else {
                        i6 = i4;
                        i7 = 1000;
                        fSqrt = fArr[i17] / (j6 - j4);
                    }
                } else {
                    float f4 = 0.0f;
                    int i18 = 0;
                    int i19 = 0;
                    while (true) {
                        if (i18 >= c1621o2.f5476d - 1) {
                            break;
                        }
                        int i20 = i18 + i15;
                        long j7 = jArr2[i20 % 20];
                        int i21 = (i20 + 1) % i10;
                        if (jArr2[i21] != j7) {
                            i19++;
                            float fSqrt2 = (f4 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f4) * 2.0f));
                            float f5 = fArr[i21] / (jArr2[i21] - j7);
                            float fAbs = (Math.abs(f5) * (f5 - fSqrt2)) + f4;
                            if (i19 == i8) {
                                fAbs *= 0.5f;
                            }
                            f4 = fAbs;
                        }
                        i18++;
                        i4 = i4;
                        i10 = 20;
                        i8 = 1;
                    }
                    i6 = i4;
                    fSqrt = ((float) Math.sqrt(Math.abs(f4) * 2.0f)) * (f4 < 0.0f ? -1.0f : 1.0f);
                    i7 = 1000;
                }
            }
            float f6 = fSqrt * i7;
            c1621o2.f5475c = f6;
            if (f6 < (-Math.abs((float) r3))) {
                c1621o2.f5475c = -Math.abs(Float.MAX_VALUE);
            } else if (c1621o2.f5475c > Math.abs((float) r3)) {
                c1621o2.f5475c = Math.abs((float) r3);
            }
        } else {
            i6 = i4;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            yVelocity = AbstractC1619m.m3128a(velocityTracker2, i6);
        } else {
            int i22 = i6;
            if (i22 == 0) {
                yVelocity = velocityTracker2.getXVelocity();
            } else if (i22 == 1) {
                yVelocity = velocityTracker2.getYVelocity();
            } else {
                C1621o c1621o3 = (C1621o) AbstractC1620n.f5472a.get(velocityTracker2);
                yVelocity = (c1621o3 == null || i22 != 26) ? 0.0f : c1621o3.f5475c;
            }
        }
        float f7 = yVelocity * (-nestedScrollView.getVerticalScrollFactorCompat());
        float fSignum = Math.signum(f7);
        if (z4 || (fSignum != Math.signum(c1609c.f5459d) && fSignum != 0.0f)) {
            nestedScrollView.f5873l.abortAnimation();
        }
        if (Math.abs(f7) < iArr[0]) {
            return true;
        }
        int i23 = iArr[1];
        float fMax = Math.max(-i23, Math.min(f7, i23));
        if (fMax == 0.0f) {
            f = 0.0f;
        } else {
            nestedScrollView.f5873l.abortAnimation();
            nestedScrollView.m3312i((int) fMax);
            f = fMax;
        }
        c1609c.f5459d = f;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z4 = true;
        if (action == 2 && this.f5880s) {
            return true;
        }
        int i4 = action & 255;
        if (i4 == 0) {
            int y4 = (int) motionEvent.getY();
            int x4 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y4 < childAt.getTop() - scrollY || y4 >= childAt.getBottom() - scrollY || x4 < childAt.getLeft() || x4 >= childAt.getRight()) {
                    if (!m3324v(motionEvent) && this.f5873l.isFinished()) {
                        z4 = false;
                    }
                    this.f5880s = z4;
                    velocityTracker = this.f5881t;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f5881t = null;
                    }
                } else {
                    this.f5876o = y4;
                    this.f5887z = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f5881t;
                    if (velocityTracker3 == null) {
                        this.f5881t = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f5881t.addMovement(motionEvent);
                    this.f5873l.computeScrollOffset();
                    if (!m3324v(motionEvent) && this.f5873l.isFinished()) {
                        z4 = false;
                    }
                    this.f5880s = z4;
                    m3323u(2, 0);
                }
            } else {
                if (!m3324v(motionEvent)) {
                    z4 = false;
                }
                this.f5880s = z4;
                velocityTracker = this.f5881t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f5881t = null;
                }
            }
        } else if (i4 == 1) {
            this.f5880s = false;
            this.f5887z = -1;
            velocityTracker2 = this.f5881t;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f5881t = null;
            }
            if (this.f5873l.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m3325w(0);
        } else if (i4 == 2) {
            int i5 = this.f5887z;
            if (i5 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i5);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i5 + " in onInterceptTouchEvent");
                } else {
                    int y5 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y5 - this.f5876o) > this.f5884w && (2 & getNestedScrollAxes()) == 0) {
                        this.f5880s = true;
                        this.f5876o = y5;
                        if (this.f5881t == null) {
                            this.f5881t = VelocityTracker.obtain();
                        }
                        this.f5881t.addMovement(motionEvent);
                        this.f5863C = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i4 == 3) {
            this.f5880s = false;
            this.f5887z = -1;
            velocityTracker2 = this.f5881t;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f5881t = null;
            }
            if (this.f5873l.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m3325w(0);
        } else if (i4 == 6) {
            m3316n(motionEvent);
        }
        return this.f5880s;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int measuredHeight;
        super.onLayout(z4, i4, i5, i6, i7);
        int i8 = 0;
        this.f5877p = false;
        View view = this.f5879r;
        if (view != null && m3309k(view, this)) {
            View view2 = this.f5879r;
            Rect rect = this.f5872k;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM3311h = m3311h(rect);
            if (iM3311h != 0) {
                scrollBy(0, iM3311h);
            }
        }
        this.f5879r = null;
        if (!this.f5878q) {
            if (this.f5865E != null) {
                scrollTo(getScrollX(), this.f5865E.f7053i);
                this.f5865E = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i7 - i5) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i8 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i8 != scrollY) {
                scrollTo(getScrollX(), i8);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f5878q = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        if (this.f5882u && View.MeasureSpec.getMode(i5) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f4, boolean z4) {
        if (z4) {
            return false;
        }
        dispatchNestedFling(0.0f, f4, true);
        m3312i((int) f4);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f4) {
        return this.f5867G.m3115b(f, f4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
        this.f5867G.m3116c(i4, i5, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        m3315m(i7, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        mo3122a(view, view2, i4, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i4, int i5, boolean z4, boolean z5) {
        super.scrollTo(i4, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i4, Rect rect) {
        if (i4 == 2) {
            i4 = 130;
        } else if (i4 == 1) {
            i4 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i4) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i4);
        if (viewFindNextFocus != null && m3314l(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i4, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2035j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2035j c2035j = (C2035j) parcelable;
        super.onRestoreInstanceState(c2035j.getSuperState());
        this.f5865E = c2035j;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C2035j c2035j = new C2035j(super.onSaveInstanceState());
        c2035j.f7053i = getScrollY();
        return c2035j;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i4, int i5, int i6, int i7) {
        super.onScrollChanged(i4, i5, i6, i7);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m3314l(viewFindFocus, 0, i7)) {
            return;
        }
        Rect rect = this.f5872k;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iM3311h = m3311h(rect);
        if (iM3311h != 0) {
            if (this.f5883v) {
                m3322t(0, iM3311h, false);
            } else {
                scrollBy(0, iM3311h);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        return mo3126f(view, view2, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo3124c(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:63:0x0147  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float fM6014I;
        int iRound;
        int i4;
        ViewParent parent2;
        if (this.f5881t == null) {
            this.f5881t = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5863C = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f5863C);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f5874m;
            EdgeEffect edgeEffect2 = this.f5875n;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f5881t;
                velocityTracker.computeCurrentVelocity(1000, this.f5886y);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f5887z);
                if (Math.abs(yVelocity) >= this.f5885x) {
                    if (AbstractC3457a.m6009D(edgeEffect) != 0.0f) {
                        if (m3321s(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            m3312i(-yVelocity);
                        }
                    } else if (AbstractC3457a.m6009D(edgeEffect2) != 0.0f) {
                        int i5 = -yVelocity;
                        if (m3321s(edgeEffect2, i5)) {
                            edgeEffect2.onAbsorb(i5);
                        } else {
                            m3312i(i5);
                        }
                    } else {
                        int i6 = -yVelocity;
                        float f4 = i6;
                        if (!this.f5867G.m3115b(0.0f, f4)) {
                            dispatchNestedFling(0.0f, f4, true);
                            m3312i(i6);
                        }
                    }
                } else if (this.f5873l.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f5887z = -1;
                this.f5880s = false;
                VelocityTracker velocityTracker2 = this.f5881t;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f5881t = null;
                }
                m3325w(0);
                this.f5874m.onRelease();
                this.f5875n.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f5887z);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f5887z + " in onTouchEvent");
                } else {
                    int y4 = (int) motionEvent.getY(iFindPointerIndex);
                    int i7 = this.f5876o - y4;
                    float x4 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i7 / getHeight();
                    if (AbstractC3457a.m6009D(edgeEffect) != 0.0f) {
                        fM6014I = -AbstractC3457a.m6014I(edgeEffect, -height, x4);
                        if (AbstractC3457a.m6009D(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else if (AbstractC3457a.m6009D(edgeEffect2) != 0.0f) {
                        fM6014I = AbstractC3457a.m6014I(edgeEffect2, height, 1.0f - x4);
                        if (AbstractC3457a.m6009D(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i4 = i7 - iRound;
                        if (!this.f5880s && Math.abs(i4) > this.f5884w) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f5880s = true;
                            if (i4 > 0) {
                                i4 -= this.f5884w;
                            } else {
                                i4 += this.f5884w;
                            }
                        }
                        if (this.f5880s) {
                            int iM3320r = m3320r(i4, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.f5876o = y4 - iM3320r;
                            this.f5863C += iM3320r;
                        }
                    }
                    f = fM6014I;
                    iRound = Math.round(f * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i4 = i7 - iRound;
                    if (!this.f5880s) {
                        parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f5880s = true;
                        if (i4 > 0) {
                            i4 -= this.f5884w;
                        } else {
                            i4 += this.f5884w;
                        }
                    }
                    if (this.f5880s) {
                        int iM3320r2 = m3320r(i4, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f5876o = y4 - iM3320r2;
                        this.f5863C += iM3320r2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f5880s && getChildCount() > 0) {
                    if (this.f5873l.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.f5887z = -1;
                this.f5880s = false;
                VelocityTracker velocityTracker3 = this.f5881t;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f5881t = null;
                }
                m3325w(0);
                this.f5874m.onRelease();
                this.f5875n.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f5876o = (int) motionEvent.getY(actionIndex);
                this.f5887z = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m3316n(motionEvent);
                this.f5876o = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f5887z));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f5880s && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f5873l.isFinished()) {
                this.f5873l.abortAnimation();
                m3325w(1);
            }
            int y5 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f5876o = y5;
            this.f5887z = pointerId;
            m3323u(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f5881t;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m3318p(int i4) {
        boolean z4 = i4 == 130;
        int height = getHeight();
        Rect rect = this.f5872k;
        if (z4) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i5 = rect.top;
        int i6 = height + i5;
        rect.bottom = i6;
        m3319q(i4, i5, i6);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX INFO: renamed from: q */
    public final boolean m3319q(int i4, int i5, int i6) {
        boolean z4;
        int height = getHeight();
        int scrollY = getScrollY();
        int i7 = height + scrollY;
        boolean z5 = i4 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z6 = false;
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = focusables.get(i8);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i5 < bottom && top < i6) {
                boolean z7 = i5 < top && bottom < i6;
                if (view == null) {
                    view = view2;
                    z6 = z7;
                } else {
                    boolean z8 = (z5 && top < view.getTop()) || (!z5 && bottom > view.getBottom());
                    if (z6) {
                        if (z7 && z8) {
                            view = view2;
                        }
                    } else if (z7) {
                        view = view2;
                        z6 = true;
                    } else if (z8) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i5 < scrollY || i6 > i7) {
            m3320r(z5 ? i5 - scrollY : i6 - i7, 0, 1, true);
            z4 = true;
        } else {
            z4 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i4);
        }
        return z4;
    }

    /* JADX INFO: renamed from: r */
    public final int m3320r(int i4, int i5, int i6, boolean z4) {
        int i7;
        int i8;
        boolean z5;
        VelocityTracker velocityTracker;
        if (i6 == 1) {
            m3323u(2, i6);
        }
        boolean zM3116c = this.f5867G.m3116c(0, i4, i6, this.f5862B, this.f5861A);
        int[] iArr = this.f5861A;
        int[] iArr2 = this.f5862B;
        if (zM3116c) {
            i7 = i4 - iArr2[1];
            i8 = iArr[1];
        } else {
            i7 = i4;
            i8 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z6 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z4;
        boolean z7 = m3317o(i7, 0, scrollY, scrollRange) && !this.f5867G.m3119f(i6);
        int scrollY2 = getScrollY() - scrollY;
        iArr2[1] = 0;
        this.f5867G.m3117d(0, scrollY2, 0, i7 - scrollY2, this.f5861A, i6, iArr2);
        int i9 = i8 + iArr[1];
        int i10 = i7 - iArr2[1];
        int i11 = scrollY + i10;
        EdgeEffect edgeEffect = this.f5875n;
        EdgeEffect edgeEffect2 = this.f5874m;
        if (i11 < 0) {
            if (z6) {
                AbstractC3457a.m6014I(edgeEffect2, (-i10) / getHeight(), i5 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i11 > scrollRange && z6) {
            AbstractC3457a.m6014I(edgeEffect, i10 / getHeight(), 1.0f - (i5 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z5 = z7;
        } else {
            postInvalidateOnAnimation();
            z5 = false;
        }
        if (z5 && i6 == 0 && (velocityTracker = this.f5881t) != null) {
            velocityTracker.clear();
        }
        if (i6 == 1) {
            m3325w(i6);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i9;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f5877p) {
            this.f5879r = view2;
        } else {
            Rect rect = this.f5872k;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM3311h = m3311h(rect);
            if (iM3311h != 0) {
                scrollBy(0, iM3311h);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iM3311h = m3311h(rect);
        boolean z5 = iM3311h != 0;
        if (z5) {
            if (z4) {
                scrollBy(0, iM3311h);
                return z5;
            }
            m3322t(0, iM3311h, false);
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        VelocityTracker velocityTracker;
        if (z4 && (velocityTracker = this.f5881t) != null) {
            velocityTracker.recycle();
            this.f5881t = null;
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f5877p = true;
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m3321s(EdgeEffect edgeEffect, int i4) {
        if (i4 > 0) {
            return true;
        }
        float fM6009D = AbstractC3457a.m6009D(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i4) * 0.35f;
        float f = this.f5870i * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d3 = f5858J;
        return ((float) (Math.exp((d3 / (d3 - 1.0d)) * dLog) * ((double) f))) < fM6009D;
    }

    @Override // android.view.View
    public final void scrollTo(int i4, int i5) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i4 < 0) {
                i4 = 0;
            } else if (width + i4 > width2) {
                i4 = width2 - width;
            }
            if (height >= height2 || i5 < 0) {
                i5 = 0;
            } else if (height + i5 > height2) {
                i5 = height2 - height;
            }
            if (i4 == getScrollX() && i5 == getScrollY()) {
                return;
            }
            super.scrollTo(i4, i5);
        }
    }

    public void setFillViewport(boolean z4) {
        if (z4 != this.f5882u) {
            this.f5882u = z4;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        C1613g c1613g = this.f5867G;
        if (c1613g.f5468d) {
            ViewGroup viewGroup = c1613g.f5467c;
            Field field = AbstractC1583A.f5416a;
            AbstractC1624r.m3159z(viewGroup);
        }
        c1613g.f5468d = z4;
    }

    public void setOnScrollChangeListener(InterfaceC2034i interfaceC2034i) {
    }

    public void setSmoothScrollingEnabled(boolean z4) {
        this.f5883v = z4;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i4) {
        return this.f5867G.m3120g(i4, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        m3325w(0);
    }

    /* JADX INFO: renamed from: t */
    public final void m3322t(int i4, int i5, boolean z4) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f5871j > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i5 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.f5873l.startScroll(getScrollX(), scrollY, 0, iMax, 250);
            if (z4) {
                m3323u(2, 1);
            } else {
                m3325w(1);
            }
            this.f5864D = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f5873l.isFinished()) {
                this.f5873l.abortAnimation();
                m3325w(1);
            }
            scrollBy(i4, i5);
        }
        this.f5871j = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: u */
    public final void m3323u(int i4, int i5) {
        this.f5867G.m3120g(2, i5);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m3324v(MotionEvent motionEvent) {
        boolean z4;
        EdgeEffect edgeEffect = this.f5874m;
        if (AbstractC3457a.m6009D(edgeEffect) != 0.0f) {
            AbstractC3457a.m6014I(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z4 = true;
        } else {
            z4 = false;
        }
        EdgeEffect edgeEffect2 = this.f5875n;
        if (AbstractC3457a.m6009D(edgeEffect2) == 0.0f) {
            return z4;
        }
        AbstractC3457a.m6014I(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m3325w(int i4) {
        this.f5867G.m3121h(i4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        if (getChildCount() <= 0) {
            super.addView(view, i4);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i4, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
