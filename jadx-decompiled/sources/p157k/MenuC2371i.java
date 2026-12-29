package p157k;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p076Q0.AbstractC1259a;
import p113a1.AbstractC1585C;
import p158k0.C2396o;
import p162l.InterfaceC2487j;

/* JADX INFO: renamed from: k.i */
/* JADX INFO: loaded from: classes.dex */
public class MenuC2371i implements Menu {

    /* JADX INFO: renamed from: u */
    public static final int[] f8194u = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    public final Context f8195a;

    /* JADX INFO: renamed from: b */
    public final Resources f8196b;

    /* JADX INFO: renamed from: c */
    public boolean f8197c;

    /* JADX INFO: renamed from: d */
    public final boolean f8198d;

    /* JADX INFO: renamed from: e */
    public C2396o f8199e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f8200f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f8201g;

    /* JADX INFO: renamed from: h */
    public boolean f8202h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f8203i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f8204j;

    /* JADX INFO: renamed from: k */
    public boolean f8205k;

    /* JADX INFO: renamed from: l */
    public CharSequence f8206l;

    /* JADX INFO: renamed from: s */
    public MenuItemC2372j f8213s;

    /* JADX INFO: renamed from: m */
    public boolean f8207m = false;

    /* JADX INFO: renamed from: n */
    public boolean f8208n = false;

    /* JADX INFO: renamed from: o */
    public boolean f8209o = false;

    /* JADX INFO: renamed from: p */
    public boolean f8210p = false;

    /* JADX INFO: renamed from: q */
    public final ArrayList f8211q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public final CopyOnWriteArrayList f8212r = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: t */
    public boolean f8214t = false;

