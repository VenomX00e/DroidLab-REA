package p162l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import p080R0.AbstractC1312d;
import p132e1.AbstractC2037l;
import p132e1.InterfaceC2027b;
import p138g.AbstractC2126a;
import p143h.AbstractC2135a;

/* JADX INFO: renamed from: l.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2503r {

    /* JADX INFO: renamed from: a */
    public final TextView f8672a;

    /* JADX INFO: renamed from: b */
    public C2484h0 f8673b;

    /* JADX INFO: renamed from: c */
    public C2484h0 f8674c;

    /* JADX INFO: renamed from: d */
    public C2484h0 f8675d;

    /* JADX INFO: renamed from: e */
    public C2484h0 f8676e;

    /* JADX INFO: renamed from: f */
    public C2484h0 f8677f;

    /* JADX INFO: renamed from: g */
    public C2484h0 f8678g;

    /* JADX INFO: renamed from: h */
    public C2484h0 f8679h;

    /* JADX INFO: renamed from: i */
    public final C2507t f8680i;

    /* JADX INFO: renamed from: j */
    public int f8681j = 0;

    /* JADX INFO: renamed from: k */
    public int f8682k = -1;

    /* JADX INFO: renamed from: l */
    public Typeface f8683l;

    /* JADX INFO: renamed from: m */
    public boolean f8684m;

    public C2503r(TextView textView) {
        this.f8672a = textView;
        this.f8680i = new C2507t(textView);
    }

    /* JADX INFO: renamed from: c */
    public static C2484h0 m4849c(Context context, C2493m c2493m, int i4) {
        ColorStateList colorStateListM4805f;
        synchronized (c2493m) {
            colorStateListM4805f = c2493m.f8646a.m4805f(context, i4);
        }
        if (colorStateListM4805f == null) {
            return null;
        }
        C2484h0 c2484h0 = new C2484h0();
        c2484h0.f8619d = true;
        c2484h0.f8616a = colorStateListM4805f;
        return c2484h0;
    }

    /* JADX INFO: renamed from: a */
    public final void m4850a(Drawable drawable, C2484h0 c2484h0) {
        if (drawable == null || c2484h0 == null) {
            return;
        }
        C2493m.m4842c(drawable, c2484h0, this.f8672a.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public final void m4851b() {
        C2484h0 c2484h0 = this.f8673b;
        TextView textView = this.f8672a;
        if (c2484h0 != null || this.f8674c != null || this.f8675d != null || this.f8676e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m4850a(compoundDrawables[0], this.f8673b);
            m4850a(compoundDrawables[1], this.f8674c);
            m4850a(compoundDrawables[2], this.f8675d);
            m4850a(compoundDrawables[3], this.f8676e);
        }
        if (this.f8677f == null && this.f8678g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m4850a(compoundDrawablesRelative[0], this.f8677f);
        m4850a(compoundDrawablesRelative[2], this.f8678g);
    }

    /* JADX WARN: Code duplicated, block: B:218:0x033f  */
    /* JADX INFO: renamed from: d */
    public final void m4852d(AttributeSet attributeSet, int i4) {
        C2493m c2493m;
        boolean z4;
        boolean z5;
        String string;
        String string2;
        ColorStateList colorStateList;
        int resourceId;
        int i5;
        int resourceId2;
        int[] iArr = AbstractC2126a.f7367g;
        int[] iArr2 = AbstractC2126a.f7379s;
        C2507t c2507t = this.f8680i;
        TextView textView = this.f8672a;
        Context context = textView.getContext();
        PorterDuff.Mode mode = C2493m.f8644b;
        synchronized (C2493m.class) {
            try {
                if (C2493m.f8645c == null) {
                    C2493m.m4841b();
                }
                c2493m = C2493m.f8645c;
            } catch (Throwable th) {
                throw th;
            }
        }
        C2488j0 c2488j0M4819k = C2488j0.m4819k(context, attributeSet, AbstractC2126a.f7366f, i4);
        TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f8673b = m4849c(context, c2493m, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f8674c = m4849c(context, c2493m, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f8675d = m4849c(context, c2493m, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f8676e = m4849c(context, c2493m, typedArray.getResourceId(2, 0));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (typedArray.hasValue(5)) {
            this.f8677f = m4849c(context, c2493m, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f8678g = m4849c(context, c2493m, typedArray.getResourceId(6, 0));
        }
        c2488j0M4819k.m4832n();
        boolean z6 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C2488j0 c2488j0 = new C2488j0(context, typedArrayObtainStyledAttributes);
            if (z6 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z4 = false;
                z5 = false;
            } else {
                z5 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z4 = true;
            }
            m4854f(context, c2488j0);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            c2488j0.m4832n();
        } else {
            z4 = false;
            z5 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i4, 0);
        C2488j0 c2488j1 = new C2488j0(context, typedArrayObtainStyledAttributes2);
        if (!z6 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z5 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z4 = true;
        }
        boolean z7 = z5;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i6 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m4854f(context, c2488j1);
        c2488j1.m4832n();
        if (!z6 && z4) {
            this.f8672a.setAllCaps(z7);
        }
        Typeface typeface = this.f8683l;
        if (typeface != null) {
            if (this.f8682k == -1) {
                textView.setTypeface(typeface, this.f8681j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            textView.setFontVariationSettings(string);
        }
        if (string2 != null) {
            textView.setTextLocales(LocaleList.forLanguageTags(string2));
        }
        Context context2 = c2507t.f8701j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, i4, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c2507t.f8692a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr3 = new int[length];
            if (length > 0) {
                for (int i7 = 0; i7 < length; i7++) {
                    iArr3[i7] = typedArrayObtainTypedArray.getDimensionPixelSize(i7, -1);
                }
                c2507t.f8697f = C2507t.m4856b(iArr3);
                c2507t.m4863h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (c2507t.f8692a == 1) {
            if (!c2507t.f8698g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == r12) {
                    i5 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i5 = 2;
                }
                if (dimension3 == r12) {
                    dimension3 = TypedValue.applyDimension(i5, 112.0f, displayMetrics);
                }
                if (dimension == -1082130432) {
                    dimension = 1.0f;
                }
                c2507t.m4864i(dimension2, dimension3, dimension);
            }
            c2507t.m4862g();
        }
        if (InterfaceC2027b.f7034e && c2507t.f8692a != 0) {
            int[] iArr4 = c2507t.f8697f;
            if (iArr4.length > 0) {
                if (textView.getAutoSizeStepGranularity() != r12) {
                    textView.setAutoSizeTextTypeUniformWithConfiguration(Math.round(c2507t.f8695d), Math.round(c2507t.f8696e), Math.round(c2507t.f8694c), 0);
                } else {
                    textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr4, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableM4843a = resourceId4 != -1 ? c2493m.m4843a(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableM4843a2 = resourceId5 != -1 ? c2493m.m4843a(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableM4843a3 = resourceId6 != -1 ? c2493m.m4843a(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableM4843a4 = resourceId7 != -1 ? c2493m.m4843a(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableM4843a5 = resourceId8 != -1 ? c2493m.m4843a(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableM4843a6 = resourceId9 != -1 ? c2493m.m4843a(context, resourceId9) : null;
        if (drawableM4843a5 != null || drawableM4843a6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableM4843a5 == null) {
                drawableM4843a5 = compoundDrawablesRelative[0];
            }
            if (drawableM4843a2 == null) {
                drawableM4843a2 = compoundDrawablesRelative[1];
            }
            if (drawableM4843a6 == null) {
                drawableM4843a6 = compoundDrawablesRelative[2];
            }
            if (drawableM4843a4 == null) {
                drawableM4843a4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableM4843a5, drawableM4843a2, drawableM4843a6, drawableM4843a4);
        } else if (drawableM4843a != null || drawableM4843a2 != null || drawableM4843a3 != null || drawableM4843a4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableM4843a == null) {
                    drawableM4843a = compoundDrawables[0];
                }
                if (drawableM4843a2 == null) {
                    drawableM4843a2 = compoundDrawables[1];
                }
                if (drawableM4843a3 == null) {
                    drawableM4843a3 = compoundDrawables[2];
                }
                if (drawableM4843a4 == null) {
                    drawableM4843a4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableM4843a, drawableM4843a2, drawableM4843a3, drawableM4843a4);
            } else {
                if (drawableM4843a2 == null) {
                    drawableM4843a2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable2 = compoundDrawablesRelative2[2];
                if (drawableM4843a4 == null) {
                    drawableM4843a4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableM4843a2, drawable2, drawableM4843a4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            } else {
                Object obj = AbstractC2135a.f7394a;
                colorStateList = context.getColorStateList(resourceId);
                if (colorStateList == null) {
                    colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
                }
            }
            AbstractC2037l.m4288f(textView, colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            AbstractC2037l.m4289g(textView, AbstractC2511x.m4897c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(14, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(17, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
            AbstractC1312d.m2367O(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            AbstractC1312d.m2368P(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            if (dimensionPixelSize3 < 0) {
                throw new IllegalArgumentException();
            }
            int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
            if (dimensionPixelSize3 != fontMetricsInt) {
                textView.setLineSpacing(dimensionPixelSize3 - fontMetricsInt, 1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4853e(Context context, int i4) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i4, AbstractC2126a.f7379s);
        C2488j0 c2488j0 = new C2488j0(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f8672a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m4854f(context, c2488j0);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            textView.setFontVariationSettings(string);
        }
        c2488j0.m4832n();
        Typeface typeface = this.f8683l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f8681j);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4854f(Context context, C2488j0 c2488j0) {
        String string;
        int i4 = this.f8681j;
        TypedArray typedArray = (TypedArray) c2488j0.f8628c;
        this.f8681j = typedArray.getInt(2, i4);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            int i6 = typedArray.getInt(11, -1);
            this.f8682k = i6;
            if (i6 != -1) {
                this.f8681j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f8684m = false;
                int i7 = typedArray.getInt(1, 1);
                if (i7 == 1) {
                    this.f8683l = Typeface.SANS_SERIF;
                    return;
                } else if (i7 == 2) {
                    this.f8683l = Typeface.SERIF;
                    return;
                } else {
                    if (i7 != 3) {
                        return;
                    }
                    this.f8683l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f8683l = null;
        int i8 = typedArray.hasValue(12) ? 12 : 10;
        int i9 = this.f8682k;
        int i10 = this.f8681j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM4826g = c2488j0.m4826g(i8, this.f8681j, new C2501q(this, i9, i10));
                if (typefaceM4826g != null) {
                    if (i5 < 28 || this.f8682k == -1) {
                        this.f8683l = typefaceM4826g;
                    } else {
                        this.f8683l = Typeface.create(Typeface.create(typefaceM4826g, 0), this.f8682k, (this.f8681j & 2) != 0);
                    }
                }
                this.f8684m = this.f8683l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f8683l != null || (string = typedArray.getString(i8)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f8682k == -1) {
            this.f8683l = Typeface.create(string, this.f8681j);
        } else {
            this.f8683l = Typeface.create(Typeface.create(string, 0), this.f8682k, (this.f8681j & 2) != 0);
        }
    }
}
