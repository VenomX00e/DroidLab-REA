package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.lang.reflect.Field;
import p080R0.AbstractC1312d;
import p092U0.AbstractC1404a;
import p113a1.AbstractC1583A;
import p138g.AbstractC2126a;
import p143h.AbstractC2135a;
import p148i.C2157a;
import p162l.AbstractC2506s0;
import p162l.AbstractC2511x;
import p162l.C2478e0;
import p162l.C2488j0;
import p162l.C2503r;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: U */
    public static final C2478e0 f5653U = new C2478e0(Float.class, "thumbPos");

    /* JADX INFO: renamed from: V */
    public static final int[] f5654V = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    public final int f5655A;

    /* JADX INFO: renamed from: B */
    public float f5656B;

    /* JADX INFO: renamed from: C */
    public float f5657C;

    /* JADX INFO: renamed from: D */
    public final VelocityTracker f5658D;

    /* JADX INFO: renamed from: E */
    public final int f5659E;

    /* JADX INFO: renamed from: F */
    public float f5660F;

    /* JADX INFO: renamed from: G */
    public int f5661G;

    /* JADX INFO: renamed from: H */
    public int f5662H;

    /* JADX INFO: renamed from: I */
    public int f5663I;

    /* JADX INFO: renamed from: J */
    public int f5664J;

    /* JADX INFO: renamed from: K */
    public int f5665K;

    /* JADX INFO: renamed from: L */
    public int f5666L;

    /* JADX INFO: renamed from: M */
    public int f5667M;

    /* JADX INFO: renamed from: N */
    public final TextPaint f5668N;

    /* JADX INFO: renamed from: O */
    public final ColorStateList f5669O;

    /* JADX INFO: renamed from: P */
    public StaticLayout f5670P;

    /* JADX INFO: renamed from: Q */
    public StaticLayout f5671Q;

    /* JADX INFO: renamed from: R */
    public final C2157a f5672R;

    /* JADX INFO: renamed from: S */
    public ObjectAnimator f5673S;

    /* JADX INFO: renamed from: T */
    public final Rect f5674T;

    /* JADX INFO: renamed from: i */
    public Drawable f5675i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f5676j;

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode f5677k;

    /* JADX INFO: renamed from: l */
    public boolean f5678l;

    /* JADX INFO: renamed from: m */
    public boolean f5679m;

    /* JADX INFO: renamed from: n */
    public Drawable f5680n;

    /* JADX INFO: renamed from: o */
    public ColorStateList f5681o;

    /* JADX INFO: renamed from: p */
    public PorterDuff.Mode f5682p;

    /* JADX INFO: renamed from: q */
    public boolean f5683q;

    /* JADX INFO: renamed from: r */
    public boolean f5684r;

    /* JADX INFO: renamed from: s */
    public int f5685s;

    /* JADX INFO: renamed from: t */
    public int f5686t;

    /* JADX INFO: renamed from: u */
    public int f5687u;

    /* JADX INFO: renamed from: v */
    public boolean f5688v;

    /* JADX INFO: renamed from: w */
    public CharSequence f5689w;

    /* JADX INFO: renamed from: x */
    public CharSequence f5690x;

    /* JADX INFO: renamed from: y */
    public boolean f5691y;

    /* JADX INFO: renamed from: z */
    public int f5692z;

    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    public SwitchCompat(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateList;
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, com.lightsourcelabs.droidlab.R.attr.switchStyle);
        this.f5676j = null;
        this.f5677k = null;
        this.f5678l = false;
        this.f5679m = false;
        this.f5681o = null;
        this.f5682p = null;
        this.f5683q = false;
        this.f5684r = false;
        this.f5658D = VelocityTracker.obtain();
        this.f5674T = new Rect();
        TextPaint textPaint = new TextPaint(1);
        this.f5668N = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        C2488j0 c2488j0M4819k = C2488j0.m4819k(context, attributeSet, AbstractC2126a.f7378r, com.lightsourcelabs.droidlab.R.attr.switchStyle);
        TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
        Drawable drawableM4825f = c2488j0M4819k.m4825f(2);
        this.f5675i = drawableM4825f;
        if (drawableM4825f != null) {
            drawableM4825f.setCallback(this);
        }
        Drawable drawableM4825f2 = c2488j0M4819k.m4825f(11);
        this.f5680n = drawableM4825f2;
        if (drawableM4825f2 != null) {
            drawableM4825f2.setCallback(this);
        }
        this.f5689w = typedArray.getText(0);
        this.f5690x = typedArray.getText(1);
        this.f5691y = typedArray.getBoolean(3, true);
        this.f5685s = typedArray.getDimensionPixelSize(8, 0);
        this.f5686t = typedArray.getDimensionPixelSize(5, 0);
        this.f5687u = typedArray.getDimensionPixelSize(6, 0);
        this.f5688v = typedArray.getBoolean(4, false);
        ColorStateList colorStateListM4823d = c2488j0M4819k.m4823d(9);
        if (colorStateListM4823d != null) {
            this.f5676j = colorStateListM4823d;
            this.f5678l = true;
        }
        PorterDuff.Mode modeM4897c = AbstractC2511x.m4897c(typedArray.getInt(10, -1), null);
        if (this.f5677k != modeM4897c) {
            this.f5677k = modeM4897c;
            this.f5679m = true;
        }
        if (this.f5678l || this.f5679m) {
            m3248a();
        }
        ColorStateList colorStateListM4823d2 = c2488j0M4819k.m4823d(12);
        if (colorStateListM4823d2 != null) {
            this.f5681o = colorStateListM4823d2;
            this.f5683q = true;
        }
        PorterDuff.Mode modeM4897c2 = AbstractC2511x.m4897c(typedArray.getInt(13, -1), null);
        if (this.f5682p != modeM4897c2) {
            this.f5682p = modeM4897c2;
            this.f5684r = true;
        }
        if (this.f5683q || this.f5684r) {
            m3249b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, AbstractC2126a.f7379s);
            if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) != 0) {
                Object obj = AbstractC2135a.f7394a;
                colorStateList = context.getColorStateList(resourceId);
                colorStateList = colorStateList == null ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            }
            if (colorStateList != null) {
                this.f5669O = colorStateList;
            } else {
                this.f5669O = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i4 = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i5 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i4 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i4 != 2) {
                typeface = i4 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i5 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i5) : Typeface.create(typeface, i5);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i6 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i5;
                textPaint.setFakeBoldText((i6 & 1) != 0);
                textPaint.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                C2157a c2157a = new C2157a();
                c2157a.f7430i = context2.getResources().getConfiguration().locale;
                this.f5672R = c2157a;
            } else {
                this.f5672R = null;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        new C2503r(this).m4852d(attributeSet, com.lightsourcelabs.droidlab.R.attr.switchStyle);
        c2488j0M4819k.m4832n();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5655A = viewConfiguration.getScaledTouchSlop();
        this.f5659E = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    private boolean getTargetCheckedState() {
        return this.f5660F > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((AbstractC2506s0.m4855a(this) ? 1.0f - this.f5660F : this.f5660F) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f5680n;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f5674T;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f5675i;
        Rect rectM4896b = drawable2 != null ? AbstractC2511x.m4896b(drawable2) : AbstractC2511x.f8702a;
        return ((((this.f5661G - this.f5663I) - rect.left) - rect.right) - rectM4896b.left) - rectM4896b.right;
    }

    /* JADX INFO: renamed from: a */
    public final void m3248a() {
        Drawable drawable = this.f5675i;
        if (drawable != null) {
            if (this.f5678l || this.f5679m) {
                Drawable drawableMutate = drawable.mutate();
                this.f5675i = drawableMutate;
                if (this.f5678l) {
                    AbstractC1404a.m2493h(drawableMutate, this.f5676j);
                }
                if (this.f5679m) {
                    AbstractC1404a.m2494i(this.f5675i, this.f5677k);
                }
                if (this.f5675i.isStateful()) {
                    this.f5675i.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3249b() {
        Drawable drawable = this.f5680n;
        if (drawable != null) {
            if (this.f5683q || this.f5684r) {
                Drawable drawableMutate = drawable.mutate();
                this.f5680n = drawableMutate;
                if (this.f5683q) {
                    AbstractC1404a.m2493h(drawableMutate, this.f5681o);
                }
                if (this.f5684r) {
                    AbstractC1404a.m2494i(this.f5680n, this.f5682p);
                }
                if (this.f5680n.isStateful()) {
                    this.f5680n.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final StaticLayout m3250c(CharSequence charSequence) {
        C2157a c2157a = this.f5672R;
        if (c2157a != null) {
            charSequence = c2157a.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = this.f5668N;
        return new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i4;
        int i5;
        int i6 = this.f5664J;
        int i7 = this.f5665K;
        int i8 = this.f5666L;
        int i9 = this.f5667M;
        int thumbOffset = getThumbOffset() + i6;
        Drawable drawable = this.f5675i;
        Rect rectM4896b = drawable != null ? AbstractC2511x.m4896b(drawable) : AbstractC2511x.f8702a;
        Drawable drawable2 = this.f5680n;
        Rect rect = this.f5674T;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i10 = rect.left;
            thumbOffset += i10;
            if (rectM4896b != null) {
                int i11 = rectM4896b.left;
                if (i11 > i10) {
                    i6 += i11 - i10;
                }
                int i12 = rectM4896b.top;
                int i13 = rect.top;
                i4 = i12 > i13 ? (i12 - i13) + i7 : i7;
                int i14 = rectM4896b.right;
                int i15 = rect.right;
                if (i14 > i15) {
                    i8 -= i14 - i15;
                }
                int i16 = rectM4896b.bottom;
                int i17 = rect.bottom;
                if (i16 > i17) {
                    i5 = i9 - (i16 - i17);
                }
                this.f5680n.setBounds(i6, i4, i8, i5);
            } else {
                i4 = i7;
            }
            i5 = i9;
            this.f5680n.setBounds(i6, i4, i8, i5);
        }
        Drawable drawable3 = this.f5675i;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i18 = thumbOffset - rect.left;
            int i19 = thumbOffset + this.f5663I + rect.right;
            this.f5675i.setBounds(i18, i7, i19, i9);
            Drawable background = getBackground();
            if (background != null) {
                AbstractC1404a.m2491f(background, i18, i7, i19, i9);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f4) {
        super.drawableHotspotChanged(f, f4);
        Drawable drawable = this.f5675i;
        if (drawable != null) {
            AbstractC1404a.m2490e(drawable, f, f4);
        }
        Drawable drawable2 = this.f5680n;
        if (drawable2 != null) {
            AbstractC1404a.m2490e(drawable2, f, f4);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5675i;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f5680n;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!AbstractC2506s0.m4855a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f5661G;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f5687u : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (AbstractC2506s0.m4855a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f5661G;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f5687u : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f5691y;
    }

    public boolean getSplitTrack() {
        return this.f5688v;
    }

    public int getSwitchMinWidth() {
        return this.f5686t;
    }

    public int getSwitchPadding() {
        return this.f5687u;
    }

    public CharSequence getTextOff() {
        return this.f5690x;
    }

    public CharSequence getTextOn() {
        return this.f5689w;
    }

    public Drawable getThumbDrawable() {
        return this.f5675i;
    }

    public int getThumbTextPadding() {
        return this.f5685s;
    }

    public ColorStateList getThumbTintList() {
        return this.f5676j;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f5677k;
    }

    public Drawable getTrackDrawable() {
        return this.f5680n;
    }

    public ColorStateList getTrackTintList() {
        return this.f5681o;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f5682p;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5675i;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5680n;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f5673S;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f5673S.end();
        this.f5673S = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i4 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5654V);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f5680n;
        Rect rect = this.f5674T;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i4 = this.f5665K;
        int i5 = this.f5667M;
        int i6 = i4 + rect.top;
        int i7 = i5 - rect.bottom;
        Drawable drawable2 = this.f5675i;
        if (drawable != null) {
            if (!this.f5688v || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM4896b = AbstractC2511x.m4896b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM4896b.left;
                rect.right -= rectM4896b.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f5670P : this.f5671Q;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.f5668N;
            ColorStateList colorStateList = this.f5669O;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i6 + i7) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        CharSequence charSequence = isChecked() ? this.f5689w : this.f5690x;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(charSequence);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        sb.append(' ');
        sb.append(charSequence);
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z4, i4, i5, i6, i7);
        int iMax2 = 0;
        if (this.f5675i != null) {
            Drawable drawable = this.f5680n;
            Rect rect = this.f5674T;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM4896b = AbstractC2511x.m4896b(this.f5675i);
            iMax = Math.max(0, rectM4896b.left - rect.left);
            iMax2 = Math.max(0, rectM4896b.right - rect.right);
        } else {
            iMax = 0;
        }
        if (AbstractC2506s0.m4855a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f5661G + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f5661G) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i8 = this.f5662H;
            int i9 = height2 - (i8 / 2);
            height = i8 + i9;
            paddingTop = i9;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f5662H + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f5662H;
        }
        this.f5664J = paddingLeft;
        this.f5665K = paddingTop;
        this.f5667M = height;
        this.f5666L = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i4, int i5) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        if (this.f5691y) {
            if (this.f5670P == null) {
                this.f5670P = m3250c(this.f5689w);
            }
            if (this.f5671Q == null) {
                this.f5671Q = m3250c(this.f5690x);
            }
        }
        Drawable drawable = this.f5675i;
        int intrinsicHeight2 = 0;
        Rect rect = this.f5674T;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f5675i.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f5675i.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f5691y) {
            iMax = (this.f5685s * 2) + Math.max(this.f5670P.getWidth(), this.f5671Q.getWidth());
        } else {
            iMax = 0;
        }
        this.f5663I = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f5680n;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f5680n.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f5675i;
        if (drawable3 != null) {
            Rect rectM4896b = AbstractC2511x.m4896b(drawable3);
            iMax2 = Math.max(iMax2, rectM4896b.left);
            iMax3 = Math.max(iMax3, rectM4896b.right);
        }
        int iMax4 = Math.max(this.f5686t, (this.f5663I * 2) + iMax2 + iMax3);
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f5661G = iMax4;
        this.f5662H = iMax5;
        super.onMeasure(i4, i5);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f5689w : this.f5690x;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f;
        VelocityTracker velocityTracker = this.f5658D;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i4 = this.f5655A;
        if (actionMasked != 0) {
            float f4 = 0.0f;
            if (actionMasked == 1) {
                if (this.f5692z == 2) {
                    this.f5692z = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    zIsChecked = isChecked();
                    if (z4) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f5659E) {
                            targetCheckedState = AbstractC2506s0.m4855a(this) ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f5692z = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i5 = this.f5692z;
                if (i5 == 1) {
                    float x4 = motionEvent.getX();
                    float y4 = motionEvent.getY();
                    float f5 = i4;
                    if (Math.abs(x4 - this.f5656B) > f5 || Math.abs(y4 - this.f5657C) > f5) {
                        this.f5692z = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f5656B = x4;
                        this.f5657C = y4;
                        return true;
                    }
                } else if (i5 == 2) {
                    float x5 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f6 = x5 - this.f5656B;
                    if (thumbScrollRange != 0) {
                        f = f6 / thumbScrollRange;
                    } else {
                        f = f6 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (AbstractC2506s0.m4855a(this)) {
                        f = -f;
                    }
                    float f7 = this.f5660F;
                    float f8 = f + f7;
                    if (f8 >= 0.0f) {
                        f4 = f8 > 1.0f ? 1.0f : f8;
                    }
                    if (f4 != f7) {
                        this.f5656B = x5;
                        setThumbPosition(f4);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f5692z == 2) {
                    this.f5692z = 0;
                    if (motionEvent.getAction() == 1) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    zIsChecked = isChecked();
                    if (z4) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f5659E) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (AbstractC2506s0.m4855a(this)) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f5692z = 0;
                velocityTracker.clear();
            }
        } else {
            float x6 = motionEvent.getX();
            float y5 = motionEvent.getY();
            if (isEnabled() && this.f5675i != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f5675i;
                Rect rect = this.f5674T;
                drawable.getPadding(rect);
                int i6 = this.f5665K - i4;
                int i7 = (this.f5664J + thumbOffset) - i4;
                int i8 = this.f5663I + i7 + rect.left + rect.right + i4;
                int i9 = this.f5667M + i4;
                if (x6 > i7 && x6 < i8 && y5 > i6 && y5 < i9) {
                    this.f5692z = 1;
                    this.f5656B = x6;
                    this.f5657C = y5;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        super.setChecked(z4);
        boolean zIsChecked = isChecked();
        if (getWindowToken() != null) {
            Field field = AbstractC1583A.f5416a;
            if (isLaidOut()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f5653U, zIsChecked ? 1.0f : 0.0f);
                this.f5673S = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                this.f5673S.setAutoCancel(true);
                this.f5673S.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f5673S;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC1312d.m2371T(callback, this));
    }

    public void setShowText(boolean z4) {
        if (this.f5691y != z4) {
            this.f5691y = z4;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z4) {
        this.f5688v = z4;
        invalidate();
    }

    public void setSwitchMinWidth(int i4) {
        this.f5686t = i4;
        requestLayout();
    }

    public void setSwitchPadding(int i4) {
        this.f5687u = i4;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f5668N;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        this.f5690x = charSequence;
        requestLayout();
    }

    public void setTextOn(CharSequence charSequence) {
        this.f5689w = charSequence;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5675i;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5675i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.f5660F = f;
        invalidate();
    }

    public void setThumbResource(int i4) {
        setThumbDrawable(AbstractC2135a.m4324a(getContext(), i4));
    }

    public void setThumbTextPadding(int i4) {
        this.f5685s = i4;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f5676j = colorStateList;
        this.f5678l = true;
        m3248a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f5677k = mode;
        this.f5679m = true;
        m3248a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5680n;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5680n = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i4) {
        setTrackDrawable(AbstractC2135a.m4324a(getContext(), i4));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f5681o = colorStateList;
        this.f5683q = true;
        m3249b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f5682p = mode;
        this.f5684r = true;
        m3249b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f5675i || drawable == this.f5680n;
    }
}
