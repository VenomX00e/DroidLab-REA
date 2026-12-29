package p157k;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import p018D2.ViewOnAttachStateChangeListenerC0368x;
import p106Y2.C1496k;
import p113a1.AbstractC1583A;
import p162l.C2454K;
import p162l.C2455L;
import p162l.C2499p;

/* JADX INFO: renamed from: k.f */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC2368f extends AbstractC2373k implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: A */
    public int f8163A;

    /* JADX INFO: renamed from: B */
    public int f8164B;

    /* JADX INFO: renamed from: D */
    public boolean f8166D;

    /* JADX INFO: renamed from: E */
    public InterfaceC2376n f8167E;

    /* JADX INFO: renamed from: F */
    public ViewTreeObserver f8168F;

    /* JADX INFO: renamed from: G */
    public PopupWindow.OnDismissListener f8169G;

    /* JADX INFO: renamed from: H */
    public boolean f8170H;

    /* JADX INFO: renamed from: j */
    public final Context f8171j;

    /* JADX INFO: renamed from: k */
    public final int f8172k;

    /* JADX INFO: renamed from: l */
    public final int f8173l;

    /* JADX INFO: renamed from: m */
    public final boolean f8174m;

    /* JADX INFO: renamed from: n */
    public final Handler f8175n;

    /* JADX INFO: renamed from: v */
    public View f8183v;

    /* JADX INFO: renamed from: w */
    public View f8184w;

    /* JADX INFO: renamed from: x */
    public int f8185x;

    /* JADX INFO: renamed from: y */
    public boolean f8186y;

    /* JADX INFO: renamed from: z */
    public boolean f8187z;

    /* JADX INFO: renamed from: o */
    public final ArrayList f8176o = new ArrayList();

    /* JADX INFO: renamed from: p */
    public final ArrayList f8177p = new ArrayList();

    /* JADX INFO: renamed from: q */
    public final ViewTreeObserverOnGlobalLayoutListenerC2365c f8178q = new ViewTreeObserverOnGlobalLayoutListenerC2365c(this, 0);

    /* JADX INFO: renamed from: r */
    public final ViewOnAttachStateChangeListenerC0368x f8179r = new ViewOnAttachStateChangeListenerC0368x(1, this);

    /* JADX INFO: renamed from: s */
    public final C1496k f8180s = new C1496k(29, this);

    /* JADX INFO: renamed from: t */
    public int f8181t = 0;

    /* JADX INFO: renamed from: u */
    public int f8182u = 0;

    /* JADX INFO: renamed from: C */
    public boolean f8165C = false;

    public ViewOnKeyListenerC2368f(Context context, View view, int i4, boolean z4) {
        this.f8171j = context;
        this.f8183v = view;
        this.f8173l = i4;
        this.f8174m = z4;
        Field field = AbstractC1583A.f5416a;
        this.f8185x = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f8172k = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f8175n = new Handler();
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: b */
    public final void mo4647b(MenuC2371i menuC2371i, boolean z4) {
        ArrayList arrayList = this.f8177p;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (menuC2371i == ((C2367e) arrayList.get(i4)).f8161b) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 < 0) {
            return;
        }
        int i5 = i4 + 1;
        if (i5 < arrayList.size()) {
            ((C2367e) arrayList.get(i5)).f8161b.m4668c(false);
        }
        C2367e c2367e = (C2367e) arrayList.remove(i4);
        MenuC2371i menuC2371i2 = c2367e.f8161b;
        C2455L c2455l = c2367e.f8160a;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = menuC2371i2.f8212r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC2377o interfaceC2377o = (InterfaceC2377o) weakReference.get();
            if (interfaceC2377o == null || interfaceC2377o == this) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        if (this.f8170H) {
            c2455l.f8501D.setExitTransition(null);
            c2455l.f8501D.setAnimationStyle(0);
        }
        c2455l.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f8185x = ((C2367e) arrayList.get(size2 - 1)).f8162c;
        } else {
            View view = this.f8183v;
            Field field = AbstractC1583A.f5416a;
            this.f8185x = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z4) {
                ((C2367e) arrayList.get(0)).f8161b.m4668c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC2376n interfaceC2376n = this.f8167E;
        if (interfaceC2376n != null) {
            interfaceC2376n.mo4488b(menuC2371i, true);
        }
        ViewTreeObserver viewTreeObserver = this.f8168F;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f8168F.removeGlobalOnLayoutListener(this.f8178q);
            }
            this.f8168F = null;
        }
        this.f8184w.removeOnAttachStateChangeListener(this.f8179r);
        this.f8169G.onDismiss();
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: c */
    public final boolean mo4648c(SubMenuC2381s subMenuC2381s) {
        ArrayList arrayList = this.f8177p;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            C2367e c2367e = (C2367e) obj;
            if (subMenuC2381s == c2367e.f8161b) {
                c2367e.f8160a.f8504k.requestFocus();
                return true;
            }
        }
        if (!subMenuC2381s.hasVisibleItems()) {
            return false;
        }
        mo4655l(subMenuC2381s);
        InterfaceC2376n interfaceC2376n = this.f8167E;
        if (interfaceC2376n != null) {
            interfaceC2376n.mo4490d(subMenuC2381s);
        }
        return true;
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: d */
    public final void mo4649d() {
        if (mo4654k()) {
            return;
        }
        ArrayList arrayList = this.f8176o;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            m4663u((MenuC2371i) obj);
        }
        arrayList.clear();
        View view = this.f8183v;
        this.f8184w = view;
        if (view != null) {
            boolean z4 = this.f8168F == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f8168F = viewTreeObserver;
            if (z4) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f8178q);
            }
            this.f8184w.addOnAttachStateChangeListener(this.f8179r);
        }
    }

    @Override // p157k.InterfaceC2379q
    public final void dismiss() {
        ArrayList arrayList = this.f8177p;
        int size = arrayList.size();
        if (size > 0) {
            C2367e[] c2367eArr = (C2367e[]) arrayList.toArray(new C2367e[size]);
            for (int i4 = size - 1; i4 >= 0; i4--) {
                C2367e c2367e = c2367eArr[i4];
                if (c2367e.f8160a.f8501D.isShowing()) {
                    c2367e.f8160a.dismiss();
                }
            }
        }
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: f */
    public final void mo4650f() {
        ArrayList arrayList = this.f8177p;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ListAdapter adapter = ((C2367e) obj).f8160a.f8504k.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C2369g) adapter).notifyDataSetChanged();
        }
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: g */
    public final ListView mo4651g() {
        ArrayList arrayList = this.f8177p;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C2367e) arrayList.get(arrayList.size() - 1)).f8160a.f8504k;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: h */
    public final void mo4652h(InterfaceC2376n interfaceC2376n) {
        this.f8167E = interfaceC2376n;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: j */
    public final boolean mo4653j() {
        return false;
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: k */
    public final boolean mo4654k() {
        ArrayList arrayList = this.f8177p;
        return arrayList.size() > 0 && ((C2367e) arrayList.get(0)).f8160a.f8501D.isShowing();
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: l */
    public final void mo4655l(MenuC2371i menuC2371i) {
        menuC2371i.m4667b(this, this.f8171j);
        if (mo4654k()) {
            m4663u(menuC2371i);
        } else {
            this.f8176o.add(menuC2371i);
        }
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: n */
    public final void mo4656n(View view) {
        if (this.f8183v != view) {
            this.f8183v = view;
            int i4 = this.f8181t;
            Field field = AbstractC1583A.f5416a;
            this.f8182u = Gravity.getAbsoluteGravity(i4, view.getLayoutDirection());
        }
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: o */
    public final void mo4657o(boolean z4) {
        this.f8165C = z4;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C2367e c2367e;
        ArrayList arrayList = this.f8177p;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                c2367e = null;
                break;
            }
            c2367e = (C2367e) arrayList.get(i4);
            if (!c2367e.f8160a.f8501D.isShowing()) {
                break;
            } else {
                i4++;
            }
        }
        if (c2367e != null) {
            c2367e.f8161b.m4668c(false);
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
        if (this.f8181t != i4) {
            this.f8181t = i4;
            View view = this.f8183v;
            Field field = AbstractC1583A.f5416a;
            this.f8182u = Gravity.getAbsoluteGravity(i4, view.getLayoutDirection());
        }
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: q */
    public final void mo4659q(int i4) {
        this.f8186y = true;
        this.f8163A = i4;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: r */
    public final void mo4660r(PopupWindow.OnDismissListener onDismissListener) {
        this.f8169G = onDismissListener;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: s */
    public final void mo4661s(boolean z4) {
        this.f8166D = z4;
    }

    @Override // p157k.AbstractC2373k
    /* JADX INFO: renamed from: t */
    public final void mo4662t(int i4) {
        this.f8187z = true;
        this.f8164B = i4;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0181  */
    /* JADX INFO: renamed from: u */
    public final void m4663u(MenuC2371i menuC2371i) {
        boolean z4;
        int i4;
        int i5;
        C2367e c2367e;
        View childAt;
        int i6;
        MenuItem item;
        C2369g c2369g;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f8171j;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C2369g c2369g2 = new C2369g(menuC2371i, layoutInflaterFrom, this.f8174m, R.layout.abc_cascading_menu_item_layout);
        if (!mo4654k() && this.f8165C) {
            c2369g2.f8190k = true;
        } else if (mo4654k()) {
            int size = menuC2371i.f8200f.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    z4 = false;
                    break;
                }
                MenuItem item2 = menuC2371i.getItem(i7);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z4 = true;
                    break;
                }
                i7++;
            }
            c2369g2.f8190k = z4;
        }
        int iM4690m = AbstractC2373k.m4690m(c2369g2, context, this.f8172k);
        C2455L c2455l = new C2455L(context, this.f8173l);
        c2455l.f8525G = this.f8180s;
        c2455l.f8514u = this;
        c2455l.f8501D.setOnDismissListener(this);
        c2455l.f8513t = this.f8183v;
        c2455l.f8511r = this.f8182u;
        c2455l.f8500C = true;
        c2455l.f8501D.setFocusable(true);
        c2455l.f8501D.setInputMethodMode(2);
        c2455l.m4799b(c2369g2);
        Drawable background = c2455l.f8501D.getBackground();
        if (background != null) {
            Rect rect = c2455l.f8498A;
            background.getPadding(rect);
            c2455l.f8505l = rect.left + rect.right + iM4690m;
        } else {
            c2455l.f8505l = iM4690m;
        }
        c2455l.f8511r = this.f8182u;
        ArrayList arrayList = this.f8177p;
        if (arrayList.size() > 0) {
            c2367e = (C2367e) arrayList.get(arrayList.size() - 1);
            MenuC2371i menuC2371i2 = c2367e.f8161b;
            int size2 = menuC2371i2.f8200f.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size2) {
                    item = null;
                    break;
                }
                item = menuC2371i2.getItem(i8);
                if (item.hasSubMenu() && menuC2371i == item.getSubMenu()) {
                    break;
                } else {
                    i8++;
                }
            }
            if (item == null) {
                i4 = 1;
                childAt = null;
                i5 = 0;
            } else {
                C2454K c2454k = c2367e.f8160a.f8504k;
                ListAdapter adapter = c2454k.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c2369g = (C2369g) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c2369g = (C2369g) adapter;
                    headersCount = 0;
                }
                int count = c2369g.getCount();
                i4 = 1;
                int i9 = 0;
                i5 = 0;
                while (true) {
                    if (i9 >= count) {
                        i9 = -1;
                        break;
                    } else if (item == c2369g.getItem(i9)) {
                        break;
                    } else {
                        i9++;
                    }
                }
                childAt = (i9 != -1 && (firstVisiblePosition = (i9 + headersCount) - c2454k.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c2454k.getChildCount()) ? c2454k.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            i4 = 1;
            i5 = 0;
            c2367e = null;
            childAt = null;
        }
        if (childAt != null) {
            int i10 = Build.VERSION.SDK_INT;
            C2499p c2499p = c2455l.f8501D;
            if (i10 <= 28) {
                Method method = C2455L.f8524H;
                if (method != null) {
                    try {
                        method.invoke(c2499p, Boolean.FALSE);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                c2499p.setTouchModal(false);
            }
            c2455l.f8501D.setEnterTransition(null);
            C2454K c2454k2 = ((C2367e) arrayList.get(arrayList.size() - 1)).f8160a.f8504k;
            int[] iArr = new int[2];
            c2454k2.getLocationOnScreen(iArr);
            Rect rect2 = new Rect();
            this.f8184w.getWindowVisibleDisplayFrame(rect2);
            if (this.f8185x == i4) {
                if (c2454k2.getWidth() + iArr[i5] + iM4690m > rect2.right) {
                    i6 = i5;
                } else {
                    i6 = 1;
                }
            } else if (iArr[i5] - iM4690m < 0) {
                i6 = 1;
            } else {
                i6 = i5;
            }
            int i11 = i6 == 1 ? 1 : i5;
            this.f8185x = i6;
            c2455l.f8513t = childAt;
            if ((this.f8182u & 5) != 5) {
                iM4690m = i11 != 0 ? childAt.getWidth() : 0 - iM4690m;
            } else if (i11 == 0) {
                iM4690m = 0 - childAt.getWidth();
            }
            c2455l.f8506m = iM4690m;
            c2455l.f8510q = true;
            c2455l.f8509p = true;
            c2455l.f8507n = i5;
            c2455l.f8508o = true;
        } else {
            if (this.f8186y) {
                c2455l.f8506m = this.f8163A;
            }
            if (this.f8187z) {
                c2455l.f8507n = this.f8164B;
                c2455l.f8508o = true;
            }
            Rect rect3 = this.f8243i;
            c2455l.f8499B = rect3 != null ? new Rect(rect3) : null;
        }
        arrayList.add(new C2367e(c2455l, menuC2371i, this.f8185x));
        c2455l.mo4649d();
        C2454K c2454k3 = c2455l.f8504k;
        c2454k3.setOnKeyListener(this);
        if (c2367e == null && this.f8166D && menuC2371i.f8206l != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c2454k3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuC2371i.f8206l);
            c2454k3.addHeaderView(frameLayout, null, false);
            c2455l.mo4649d();
        }
    }
}
