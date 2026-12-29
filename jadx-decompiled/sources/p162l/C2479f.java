package p162l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.lightsourcelabs.droidlab.R;
import p092U0.AbstractC1404a;
import p157k.ViewOnTouchListenerC2363a;

/* JADX INFO: renamed from: l.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2479f extends C2497o implements InterfaceC2483h {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2481g f8585k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2479f(C2481g c2481g, Context context) {
        super(context, R.attr.actionOverflowButtonStyle);
        this.f8585k = c2481g;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        setTooltipText(getContentDescription());
        setOnTouchListener(new ViewOnTouchListenerC2363a(this, this));
    }

    @Override // p162l.InterfaceC2483h
    /* JADX INFO: renamed from: b */
    public final boolean mo3214b() {
        return false;
    }

    @Override // p162l.InterfaceC2483h
    /* JADX INFO: renamed from: c */
    public final boolean mo3215c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f8585k.m4817k();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i4, int i5, int i6, int i7) {
        boolean frame = super.setFrame(i4, i5, i6, i7);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            AbstractC1404a.m2491f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
