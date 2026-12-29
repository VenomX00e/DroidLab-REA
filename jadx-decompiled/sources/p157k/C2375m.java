package p157k;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.Field;
import p113a1.AbstractC1583A;

/* JADX INFO: renamed from: k.m */
/* JADX INFO: loaded from: classes.dex */
public class C2375m {

    /* JADX INFO: renamed from: a */
    public final Context f8245a;

    /* JADX INFO: renamed from: b */
    public final MenuC2371i f8246b;

    /* JADX INFO: renamed from: c */
    public final boolean f8247c;

    /* JADX INFO: renamed from: d */
    public final int f8248d;

    /* JADX INFO: renamed from: e */
    public View f8249e;

    /* JADX INFO: renamed from: g */
    public boolean f8251g;

    /* JADX INFO: renamed from: h */
    public InterfaceC2376n f8252h;

    /* JADX INFO: renamed from: i */
    public AbstractC2373k f8253i;

    /* JADX INFO: renamed from: j */
    public PopupWindow.OnDismissListener f8254j;

    /* JADX INFO: renamed from: f */
    public int f8250f = 8388611;

    /* JADX INFO: renamed from: k */
    public final C2374l f8255k = new C2374l(this);

    public C2375m(Context context, MenuC2371i menuC2371i, View view, boolean z4, int i4, int i5) {
        this.f8245a = context;
        this.f8246b = menuC2371i;
        this.f8249e = view;
        this.f8247c = z4;
        this.f8248d = i4;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2373k m4694a() {
        AbstractC2373k viewOnKeyListenerC2380r;
        if (this.f8253i == null) {
            Context context = this.f8245a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC2380r = new ViewOnKeyListenerC2368f(context, this.f8249e, this.f8248d, this.f8247c);
            } else {
                viewOnKeyListenerC2380r = new ViewOnKeyListenerC2380r(this.f8245a, this.f8246b, this.f8249e, this.f8248d, this.f8247c);
            }
            viewOnKeyListenerC2380r.mo4655l(this.f8246b);
            viewOnKeyListenerC2380r.mo4660r(this.f8255k);
            viewOnKeyListenerC2380r.mo4656n(this.f8249e);
            viewOnKeyListenerC2380r.mo4652h(this.f8252h);
            viewOnKeyListenerC2380r.mo4657o(this.f8251g);
            viewOnKeyListenerC2380r.mo4658p(this.f8250f);
            this.f8253i = viewOnKeyListenerC2380r;
        }
        return this.f8253i;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4695b() {
        AbstractC2373k abstractC2373k = this.f8253i;
        return abstractC2373k != null && abstractC2373k.mo4654k();
    }

    /* JADX INFO: renamed from: c */
    public void mo4696c() {
        this.f8253i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f8254j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4697d(int i4, int i5, boolean z4, boolean z5) {
        AbstractC2373k abstractC2373kM4694a = m4694a();
        abstractC2373kM4694a.mo4661s(z5);
        if (z4) {
            int i6 = this.f8250f;
            View view = this.f8249e;
            Field field = AbstractC1583A.f5416a;
            if ((Gravity.getAbsoluteGravity(i6, view.getLayoutDirection()) & 7) == 5) {
                i4 -= this.f8249e.getWidth();
            }
            abstractC2373kM4694a.mo4659q(i4);
            abstractC2373kM4694a.mo4662t(i5);
            int i7 = (int) ((this.f8245a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC2373kM4694a.f8243i = new Rect(i4 - i7, i5 - i7, i4 + i7, i5 + i7);
        }
        abstractC2373kM4694a.mo4649d();
    }
}
