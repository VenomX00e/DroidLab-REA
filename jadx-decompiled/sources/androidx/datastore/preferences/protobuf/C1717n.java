package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1717n {

    /* JADX INFO: renamed from: a */
    public static volatile C1717n f6018a;

    /* JADX INFO: renamed from: b */
    public static final C1717n f6019b;

    static {
        C1717n c1717n = new C1717n();
        Map map = Collections.EMPTY_MAP;
        f6019b = c1717n;
    }

    /* JADX INFO: renamed from: a */
    public static C1717n m3543a() {
        C1717n c1717n;
        C1685U c1685u = C1685U.f5935c;
        C1717n c1717n2 = f6018a;
        if (c1717n2 != null) {
            return c1717n2;
        }
        synchronized (C1717n.class) {
            try {
                c1717n = f6018a;
                if (c1717n == null) {
                    Class cls = AbstractC1715m.f6017a;
                    C1717n c1717n3 = null;
                    if (cls != null) {
                        try {
                            c1717n3 = (C1717n) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    c1717n = c1717n3 != null ? c1717n3 : f6019b;
                    f6018a = c1717n;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1717n;
    }
}
