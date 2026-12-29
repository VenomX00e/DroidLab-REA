package p162l;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.Field;
import p013C2.RunnableC0136w;
import p092U0.AbstractC1404a;
import p132e1.ViewOnTouchListenerC2031f;

/* JADX INFO: renamed from: l.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2513z extends ListView {

    /* JADX INFO: renamed from: i */
    public final Rect f8706i;

    /* JADX INFO: renamed from: j */
    public int f8707j;

    /* JADX INFO: renamed from: k */
    public int f8708k;

    /* JADX INFO: renamed from: l */
    public int f8709l;

    /* JADX INFO: renamed from: m */
    public int f8710m;

    /* JADX INFO: renamed from: n */
    public int f8711n;

    /* JADX INFO: renamed from: o */
    public final Field f8712o;

    /* JADX INFO: renamed from: p */
    public C2512y f8713p;

    /* JADX INFO: renamed from: q */
    public boolean f8714q;

    /* JADX INFO: renamed from: r */
    public final boolean f8715r;

    /* JADX INFO: renamed from: s */
    public boolean f8716s;

    /* JADX INFO: renamed from: t */
    public ViewOnTouchListenerC2031f f8717t;

    /* JADX INFO: renamed from: u */
    public RunnableC0136w f8718u;

    public AbstractC2513z(Context context, boolean z4) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f8706i = new Rect();
        this.f8707j = 0;
        this.f8708k = 0;
        this.f8709l = 0;
        this.f8710m = 0;
        this.f8715r = z4;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f8712o = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m4902a(int i4, int i5) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        getListPaddingLeft();
        getListPaddingRight();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i6 = 0;
        View view = null;
        for (int i7 = 0; i7 < count; i7++) {
            int itemViewType = adapter.getItemViewType(i7);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = adapter.getView(i7, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i8 = layoutParams.height;
            view.measure(i4, i8 > 0 ? View.MeasureSpec.makeMeasureSpec(i8, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i7 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i5) {
                return i5;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0143  */
    /* JADX WARN: Code duplicated, block: B:72:0x0148  */
    /* JADX WARN: Code duplicated, block: B:74:0x014c  */
    /* JADX WARN: Code duplicated, block: B:76:0x015e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0162  */
    /* JADX WARN: Code duplicated, block: B:80:0x0166  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    /* JADX INFO: renamed from: b */
    public final boolean m4903b(MotionEvent motionEvent, int i4) {
        boolean z4;
        View childAt;
        View childAt2;
        ViewOnTouchListenerC2031f viewOnTouchListenerC2031f;
        int actionMasked = motionEvent.getActionMasked();
        boolean z5 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z4 = true;
            } else if (actionMasked != 3) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 || z5) {
                this.f8716s = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f8711n - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z4) {
                if (this.f8717t == null) {
                    this.f8717t = new ViewOnTouchListenerC2031f(this);
                }
                ViewOnTouchListenerC2031f viewOnTouchListenerC2031f2 = this.f8717t;
                boolean z6 = viewOnTouchListenerC2031f2.f7051x;
                viewOnTouchListenerC2031f2.f7051x = true;
                viewOnTouchListenerC2031f2.onTouch(this, motionEvent);
            } else {
                viewOnTouchListenerC2031f = this.f8717t;
                if (viewOnTouchListenerC2031f != null) {
                    if (viewOnTouchListenerC2031f.f7051x) {
                        viewOnTouchListenerC2031f.m4276d();
                    }
                    viewOnTouchListenerC2031f.f7051x = false;
                }
            }
            return z4;
        }
        z4 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i4);
        if (iFindPointerIndex < 0) {
            z4 = false;
        } else {
            int x4 = (int) motionEvent.getX(iFindPointerIndex);
            int y4 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x4, y4);
            if (iPointToPosition == -1) {
                z5 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f = x4;
                float f4 = y4;
                this.f8716s = true;
                drawableHotspotChanged(f, f4);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i5 = this.f8711n;
                if (i5 != -1 && (childAt = getChildAt(i5 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f8711n = iPointToPosition;
                childAt3.drawableHotspotChanged(f - childAt3.getLeft(), f4 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z7 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z7) {
                    selector.setVisible(false, false);
                }
                Field field = this.f8712o;
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f8706i;
                rect.set(left, top, right, bottom);
                rect.left -= this.f8707j;
                rect.top -= this.f8708k;
                rect.right += this.f8709l;
                rect.bottom += this.f8710m;
                try {
                    boolean z8 = field.getBoolean(this);
                    if (childAt3.isEnabled() != z8) {
                        field.set(this, Boolean.valueOf(!z8));
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
                if (z7) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    AbstractC1404a.m2490e(selector, fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    AbstractC1404a.m2490e(selector2, f, f4);
                }
                C2512y c2512y = this.f8713p;
                if (c2512y != null) {
                    c2512y.f8705j = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z4 = true;
                z5 = false;
            }
        }
        if (z4) {
            this.f8716s = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f8711n - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f8716s = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f8711n - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z4) {
            if (this.f8717t == null) {
                this.f8717t = new ViewOnTouchListenerC2031f(this);
            }
            ViewOnTouchListenerC2031f viewOnTouchListenerC2031f3 = this.f8717t;
            boolean z9 = viewOnTouchListenerC2031f3.f7051x;
            viewOnTouchListenerC2031f3.f7051x = true;
            viewOnTouchListenerC2031f3.onTouch(this, motionEvent);
        } else {
            viewOnTouchListenerC2031f = this.f8717t;
            if (viewOnTouchListenerC2031f != null) {
                if (viewOnTouchListenerC2031f.f7051x) {
                    viewOnTouchListenerC2031f.m4276d();
                }
                viewOnTouchListenerC2031f.f7051x = false;
            }
        }
        return z4;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f8706i;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f8718u != null) {
            return;
        }
        super.drawableStateChanged();
        C2512y c2512y = this.f8713p;
        if (c2512y != null) {
            c2512y.f8705j = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f8716s && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f8715r || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f8715r || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f8715r || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f8715r && this.f8714q) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f8718u = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f8718u == null) {
            RunnableC0136w runnableC0136w = new RunnableC0136w(13, this);
            this.f8718u = runnableC0136w;
            post(runnableC0136w);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
            }
            Drawable selector = getSelector();
            if (selector != null && this.f8716s && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f8711n = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0136w runnableC0136w = this.f8718u;
        if (runnableC0136w != null) {
            AbstractC2513z abstractC2513z = (AbstractC2513z) runnableC0136w.f394j;
            abstractC2513z.f8718u = null;
            abstractC2513z.removeCallbacks(runnableC0136w);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z4) {
        this.f8714q = z4;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C2512y c2512y = null;
        if (drawable != null) {
            C2512y c2512y2 = new C2512y();
            Drawable drawable2 = c2512y2.f8704i;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c2512y2.f8704i = drawable;
            drawable.setCallback(c2512y2);
            c2512y2.f8705j = true;
            c2512y = c2512y2;
        }
        this.f8713p = c2512y;
        super.setSelector(c2512y);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f8707j = rect.left;
        this.f8708k = rect.top;
        this.f8709l = rect.right;
        this.f8710m = rect.bottom;
    }
}
