package p162l;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import p080R0.AbstractC1312d;
import p143h.AbstractC2135a;

/* JADX INFO: renamed from: l.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2489k extends AutoCompleteTextView {

    /* JADX INFO: renamed from: k */
    public static final int[] f8630k = {R.attr.popupBackground};

    /* JADX INFO: renamed from: i */
    public final C2491l f8631i;

    /* JADX INFO: renamed from: j */
    public final C2503r f8632j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2489k(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.lightsourcelabs.droidlab.R.attr.autoCompleteTextViewStyle);
        AbstractC2482g0.m4818a(context);
        C2488j0 c2488j0M4819k = C2488j0.m4819k(getContext(), attributeSet, f8630k, com.lightsourcelabs.droidlab.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) c2488j0M4819k.f8628c).hasValue(0)) {
            setDropDownBackgroundDrawable(c2488j0M4819k.m4825f(0));
        }
        c2488j0M4819k.m4832n();
        C2491l c2491l = new C2491l(this);
        this.f8631i = c2491l;
        c2491l.m4836b(attributeSet, com.lightsourcelabs.droidlab.R.attr.autoCompleteTextViewStyle);
        C2503r c2503r = new C2503r(this);
        this.f8632j = c2503r;
        c2503r.m4852d(attributeSet, com.lightsourcelabs.droidlab.R.attr.autoCompleteTextViewStyle);
        c2503r.m4851b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2491l c2491l = this.f8631i;
        if (c2491l != null) {
            c2491l.m4835a();
        }
        C2503r c2503r = this.f8632j;
        if (c2503r != null) {
            c2503r.m4851b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C2484h0 c2484h0;
        C2491l c2491l = this.f8631i;
        if (c2491l == null || (c2484h0 = c2491l.f8639e) == null) {
            return null;
        }
        return c2484h0.f8616a;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2484h0 c2484h0;
        C2491l c2491l = this.f8631i;
        if (c2491l == null || (c2484h0 = c2491l.f8639e) == null) {
            return null;
        }
        return c2484h0.f8617b;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2491l c2491l = this.f8631i;
        if (c2491l != null) {
            c2491l.f8637c = -1;
            c2491l.m4838d(null);
            c2491l.m4835a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        C2491l c2491l = this.f8631i;
        if (c2491l != null) {
            c2491l.m4837c(i4);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC1312d.m2371T(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i4) {
        setDropDownBackgroundDrawable(AbstractC2135a.m4324a(getContext(), i4));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2491l c2491l = this.f8631i;
        if (c2491l != null) {
            c2491l.m4839e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2491l c2491l = this.f8631i;
        if (c2491l != null) {
            c2491l.m4840f(mode);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        C2503r c2503r = this.f8632j;
        if (c2503r != null) {
            c2503r.m4853e(context, i4);
        }
    }
}
