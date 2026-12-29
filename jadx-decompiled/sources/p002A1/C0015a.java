package p002A1;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.lightsourcelabs.droidlab.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: A1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0015a {

    /* JADX INFO: renamed from: d */
    public static volatile C0015a f35d;

    /* JADX INFO: renamed from: e */
    public static final Object f36e = new Object();

    /* JADX INFO: renamed from: c */
    public final Context f39c;

    /* JADX INFO: renamed from: b */
    public final HashSet f38b = new HashSet();

    /* JADX INFO: renamed from: a */
    public final HashMap f37a = new HashMap();

    public C0015a(Context context) {
        this.f39c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c */
    public static C0015a m6c(Context context) {
        if (f35d == null) {
            synchronized (f36e) {
                try {
                    if (f35d == null) {
                        f35d = new C0015a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f35d;
    }

    /* JADX INFO: renamed from: a */
    public final void m7a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f39c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f38b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC0016b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    m8b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new C0017c(e2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m8b(Class cls, HashSet hashSet) {
        Object objMo10b;
        HashMap map = this.f37a;
        if (AbstractC2686a.m5173C()) {
            try {
                Trace.beginSection(AbstractC2686a.m5186R(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objMo10b = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC0016b interfaceC0016b = (InterfaceC0016b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo9a = interfaceC0016b.mo9a();
                if (!listMo9a.isEmpty()) {
                    for (Class cls2 : listMo9a) {
                        if (!map.containsKey(cls2)) {
                            m8b(cls2, hashSet);
                        }
                    }
                }
                objMo10b = interfaceC0016b.mo10b(this.f39c);
                hashSet.remove(cls);
                map.put(cls, objMo10b);
            } catch (Throwable th2) {
                throw new C0017c(th2);
            }
        }
        Trace.endSection();
        return objMo10b;
    }
}
