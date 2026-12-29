package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import p138g.AbstractC2126a;
import p157k.AbstractC2364b;
import p157k.InterfaceC2370h;
import p157k.InterfaceC2378p;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;
import p157k.ViewOnTouchListenerC2363a;
import p162l.C2505s;
import p162l.InterfaceC2483h;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C2505s implements InterfaceC2378p, View.OnClickListener, InterfaceC2483h {

    /* JADX INFO: renamed from: m */
    public MenuItemC2372j f5514m;

    /* JADX INFO: renamed from: n */
    public CharSequence f5515n;

    /* JADX INFO: renamed from: o */
    public Drawable f5516o;

    /* JADX INFO: renamed from: p */
    public InterfaceC2370h f5517p;

    /* JADX INFO: renamed from: q */
    public ViewOnTouchListenerC2363a f5518q;

    /* JADX INFO: renamed from: r */
    public AbstractC2364b f5519r;

    /* JADX INFO: renamed from: s */
    public boolean f5520s;

    /* JADX INFO: renamed from: t */
    public boolean f5521t;

    /* JADX INFO: renamed from: u */
    public final int f5522u;

    /* JADX INFO: renamed from: v */
    public int f5523v;

    /* JADX INFO: renamed from: w */
    public final int f5524w;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f5520s = m3216d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2126a.f7363c, 0, 0);
        this.f5522u = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f5524w = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f5523v = -1;
        setSaveEnabled(false);
    }

    @Override // p157k.InterfaceC2378p
    /* JADX INFO: renamed from: a */
    public final void mo3213a(MenuItemC2372j menuItemC2372j) {
        this.f5514m = menuItemC2372j;
        setIcon(menuItemC2372j.getIcon());
        setTitle(menuItemC2372j.getTitleCondensed());
        setId(menuItemC2372j.f8217a);
        setVisibility(menuItemC2372j.isVisible() ? 0 : 8);
        setEnabled(menuItemC2372j.isEnabled());
        if (menuItemC2372j.hasSubMenu() && this.f5518q == null) {
            this.f5518q = new ViewOnTouchListenerC2363a(this);
        }
    }

    @Override // p162l.InterfaceC2483h
    /* JADX INFO: renamed from: b */
    public final boolean mo3214b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p162l.InterfaceC2483h
    /* JADX INFO: renamed from: c */
    public final boolean mo3215c() {
        return !TextUtils.isEmpty(getText()) && this.f5514m.getIcon() == null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3216d() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i4 = configuration.screenWidthDp;
        int i5 = configuration.screenHeightDp;
        if (i4 < 480) {
            return (i4 >= 640 && i5 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m3217e() {
        boolean z4 = true;
        boolean z5 = !TextUtils.isEmpty(this.f5515n);
        if (this.f5516o != null && ((this.f5514m.f8241y & 4) != 4 || (!this.f5520s && !this.f5521t))) {
            z4 = false;
        }
        boolean z6 = z5 & z4;
        setText(z6 ? this.f5515n : null);
        CharSequence charSequence = this.f5514m.f8233q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z6 ? null : this.f5514m.f8221e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f5514m.f8234r;
        if (TextUtils.isEmpty(charSequence2)) {
            setTooltipText(z6 ? null : this.f5514m.f8221e);
        } else {
            setTooltipText(charSequence2);
        }
    }

    @Override // p157k.InterfaceC2378p
    public MenuItemC2372j getItemData() {
        return this.f5514m;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC2370h interfaceC2370h = this.f5517p;
        if (interfaceC2370h != null) {
            interfaceC2370h.mo3218a(this.f5514m);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f5520s = m3216d();
        m3217e();
    }

    @Override // p162l.C2505s, android.widget.TextView, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i6 = this.f5523v) >= 0) {
            super.setPadding(i6, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i4, i5);
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int measuredWidth = getMeasuredWidth();
        int i7 = this.f5522u;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i7) : i7;
        if (mode != 1073741824 && i7 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i5);
        }
        if (!zIsEmpty || this.f5516o == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f5516o.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC2363a viewOnTouchListenerC2363a;
        if (this.f5514m.hasSubMenu() && (viewOnTouchListenerC2363a = this.f5518q) != null && viewOnTouchListenerC2363a.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z4) {
    }

    public void setChecked(boolean z4) {
    }

    public void setExpandedFormat(boolean z4) {
        if (this.f5521t != z4) {
            this.f5521t = z4;
            MenuItemC2372j menuItemC2372j = this.f5514m;
            if (menuItemC2372j != null) {
                MenuC2371i menuC2371i = menuItemC2372j.f8230n;
                menuC2371i.f8205k = true;
                menuC2371i.m4680o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f5516o = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i4 = this.f5524w;
            if (intrinsicWidth > i4) {
                intrinsicHeight = (int) (intrinsicHeight * (i4 / intrinsicWidth));
                intrinsicWidth = i4;
            }
            if (intrinsicHeight > i4) {
                intrinsicWidth = (int) (intrinsicWidth * (i4 / intrinsicHeight));
            } else {
                i4 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i4);
        }
        setCompoundDrawables(drawable, null, null, null);
        m3217e();
    }

    public void setItemInvoker(InterfaceC2370h interfaceC2370h) {
        this.f5517p = interfaceC2370h;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i4, int i5, int i6, int i7) {
        this.f5523v = i4;
        super.setPadding(i4, i5, i6, i7);
    }

    public void setPopupCallback(AbstractC2364b abstractC2364b) {
        this.f5519r = abstractC2364b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f5515n = charSequence;
        m3217e();
    }
}
