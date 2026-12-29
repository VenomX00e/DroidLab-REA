package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.Field;
import p018D2.C0184G2;
import p113a1.AbstractC1583A;
import p138g.AbstractC2126a;
import p162l.AbstractC2459P;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public boolean f5543i;

    /* JADX INFO: renamed from: j */
    public View f5544j;

    /* JADX INFO: renamed from: k */
    public View f5545k;

    /* JADX INFO: renamed from: l */
    public Drawable f5546l;

    /* JADX INFO: renamed from: m */
    public Drawable f5547m;

    /* JADX INFO: renamed from: n */
    public Drawable f5548n;

    /* JADX INFO: renamed from: o */
    public final boolean f5549o;

    /* JADX INFO: renamed from: p */
    public boolean f5550p;

    /* JADX INFO: renamed from: q */
    public final int f5551q;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0184G2 c0184g2 = new C0184G2(this);
        Field field = AbstractC1583A.f5416a;
        setBackground(c0184g2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2126a.f7361a);
        boolean z4 = false;
        this.f5546l = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f5547m = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f5551q = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f5549o = true;
            this.f5548n = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f5549o ? !(this.f5546l != null || this.f5547m != null) : this.f5548n == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5546l;
        if (drawable != null && drawable.isStateful()) {
            this.f5546l.setState(getDrawableState());
        }
        Drawable drawable2 = this.f5547m;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f5547m.setState(getDrawableState());
        }
        Drawable drawable3 = this.f5548n;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f5548n.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5546l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5547m;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f5548n;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f5544j = findViewById(R.id.action_bar);
        this.f5545k = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f5543i || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        boolean z5 = true;
        if (this.f5549o) {
            Drawable drawable = this.f5548n;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z5 = false;
            }
        } else {
            if (this.f5546l == null) {
                z5 = false;
            } else if (this.f5544j.getVisibility() == 0) {
                this.f5546l.setBounds(this.f5544j.getLeft(), this.f5544j.getTop(), this.f5544j.getRight(), this.f5544j.getBottom());
            } else {
                View view = this.f5545k;
                if (view == null || view.getVisibility() != 0) {
                    this.f5546l.setBounds(0, 0, 0, 0);
                } else {
                    this.f5546l.setBounds(this.f5545k.getLeft(), this.f5545k.getTop(), this.f5545k.getRight(), this.f5545k.getBottom());
                }
            }
            this.f5550p = false;
        }
        if (z5) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        if (this.f5544j == null && View.MeasureSpec.getMode(i5) == Integer.MIN_VALUE && (i6 = this.f5551q) >= 0) {
            i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i6, View.MeasureSpec.getSize(i5)), Integer.MIN_VALUE);
        }
        super.onMeasure(i4, i5);
        if (this.f5544j == null) {
            return;
        }
        View.MeasureSpec.getMode(i5);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f5546l;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5546l);
        }
        this.f5546l = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f5544j;
            if (view != null) {
                this.f5546l.setBounds(view.getLeft(), this.f5544j.getTop(), this.f5544j.getRight(), this.f5544j.getBottom());
            }
        }
        boolean z4 = false;
        if (!this.f5549o ? !(this.f5546l != null || this.f5547m != null) : this.f5548n == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f5548n;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f5548n);
        }
        this.f5548n = drawable;
        boolean z4 = this.f5549o;
        boolean z5 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z4 && (drawable2 = this.f5548n) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z4 ? !(this.f5546l != null || this.f5547m != null) : this.f5548n == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f5547m;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5547m);
        }
        this.f5547m = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f5550p && this.f5547m != null) {
                throw null;
            }
        }
        boolean z4 = false;
        if (!this.f5549o ? !(this.f5546l != null || this.f5547m != null) : this.f5548n == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(AbstractC2459P abstractC2459P) {
    }

    public void setTransitioning(boolean z4) {
        this.f5543i = z4;
        setDescendantFocusability(z4 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z4 = i4 == 0;
        Drawable drawable = this.f5546l;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
        Drawable drawable2 = this.f5547m;
        if (drawable2 != null) {
            drawable2.setVisible(z4, false);
        }
        Drawable drawable3 = this.f5548n;
        if (drawable3 != null) {
            drawable3.setVisible(z4, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5546l;
        boolean z4 = this.f5549o;
        if (drawable == drawable2 && !z4) {
            return true;
        }
        if (drawable == this.f5547m && this.f5550p) {
            return true;
        }
        return (drawable == this.f5548n && z4) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i4) {
        if (i4 != 0) {
            return super.startActionModeForChild(view, callback, i4);
        }
        return null;
    }
}
