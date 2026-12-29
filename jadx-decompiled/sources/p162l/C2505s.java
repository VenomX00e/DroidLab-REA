package p162l;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p080R0.AbstractC1312d;
import p088T0.AbstractC1373g;
import p104Y0.AbstractC1481c;
import p104Y0.C1480b;
import p106Y2.AbstractC1489d;
import p110Z2.C1522a;
import p132e1.AbstractC2037l;
import p132e1.InterfaceC2027b;
import p143h.AbstractC2135a;

/* JADX INFO: renamed from: l.s */
/* JADX INFO: loaded from: classes.dex */
public class C2505s extends TextView implements InterfaceC2027b {

    /* JADX INFO: renamed from: i */
    public final C2491l f8685i;

    /* JADX INFO: renamed from: j */
    public final C2503r f8686j;

    /* JADX INFO: renamed from: k */
    public final C1522a f8687k;

    /* JADX INFO: renamed from: l */
    public Future f8688l;

    public C2505s(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2491l c2491l = this.f8685i;
        if (c2491l != null) {
            c2491l.m4835a();
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            c2503r.m4851b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (InterfaceC2027b.f7034e) {
            return super.getAutoSizeMaxTextSize();
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            return Math.round(c2503r.f8680i.f8696e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (InterfaceC2027b.f7034e) {
            return super.getAutoSizeMinTextSize();
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            return Math.round(c2503r.f8680i.f8695d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (InterfaceC2027b.f7034e) {
            return super.getAutoSizeStepGranularity();
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            return Math.round(c2503r.f8680i.f8694c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (InterfaceC2027b.f7034e) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C2503r c2503r = this.f8686j;
        return c2503r != null ? c2503r.f8680i.f8697f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (InterfaceC2027b.f7034e) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            return c2503r.f8680i.f8692a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C2484h0 c2484h0;
        C2491l c2491l = this.f8685i;
        if (c2491l == null || (c2484h0 = c2491l.f8639e) == null) {
            return null;
        }
        return c2484h0.f8616a;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2484h0 c2484h0;
        C2491l c2491l = this.f8685i;
        if (c2491l == null || (c2484h0 = c2491l.f8639e) == null) {
            return null;
        }
        return c2484h0.f8617b;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        C2484h0 c2484h0 = this.f8686j.f8679h;
        if (c2484h0 != null) {
            return c2484h0.f8616a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        C2484h0 c2484h0 = this.f8686j.f8679h;
        if (c2484h0 != null) {
            return c2484h0.f8617b;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f8688l;
        if (future != null) {
            try {
                this.f8688l = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                AbstractC1312d.m2391w(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1522a c1522a;
        if (Build.VERSION.SDK_INT >= 28 || (c1522a = this.f8687k) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c1522a.f5313k;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) ((C2505s) c1522a.f5312j).getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public C1480b getTextMetricsParamsCompat() {
        return AbstractC1312d.m2391w(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        C2503r c2503r = this.f8686j;
        if (c2503r == null || InterfaceC2027b.f7034e) {
            return;
        }
        c2503r.f8680i.m4859a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i4, int i5) {
        Future future = this.f8688l;
        if (future != null) {
            try {
                this.f8688l = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                AbstractC1312d.m2391w(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i4, i5);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        super.onTextChanged(charSequence, i4, i5, i6);
        C2503r c2503r = this.f8686j;
        if (c2503r == null || InterfaceC2027b.f7034e) {
            return;
        }
        C2507t c2507t = c2503r.f8680i;
        if (c2507t.f8692a != 0) {
            c2507t.m4859a();
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i4, int i5, int i6, int i7) {
        if (InterfaceC2027b.f7034e) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i4, i5, i6, i7);
            return;
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            C2507t c2507t = c2503r.f8680i;
            DisplayMetrics displayMetrics = c2507t.f8701j.getResources().getDisplayMetrics();
            c2507t.m4864i(TypedValue.applyDimension(i7, i4, displayMetrics), TypedValue.applyDimension(i7, i5, displayMetrics), TypedValue.applyDimension(i7, i6, displayMetrics));
            if (c2507t.m4862g()) {
                c2507t.m4859a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i4) {
        if (InterfaceC2027b.f7034e) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i4);
            return;
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            C2507t c2507t = c2503r.f8680i;
            c2507t.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i4 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c2507t.f8701j.getResources().getDisplayMetrics();
                    for (int i5 = 0; i5 < length; i5++) {
                        iArrCopyOf[i5] = Math.round(TypedValue.applyDimension(i4, iArr[i5], displayMetrics));
                    }
                }
                c2507t.f8697f = C2507t.m4856b(iArrCopyOf);
                if (!c2507t.m4863h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c2507t.f8698g = false;
            }
            if (c2507t.m4862g()) {
                c2507t.m4859a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i4) {
        if (InterfaceC2027b.f7034e) {
            super.setAutoSizeTextTypeWithDefaults(i4);
            return;
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            C2507t c2507t = c2503r.f8680i;
            if (i4 == 0) {
                c2507t.f8692a = 0;
                c2507t.f8695d = -1.0f;
                c2507t.f8696e = -1.0f;
                c2507t.f8694c = -1.0f;
                c2507t.f8697f = new int[0];
                c2507t.f8693b = false;
                return;
            }
            if (i4 != 1) {
                c2507t.getClass();
                throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c2507t.f8701j.getResources().getDisplayMetrics();
            c2507t.m4864i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c2507t.m4862g()) {
                c2507t.m4859a();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2491l c2491l = this.f8685i;
        if (c2491l != null) {
            c2491l.f8637c = -1;
            c2491l.m4838d(null);
            c2491l.m4835a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        C2491l c2491l = this.f8685i;
        if (c2491l != null) {
            c2491l.m4837c(i4);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            c2503r.m4851b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            c2503r.m4851b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            c2503r.m4851b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            c2503r.m4851b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC1312d.m2371T(callback, this));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i4);
        } else {
            AbstractC1312d.m2367O(this, i4);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i4);
        } else {
            AbstractC1312d.m2368P(this, i4);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i4 != fontMetricsInt) {
            setLineSpacing(i4 - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(AbstractC1481c abstractC1481c) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        AbstractC1312d.m2391w(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2491l c2491l = this.f8685i;
        if (c2491l != null) {
            c2491l.m4839e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2491l c2491l = this.f8685i;
        if (c2491l != null) {
            c2491l.m4840f(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C2503r c2503r = this.f8686j;
        if (c2503r.f8679h == null) {
            c2503r.f8679h = new C2484h0();
        }
        C2484h0 c2484h0 = c2503r.f8679h;
        c2484h0.f8616a = colorStateList;
        c2484h0.f8619d = colorStateList != null;
        c2503r.f8673b = c2484h0;
        c2503r.f8674c = c2484h0;
        c2503r.f8675d = c2484h0;
        c2503r.f8676e = c2484h0;
        c2503r.f8677f = c2484h0;
        c2503r.f8678g = c2484h0;
        c2503r.m4851b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C2503r c2503r = this.f8686j;
        if (c2503r.f8679h == null) {
            c2503r.f8679h = new C2484h0();
        }
        C2484h0 c2484h0 = c2503r.f8679h;
        c2484h0.f8617b = mode;
        c2484h0.f8618c = mode != null;
        c2503r.f8673b = c2484h0;
        c2503r.f8674c = c2484h0;
        c2503r.f8675d = c2484h0;
        c2503r.f8676e = c2484h0;
        c2503r.f8677f = c2484h0;
        c2503r.f8678g = c2484h0;
        c2503r.m4851b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            c2503r.m4853e(context, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1522a c1522a;
        if (Build.VERSION.SDK_INT >= 28 || (c1522a = this.f8687k) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c1522a.f5313k = textClassifier;
        }
    }

    public void setTextFuture(Future<AbstractC1481c> future) {
        this.f8688l = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1480b c1480b) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c1480b.f5158b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i4 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i4 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i4 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i4 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i4 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i4 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i4 = 7;
            }
        }
        setTextDirection(i4);
        getPaint().set(c1480b.f5157a);
        AbstractC2037l.m4287e(this, c1480b.f5159c);
        AbstractC2037l.m4290h(this, c1480b.f5160d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i4, float f) {
        boolean z4 = InterfaceC2027b.f7034e;
        if (z4) {
            super.setTextSize(i4, f);
            return;
        }
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            C2507t c2507t = c2503r.f8680i;
            if (z4 || c2507t.f8692a != 0) {
                return;
            }
            c2507t.m4861f(f, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i4) {
        Typeface typefaceCreate;
        if (typeface == null || i4 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            AbstractC1312d abstractC1312d = AbstractC1373g.f4925a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i4);
        }
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        super.setTypeface(typeface, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2505s(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        AbstractC2482g0.m4818a(context);
        C2491l c2491l = new C2491l(this);
        this.f8685i = c2491l;
        c2491l.m4836b(attributeSet, i4);
        C2503r c2503r = new C2503r(this);
        this.f8686j = c2503r;
        c2503r.m4852d(attributeSet, i4);
        c2503r.m4851b();
        C1522a c1522a = new C1522a(16, false);
        c1522a.f5312j = this;
        this.f8687k = c1522a;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i4 != 0 ? AbstractC2135a.m4324a(context, i4) : null, i5 != 0 ? AbstractC2135a.m4324a(context, i5) : null, i6 != 0 ? AbstractC2135a.m4324a(context, i6) : null, i7 != 0 ? AbstractC2135a.m4324a(context, i7) : null);
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            c2503r.m4851b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i4 != 0 ? AbstractC2135a.m4324a(context, i4) : null, i5 != 0 ? AbstractC2135a.m4324a(context, i5) : null, i6 != 0 ? AbstractC2135a.m4324a(context, i6) : null, i7 != 0 ? AbstractC2135a.m4324a(context, i7) : null);
        C2503r c2503r = this.f8686j;
        if (c2503r != null) {
            c2503r.m4851b();
        }
    }
}
