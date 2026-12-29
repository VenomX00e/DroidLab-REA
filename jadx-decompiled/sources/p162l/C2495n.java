package p162l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.lightsourcelabs.droidlab.R;
import p110Z2.C1522a;
import p143h.AbstractC2135a;

/* JADX INFO: renamed from: l.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2495n extends ImageButton {

    /* JADX INFO: renamed from: i */
    public final C2491l f8649i;

    /* JADX INFO: renamed from: j */
    public final C1522a f8650j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2495n(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        AbstractC2482g0.m4818a(context);
        C2491l c2491l = new C2491l(this);
        this.f8649i = c2491l;
        c2491l.m4836b(null, R.attr.toolbarNavigationButtonStyle);
        C1522a c1522a = new C1522a(this);
        this.f8650j = c1522a;
        c1522a.m2751F(R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2491l c2491l = this.f8649i;
        if (c2491l != null) {
            c2491l.m4835a();
        }
        C1522a c1522a = this.f8650j;
        if (c1522a != null) {
            c1522a.m2768z();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C2484h0 c2484h0;
        C2491l c2491l = this.f8649i;
        if (c2491l == null || (c2484h0 = c2491l.f8639e) == null) {
            return null;
        }
        return c2484h0.f8616a;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2484h0 c2484h0;
        C2491l c2491l = this.f8649i;
        if (c2491l == null || (c2484h0 = c2491l.f8639e) == null) {
            return null;
        }
        return c2484h0.f8617b;
    }

    public ColorStateList getSupportImageTintList() {
        C2484h0 c2484h0;
        C1522a c1522a = this.f8650j;
        if (c1522a == null || (c2484h0 = (C2484h0) c1522a.f5313k) == null) {
            return null;
        }
        return c2484h0.f8616a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C2484h0 c2484h0;
        C1522a c1522a = this.f8650j;
        if (c1522a == null || (c2484h0 = (C2484h0) c1522a.f5313k) == null) {
            return null;
        }
        return c2484h0.f8617b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f8650j.f5312j).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2491l c2491l = this.f8649i;
        if (c2491l != null) {
            c2491l.f8637c = -1;
            c2491l.m4838d(null);
            c2491l.m4835a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        C2491l c2491l = this.f8649i;
        if (c2491l != null) {
            c2491l.m4837c(i4);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C1522a c1522a = this.f8650j;
        if (c1522a != null) {
            c1522a.m2768z();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C1522a c1522a = this.f8650j;
        if (c1522a != null) {
            c1522a.m2768z();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i4) {
        C1522a c1522a = this.f8650j;
        ImageView imageView = (ImageView) c1522a.f5312j;
        if (i4 != 0) {
            Drawable drawableM4324a = AbstractC2135a.m4324a(imageView.getContext(), i4);
            if (drawableM4324a != null) {
                Rect rect = AbstractC2511x.f8702a;
            }
            imageView.setImageDrawable(drawableM4324a);
        } else {
            imageView.setImageDrawable(null);
        }
        c1522a.m2768z();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C1522a c1522a = this.f8650j;
        if (c1522a != null) {
            c1522a.m2768z();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2491l c2491l = this.f8649i;
        if (c2491l != null) {
            c2491l.m4839e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2491l c2491l = this.f8649i;
        if (c2491l != null) {
            c2491l.m4840f(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C1522a c1522a = this.f8650j;
        if (c1522a != null) {
            if (((C2484h0) c1522a.f5313k) == null) {
                c1522a.f5313k = new C2484h0();
            }
            C2484h0 c2484h0 = (C2484h0) c1522a.f5313k;
            c2484h0.f8616a = colorStateList;
            c2484h0.f8619d = true;
            c1522a.m2768z();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C1522a c1522a = this.f8650j;
        if (c1522a != null) {
            if (((C2484h0) c1522a.f5313k) == null) {
                c1522a.f5313k = new C2484h0();
            }
            C2484h0 c2484h0 = (C2484h0) c1522a.f5313k;
            c2484h0.f8617b = mode;
            c2484h0.f8618c = true;
            c1522a.m2768z();
        }
    }
}
