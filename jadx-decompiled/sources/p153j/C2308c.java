package p153j;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import p113a1.AbstractC1612f;
import p157k.MenuItemC2372j;

/* JADX INFO: renamed from: j.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2308c {

    /* JADX INFO: renamed from: A */
    public CharSequence f7991A;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ C2309d f7994D;

    /* JADX INFO: renamed from: a */
    public final Menu f7995a;

    /* JADX INFO: renamed from: h */
    public boolean f8002h;

    /* JADX INFO: renamed from: i */
    public int f8003i;

    /* JADX INFO: renamed from: j */
    public int f8004j;

    /* JADX INFO: renamed from: k */
    public CharSequence f8005k;

    /* JADX INFO: renamed from: l */
    public CharSequence f8006l;

    /* JADX INFO: renamed from: m */
    public int f8007m;

    /* JADX INFO: renamed from: n */
    public char f8008n;

    /* JADX INFO: renamed from: o */
    public int f8009o;

    /* JADX INFO: renamed from: p */
    public char f8010p;

    /* JADX INFO: renamed from: q */
    public int f8011q;

    /* JADX INFO: renamed from: r */
    public int f8012r;

    /* JADX INFO: renamed from: s */
    public boolean f8013s;

    /* JADX INFO: renamed from: t */
    public boolean f8014t;

    /* JADX INFO: renamed from: u */
    public boolean f8015u;

    /* JADX INFO: renamed from: v */
    public int f8016v;

    /* JADX INFO: renamed from: w */
    public int f8017w;

    /* JADX INFO: renamed from: x */
    public String f8018x;

    /* JADX INFO: renamed from: y */
    public String f8019y;

    /* JADX INFO: renamed from: z */
    public CharSequence f8020z;

    /* JADX INFO: renamed from: B */
    public ColorStateList f7992B = null;

    /* JADX INFO: renamed from: C */
    public PorterDuff.Mode f7993C = null;

    /* JADX INFO: renamed from: b */
    public int f7996b = 0;

    /* JADX INFO: renamed from: c */
    public int f7997c = 0;

    /* JADX INFO: renamed from: d */
    public int f7998d = 0;

    /* JADX INFO: renamed from: e */
    public int f7999e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f8000f = true;

    /* JADX INFO: renamed from: g */
    public boolean f8001g = true;

    public C2308c(C2309d c2309d, Menu menu) {
        this.f7994D = c2309d;
        this.f7995a = menu;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4478a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f7994D.f8025c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e2) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4479b(MenuItem menuItem) {
        boolean z4 = false;
        menuItem.setChecked(this.f8013s).setVisible(this.f8014t).setEnabled(this.f8015u).setCheckable(this.f8012r >= 1).setTitleCondensed(this.f8006l).setIcon(this.f8007m);
        int i4 = this.f8016v;
        if (i4 >= 0) {
            menuItem.setShowAsAction(i4);
        }
        String str = this.f8019y;
        C2309d c2309d = this.f7994D;
        if (str != null) {
            if (c2309d.f8025c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c2309d.f8026d == null) {
                c2309d.f8026d = C2309d.m4480a(c2309d.f8025c);
            }
            Object obj = c2309d.f8026d;
            String str2 = this.f8019y;
            MenuItemOnMenuItemClickListenerC2307b menuItemOnMenuItemClickListenerC2307b = new MenuItemOnMenuItemClickListenerC2307b();
            menuItemOnMenuItemClickListenerC2307b.f7989a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC2307b.f7990b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC2307b.f7988c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC2307b);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }
        boolean z5 = menuItem instanceof MenuItemC2372j;
        if (z5) {
        }
        if (this.f8012r >= 2 && z5) {
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) menuItem;
            menuItemC2372j.f8240x = (menuItemC2372j.f8240x & (-5)) | 4;
        }
        String str3 = this.f8018x;
        if (str3 != null) {
            menuItem.setActionView((View) m4478a(str3, C2309d.f8021e, c2309d.f8023a));
            z4 = true;
        }
        int i5 = this.f8017w;
        if (i5 > 0) {
            if (z4) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i5);
            }
        }
        CharSequence charSequence = this.f8020z;
        boolean z6 = menuItem instanceof MenuItemC2372j;
        if (z6) {
            ((MenuItemC2372j) menuItem).m4687c(charSequence);
        } else {
            AbstractC1612f.m3108h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f7991A;
        if (z6) {
            ((MenuItemC2372j) menuItem).m4689e(charSequence2);
        } else {
            AbstractC1612f.m3113m(menuItem, charSequence2);
        }
        char c2 = this.f8008n;
        int i6 = this.f8009o;
        if (z6) {
            ((MenuItemC2372j) menuItem).setAlphabeticShortcut(c2, i6);
        } else {
            AbstractC1612f.m3107g(menuItem, c2, i6);
        }
        char c4 = this.f8010p;
        int i7 = this.f8011q;
        if (z6) {
            ((MenuItemC2372j) menuItem).setNumericShortcut(c4, i7);
        } else {
            AbstractC1612f.m3111k(menuItem, c4, i7);
        }
        PorterDuff.Mode mode = this.f7993C;
        if (mode != null) {
            if (z6) {
                ((MenuItemC2372j) menuItem).setIconTintMode(mode);
            } else {
                AbstractC1612f.m3110j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f7992B;
        if (colorStateList != null) {
            if (z6) {
                ((MenuItemC2372j) menuItem).setIconTintList(colorStateList);
            } else {
                AbstractC1612f.m3109i(menuItem, colorStateList);
            }
        }
    }
}
