package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1762b {

    /* JADX INFO: renamed from: a */
    public final HashMap f6111a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f6112b;

    public C1762b(HashMap map) {
        this.f6112b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC1774n enumC1774n = (EnumC1774n) entry.getValue();
            List arrayList = (List) this.f6111a.get(enumC1774n);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f6111a.put(enumC1774n, arrayList);
            }
            arrayList.add((C1763c) entry.getKey());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3591a(List list, InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C1763c c1763c = (C1763c) list.get(size);
                Method method = c1763c.f6114b;
                try {
                    int i4 = c1763c.f6113a;
                    if (i4 == 0) {
                        method.invoke(obj, null);
                    } else if (i4 == 1) {
                        method.invoke(obj, interfaceC1783w);
                    } else if (i4 == 2) {
                        method.invoke(obj, interfaceC1783w, enumC1774n);
                    }
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Failed to call observer method", e4.getCause());
                }
            }
        }
    }
}
