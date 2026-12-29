package p157k;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import p092U0.AbstractC1404a;
import p143h.AbstractC2135a;

/* JADX INFO: renamed from: k.j */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemC2372j implements MenuItem {

    /* JADX INFO: renamed from: A */
    public MenuItem.OnActionExpandListener f8215A;

    /* JADX INFO: renamed from: a */
    public final int f8217a;

    /* JADX INFO: renamed from: b */
    public final int f8218b;

    /* JADX INFO: renamed from: c */
    public final int f8219c;

    /* JADX INFO: renamed from: d */
    public final int f8220d;

    /* JADX INFO: renamed from: e */
    public CharSequence f8221e;

    /* JADX INFO: renamed from: f */
    public CharSequence f8222f;

    /* JADX INFO: renamed from: g */
    public Intent f8223g;

    /* JADX INFO: renamed from: h */
    public char f8224h;

    /* JADX INFO: renamed from: j */
    public char f8226j;

    /* JADX INFO: renamed from: l */
    public Drawable f8228l;

    /* JADX INFO: renamed from: n */
    public final MenuC2371i f8230n;

    /* JADX INFO: renamed from: o */
    public SubMenuC2381s f8231o;

    /* JADX INFO: renamed from: p */
    public MenuItem.OnMenuItemClickListener f8232p;

    /* JADX INFO: renamed from: q */
    public CharSequence f8233q;

    /* JADX INFO: renamed from: r */
    public CharSequence f8234r;

    /* JADX INFO: renamed from: z */
    public View f8242z;

    /* JADX INFO: renamed from: i */
    public int f8225i = 4096;

    /* JADX INFO: renamed from: k */
    public int f8227k = 4096;

    /* JADX INFO: renamed from: m */
    public int f8229m = 0;

    /* JADX INFO: renamed from: s */
    public ColorStateList f8235s = null;

    /* JADX INFO: renamed from: t */
    public PorterDuff.Mode f8236t = null;

    /* JADX INFO: renamed from: u */
    public boolean f8237u = false;

    /* JADX INFO: renamed from: v */
    public boolean f8238v = false;

    /* JADX INFO: renamed from: w */
    public boolean f8239w = false;

    /* JADX INFO: renamed from: x */
    public int f8240x = 16;

    /* JADX INFO: renamed from: B */
    public boolean f8216B = false;

    /* JADX INFO: renamed from: y */
    public int f8241y = 0;

    public MenuItemC2372j(MenuC2371i menuC2371i, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        this.f8230n = menuC2371i;
        this.f8217a = i5;
        this.f8218b = i4;
        this.f8219c = i6;
        this.f8220d = i7;
        this.f8221e = charSequence;
    }

    /* JADX INFO: renamed from: a */
    public static void m4685a(StringBuilder sb, int i4, int i5, String str) {
        if ((i4 & i5) == i5) {
            sb.append(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Drawable m4686b(Drawable drawable) {
        if (drawable != null && this.f8239w && (this.f8237u || this.f8238v)) {
            drawable = drawable.mutate();
            if (this.f8237u) {
                AbstractC1404a.m2493h(drawable, this.f8235s);
            }
            if (this.f8238v) {
                AbstractC1404a.m2494i(drawable, this.f8236t);
            }
            this.f8239w = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: c */
    public final MenuItemC2372j m4687c(CharSequence charSequence) {
        this.f8233q = charSequence;
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f8241y & 8) == 0) {
            return false;
        }
        if (this.f8242z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f8215A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f8230n.mo4669d(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m4688d(boolean z4) {
        if (z4) {
            this.f8240x |= 32;
        } else {
            this.f8240x &= -33;
        }
    }

    /* JADX INFO: renamed from: e */
    public final MenuItemC2372j m4689e(CharSequence charSequence) {
        this.f8234r = charSequence;
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if ((this.f8241y & 8) == 0 || this.f8242z == null) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f8215A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f8230n.mo4671f(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f8242z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f8227k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f8226j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f8233q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f8218b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f8228l;
        if (drawable != null) {
            return m4686b(drawable);
        }
        int i4 = this.f8229m;
        if (i4 == 0) {
            return null;
        }
        Drawable drawableM4324a = AbstractC2135a.m4324a(this.f8230n.f8195a, i4);
        this.f8229m = 0;
        this.f8228l = drawableM4324a;
        return m4686b(drawableM4324a);
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f8235s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f8236t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f8223g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f8217a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f8225i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f8224h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f8219c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f8231o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f8221e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f8222f;
        return charSequence != null ? charSequence : this.f8221e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f8234r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f8231o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f8216B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f8240x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f8240x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f8240x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f8240x & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i4;
        this.f8242z = view;
        if (view != null && view.getId() == -1 && (i4 = this.f8217a) > 0) {
            view.setId(i4);
        }
        MenuC2371i menuC2371i = this.f8230n;
        menuC2371i.f8205k = true;
        menuC2371i.m4680o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        if (this.f8226j == c2) {
            return this;
        }
        this.f8226j = Character.toLowerCase(c2);
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z4) {
        int i4 = this.f8240x;
        int i5 = (z4 ? 1 : 0) | (i4 & (-2));
        this.f8240x = i5;
        if (i4 != i5) {
            this.f8230n.m4680o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z4) {
        int i4 = this.f8240x;
        if ((i4 & 4) == 0) {
            int i5 = (i4 & (-3)) | (z4 ? 2 : 0);
            this.f8240x = i5;
            if (i4 != i5) {
                this.f8230n.m4680o(false);
            }
            return this;
        }
        MenuC2371i menuC2371i = this.f8230n;
        ArrayList arrayList = menuC2371i.f8200f;
        int size = arrayList.size();
        menuC2371i.m4684s();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayList.get(i6);
            if (menuItemC2372j.f8218b == this.f8218b && (menuItemC2372j.f8240x & 4) != 0 && menuItemC2372j.isCheckable()) {
                boolean z5 = menuItemC2372j == this;
                int i7 = menuItemC2372j.f8240x;
                int i8 = (z5 ? 2 : 0) | (i7 & (-3));
                menuItemC2372j.f8240x = i8;
                if (i7 != i8) {
                    menuItemC2372j.f8230n.m4680o(false);
                }
            }
        }
        menuC2371i.m4683r();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        m4687c(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z4) {
        if (z4) {
            this.f8240x |= 16;
        } else {
            this.f8240x &= -17;
        }
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f8229m = 0;
        this.f8228l = drawable;
        this.f8239w = true;
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f8235s = colorStateList;
        this.f8237u = true;
        this.f8239w = true;
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f8236t = mode;
        this.f8238v = true;
        this.f8239w = true;
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f8223g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        if (this.f8224h == c2) {
            return this;
        }
        this.f8224h = c2;
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f8215A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f8232p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c4) {
        this.f8224h = c2;
        this.f8226j = Character.toLowerCase(c4);
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i4) {
        int i5 = i4 & 3;
        if (i5 != 0 && i5 != 1 && i5 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f8241y = i4;
        MenuC2371i menuC2371i = this.f8230n;
        menuC2371i.f8205k = true;
        menuC2371i.m4680o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i4) {
        setShowAsAction(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f8221e = charSequence;
        this.f8230n.m4680o(false);
        SubMenuC2381s subMenuC2381s = this.f8231o;
        if (subMenuC2381s != null) {
            subMenuC2381s.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f8222f = charSequence;
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        m4689e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z4) {
        int i4 = this.f8240x;
        int i5 = (z4 ? 0 : 8) | (i4 & (-9));
        this.f8240x = i5;
        if (i4 != i5) {
            MenuC2371i menuC2371i = this.f8230n;
            menuC2371i.f8202h = true;
            menuC2371i.m4680o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f8221e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i4) {
        if (this.f8226j == c2 && this.f8227k == i4) {
            return this;
        }
        this.f8226j = Character.toLowerCase(c2);
        this.f8227k = KeyEvent.normalizeMetaState(i4);
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i4) {
        if (this.f8224h == c2 && this.f8225i == i4) {
            return this;
        }
        this.f8224h = c2;
        this.f8225i = KeyEvent.normalizeMetaState(i4);
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c4, int i4, int i5) {
        this.f8224h = c2;
        this.f8225i = KeyEvent.normalizeMetaState(i4);
        this.f8226j = Character.toLowerCase(c4);
        this.f8227k = KeyEvent.normalizeMetaState(i5);
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i4) {
        this.f8228l = null;
        this.f8229m = i4;
        this.f8239w = true;
        this.f8230n.m4680o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i4) {
        setTitle(this.f8230n.f8195a.getString(i4));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i4) {
        int i5;
        Context context = this.f8230n.f8195a;
        View viewInflate = LayoutInflater.from(context).inflate(i4, (ViewGroup) new LinearLayout(context), false);
        this.f8242z = viewInflate;
        if (viewInflate != null && viewInflate.getId() == -1 && (i5 = this.f8217a) > 0) {
            viewInflate.setId(i5);
        }
        MenuC2371i menuC2371i = this.f8230n;
        menuC2371i.f8205k = true;
        menuC2371i.m4680o(true);
        return this;
    }
}
