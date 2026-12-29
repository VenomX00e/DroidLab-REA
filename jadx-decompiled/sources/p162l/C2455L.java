package p162l;

import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import p106Y2.C1496k;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;

/* JADX INFO: renamed from: l.L */
/* JADX INFO: loaded from: classes.dex */
public final class C2455L extends AbstractC2452I implements InterfaceC2453J {

    /* JADX INFO: renamed from: H */
    public static final Method f8524H;

    /* JADX INFO: renamed from: G */
    public C1496k f8525G;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f8524H = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // p162l.InterfaceC2453J
    /* JADX INFO: renamed from: a */
    public final void mo2693a(MenuC2371i menuC2371i, MenuItemC2372j menuItemC2372j) {
        C1496k c1496k = this.f8525G;
        if (c1496k != null) {
            c1496k.mo2693a(menuC2371i, menuItemC2372j);
        }
    }

    @Override // p162l.InterfaceC2453J
    /* JADX INFO: renamed from: c */
    public final void mo2694c(MenuC2371i menuC2371i, MenuItem menuItem) {
        C1496k c1496k = this.f8525G;
        if (c1496k != null) {
            c1496k.mo2694c(menuC2371i, menuItem);
        }
    }
}
