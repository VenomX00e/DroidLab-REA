package p117b;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.lifecycle.AbstractC1743G;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.C1746J;
import androidx.lifecycle.C1756U;
import androidx.lifecycle.C1758W;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.EnumC1774n;
import androidx.lifecycle.EnumC1775o;
import androidx.lifecycle.FragmentC1745I;
import androidx.lifecycle.InterfaceC1759X;
import androidx.lifecycle.InterfaceC1770j;
import androidx.lifecycle.InterfaceC1781u;
import androidx.lifecycle.InterfaceC1783w;
import com.lightsourcelabs.droidlab.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p008B2.C0039g;
import p018D2.C0344r;
import p019D3.C0380a;
import p019D3.C0383d;
import p068O1.C1132K;
import p072P0.AbstractC1223s;
import p072P0.C1204G;
import p072P0.C1208d;
import p076Q0.InterfaceC1263e;
import p103Y.C1476r;
import p105Y1.C1485d;
import p106Y2.C1496k;
import p108Z0.InterfaceC1510a;
import p113a1.AbstractC1583A;
import p113a1.C1632z;
import p117b.C1796j;
import p126d.C2001a;
import p130e.C2021d;
import p130e.C2022e;
import p152i3.C2243j;
import p172n.C2553d;
import p172n.C2555f;
import p183p2.AbstractC2686a;
import p187q1.AbstractC2813j;
import p201t1.C3155a;
import p201t1.C3156b;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;
import p229z1.C3490b;
import p229z1.C3493e;
import p229z1.InterfaceC3492d;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: b.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1798l extends Activity implements InterfaceC1759X, InterfaceC1770j, InterfaceC3494f, InterfaceC1806t, InterfaceC1263e, InterfaceC1783w {

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ int f6279A = 0;

    /* JADX INFO: renamed from: i */
    public final C1785y f6280i = new C1785y(this);

    /* JADX INFO: renamed from: j */
    public final C2001a f6281j;

    /* JADX INFO: renamed from: k */
    public final C1496k f6282k;

    /* JADX INFO: renamed from: l */
    public final C1476r f6283l;

    /* JADX INFO: renamed from: m */
    public C1758W f6284m;

    /* JADX INFO: renamed from: n */
    public final ViewTreeObserverOnDrawListenerC1795i f6285n;

    /* JADX INFO: renamed from: o */
    public final C2243j f6286o;

    /* JADX INFO: renamed from: p */
    public final AtomicInteger f6287p;

    /* JADX INFO: renamed from: q */
    public final C1796j f6288q;

    /* JADX INFO: renamed from: r */
    public final CopyOnWriteArrayList f6289r;

    /* JADX INFO: renamed from: s */
    public final CopyOnWriteArrayList f6290s;

    /* JADX INFO: renamed from: t */
    public final CopyOnWriteArrayList f6291t;

    /* JADX INFO: renamed from: u */
    public final CopyOnWriteArrayList f6292u;

    /* JADX INFO: renamed from: v */
    public final CopyOnWriteArrayList f6293v;

    /* JADX INFO: renamed from: w */
    public final CopyOnWriteArrayList f6294w;

    /* JADX INFO: renamed from: x */
    public boolean f6295x;

    /* JADX INFO: renamed from: y */
    public boolean f6296y;

    /* JADX INFO: renamed from: z */
    public final C2243j f6297z;

    public AbstractActivityC1798l() {
        C2001a c2001a = new C2001a();
        this.f6281j = c2001a;
        this.f6282k = new C1496k(new RunnableC1789c(this, 0));
        C1476r c1476r = new C1476r(this);
        this.f6283l = c1476r;
        this.f6285n = new ViewTreeObserverOnDrawListenerC1795i(this);
        this.f6286o = AbstractC2686a.m5179I(new C1797k(this, 2));
        this.f6287p = new AtomicInteger();
        this.f6288q = new C1796j(this);
        this.f6289r = new CopyOnWriteArrayList();
        this.f6290s = new CopyOnWriteArrayList();
        this.f6291t = new CopyOnWriteArrayList();
        this.f6292u = new CopyOnWriteArrayList();
        this.f6293v = new CopyOnWriteArrayList();
        this.f6294w = new CopyOnWriteArrayList();
        C1785y c1785y = this.f6280i;
        if (c1785y == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        c1785y.mo3597a(new C1790d(0, this));
        this.f6280i.mo3597a(new C1790d(1, this));
        this.f6280i.mo3597a(new C3490b(3, this));
        c1476r.m2608d();
        AbstractC1750N.m3579d(this);
        ((C3493e) c1476r.f5153c).m6119c("android:support:activity-result", new C1746J(1, this));
        C1791e c1791e = new C1791e(this);
        AbstractActivityC1798l abstractActivityC1798l = c2001a.f6909b;
        if (abstractActivityC1798l != null) {
            c1791e.m3671a(abstractActivityC1798l);
        }
        c2001a.f6908a.add(c1791e);
        AbstractC2686a.m5179I(new C1797k(this, 0));
        this.f6297z = AbstractC2686a.m5179I(new C1797k(this, 3));
    }

    @Override // p117b.InterfaceC1806t
    /* JADX INFO: renamed from: a */
    public final C1805s mo3677a() {
        return (C1805s) this.f6297z.getValue();
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m3678d();
        View decorView = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView, "window.decorView");
        this.f6285n.m3673a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.InterfaceC1770j
    /* JADX INFO: renamed from: b */
    public final AbstractC1223s mo3595b() {
        C3156b c3156b = new C3156b(C3155a.f10816b);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c3156b.f4505a;
        if (getApplication() != null) {
            Application application = getApplication();
            AbstractC3284h.m5897d(application, "application");
            linkedHashMap.put(C1756U.f6103m, application);
        }
        linkedHashMap.put(AbstractC1750N.f6086a, this);
        linkedHashMap.put(AbstractC1750N.f6087b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(AbstractC1750N.f6088c, extras);
        }
        return c3156b;
    }

    /* JADX INFO: renamed from: d */
    public final void m3678d() {
        View decorView = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView, "window.decorView");
        AbstractC1750N.m3582g(decorView, this);
        View decorView2 = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView2, "window.decorView");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView3, "window.decorView");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView4, "window.decorView");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zBooleanValue;
        AbstractC3284h.m5898e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView, "window.decorView");
        if (AbstractC3457a.m6066x(decorView, keyEvent)) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return super.dispatchKeyEvent(keyEvent);
        }
        onUserInteraction();
        Window window = getWindow();
        boolean z4 = false;
        if (window.hasFeature(8)) {
            ActionBar actionBar = getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!AbstractC3457a.f11732a) {
                    try {
                        AbstractC3457a.f11733b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused) {
                    }
                    AbstractC3457a.f11732a = true;
                }
                Method method = AbstractC3457a.f11733b;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(actionBar, keyEvent);
                        if (objInvoke == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window.getDecorView();
        Field field = AbstractC1583A.f5416a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = C1632z.f5480d;
            C1632z c1632z = (C1632z) decorView2.getTag(R.id.tag_unhandled_key_event_manager);
            if (c1632z == null) {
                c1632z = new C1632z();
                c1632z.f5481a = null;
                c1632z.f5482b = null;
                c1632z.f5483c = null;
                decorView2.setTag(R.id.tag_unhandled_key_event_manager, c1632z);
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = c1632z.f5481a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = C1632z.f5480d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        try {
                            if (c1632z.f5481a == null) {
                                c1632z.f5481a = new WeakHashMap();
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                ArrayList arrayList3 = C1632z.f5480d;
                                View view = (View) ((WeakReference) arrayList3.get(size)).get();
                                if (view == null) {
                                    arrayList3.remove(size);
                                } else {
                                    c1632z.f5481a.put(view, Boolean.TRUE);
                                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        c1632z.f5481a.put((View) parent, Boolean.TRUE);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            View viewM3201a = c1632z.m3201a(decorView2);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewM3201a != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (c1632z.f5482b == null) {
                        c1632z.f5482b = new SparseArray();
                    }
                    c1632z.f5482b.put(keyCode, new WeakReference(viewM3201a));
                }
            }
            if (viewM3201a != null) {
                z4 = true;
            }
        }
        if (z4) {
            return true;
        }
        return keyEvent.dispatch(this, decorView2 != null ? decorView2.getKeyDispatcherState() : null, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        AbstractC3284h.m5898e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView, "window.decorView");
        if (AbstractC3457a.m6066x(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    /* JADX INFO: renamed from: e */
    public final void m3679e(Bundle bundle) {
        super.onCreate(bundle);
        int i4 = FragmentC1745I.f6073j;
        AbstractC1743G.m3570b(this);
    }

    /* JADX INFO: renamed from: f */
    public final void m3680f(Bundle bundle) {
        AbstractC3284h.m5898e(bundle, "outState");
        this.f6280i.m3604g(EnumC1775o.f6125k);
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: renamed from: g */
    public final C0039g m3681g(final C1132K c1132k, final C1485d c1485d) {
        Number number;
        final C1796j c1796j = this.f6288q;
        AbstractC3284h.m5898e(c1796j, "registry");
        final String str = "activity_rq#" + this.f6287p.getAndIncrement();
        LinkedHashMap linkedHashMap = c1796j.f6271c;
        AbstractC3284h.m5898e(str, "key");
        C1785y c1785y = this.f6280i;
        if (c1785y.f6139d.compareTo(EnumC1775o.f6126l) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + c1785y.f6139d + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        LinkedHashMap linkedHashMap2 = c1796j.f6269a;
        LinkedHashMap linkedHashMap3 = c1796j.f6270b;
        if (((Integer) linkedHashMap3.get(str)) == null) {
            Iterator it = new C0380a(new C0383d(C2022e.f7020j, new C0344r(3), 1)).iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                }
                number = (Number) it.next();
            } while (linkedHashMap2.containsKey(Integer.valueOf(number.intValue())));
            int iIntValue = number.intValue();
            linkedHashMap2.put(Integer.valueOf(iIntValue), str);
            linkedHashMap3.put(str, Integer.valueOf(iIntValue));
        }
        C2021d c2021d = (C2021d) linkedHashMap.get(str);
        if (c2021d == null) {
            c2021d = new C2021d(c1785y);
        }
        InterfaceC1781u interfaceC1781u = new InterfaceC1781u() { // from class: e.b
            @Override // androidx.lifecycle.InterfaceC1781u
            /* JADX INFO: renamed from: b */
            public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
                Integer num;
                C1796j c1796j2 = c1796j;
                AbstractC3284h.m5898e(c1796j2, "this$0");
                Bundle bundle = c1796j2.f6275g;
                LinkedHashMap linkedHashMap4 = c1796j2.f6273e;
                LinkedHashMap linkedHashMap5 = c1796j2.f6274f;
                EnumC1774n enumC1774n2 = EnumC1774n.ON_START;
                String str2 = str;
                if (enumC1774n2 == enumC1774n) {
                    C1132K c1132k2 = c1132k;
                    linkedHashMap4.put(str2, new C2020c(c1132k2, c1485d));
                    if (linkedHashMap5.containsKey(str2)) {
                        Object obj = linkedHashMap5.get(str2);
                        linkedHashMap5.remove(str2);
                        c1132k2.m2038a(obj);
                    }
                    C2018a c2018a = (C2018a) AbstractC3457a.m6010E(str2, bundle);
                    if (c2018a != null) {
                        bundle.remove(str2);
                        c1132k2.m2038a(new C2018a(c2018a.f7012j, c2018a.f7011i));
                        return;
                    }
                    return;
                }
                if (EnumC1774n.ON_STOP == enumC1774n) {
                    linkedHashMap4.remove(str2);
                    return;
                }
                if (EnumC1774n.ON_DESTROY == enumC1774n) {
                    LinkedHashMap linkedHashMap6 = c1796j2.f6271c;
                    if (!c1796j2.f6272d.contains(str2) && (num = (Integer) c1796j2.f6270b.remove(str2)) != null) {
                        c1796j2.f6269a.remove(num);
                    }
                    linkedHashMap4.remove(str2);
                    if (linkedHashMap5.containsKey(str2)) {
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str2 + ": " + linkedHashMap5.get(str2));
                        linkedHashMap5.remove(str2);
                    }
                    if (bundle.containsKey(str2)) {
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str2 + ": " + ((C2018a) AbstractC3457a.m6010E(str2, bundle)));
                        bundle.remove(str2);
                    }
                    C2021d c2021d2 = (C2021d) linkedHashMap6.get(str2);
                    if (c2021d2 != null) {
                        ArrayList arrayList = c2021d2.f7019b;
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            c2021d2.f7018a.mo3598b((InterfaceC1781u) obj2);
                        }
                        arrayList.clear();
                        linkedHashMap6.remove(str2);
                    }
                }
            }
        };
        c2021d.f7018a.mo3597a(interfaceC1781u);
        c2021d.f7019b.add(interfaceC1781u);
        linkedHashMap.put(str, c2021d);
        return new C0039g(c1796j, str, c1485d, 24);
    }

    @Override // androidx.lifecycle.InterfaceC1783w
    public final AbstractC1776p getLifecycle() {
        return this.f6280i;
    }

    @Override // p229z1.InterfaceC3494f
    public final C3493e getSavedStateRegistry() {
        return (C3493e) this.f6283l.f5153c;
    }

    @Override // androidx.lifecycle.InterfaceC1759X
    public final C1758W getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f6284m == null) {
            C1794h c1794h = (C1794h) getLastNonConfigurationInstance();
            if (c1794h != null) {
                this.f6284m = c1794h.f6264a;
            }
            if (this.f6284m == null) {
                this.f6284m = new C1758W();
            }
        }
        C1758W c1758w = this.f6284m;
        AbstractC3284h.m5895b(c1758w);
        return c1758w;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i4, int i5, Intent intent) {
        if (this.f6288q.m3674a(i4, i5, intent)) {
            return;
        }
        super.onActivityResult(i4, i5, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        mo3677a().m3687b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC3284h.m5898e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f6289r.iterator();
        while (it.hasNext()) {
            ((InterfaceC1510a) it.next()).accept(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f6283l.m2609e(bundle);
        C2001a c2001a = this.f6281j;
        c2001a.getClass();
        c2001a.f6909b = this;
        Iterator it = c2001a.f6908a.iterator();
        while (it.hasNext()) {
            ((C1791e) it.next()).m3671a(this);
        }
        m3679e(bundle);
        int i4 = FragmentC1745I.f6073j;
        AbstractC1743G.m3570b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i4, Menu menu) {
        AbstractC3284h.m5898e(menu, "menu");
        if (i4 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i4, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f6282k.f5212j).iterator();
        if (!it.hasNext()) {
            return true;
        }
        ((AbstractC2813j) it.next()).getClass();
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        AbstractC3284h.m5898e(menuItem, "item");
        if (super.onMenuItemSelected(i4, menuItem)) {
            return true;
        }
        if (i4 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6282k.f5212j).iterator();
        if (!it.hasNext()) {
            return false;
        }
        ((AbstractC2813j) it.next()).getClass();
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z4) {
        if (this.f6295x) {
            return;
        }
        Iterator it = this.f6292u.iterator();
        while (it.hasNext()) {
            ((InterfaceC1510a) it.next()).accept(new C1208d(z4));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC3284h.m5898e(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f6291t.iterator();
        while (it.hasNext()) {
            ((InterfaceC1510a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i4, Menu menu) {
        AbstractC3284h.m5898e(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f6282k.f5212j).iterator();
        if (it.hasNext()) {
            ((AbstractC2813j) it.next()).getClass();
            throw null;
        }
        super.onPanelClosed(i4, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z4) {
        if (this.f6296y) {
            return;
        }
        Iterator it = this.f6293v.iterator();
        while (it.hasNext()) {
            ((InterfaceC1510a) it.next()).accept(new C1204G(z4));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i4, View view, Menu menu) {
        AbstractC3284h.m5898e(menu, "menu");
        if (i4 != 0) {
            return true;
        }
        super.onPreparePanel(i4, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f6282k.f5212j).iterator();
        if (!it.hasNext()) {
            return true;
        }
        ((AbstractC2813j) it.next()).getClass();
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        AbstractC3284h.m5898e(strArr, "permissions");
        AbstractC3284h.m5898e(iArr, "grantResults");
        if (this.f6288q.m3674a(i4, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i4, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C1794h c1794h;
        C1758W c1758w = this.f6284m;
        if (c1758w == null && (c1794h = (C1794h) getLastNonConfigurationInstance()) != null) {
            c1758w = c1794h.f6264a;
        }
        if (c1758w == null) {
            return null;
        }
        C1794h c1794h2 = new C1794h();
        c1794h2.f6264a = c1758w;
        return c1794h2;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        AbstractC3284h.m5898e(bundle, "outState");
        C1785y c1785y = this.f6280i;
        if (c1785y != null) {
            c1785y.m3601d("setCurrentState");
            c1785y.m3603f(EnumC1775o.f6125k);
        }
        m3680f(bundle);
        C3493e c3493e = (C3493e) this.f6283l.f5153c;
        c3493e.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = c3493e.f11813c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C2555f c2555f = c3493e.f11811a;
        c2555f.getClass();
        C2553d c2553d = new C2553d(c2555f);
        c2555f.f8797k.put(c2553d, Boolean.FALSE);
        while (c2553d.hasNext()) {
            Map.Entry entry = (Map.Entry) c2553d.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC3492d) entry.getValue()).mo3572a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        Iterator it = this.f6290s.iterator();
        while (it.hasNext()) {
            ((InterfaceC1510a) it.next()).accept(Integer.valueOf(i4));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f6294w.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (AbstractC2686a.m5173C()) {
                Trace.beginSection(AbstractC2686a.m5186R("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            C1799m c1799m = (C1799m) this.f6286o.getValue();
            synchronized (c1799m.f6298a) {
                try {
                    c1799m.f6299b = true;
                    ArrayList arrayList = c1799m.f6300c;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ((InterfaceC3202a) obj).mo135a();
                    }
                    c1799m.f6300c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i4) {
        m3678d();
        View decorView = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView, "window.decorView");
        this.f6285n.m3673a(decorView);
        super.setContentView(i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i4) {
        AbstractC3284h.m5898e(intent, "intent");
        super.startActivityForResult(intent, i4);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7) throws IntentSender.SendIntentException {
        AbstractC3284h.m5898e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i4, intent, i5, i6, i7);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i4, Bundle bundle) {
        AbstractC3284h.m5898e(intent, "intent");
        super.startActivityForResult(intent, i4, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7, Bundle bundle) throws IntentSender.SendIntentException {
        AbstractC3284h.m5898e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i4, intent, i5, i6, i7, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z4, Configuration configuration) {
        AbstractC3284h.m5898e(configuration, "newConfig");
        this.f6295x = true;
        try {
            super.onMultiWindowModeChanged(z4, configuration);
            this.f6295x = false;
            Iterator it = this.f6292u.iterator();
            while (it.hasNext()) {
                ((InterfaceC1510a) it.next()).accept(new C1208d(z4));
            }
        } catch (Throwable th) {
            this.f6295x = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z4, Configuration configuration) {
        AbstractC3284h.m5898e(configuration, "newConfig");
        this.f6296y = true;
        try {
            super.onPictureInPictureModeChanged(z4, configuration);
            this.f6296y = false;
            Iterator it = this.f6293v.iterator();
            while (it.hasNext()) {
                ((InterfaceC1510a) it.next()).accept(new C1204G(z4));
            }
        } catch (Throwable th) {
            this.f6296y = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m3678d();
        View decorView = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView, "window.decorView");
        this.f6285n.m3673a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m3678d();
        View decorView = getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView, "window.decorView");
        this.f6285n.m3673a(decorView);
        super.setContentView(view, layoutParams);
    }
}
