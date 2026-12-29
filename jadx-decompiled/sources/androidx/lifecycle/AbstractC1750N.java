package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import com.lightsourcelabs.droidlab.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p019D3.AbstractC0387h;
import p072P0.AbstractC1223s;
import p105Y1.C1485d;
import p156j3.AbstractC2360w;
import p162l.C2488j0;
import p201t1.C3155a;
import p201t1.C3156b;
import p206u1.C3174a;
import p206u1.C3175b;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3296t;
import p216w3.C3280d;
import p229z1.C3490b;
import p229z1.C3493e;
import p229z1.InterfaceC3492d;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: androidx.lifecycle.N */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1750N {

    /* JADX INFO: renamed from: a */
    public static final C1485d f6086a = new C1485d(9);

    /* JADX INFO: renamed from: b */
    public static final C1485d f6087b = new C1485d(10);

    /* JADX INFO: renamed from: c */
    public static final C1485d f6088c = new C1485d(8);

    /* JADX INFO: renamed from: a */
    public static final void m3576a(AbstractC1755T abstractC1755T, C3493e c3493e, AbstractC1776p abstractC1776p) {
        AutoCloseable autoCloseable;
        AbstractC3284h.m5898e(c3493e, "registry");
        AbstractC3284h.m5898e(abstractC1776p, "lifecycle");
        C3174a c3174a = abstractC1755T.f6101a;
        if (c3174a != null) {
            synchronized (c3174a.f10863a) {
                autoCloseable = (AutoCloseable) c3174a.f10864b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        C1748L c1748l = (C1748L) autoCloseable;
        if (c1748l == null || c1748l.f6085k) {
            return;
        }
        c1748l.m3575e(abstractC1776p, c3493e);
        EnumC1775o enumC1775o = ((C1785y) abstractC1776p).f6139d;
        if (enumC1775o == EnumC1775o.f6124j || enumC1775o.compareTo(EnumC1775o.f6126l) >= 0) {
            c3493e.m6120d();
        } else {
            abstractC1776p.mo3597a(new C1767g(abstractC1776p, c3493e));
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1747K m3577b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new C1747K();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                AbstractC3284h.m5897d(str, "key");
                map.put(str, bundle2.get(str));
            }
            return new C1747K(map);
        }
        ClassLoader classLoader = C1747K.class.getClassLoader();
        AbstractC3284h.m5895b(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = parcelableArrayList.get(i4);
            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i4));
        }
        return new C1747K(linkedHashMap);
    }

    /* JADX INFO: renamed from: c */
    public static final C1747K m3578c(C3156b c3156b) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) c3156b.f4505a;
        InterfaceC3494f interfaceC3494f = (InterfaceC3494f) linkedHashMap.get(f6086a);
        if (interfaceC3494f == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC1759X interfaceC1759X = (InterfaceC1759X) linkedHashMap.get(f6087b);
        if (interfaceC1759X == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f6088c);
        String str = (String) linkedHashMap.get(C3175b.f10867a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        InterfaceC3492d interfaceC3492dM6118b = interfaceC3494f.getSavedStateRegistry().m6118b();
        C1751O c1751o = interfaceC3492dM6118b instanceof C1751O ? (C1751O) interfaceC3492dM6118b : null;
        if (c1751o == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = m3581f(interfaceC1759X).f6093b;
        C1747K c1747k = (C1747K) linkedHashMap2.get(str);
        if (c1747k != null) {
            return c1747k;
        }
        Class[] clsArr = C1747K.f6077f;
        c1751o.m3583b();
        Bundle bundle2 = c1751o.f6091c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = c1751o.f6091c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = c1751o.f6091c;
        if (bundle5 != null && bundle5.isEmpty()) {
            c1751o.f6091c = null;
        }
        C1747K c1747kM3577b = m3577b(bundle3, bundle);
        linkedHashMap2.put(str, c1747kM3577b);
        return c1747kM3577b;
    }

    /* JADX INFO: renamed from: d */
    public static final void m3579d(InterfaceC3494f interfaceC3494f) {
        EnumC1775o enumC1775o = ((C1785y) interfaceC3494f.getLifecycle()).f6139d;
        if (enumC1775o != EnumC1775o.f6124j && enumC1775o != EnumC1775o.f6125k) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (interfaceC3494f.getSavedStateRegistry().m6118b() == null) {
            C1751O c1751o = new C1751O(interfaceC3494f.getSavedStateRegistry(), (InterfaceC1759X) interfaceC3494f);
            interfaceC3494f.getSavedStateRegistry().m6119c("androidx.lifecycle.internal.SavedStateHandlesProvider", c1751o);
            interfaceC3494f.getLifecycle().mo3597a(new C3490b(2, c1751o));
        }
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC1783w m3580e(View view) {
        AbstractC3284h.m5898e(view, "<this>");
        return (InterfaceC1783w) AbstractC0387h.m898b0(AbstractC0387h.m900d0(AbstractC0387h.m899c0(view, C1760Y.f6106k), C1760Y.f6107l));
    }

    /* JADX INFO: renamed from: f */
    public static final C1752P m3581f(InterfaceC1759X interfaceC1759X) {
        AbstractC1755T abstractC1755TMo2643a;
        C1749M c1749m = new C1749M();
        C1758W viewModelStore = interfaceC1759X.getViewModelStore();
        AbstractC1223s abstractC1223sMo3595b = interfaceC1759X instanceof InterfaceC1770j ? ((InterfaceC1770j) interfaceC1759X).mo3595b() : C3155a.f10816b;
        AbstractC3284h.m5898e(viewModelStore, "store");
        AbstractC3284h.m5898e(abstractC1223sMo3595b, "defaultCreationExtras");
        C2488j0 c2488j0 = new C2488j0(viewModelStore, c1749m, abstractC1223sMo3595b);
        C3280d c3280dM5905a = AbstractC3296t.m5905a(C1752P.class);
        InterfaceC1757V interfaceC1757V = (InterfaceC1757V) c2488j0.f8628c;
        AbstractC3284h.m5898e("androidx.lifecycle.internal.SavedStateHandlesVM", "key");
        C1758W c1758w = (C1758W) c2488j0.f8627b;
        c1758w.getClass();
        LinkedHashMap linkedHashMap = c1758w.f6105a;
        AbstractC1755T abstractC1755T = (AbstractC1755T) linkedHashMap.get("androidx.lifecycle.internal.SavedStateHandlesVM");
        if (c3280dM5905a.m5891c(abstractC1755T)) {
            if (interfaceC1757V instanceof C1753Q) {
                C1753Q c1753q = (C1753Q) interfaceC1757V;
                AbstractC3284h.m5895b(abstractC1755T);
                AbstractC1776p abstractC1776p = c1753q.f6097l;
                if (abstractC1776p != null) {
                    C3493e c3493e = c1753q.f6098m;
                    AbstractC3284h.m5895b(c3493e);
                    m3576a(abstractC1755T, c3493e, abstractC1776p);
                }
            }
            AbstractC3284h.m5896c(abstractC1755T, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        } else {
            C3156b c3156b = new C3156b((AbstractC1223s) c2488j0.f8629d);
            ((LinkedHashMap) c3156b.f4505a).put(C3175b.f10867a, "androidx.lifecycle.internal.SavedStateHandlesVM");
            try {
                try {
                    abstractC1755TMo2643a = interfaceC1757V.mo2644b(c3280dM5905a, c3156b);
                } catch (AbstractMethodError unused) {
                    abstractC1755TMo2643a = interfaceC1757V.mo2643a(AbstractC2360w.m4608g(c3280dM5905a));
                }
            } catch (AbstractMethodError unused2) {
                abstractC1755TMo2643a = interfaceC1757V.mo2645c(AbstractC2360w.m4608g(c3280dM5905a), c3156b);
            }
            abstractC1755T = abstractC1755TMo2643a;
            AbstractC3284h.m5898e(abstractC1755T, "viewModel");
            AbstractC1755T abstractC1755T2 = (AbstractC1755T) linkedHashMap.put("androidx.lifecycle.internal.SavedStateHandlesVM", abstractC1755T);
            if (abstractC1755T2 != null) {
                abstractC1755T2.m3587a();
            }
        }
        return (C1752P) abstractC1755T;
    }

    /* JADX INFO: renamed from: g */
    public static final void m3582g(View view, InterfaceC1783w interfaceC1783w) {
        AbstractC3284h.m5898e(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC1783w);
    }
}
