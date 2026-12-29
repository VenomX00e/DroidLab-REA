package p157k;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.Field;
import p018D2.ViewOnAttachStateChangeListenerC0368x;
import p113a1.AbstractC1583A;
import p162l.C2454K;
import p162l.C2455L;

/* JADX INFO: renamed from: k.r */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC2380r extends AbstractC2373k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: B */
    public boolean f8257B;

    /* JADX INFO: renamed from: j */
    public final Context f8258j;

    /* JADX INFO: renamed from: k */
    public final MenuC2371i f8259k;

    /* JADX INFO: renamed from: l */
    public final C2369g f8260l;

    /* JADX INFO: renamed from: m */
    public final boolean f8261m;

    /* JADX INFO: renamed from: n */
    public final int f8262n;

    /* JADX INFO: renamed from: o */
    public final int f8263o;

    /* JADX INFO: renamed from: p */
    public final C2455L f8264p;

    /* JADX INFO: renamed from: s */
    public PopupWindow.OnDismissListener f8267s;

    /* JADX INFO: renamed from: t */
    public View f8268t;

    /* JADX INFO: renamed from: u */
    public View f8269u;

    /* JADX INFO: renamed from: v */
    public InterfaceC2376n f8270v;

    /* JADX INFO: renamed from: w */
    public ViewTreeObserver f8271w;

    /* JADX INFO: renamed from: x */
    public boolean f8272x;

    /* JADX INFO: renamed from: y */
    public boolean f8273y;

    /* JADX INFO: renamed from: z */
    public int f8274z;

    /* JADX INFO: renamed from: q */
    public final ViewTreeObserverOnGlobalLayoutListenerC2365c f8265q = new ViewTreeObserverOnGlobalLayoutListenerC2365c(this, 1);

    /* JADX INFO: renamed from: r */
    public final ViewOnAttachStateChangeListenerC0368x f8266r = new ViewOnAttachStateChangeListenerC0368x(2, this);

    /* JADX INFO: renamed from: A */
    public int f8256A = 0;

    public ViewOnKeyListenerC2380r(Context context, MenuC2371i menuC2371i, View view, int i4, boolean z4) {
        this.f8258j = context;
        this.f8259k = menuC2371i;
        this.f8261m = z4;
        this.f8260l = new C2369g(menuC2371i, LayoutInflater.from(context), z4, R.layout.abc_popup_menu_item_layout);
        this.f8263o = i4;
        Resources resources = context.getResources();
        this.f8262n = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f8268t = view;
        this.f8264p = new C2455L(context, i4);
        menuC2371i.m4667b(this, context);
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: b */
    public final void mo4647b(MenuC2371i menuC2371i, boolean z4) {
        if (menuC2371i != this.f8259k) {
            return;
        }
        dismiss();
        InterfaceC2376n interfaceC2376n = this.f8270v;
        if (interfaceC2376n != null) {
            interfaceC2376n.mo4488b(menuC2371i, z4);
        }
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: c */
    public final boolean mo4648c(SubMenuC2381s subMenuC2381s) {
        boolean z4;
        if (subMenuC2381s.hasVisibleItems()) {
            C2375m c2375m = new C2375m(this.f8258j, subMenuC2381s, this.f8269u, this.f8261m, this.f8263o, 0);
            InterfaceC2376n interfaceC2376n = this.f8270v;
            c2375m.f8252h = interfaceC2376n;
            AbstractC2373k abstractC2373k = c2375m.f8253i;
            if (abstractC2373k != null) {
                abstractC2373k.mo4652h(interfaceC2376n);
            }
            int size = subMenuC2381s.f8200f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z4 = false;
                    break;
                }
                MenuItem item = subMenuC2381s.getItem(i4);
                if (item.isVisible() && item.getIcon() != null) {
                    z4 = true;
                    break;
                }
                i4++;
            }
            c2375m.f8251g = z4;
            AbstractC2373k abstractC2373k2 = c2375m.f8253i;
            if (abstractC2373k2 != null) {
                abstractC2373k2.mo4657o(z4);
            }
            c2375m.f8254j = this.f8267s;
            this.f8267s = null;
            this.f8259k.m4668c(false);
            C2455L c2455l = this.f8264p;
            int width = c2455l.f8506m;
            int i5 = !c2455l.f8508o ? 0 : c2455l.f8507n;
            int i6 = this.f8256A;
            View view = this.f8268t;
            Field field = AbstractC1583A.f5416a;
            if ((Gravity.getAbsoluteGravity(i6, view.getLayoutDirection()) & 7) == 5) {
                width += this.f8268t.getWidth();
            }
            if (!c2375m.m4695b()) {
                if (c2375m.f8249e != null) {
                    c2375m.m4697d(width, i5, true, true);
                }
            }
            InterfaceC2376n interfaceC2376n2 = this.f8270v;
            if (interfaceC2376n2 != null) {
                interfaceC2376n2.mo4490d(subMenuC2381s);
            }
            return true;
        }
        return false;
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: d */
    public final void mo4649d() {
        View view;
        if (mo4654k()) {
            return;
        }
        if (this.f8272x || (view = this.f8268t) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f8269u = view;
        C2455L c2455l = this.f8264p;
        c2455l.f8501D.setOnDismissListener(this);
        c2455l.f8514u = this;
        c2455l.f8500C = true;
        c2455l.f8501D.setFocusable(true);
        View view2 = this.f8269u;
        boolean z4 = this.f8271w == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f8271w = viewTreeObserver;
        if (z4) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f8265q);
        }
        view2.addOnAttachStateChangeListener(this.f8266r);
        c2455l.f8513t = view2;
        c2455l.f8511r = this.f8256A;
        boolean z5 = this.f8273y;
        Context context = this.f8258j;
        C2369g c2369g = this.f8260l;
        if (!z5) {
            this.f8274z = AbstractC2373k.m4690m(c2369g, context, this.f8262n);
            this.f8273y = true;
        }
        int i4 = this.f8274z;
        Rect rect = c2455l.f8498A;
        Drawable background = c2455l.f8501D.getBackground();
        if (background != null) {
            background.getPadding(rect);
            c2455l.f8505l = rect.left + rect.right + i4;
        } else {
            c2455l.f8505l = i4;
        }
        c2455l.f8501D.setInputMethodMode(2);
        Rect rect2 = this.f8243i;
        c2455l.f8499B = rect2 != null ? new Rect(rect2) : null;
        c2455l.mo4649d();
        C2454K c2454k = c2455l.f8504k;
        c2454k.setOnKeyListener(this);
        if (this.f8257B) {
            MenuC2371i menuC2371i = this.f8259k;
            if (menuC2371i.f8206l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c2454k, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC2371i.f8206l);
                }
                frameLayout.setEnabled(false);
                c2454k.addHeaderView(frameLayout, null, false);
            }
        }
        c2455l.m4799b(c2369g);
        c2455l.mo4649d();
    }

    @Override // p157k.InterfaceC2379q
    public final void dismiss() {
        if (mo4654k()) {
            this.f8264p.dismiss();
        }
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: f */
    public final void mo4650f() {
        this.f8273y = false;
        C2369g c2369g = this.f8260l;
        if (c2369g != null) {
            c2369g.notifyDataSetChanged();
        }
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: g */
    public final ListView mo4651g() {
        return this.f8264p.f8504k;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: h */
    public final void mo4652h(InterfaceC2376n interfaceC2376n) {
        this.f8270v = interfaceC2376n;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: j */
    public final boolean mo4653j() {
        return false;
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: k */
    public final boolean mo4654k() {
        return !this.f8272x && this.f8264p.f8501D.isShowing();
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: l */
    public final void mo4655l(MenuC2371i menuC2371i) {
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: n */
    public final void mo4656n(View view) {
        this.f8268t = view;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: o */
    public final void mo4657o(boolean z4) {
        this.f8260l.f8190k = z4;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f8272x = true;
        this.f8259k.m4668c(true);
        ViewTreeObserver viewTreeObserver = this.f8271w;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f8271w = this.f8269u.getViewTreeObserver();
            }
            this.f8271w.removeGlobalOnLayoutListener(this.f8265q);
            this.f8271w = null;
        }
        this.f8269u.removeOnAttachStateChangeListener(this.f8266r);
        PopupWindow.OnDismissListener onDismissListener = this.f8267s;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i4 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: p */
    public final void mo4658p(int i4) {
        this.f8256A = i4;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: q */
    public final void mo4659q(int i4) {
        this.f8264p.f8506m = i4;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: r */
    public final void mo4660r(PopupWindow.OnDismissListener onDismissListener) {
        this.f8267s = onDismissListener;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: s */
    public final void mo4661s(boolean z4) {
        this.f8257B = z4;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: t */
    public final void mo4662t(int i4) {
        C2455L c2455l = this.f8264p;
        c2455l.f8507n = i4;
        c2455l.f8508o = true;
    }
}
