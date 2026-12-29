package p068O1;

import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1932d1;
import com.google.android.gms.internal.play_billing.C1935e1;
import com.google.android.gms.internal.play_billing.C1938f1;
import com.google.android.gms.internal.play_billing.C1941g1;
import com.google.android.gms.internal.play_billing.C1944h1;
import com.google.android.gms.internal.play_billing.C1947i1;
import com.google.android.gms.internal.play_billing.EnumC1953k1;

/* JADX INFO: renamed from: O1.H */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1129H {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f4157a = 0;

    static {
        int i4 = InterfaceC1130I.f4158d;
    }

    /* JADX INFO: renamed from: a */
    public static String m2034a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i4 = AbstractC1987w.f6721a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1935e1 m2035b(int i4, int i5, C1144h c1144h, String str, EnumC1953k1 enumC1953k1) {
        try {
            C1944h1 c1944h1M3995s = C1947i1.m3995s();
            int i6 = c1144h.f4265a;
            c1944h1M3995s.m4047c();
            C1947i1.m3994r((C1947i1) c1944h1M3995s.f6719j, i6);
            String str2 = c1144h.f4267c;
            c1944h1M3995s.m4047c();
            C1947i1.m3991o((C1947i1) c1944h1M3995s.f6719j, str2);
            int i7 = c1144h.f4266b;
            if (i7 != 0) {
                c1944h1M3995s.m4047c();
                C1947i1.m3992p((C1947i1) c1944h1M3995s.f6719j, i7);
            }
            if (i4 != 0) {
                c1944h1M3995s.m3988d(i4);
            }
            if (str != null) {
                c1944h1M3995s.m4047c();
                C1947i1.m3990n((C1947i1) c1944h1M3995s.f6719j, str);
            }
            C1932d1 c1932d1M3974v = C1935e1.m3974v();
            c1932d1M3974v.m3959d(c1944h1M3995s);
            c1932d1M3974v.m3961f(i5);
            if (!enumC1953k1.equals(EnumC1953k1.f6662j)) {
                c1932d1M3974v.m4047c();
                C1935e1.m3968p((C1935e1) c1932d1M3974v.f6719j, enumC1953k1);
            }
            return (C1935e1) c1932d1M3974v.m4045a();
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C1941g1 m2036c(int i4, EnumC1953k1 enumC1953k1) {
        try {
            C1938f1 c1938f1M3984t = C1941g1.m3984t();
            c1938f1M3984t.m4047c();
            C1941g1.m3983s((C1941g1) c1938f1M3984t.f6719j, i4);
            if (!enumC1953k1.equals(EnumC1953k1.f6662j)) {
                c1938f1M3984t.m4047c();
                C1941g1.m3979o((C1941g1) c1938f1M3984t.f6719j, enumC1953k1);
            }
            return (C1941g1) c1938f1M3984t.m4045a();
        } catch (Exception e2) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to create logging payload", e2);
            return null;
        }
    }
}
