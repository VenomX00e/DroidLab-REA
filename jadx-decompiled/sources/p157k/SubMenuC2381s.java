package p157k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: k.s */
/* JADX INFO: loaded from: classes.dex */
public final class SubMenuC2381s extends MenuC2371i implements SubMenu {

    /* JADX INFO: renamed from: v */
    public final MenuC2371i f8275v;

    /* JADX INFO: renamed from: w */
    public final MenuItemC2372j f8276w;

    public SubMenuC2381s(Context context, MenuC2371i menuC2371i, MenuItemC2372j menuItemC2372j) {
        super(context);
        this.f8275v = menuC2371i;
        this.f8276w = menuItemC2372j;
    }

    @Override // p157k.MenuC2371i
    /* JADX INFO: renamed from: d */
    public final boolean mo4669d(MenuItemC2372j menuItemC2372j) {
        return this.f8275v.mo4669d(menuItemC2372j);
    }

    @Override // p157k.MenuC2371i
    /* JADX INFO: renamed from: e */
    public final boolean mo4670e(MenuC2371i menuC2371i, MenuItem menuItem) {
        super.mo4670e(menuC2371i, menuItem);
        return this.f8275v.mo4670e(menuC2371i, menuItem);
    }

    @Override // p157k.MenuC2371i
    /* JADX INFO: renamed from: f */
    public final boolean mo4671f(MenuItemC2372j menuItemC2372j) {
        return this.f8275v.mo4671f(menuItemC2372j);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f8276w;
    }

    @Override // p157k.MenuC2371i
    /* JADX INFO: renamed from: j */
    public final MenuC2371i mo4675j() {
        return this.f8275v.mo4675j();
    }

    @Override // p157k.MenuC2371i
    /* JADX INFO: renamed from: l */
    public final boolean mo4677l() {
        return this.f8275v.mo4677l();
    }

    @Override // p157k.MenuC2371i
    /* JADX INFO: renamed from: m */
    public final boolean mo4678m() {
        return this.f8275v.mo4678m();
    }

    @Override // p157k.MenuC2371i
    /* JADX INFO: renamed from: n */
    public final boolean mo4679n() {
        return this.f8275v.mo4679n();
    }

    @Override // p157k.MenuC2371i, android.view.Menu
    public final void setGroupDividerEnabled(boolean z4) {
        this.f8275v.setGroupDividerEnabled(z4);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m4682q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m4682q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m4682q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f8276w.setIcon(drawable);
        return this;
    }

    @Override // p157k.MenuC2371i, android.view.Menu
    public final void setQwertyMode(boolean z4) {
        this.f8275v.setQwertyMode(z4);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i4) {
        m4682q(0, null, i4, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i4) {
        m4682q(i4, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i4) {
        this.f8276w.setIcon(i4);
        return this;
    }
}
