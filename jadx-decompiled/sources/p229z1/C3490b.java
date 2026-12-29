package p229z1;

import android.os.Bundle;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.AbstractC1755T;
import androidx.lifecycle.C1751O;
import androidx.lifecycle.C1758W;
import androidx.lifecycle.EnumC1774n;
import androidx.lifecycle.InterfaceC1759X;
import androidx.lifecycle.InterfaceC1769i;
import androidx.lifecycle.InterfaceC1781u;
import androidx.lifecycle.InterfaceC1783w;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p005B.AbstractC0025a;
import p117b.AbstractActivityC1798l;
import p117b.C1794h;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: z1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3490b implements InterfaceC1781u {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f11809i;

    /* JADX INFO: renamed from: j */
    public final Object f11810j;

    public /* synthetic */ C3490b(int i4, Object obj) {
        this.f11809i = i4;
        this.f11810j = obj;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.lifecycle.w, java.lang.Object, z1.f] */
    @Override // androidx.lifecycle.InterfaceC1781u
    /* JADX INFO: renamed from: b */
    public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
        switch (this.f11809i) {
            case 0:
                if (enumC1774n != EnumC1774n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC1783w.getLifecycle().mo3598b(this);
                ?? r9 = this.f11810j;
                Bundle bundleM6117a = r9.getSavedStateRegistry().m6117a("androidx.savedstate.Restarter");
                if (bundleM6117a == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleM6117a.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                int size = stringArrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    String str = stringArrayList.get(i4);
                    i4++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, C3490b.class.getClassLoader()).asSubclass(InterfaceC3491c.class);
                        AbstractC3284h.m5897d(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                AbstractC3284h.m5897d(objNewInstance, "{\n                constr…wInstance()\n            }");
                                C1758W viewModelStore = ((InterfaceC1759X) r9).getViewModelStore();
                                C3493e savedStateRegistry = r9.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.f6105a;
                                for (String str3 : new HashSet(linkedHashMap.keySet())) {
                                    AbstractC3284h.m5898e(str3, "key");
                                    AbstractC1755T abstractC1755T = (AbstractC1755T) linkedHashMap.get(str3);
                                    AbstractC3284h.m5895b(abstractC1755T);
                                    AbstractC1750N.m3576a(abstractC1755T, savedStateRegistry, r9.getLifecycle());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry.m6120d();
                                }
                            } catch (Exception e2) {
                                throw new RuntimeException(AbstractC0025a.m58t("Failed to instantiate ", str2), e2);
                            }
                        } catch (NoSuchMethodException e4) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e4);
                        }
                    } catch (ClassNotFoundException e5) {
                        throw new RuntimeException(AbstractC0025a.m48j("Class ", str2, " wasn't found"), e5);
                    }
                }
                return;
            case 1:
                new HashMap();
                InterfaceC1769i[] interfaceC1769iArr = (InterfaceC1769i[]) this.f11810j;
                if (interfaceC1769iArr.length > 0) {
                    InterfaceC1769i interfaceC1769i = interfaceC1769iArr[0];
                    throw null;
                }
                if (interfaceC1769iArr.length <= 0) {
                    return;
                }
                InterfaceC1769i interfaceC1769i2 = interfaceC1769iArr[0];
                throw null;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (enumC1774n != EnumC1774n.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC1774n).toString());
                }
                interfaceC1783w.getLifecycle().mo3598b(this);
                ((C1751O) this.f11810j).m3583b();
                return;
            default:
                AbstractActivityC1798l abstractActivityC1798l = (AbstractActivityC1798l) this.f11810j;
                if (abstractActivityC1798l.f6284m == null) {
                    C1794h c1794h = (C1794h) abstractActivityC1798l.getLastNonConfigurationInstance();
                    if (c1794h != null) {
                        abstractActivityC1798l.f6284m = c1794h.f6264a;
                    }
                    if (abstractActivityC1798l.f6284m == null) {
                        abstractActivityC1798l.f6284m = new C1758W();
                    }
                }
                abstractActivityC1798l.f6280i.mo3598b(this);
                return;
        }
    }
}
