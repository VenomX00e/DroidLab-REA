package p162l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Field;
import p113a1.AbstractC1583A;
import p113a1.AbstractC1624r;
import p138g.AbstractC2126a;

/* JADX INFO: renamed from: l.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2491l {

    /* JADX INFO: renamed from: a */
    public final View f8635a;

    /* JADX INFO: renamed from: b */
    public final C2493m f8636b;

    /* JADX INFO: renamed from: c */
    public int f8637c = -1;

    /* JADX INFO: renamed from: d */
    public C2484h0 f8638d;

    /* JADX INFO: renamed from: e */
    public C2484h0 f8639e;

    /* JADX INFO: renamed from: f */
    public C2484h0 f8640f;

    public C2491l(View view) {
        C2493m c2493m;
        this.f8635a = view;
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
        this.f8636b = c2493m;
    }

    /* JADX INFO: renamed from: a */
    public final void m4835a() {
        View view = this.f8635a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f8638d != null) {
                if (this.f8640f == null) {
                    this.f8640f = new C2484h0();
                }
                C2484h0 c2484h0 = this.f8640f;
                c2484h0.f8616a = null;
                c2484h0.f8619d = false;
                c2484h0.f8617b = null;
                c2484h0.f8618c = false;
                Field field = AbstractC1583A.f5416a;
                ColorStateList colorStateListM3140g = AbstractC1624r.m3140g(view);
                if (colorStateListM3140g != null) {
                    c2484h0.f8619d = true;
                    c2484h0.f8616a = colorStateListM3140g;
                }
                PorterDuff.Mode modeM3141h = AbstractC1624r.m3141h(view);
                if (modeM3141h != null) {
                    c2484h0.f8618c = true;
                    c2484h0.f8617b = modeM3141h;
                }
                if (c2484h0.f8619d || c2484h0.f8618c) {
                    C2493m.m4842c(background, c2484h0, view.getDrawableState());
                    return;
                }
            }
            C2484h0 c2484h1 = this.f8639e;
            if (c2484h1 != null) {
                C2493m.m4842c(background, c2484h1, view.getDrawableState());
                return;
            }
            C2484h0 c2484h2 = this.f8638d;
            if (c2484h2 != null) {
                C2493m.m4842c(background, c2484h2, view.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4836b(AttributeSet attributeSet, int i4) {
        ColorStateList colorStateListM4805f;
        View view = this.f8635a;
        C2488j0 c2488j0M4819k = C2488j0.m4819k(view.getContext(), attributeSet, AbstractC2126a.f7381u, i4);
        TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
        try {
            if (typedArray.hasValue(0)) {
                this.f8637c = typedArray.getResourceId(0, -1);
                C2493m c2493m = this.f8636b;
                Context context = view.getContext();
                int i5 = this.f8637c;
                synchronized (c2493m) {
                    colorStateListM4805f = c2493m.f8646a.m4805f(context, i5);
                }
                if (colorStateListM4805f != null) {
                    m4838d(colorStateListM4805f);
                }
            }
            if (typedArray.hasValue(1)) {
                ColorStateList colorStateListM4823d = c2488j0M4819k.m4823d(1);
                Field field = AbstractC1583A.f5416a;
                AbstractC1624r.m3150q(view, colorStateListM4823d);
            }
            if (typedArray.hasValue(2)) {
                PorterDuff.Mode modeM4897c = AbstractC2511x.m4897c(typedArray.getInt(2, -1), null);
                Field field2 = AbstractC1583A.f5416a;
                AbstractC1624r.m3151r(view, modeM4897c);
            }
            c2488j0M4819k.m4832n();
        } catch (Throwable th) {
            c2488j0M4819k.m4832n();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4837c(int i4) {
        ColorStateList colorStateListM4805f;
        this.f8637c = i4;
        C2493m c2493m = this.f8636b;
        if (c2493m != null) {
            Context context = this.f8635a.getContext();
            synchronized (c2493m) {
                colorStateListM4805f = c2493m.f8646a.m4805f(context, i4);
            }
        } else {
            colorStateListM4805f = null;
        }
        m4838d(colorStateListM4805f);
        m4835a();
    }

    /* JADX INFO: renamed from: d */
    public final void m4838d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f8638d == null) {
                this.f8638d = new C2484h0();
            }
            C2484h0 c2484h0 = this.f8638d;
            c2484h0.f8616a = colorStateList;
            c2484h0.f8619d = true;
        } else {
            this.f8638d = null;
        }
        m4835a();
    }

    /* JADX INFO: renamed from: e */
    public final void m4839e(ColorStateList colorStateList) {
        if (this.f8639e == null) {
            this.f8639e = new C2484h0();
        }
        C2484h0 c2484h0 = this.f8639e;
        c2484h0.f8616a = colorStateList;
        c2484h0.f8619d = true;
        m4835a();
    }

    /* JADX INFO: renamed from: f */
    public final void m4840f(PorterDuff.Mode mode) {
        if (this.f8639e == null) {
            this.f8639e = new C2484h0();
        }
        C2484h0 c2484h0 = this.f8639e;
        c2484h0.f8617b = mode;
        c2484h0.f8618c = true;
        m4835a();
    }
}
