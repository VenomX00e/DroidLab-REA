package p113a1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;

/* JADX INFO: renamed from: a1.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1612f {
    /* JADX INFO: renamed from: a */
    public static int m3101a(MenuItem menuItem) {
        return menuItem.getAlphabeticModifiers();
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m3102b(MenuItem menuItem) {
        return menuItem.getContentDescription();
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m3103c(MenuItem menuItem) {
        return menuItem.getIconTintList();
    }

    /* JADX INFO: renamed from: d */
    public static PorterDuff.Mode m3104d(MenuItem menuItem) {
        return menuItem.getIconTintMode();
    }

    /* JADX INFO: renamed from: e */
    public static int m3105e(MenuItem menuItem) {
        return menuItem.getNumericModifiers();
    }

    /* JADX INFO: renamed from: f */
    public static CharSequence m3106f(MenuItem menuItem) {
        return menuItem.getTooltipText();
    }

    /* JADX INFO: renamed from: g */
    public static MenuItem m3107g(MenuItem menuItem, char c2, int i4) {
        return menuItem.setAlphabeticShortcut(c2, i4);
    }

    /* JADX INFO: renamed from: h */
    public static MenuItem m3108h(MenuItem menuItem, CharSequence charSequence) {
        return menuItem.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: i */
    public static MenuItem m3109i(MenuItem menuItem, ColorStateList colorStateList) {
        return menuItem.setIconTintList(colorStateList);
    }

    /* JADX INFO: renamed from: j */
    public static MenuItem m3110j(MenuItem menuItem, PorterDuff.Mode mode) {
        return menuItem.setIconTintMode(mode);
    }

    /* JADX INFO: renamed from: k */
    public static MenuItem m3111k(MenuItem menuItem, char c2, int i4) {
        return menuItem.setNumericShortcut(c2, i4);
    }

    /* JADX INFO: renamed from: l */
    public static MenuItem m3112l(MenuItem menuItem, char c2, char c4, int i4, int i5) {
        return menuItem.setShortcut(c2, c4, i4, i5);
    }

    /* JADX INFO: renamed from: m */
    public static MenuItem m3113m(MenuItem menuItem, CharSequence charSequence) {
        return menuItem.setTooltipText(charSequence);
    }
}
