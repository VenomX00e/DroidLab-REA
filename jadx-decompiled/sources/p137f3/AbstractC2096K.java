package p137f3;

import android.content.Context;
import java.util.List;
import java.util.Set;
import p010C.C0051g;
import p014C3.InterfaceC0144e;
import p024E3.AbstractC0444n;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.C0603m0;
import p029F3.InterfaceC0620v;
import p035H.C0758y0;
import p061M3.C1090e;
import p061M3.ExecutorC1089d;
import p105Y1.C1485d;
import p150i1.C2173L;
import p150i1.C2177P;
import p150i1.C2193d;
import p156j3.AbstractC2350m;
import p158k0.C2396o;
import p159k1.C2404a;
import p159k1.C2405b;
import p163l0.AbstractC2517d;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3296t;
import p216w3.C3277a;
import p216w3.C3289m;

/* JADX INFO: renamed from: f3.K */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2096K {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ InterfaceC0144e[] f7270a;

    /* JADX INFO: renamed from: b */
    public static final C2405b f7271b;

    static {
        C3289m c3289m = new C3289m(C3277a.f11145i, AbstractC2096K.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        AbstractC3296t.f11165a.getClass();
        f7270a = new InterfaceC0144e[]{c3289m};
        C1090e c1090e = AbstractC0557E.f2515a;
        ExecutorC1089d executorC1089d = ExecutorC1089d.f4068k;
        C0603m0 c0603m0M1200c = AbstractC0624y.m1200c();
        executorC1089d.getClass();
        f7271b = new C2405b(C2404a.f8355j, AbstractC0624y.m1199b(AbstractC2517d.m4923p(executorC1089d, c0603m0M1200c)));
    }

    /* JADX INFO: renamed from: a */
    public static final C2396o m4312a(Context context) {
        C2396o c2396o;
        AbstractC3284h.m5898e(context, "<this>");
        C2405b c2405b = f7271b;
        InterfaceC0144e interfaceC0144e = f7270a[0];
        c2405b.getClass();
        AbstractC3284h.m5898e(interfaceC0144e, "property");
        C2396o c2396o2 = c2405b.f8359d;
        if (c2396o2 != null) {
            return c2396o2;
        }
        synchronized (c2405b.f8358c) {
            try {
                if (c2405b.f8359d == null) {
                    Context applicationContext = context.getApplicationContext();
                    InterfaceC3204c interfaceC3204c = c2405b.f8356a;
                    AbstractC3284h.m5897d(applicationContext, "applicationContext");
                    List list = (List) interfaceC3204c.mo64h(applicationContext);
                    InterfaceC0620v interfaceC0620v = c2405b.f8357b;
                    C0758y0 c0758y0 = new C0758y0(applicationContext, 4, c2405b);
                    AbstractC3284h.m5898e(list, "migrations");
                    C2173L c2173l = new C2173L(new C2177P(new C0051g(16, c0758y0)), AbstractC2350m.m4591t(new C2193d(list, null)), new C1485d(29), interfaceC0620v);
                    c2405b.f8359d = new C2396o(5, new C2396o(5, c2173l));
                }
                c2396o = c2405b.f8359d;
                AbstractC3284h.m5895b(c2396o);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2396o;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m4313b(String str, Object obj, Set set) {
        AbstractC3284h.m5898e(str, "key");
        if (set == null) {
            return (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double);
        }
        return set.contains(str);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m4314c(Object obj, C1485d c1485d) {
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        if (AbstractC0444n.m1036d0(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false)) {
            if (AbstractC0444n.m1036d0(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false)) {
                return obj;
            }
            String strSubstring = str.substring(40);
            AbstractC3284h.m5897d(strSubstring, "substring(...)");
            return c1485d.m2646e(strSubstring);
        }
        if (!AbstractC0444n.m1036d0(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu", false)) {
            return obj;
        }
        String strSubstring2 = str.substring(40);
        AbstractC3284h.m5897d(strSubstring2, "substring(...)");
        return Double.valueOf(Double.parseDouble(strSubstring2));
    }
}
