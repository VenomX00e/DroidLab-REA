package p162l;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: l.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2500p0 implements InterfaceC2509v {

    /* JADX INFO: renamed from: a */
    public Toolbar f8655a;

    /* JADX INFO: renamed from: b */
    public int f8656b;

    /* JADX INFO: renamed from: c */
    public View f8657c;

    /* JADX INFO: renamed from: d */
    public Drawable f8658d;

    /* JADX INFO: renamed from: e */
    public Drawable f8659e;

    /* JADX INFO: renamed from: f */
    public Drawable f8660f;

    /* JADX INFO: renamed from: g */
    public boolean f8661g;

    /* JADX INFO: renamed from: h */
    public CharSequence f8662h;

    /* JADX INFO: renamed from: i */
    public CharSequence f8663i;

    /* JADX INFO: renamed from: j */
    public CharSequence f8664j;

    /* JADX INFO: renamed from: k */
    public Window.Callback f8665k;

    /* JADX INFO: renamed from: l */
    public int f8666l;

    /* JADX INFO: renamed from: m */
    public Drawable f8667m;

    /* JADX INFO: renamed from: a */
    public final void m4844a(int i4) {
        View view;
        Toolbar toolbar = this.f8655a;
        int i5 = this.f8656b ^ i4;
        this.f8656b = i4;
        if (i5 != 0) {
            if ((i5 & 4) != 0) {
                if ((i4 & 4) != 0) {
                    m4845b();
                }
                Toolbar toolbar2 = this.f8655a;
                if ((this.f8656b & 4) != 0) {
                    Drawable drawable = this.f8660f;
                    if (drawable == null) {
                        drawable = this.f8667m;
                    }
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            if ((i5 & 3) != 0) {
                m4846c();
            }
            if ((i5 & 8) != 0) {
                if ((i4 & 8) != 0) {
                    toolbar.setTitle(this.f8662h);
                    toolbar.setSubtitle(this.f8663i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i5 & 16) == 0 || (view = this.f8657c) == null) {
                return;
            }
            if ((i4 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4845b() {
        Toolbar toolbar = this.f8655a;
        if ((this.f8656b & 4) != 0) {
            if (TextUtils.isEmpty(this.f8664j)) {
                toolbar.setNavigationContentDescription(this.f8666l);
            } else {
                toolbar.setNavigationContentDescription(this.f8664j);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4846c() {
        Drawable drawable;
        int i4 = this.f8656b;
        if ((i4 & 2) == 0) {
            drawable = null;
        } else if ((i4 & 1) == 0 || (drawable = this.f8659e) == null) {
            drawable = this.f8658d;
        }
        this.f8655a.setLogo(drawable);
    }
}