    public MenuC2371i(Context context) {
        boolean zM3000b;
        boolean z4 = false;
        this.f8195a = context;
        Resources resources = context.getResources();
        this.f8196b = resources;
        this.f8200f = new ArrayList();
        this.f8201g = new ArrayList();
        this.f8202h = true;
        this.f8203i = new ArrayList();
        this.f8204j = new ArrayList();
        this.f8205k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                zM3000b = AbstractC1585C.m3000b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zM3000b = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zM3000b) {
                z4 = true;
            }
        }
        this.f8198d = z4;
    }

    /* JADX INFO: renamed from: a */
    public final MenuItemC2372j m4666a(int i4, int i5, int i6, CharSequence charSequence) {
        int i7;
        int i8 = ((-65536) & i6) >> 16;
        if (i8 < 0 || i8 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i9 = (f8194u[i8] << 16) | (65535 & i6);
        MenuItemC2372j menuItemC2372j = new MenuItemC2372j(this, i4, i5, i6, i9, charSequence);
        ArrayList arrayList = this.f8200f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((MenuItemC2372j) arrayList.get(size)).f8220d <= i9) {
                i7 = size + 1;
                arrayList.add(i7, menuItemC2372j);
                m4680o(true);
                return menuItemC2372j;
            }
        }
        i7 = 0;
        arrayList.add(i7, menuItemC2372j);
        m4680o(true);
        return menuItemC2372j;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m4666a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i4, int i5, int i6, ComponentName componentName, Intent[] intentArr, Intent intent, int i7, MenuItem[] menuItemArr) {
        int i8;
        PackageManager packageManager = this.f8195a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i7 & 1) == 0) {
            removeGroup(i4);
        }
        for (int i9 = 0; i9 < size; i9++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i9);
            int i10 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i10 < 0 ? intent : intentArr[i10]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItemC2372j menuItemC2372jM4666a = m4666a(i4, i5, i6, resolveInfo.loadLabel(packageManager));
            menuItemC2372jM4666a.setIcon(resolveInfo.loadIcon(packageManager));
            menuItemC2372jM4666a.f8223g = intent2;
            if (menuItemArr != null && (i8 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i8] = menuItemC2372jM4666a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public final void m4667b(InterfaceC2377o interfaceC2377o, Context context) {
        this.f8212r.add(new WeakReference(interfaceC2377o));
        interfaceC2377o.mo4693i(context, this);
        this.f8205k = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m4668c(boolean z4) {
        if (this.f8210p) {
            return;
        }
        this.f8210p = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8212r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC2377o interfaceC2377o = (InterfaceC2377o) weakReference.get();
            if (interfaceC2377o == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC2377o.mo4647b(this, z4);
            }
        }
        this.f8210p = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        MenuItemC2372j menuItemC2372j = this.f8213s;
        if (menuItemC2372j != null) {
            mo4669d(menuItemC2372j);
        }
        this.f8200f.clear();
        m4680o(true);
    }

    public final void clearHeader() {
        this.f8206l = null;
        m4680o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m4668c(true);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo4669d(MenuItemC2372j menuItemC2372j) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8212r;
        boolean zMo4692e = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f8213s == menuItemC2372j) {
            m4684s();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC2377o interfaceC2377o = (InterfaceC2377o) weakReference.get();
                if (interfaceC2377o != null) {
                    zMo4692e = interfaceC2377o.mo4692e(menuItemC2372j);
                    if (zMo4692e) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            m4683r();
            if (zMo4692e) {
                this.f8213s = null;
            }
        }
        return zMo4692e;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo4670e(MenuC2371i menuC2371i, MenuItem menuItem) {
        InterfaceC2487j interfaceC2487j;
        C2396o c2396o = this.f8199e;
        if (c2396o == null || (interfaceC2487j = ((ActionMenuView) c2396o.f8324j).f5594F) == null) {
            return false;
        }
        ((Toolbar) ((C2396o) interfaceC2487j).f8324j).getClass();
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo4671f(MenuItemC2372j menuItemC2372j) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8212r;
        boolean zMo4691a = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m4684s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC2377o interfaceC2377o = (InterfaceC2377o) weakReference.get();
            if (interfaceC2377o != null) {
                zMo4691a = interfaceC2377o.mo4691a(menuItemC2372j);
                if (zMo4691a) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        m4683r();
        if (zMo4691a) {
            this.f8213s = menuItemC2372j;
        }
        return zMo4691a;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i4) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f8200f;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayList.get(i5);
            if (menuItemC2372j.f8217a == i4) {
                return menuItemC2372j;
            }
            if (menuItemC2372j.hasSubMenu() && (menuItemFindItem = menuItemC2372j.f8231o.findItem(i4)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final MenuItemC2372j m4672g(int i4, KeyEvent keyEvent) {
        ArrayList arrayList = this.f8211q;
        arrayList.clear();
        m4673h(arrayList, i4, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (MenuItemC2372j) arrayList.get(0);
        }
        boolean zMo4678m = mo4678m();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayList.get(i5);
            char c2 = zMo4678m ? menuItemC2372j.f8226j : menuItemC2372j.f8224h;
            char[] cArr = keyData.meta;
            if ((c2 == cArr[0] && (metaState & 2) == 0) || ((c2 == cArr[2] && (metaState & 2) != 0) || (zMo4678m && c2 == '\b' && i4 == 67))) {
                return menuItemC2372j;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i4) {
        return (MenuItem) this.f8200f.get(i4);
    }

    /* JADX INFO: renamed from: h */
    public final void m4673h(List list, int i4, KeyEvent keyEvent) {
        boolean zMo4678m = mo4678m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i4 == 67) {
            ArrayList arrayList = this.f8200f;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayList.get(i5);
                if (menuItemC2372j.hasSubMenu()) {
                    menuItemC2372j.f8231o.m4673h(list, i4, keyEvent);
                }
                char c2 = zMo4678m ? menuItemC2372j.f8226j : menuItemC2372j.f8224h;
                if ((modifiers & 69647) == ((zMo4678m ? menuItemC2372j.f8227k : menuItemC2372j.f8225i) & 69647) && c2 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c2 == cArr[0] || c2 == cArr[2] || (zMo4678m && c2 == '\b' && i4 == 67)) && menuItemC2372j.isEnabled()) {
                        list.add(menuItemC2372j);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f8200f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((MenuItemC2372j) arrayList.get(i4)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m4674i() {
        ArrayList arrayListM4676k = m4676k();
        if (this.f8205k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8212r;
            boolean zMo4653j = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC2377o interfaceC2377o = (InterfaceC2377o) weakReference.get();
                if (interfaceC2377o == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo4653j |= interfaceC2377o.mo4653j();
                }
            }
            ArrayList arrayList = this.f8203i;
            ArrayList arrayList2 = this.f8204j;
            if (zMo4653j) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM4676k.size();
                for (int i4 = 0; i4 < size; i4++) {
                    MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayListM4676k.get(i4);
                    if ((menuItemC2372j.f8240x & 32) == 32) {
                        arrayList.add(menuItemC2372j);
                    } else {
                        arrayList2.add(menuItemC2372j);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m4676k());
            }
            this.f8205k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i4, KeyEvent keyEvent) {
        return m4672g(i4, keyEvent) != null;
    }

    /* JADX INFO: renamed from: j */
    public MenuC2371i mo4675j() {
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final ArrayList m4676k() {
        boolean z4 = this.f8202h;
        ArrayList arrayList = this.f8201g;
        if (!z4) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f8200f;
        int size = arrayList2.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayList2.get(i4);
            if (menuItemC2372j.isVisible()) {
                arrayList.add(menuItemC2372j);
            }
        }
        this.f8202h = false;
        this.f8205k = true;
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo4677l() {
        return this.f8214t;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo4678m() {
        return this.f8197c;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo4679n() {
        return this.f8198d;
    }

    /* JADX INFO: renamed from: o */
    public final void m4680o(boolean z4) {
        if (this.f8207m) {
            this.f8208n = true;
            if (z4) {
                this.f8209o = true;
                return;
            }
            return;
        }
        if (z4) {
            this.f8202h = true;
            this.f8205k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8212r;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m4684s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC2377o interfaceC2377o = (InterfaceC2377o) weakReference.get();
            if (interfaceC2377o == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC2377o.mo4650f();
            }
        }
        m4683r();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m4681p(MenuItem menuItem, AbstractC2373k abstractC2373k, int i4) {
        boolean zExpandActionView;
        MenuItemC2372j menuItemC2372j = (MenuItemC2372j) menuItem;
        boolean zMo4648c = false;
        if (menuItemC2372j == null || !menuItemC2372j.isEnabled()) {
            return false;
        }
        MenuC2371i menuC2371i = menuItemC2372j.f8230n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = menuItemC2372j.f8232p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(menuItemC2372j)) && !menuC2371i.mo4670e(menuC2371i, menuItemC2372j)) {
            Intent intent = menuItemC2372j.f8223g;
            if (intent != null) {
                try {
                    menuC2371i.f8195a.startActivity(intent);
                    zExpandActionView = true;
                } catch (ActivityNotFoundException e2) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e2);
                    zExpandActionView = false;
                }
            }
            zExpandActionView = false;
        } else {
            zExpandActionView = true;
        }
        if ((menuItemC2372j.f8241y & 8) != 0 && menuItemC2372j.f8242z != null) {
            zExpandActionView |= menuItemC2372j.expandActionView();
            if (zExpandActionView) {
                m4668c(true);
            }
        } else if (menuItemC2372j.hasSubMenu()) {
            if ((i4 & 4) == 0) {
                m4668c(false);
            }
            if (!menuItemC2372j.hasSubMenu()) {
                SubMenuC2381s subMenuC2381s = new SubMenuC2381s(this.f8195a, this, menuItemC2372j);
                menuItemC2372j.f8231o = subMenuC2381s;
                subMenuC2381s.setHeaderTitle(menuItemC2372j.f8221e);
            }
            SubMenuC2381s subMenuC2381s2 = menuItemC2372j.f8231o;
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8212r;
            if (!copyOnWriteArrayList.isEmpty()) {
                zMo4648c = abstractC2373k != null ? abstractC2373k.mo4648c(subMenuC2381s2) : false;
                for (WeakReference weakReference : copyOnWriteArrayList) {
                    InterfaceC2377o interfaceC2377o = (InterfaceC2377o) weakReference.get();
                    if (interfaceC2377o == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zMo4648c) {
                        zMo4648c = interfaceC2377o.mo4648c(subMenuC2381s2);
                    }
                }
            }
            zExpandActionView |= zMo4648c;
            if (!zExpandActionView) {
                m4668c(true);
            }
        } else if ((i4 & 1) == 0) {
            m4668c(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i4, int i5) {
        return m4681p(findItem(i4), null, i5);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i4, KeyEvent keyEvent, int i5) {
        MenuItemC2372j menuItemC2372jM4672g = m4672g(i4, keyEvent);
        boolean zM4681p = menuItemC2372jM4672g != null ? m4681p(menuItemC2372jM4672g, null, i5) : false;
        if ((i5 & 2) != 0) {
            m4668c(true);
        }
        return zM4681p;
    }

    /* JADX INFO: renamed from: q */
    public final void m4682q(int i4, CharSequence charSequence, int i5, View view) {
        if (view != null) {
            this.f8206l = null;
        } else {
            if (i4 > 0) {
                this.f8206l = this.f8196b.getText(i4);
            } else if (charSequence != null) {
                this.f8206l = charSequence;
            }
            if (i5 > 0) {
                AbstractC1259a.m2254b(this.f8195a, i5);
            }
        }
        m4680o(false);
    }

    /* JADX INFO: renamed from: r */
    public final void m4683r() {
        this.f8207m = false;
        if (this.f8208n) {
            this.f8208n = false;
            m4680o(this.f8209o);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i4) {
        ArrayList arrayList = this.f8200f;
        int size = arrayList.size();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            } else if (((MenuItemC2372j) arrayList.get(i6)).f8218b == i4) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 >= 0) {
            int size2 = arrayList.size() - i6;
            while (true) {
                int i7 = i5 + 1;
                if (i5 >= size2 || ((MenuItemC2372j) arrayList.get(i6)).f8218b != i4) {
                    break;
                }
                if (i6 >= 0) {
                    ArrayList arrayList2 = this.f8200f;
                    if (i6 < arrayList2.size()) {
                        arrayList2.remove(i6);
                    }
                }
                i5 = i7;
            }
            m4680o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i4) {
        ArrayList arrayList = this.f8200f;
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (((MenuItemC2372j) arrayList.get(i5)).f8217a == i4) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 >= 0) {
            ArrayList arrayList2 = this.f8200f;
            if (i5 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i5);
            m4680o(true);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m4684s() {
        if (this.f8207m) {
            return;
        }
        this.f8207m = true;
        this.f8208n = false;
        this.f8209o = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i4, boolean z4, boolean z5) {
        ArrayList arrayList = this.f8200f;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayList.get(i5);
            if (menuItemC2372j.f8218b == i4) {
                menuItemC2372j.f8240x = (menuItemC2372j.f8240x & (-5)) | (z5 ? 4 : 0);
                menuItemC2372j.setCheckable(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z4) {
        this.f8214t = z4;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i4, boolean z4) {
        ArrayList arrayList = this.f8200f;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayList.get(i5);
            if (menuItemC2372j.f8218b == i4) {
                menuItemC2372j.setEnabled(z4);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i4, boolean z4) {
        ArrayList arrayList = this.f8200f;
        int size = arrayList.size();
        boolean z5 = false;
        for (int i5 = 0; i5 < size; i5++) {
            MenuItemC2372j menuItemC2372j = (MenuItemC2372j) arrayList.get(i5);
            if (menuItemC2372j.f8218b == i4) {
                int i6 = menuItemC2372j.f8240x;
                int i7 = (i6 & (-9)) | (z4 ? 0 : 8);
                menuItemC2372j.f8240x = i7;
                if (i6 != i7) {
                    z5 = true;
                }
            }
        }
        if (z5) {
            m4680o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.f8197c = z4;
        m4680o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f8200f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4) {
        return m4666a(0, 0, 0, this.f8196b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4) {
        return addSubMenu(0, 0, 0, this.f8196b.getString(i4));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4, int i5, int i6, CharSequence charSequence) {
        return m4666a(i4, i5, i6, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4, int i5, int i6, CharSequence charSequence) {
        MenuItemC2372j menuItemC2372jM4666a = m4666a(i4, i5, i6, charSequence);
        SubMenuC2381s subMenuC2381s = new SubMenuC2381s(this.f8195a, this, menuItemC2372jM4666a);
        menuItemC2372jM4666a.f8231o = subMenuC2381s;
        subMenuC2381s.setHeaderTitle(menuItemC2372jM4666a.f8221e);
        return subMenuC2381s;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4, int i5, int i6, int i7) {
        return m4666a(i4, i5, i6, this.f8196b.getString(i7));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4, int i5, int i6, int i7) {
        return addSubMenu(i4, i5, i6, this.f8196b.getString(i7));
    }
}
