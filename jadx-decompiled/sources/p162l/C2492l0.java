package p162l;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p153j.InterfaceC2306a;
import p157k.InterfaceC2377o;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;
import p157k.SubMenuC2381s;

/* JADX INFO: renamed from: l.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2492l0 implements InterfaceC2377o {

    /* JADX INFO: renamed from: i */
    public MenuC2371i f8641i;

    /* JADX INFO: renamed from: j */
    public MenuItemC2372j f8642j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Toolbar f8643k;

    public C2492l0(Toolbar toolbar) {
        this.f8643k = toolbar;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: a */
    public final boolean mo4691a(MenuItemC2372j menuItemC2372j) {
        Toolbar toolbar = this.f8643k;
        toolbar.m3257c();
        ViewParent parent = toolbar.f5719p.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f5719p);
            }
            toolbar.addView(toolbar.f5719p);
        }
        View view = menuItemC2372j.f8242z;
        if (view == null) {
            view = null;
        }
        toolbar.f5720q = view;
        this.f8642j = menuItemC2372j;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f5720q);
            }
            C2494m0 c2494m0M3251g = Toolbar.m3251g();
            c2494m0M3251g.f8647a = (toolbar.f5725v & 112) | 8388611;
            c2494m0M3251g.f8648b = 2;
            toolbar.f5720q.setLayoutParams(c2494m0M3251g);
            toolbar.addView(toolbar.f5720q);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C2494m0) childAt.getLayoutParams()).f8648b != 2 && childAt != toolbar.f5712i) {
                toolbar.removeViewAt(childCount);
                toolbar.f5705M.add(childAt);
            }
        }
        toolbar.requestLayout();
        menuItemC2372j.f8216B = true;
        menuItemC2372j.f8230n.m4680o(false);
        KeyEvent.Callback callback = toolbar.f5720q;
        if (callback instanceof InterfaceC2306a) {
            SearchView searchView = (SearchView) ((InterfaceC2306a) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f5646x;
            if (!searchView.f5639h0) {
                searchView.f5639h0 = true;
                int imeOptions = searchAutoComplete.getImeOptions();
                searchView.f5640i0 = imeOptions;
                searchAutoComplete.setImeOptions(imeOptions | 33554432);
                searchAutoComplete.setText("");
                searchView.setIconified(false);
            }
        }
        return true;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: b */
    public final void mo4647b(MenuC2371i menuC2371i, boolean z4) {
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: c */
    public final boolean mo4648c(SubMenuC2381s subMenuC2381s) {
        return false;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: e */
    public final boolean mo4692e(MenuItemC2372j menuItemC2372j) {
        Toolbar toolbar = this.f8643k;
        KeyEvent.Callback callback = toolbar.f5720q;
        if (callback instanceof InterfaceC2306a) {
            SearchView searchView = (SearchView) ((InterfaceC2306a) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f5646x;
            searchAutoComplete.setText("");
            searchAutoComplete.setSelection(searchAutoComplete.length());
            searchView.f5638g0 = "";
            searchView.clearFocus();
            searchView.m3247u(true);
            searchAutoComplete.setImeOptions(searchView.f5640i0);
            searchView.f5639h0 = false;
        }
        toolbar.removeView(toolbar.f5720q);
        toolbar.removeView(toolbar.f5719p);
        toolbar.f5720q = null;
        ArrayList arrayList = toolbar.f5705M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f8642j = null;
        toolbar.requestLayout();
        menuItemC2372j.f8216B = false;
        menuItemC2372j.f8230n.m4680o(false);
        return true;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: f */
    public final void mo4650f() {
        if (this.f8642j != null) {
            MenuC2371i menuC2371i = this.f8641i;
            if (menuC2371i != null) {
                int size = menuC2371i.f8200f.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (this.f8641i.getItem(i4) == this.f8642j) {
                        return;
                    }
                }
            }
            mo4692e(this.f8642j);
        }
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: i */
    public final void mo4693i(Context context, MenuC2371i menuC2371i) {
        MenuItemC2372j menuItemC2372j;
        MenuC2371i menuC2371i2 = this.f8641i;
        if (menuC2371i2 != null && (menuItemC2372j = this.f8642j) != null) {
            menuC2371i2.mo4669d(menuItemC2372j);
        }
        this.f8641i = menuC2371i;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: j */
    public final boolean mo4653j() {
        return false;
    }
}
