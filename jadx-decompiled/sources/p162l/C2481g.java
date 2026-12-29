package p162l;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.lightsourcelabs.droidlab.R;
import java.util.ArrayList;
import p013C2.RunnableC0131r;
import p157k.AbstractC2373k;
import p157k.InterfaceC2376n;
import p157k.InterfaceC2377o;
import p157k.InterfaceC2378p;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;
import p157k.SubMenuC2381s;
import p158k0.C2396o;

/* JADX INFO: renamed from: l.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2481g implements InterfaceC2377o {

    /* JADX INFO: renamed from: A */
    public C2475d f8593A;

    /* JADX INFO: renamed from: B */
    public RunnableC0131r f8594B;

    /* JADX INFO: renamed from: C */
    public C2477e f8595C;

    /* JADX INFO: renamed from: i */
    public final Context f8597i;

    /* JADX INFO: renamed from: j */
    public Context f8598j;

    /* JADX INFO: renamed from: k */
    public MenuC2371i f8599k;

    /* JADX INFO: renamed from: l */
    public final LayoutInflater f8600l;

    /* JADX INFO: renamed from: m */
    public InterfaceC2376n f8601m;

    /* JADX INFO: renamed from: o */
    public ActionMenuView f8603o;

    /* JADX INFO: renamed from: p */
    public C2479f f8604p;

    /* JADX INFO: renamed from: q */
    public Drawable f8605q;

    /* JADX INFO: renamed from: r */
    public boolean f8606r;

    /* JADX INFO: renamed from: s */
    public boolean f8607s;

    /* JADX INFO: renamed from: t */
    public boolean f8608t;

    /* JADX INFO: renamed from: u */
    public int f8609u;

    /* JADX INFO: renamed from: v */
    public int f8610v;

    /* JADX INFO: renamed from: w */
    public int f8611w;

    /* JADX INFO: renamed from: x */
    public boolean f8612x;

    /* JADX INFO: renamed from: z */
    public C2475d f8614z;

    /* JADX INFO: renamed from: n */
    public final int f8602n = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: y */
    public final SparseBooleanArray f8613y = new SparseBooleanArray();

    /* JADX INFO: renamed from: D */
    public final C2396o f8596D = new C2396o(1, this);

    public C2481g(Context context) {
        this.f8597i = context;
        this.f8600l = LayoutInflater.from(context);
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: a */
    public final boolean mo4691a(MenuItemC2372j menuItemC2372j) {
        return false;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: b */
    public final void mo4647b(MenuC2371i menuC2371i, boolean z4) {
        m4816g();
        C2475d c2475d = this.f8593A;
        if (c2475d != null && c2475d.m4695b()) {
            c2475d.f8253i.dismiss();
        }
        InterfaceC2376n interfaceC2376n = this.f8601m;
        if (interfaceC2376n != null) {
            interfaceC2376n.mo4488b(menuC2371i, z4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: c */
    public final boolean mo4648c(SubMenuC2381s subMenuC2381s) {
        boolean z4;
        if (subMenuC2381s.hasVisibleItems()) {
            SubMenuC2381s subMenuC2381s2 = subMenuC2381s;
            while (true) {
                MenuC2371i menuC2371i = subMenuC2381s2.f8275v;
                if (menuC2371i == this.f8599k) {
                    break;
                }
                subMenuC2381s2 = (SubMenuC2381s) menuC2371i;
            }
            MenuItemC2372j menuItemC2372j = subMenuC2381s2.f8276w;
            ActionMenuView actionMenuView = this.f8603o;
            View view = null;
            view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = actionMenuView.getChildAt(i4);
                    if ((childAt instanceof InterfaceC2378p) && ((InterfaceC2378p) childAt).getItemData() == menuItemC2372j) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                subMenuC2381s.f8276w.getClass();
                int size = subMenuC2381s.f8200f.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        z4 = false;
                        break;
                    }
                    MenuItem item = subMenuC2381s.getItem(i5);
                    if (item.isVisible() && item.getIcon() != null) {
                        z4 = true;
                        break;
                    }
                    i5++;
                }
                C2475d c2475d = new C2475d(this, this.f8598j, subMenuC2381s, view);
                this.f8593A = c2475d;
                c2475d.f8251g = z4;
                AbstractC2373k abstractC2373k = c2475d.f8253i;
                if (abstractC2373k != null) {
                    abstractC2373k.mo4657o(z4);
                }
                C2475d c2475d2 = this.f8593A;
                if (!c2475d2.m4695b()) {
                    if (c2475d2.f8249e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c2475d2.m4697d(0, 0, false, false);
                }
                InterfaceC2376n interfaceC2376n = this.f8601m;
                if (interfaceC2376n != null) {
                    interfaceC2376n.mo4490d(subMenuC2381s);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final View m4815d(MenuItemC2372j menuItemC2372j, View view, ActionMenuView actionMenuView) {
        View view2 = menuItemC2372j.f8242z;
        View view3 = view2 != null ? view2 : null;
        if (view3 == null || ((menuItemC2372j.f8241y & 8) != 0 && view2 != null)) {
            InterfaceC2378p interfaceC2378p = view instanceof InterfaceC2378p ? (InterfaceC2378p) view : (InterfaceC2378p) this.f8600l.inflate(this.f8602n, (ViewGroup) actionMenuView, false);
            interfaceC2378p.mo3213a(menuItemC2372j);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC2378p;
            actionMenuItemView.setItemInvoker(this.f8603o);
            if (this.f8595C == null) {
                this.f8595C = new C2477e(this);
            }
            actionMenuItemView.setPopupCallback(this.f8595C);
            view3 = (View) interfaceC2378p;
        }
        view3.setVisibility(menuItemC2372j.f8216B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof C2485i)) {
            view3.setLayoutParams(ActionMenuView.m3227i(layoutParams));
        }
        return view3;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: e */
    public final boolean mo4692e(MenuItemC2372j menuItemC2372j) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: f */
    public final void mo4650f() {
        int i4;
        ActionMenuView actionMenuView = this.f8603o;
        ArrayList arrayList = null;
        boolean z4 = false;
        if (actionMenuView != null) {
            MenuC2371i menuC2371i = this.f8599k;
            if (menuC2371i != null) {
                menuC2371i.m4674i();
                ArrayList arrayListM4676k = this.f8599k.m4676k();
                int size = arrayListM4676k.size();
                i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayListM4676k.get(i5);
                    if ((menuItemC2372j.f8240x & 32) == 32) {
                        View childAt = actionMenuView.getChildAt(i4);
                        MenuItemC2372j itemData = childAt instanceof InterfaceC2378p ? ((InterfaceC2378p) childAt).getItemData() : null;
                        View viewM4815d = m4815d(menuItemC2372j, childAt, actionMenuView);
                        if (menuItemC2372j != itemData) {
                            viewM4815d.setPressed(false);
                            viewM4815d.jumpDrawablesToCurrentState();
                        }
                        if (viewM4815d != childAt) {
                            ViewGroup viewGroup = (ViewGroup) viewM4815d.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewM4815d);
                            }
                            this.f8603o.addView(viewM4815d, i4);
                        }
                        i4++;
                    }
                }
            } else {
                i4 = 0;
            }
            while (i4 < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i4) == this.f8604p) {
                    i4++;
                } else {
                    actionMenuView.removeViewAt(i4);
                }
            }
        }
        this.f8603o.requestLayout();
        MenuC2371i menuC2371i2 = this.f8599k;
        if (menuC2371i2 != null) {
            menuC2371i2.m4674i();
            ArrayList arrayList2 = menuC2371i2.f8203i;
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                ((MenuItemC2372j) arrayList2.get(i6)).getClass();
            }
        }
        MenuC2371i menuC2371i3 = this.f8599k;
        if (menuC2371i3 != null) {
            menuC2371i3.m4674i();
            arrayList = menuC2371i3.f8204j;
        }
        if (this.f8607s && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z4 = !((MenuItemC2372j) arrayList.get(0)).f8216B;
            } else if (size3 > 0) {
                z4 = true;
            }
        }
        if (z4) {
            if (this.f8604p == null) {
                this.f8604p = new C2479f(this, this.f8597i);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f8604p.getParent();
            if (viewGroup2 != this.f8603o) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f8604p);
                }
                ActionMenuView actionMenuView2 = this.f8603o;
                C2479f c2479f = this.f8604p;
                actionMenuView2.getClass();
                C2485i c2485iM3226h = ActionMenuView.m3226h();
                c2485iM3226h.f8620c = true;
                actionMenuView2.addView(c2479f, c2485iM3226h);
            }
        } else {
            C2479f c2479f2 = this.f8604p;
            if (c2479f2 != null) {
                ViewParent parent = c2479f2.getParent();
                ActionMenuView actionMenuView3 = this.f8603o;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.f8604p);
                }
            }
        }
        this.f8603o.setOverflowReserved(this.f8607s);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4816g() {
        ActionMenuView actionMenuView;
        RunnableC0131r runnableC0131r = this.f8594B;
        if (runnableC0131r != null && (actionMenuView = this.f8603o) != null) {
            actionMenuView.removeCallbacks(runnableC0131r);
            this.f8594B = null;
            return true;
        }
        C2475d c2475d = this.f8614z;
        if (c2475d == null) {
            return false;
        }
        if (c2475d.m4695b()) {
            c2475d.f8253i.dismiss();
        }
        return true;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: h */
    public final void mo4652h(InterfaceC2376n interfaceC2376n) {
        throw null;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: i */
    public final void mo4693i(Context context, MenuC2371i menuC2371i) {
        this.f8598j = context;
        LayoutInflater.from(context);
        this.f8599k = menuC2371i;
        Resources resources = context.getResources();
        if (!this.f8608t) {
            this.f8607s = true;
        }
        int i4 = 2;
        this.f8609u = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i5 > 600 || ((i5 > 960 && i6 > 720) || (i5 > 720 && i6 > 960))) {
            i4 = 5;
        } else if (i5 >= 500 || ((i5 > 640 && i6 > 480) || (i5 > 480 && i6 > 640))) {
            i4 = 4;
        } else if (i5 >= 360) {
            i4 = 3;
        }
        this.f8611w = i4;
        int measuredWidth = this.f8609u;
        if (this.f8607s) {
            if (this.f8604p == null) {
                C2479f c2479f = new C2479f(this, this.f8597i);
                this.f8604p = c2479f;
                if (this.f8606r) {
                    c2479f.setImageDrawable(this.f8605q);
                    this.f8605q = null;
                    this.f8606r = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f8604p.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f8604p.getMeasuredWidth();
        } else {
            this.f8604p = null;
        }
        this.f8610v = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: j */
    public final boolean mo4653j() {
        int size;
        ArrayList arrayListM4676k;
        int i4;
        boolean z4;
        C2481g c2481g = this;
        MenuC2371i menuC2371i = c2481g.f8599k;
        if (menuC2371i != null) {
            arrayListM4676k = menuC2371i.m4676k();
            size = arrayListM4676k.size();
        } else {
            size = 0;
            arrayListM4676k = null;
        }
        int i5 = c2481g.f8611w;
        int i6 = c2481g.f8610v;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = c2481g.f8603o;
        int i7 = 0;
        boolean z5 = false;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i4 = 2;
            z4 = true;
            if (i7 >= size) {
                break;
            }
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayListM4676k.get(i7);
            int i10 = menuItemC2372j.f8241y;
            if ((i10 & 2) == 2) {
                i8++;
            } else if ((i10 & 1) == 1) {
                i9++;
            } else {
                z5 = true;
            }
            if (c2481g.f8612x && menuItemC2372j.f8216B) {
                i5 = 0;
            }
            i7++;
        }
        if (c2481g.f8607s && (z5 || i9 + i8 > i5)) {
            i5--;
        }
        int i11 = i5 - i8;
        SparseBooleanArray sparseBooleanArray = c2481g.f8613y;
        sparseBooleanArray.clear();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            MenuItemC2372j menuItemC2372j2 = (MenuItemC2372j) arrayListM4676k.get(i12);
            int i14 = menuItemC2372j2.f8241y;
            boolean z6 = (i14 & 2) == i4 ? z4 : false;
            int i15 = menuItemC2372j2.f8218b;
            if (z6) {
                View viewM4815d = c2481g.m4815d(menuItemC2372j2, null, actionMenuView);
                viewM4815d.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewM4815d.getMeasuredWidth();
                i6 -= measuredWidth;
                if (i13 == 0) {
                    i13 = measuredWidth;
                }
                if (i15 != 0) {
                    sparseBooleanArray.put(i15, z4);
                }
                menuItemC2372j2.m4688d(z4);
            } else {
                if ((i14 & 1) == z4) {
                    boolean z7 = sparseBooleanArray.get(i15);
                    boolean z8 = ((i11 > 0 || z7) && i6 > 0) ? z4 : false;
                    if (z8) {
                        View viewM4815d2 = c2481g.m4815d(menuItemC2372j2, null, actionMenuView);
                        viewM4815d2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewM4815d2.getMeasuredWidth();
                        i6 -= measuredWidth2;
                        if (i13 == 0) {
                            i13 = measuredWidth2;
                        }
                        z8 &= i6 + i13 > 0;
                    }
                    if (z8 && i15 != 0) {
                        sparseBooleanArray.put(i15, true);
                    } else if (z7) {
                        sparseBooleanArray.put(i15, false);
                        for (int i16 = 0; i16 < i12; i16++) {
                            MenuItemC2372j menuItemC2372j3 = (MenuItemC2372j) arrayListM4676k.get(i16);
                            if (menuItemC2372j3.f8218b == i15) {
                                if ((menuItemC2372j3.f8240x & 32) == 32) {
                                    i11++;
                                }
                                menuItemC2372j3.m4688d(false);
                            }
                        }
                    }
                    if (z8) {
                        i11--;
                    }
                    menuItemC2372j2.m4688d(z8);
                } else {
                    menuItemC2372j2.m4688d(false);
                }
                i12++;
                i4 = 2;
                c2481g = this;
                z4 = true;
            }
            i12++;
            i4 = 2;
            c2481g = this;
            z4 = true;
        }
        return z4;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4817k() {
        MenuC2371i menuC2371i;
        if (!this.f8607s) {
            return false;
        }
        C2475d c2475d = this.f8614z;
        if ((c2475d != null && c2475d.m4695b()) || (menuC2371i = this.f8599k) == null || this.f8603o == null || this.f8594B != null) {
            return false;
        }
        menuC2371i.m4674i();
        if (menuC2371i.f8204j.isEmpty()) {
            return false;
        }
        RunnableC0131r runnableC0131r = new RunnableC0131r(21, this, new C2475d(this, this.f8598j, this.f8599k, this.f8604p), false);
        this.f8594B = runnableC0131r;
        this.f8603o.post(runnableC0131r);
        InterfaceC2376n interfaceC2376n = this.f8601m;
        if (interfaceC2376n == null) {
            return true;
        }
        interfaceC2376n.mo4490d(null);
        return true;
    }
}
