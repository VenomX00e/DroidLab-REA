package p183p2;

import android.content.Context;
import p089T1.C1386j;

/* JADX INFO: renamed from: p2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2687b {

    /* JADX INFO: renamed from: b */
    public static final C2687b f9149b;

    /* JADX INFO: renamed from: a */
    public C1386j f9150a;

    static {
        C2687b c2687b = new C2687b();
        c2687b.f9150a = null;
        f9149b = c2687b;
    }

    /* JADX INFO: renamed from: a */
    public static C1386j m5212a(Context context) {
        C1386j c1386j;
        C2687b c2687b = f9149b;
        synchronized (c2687b) {
            try {
                if (c2687b.f9150a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    c2687b.f9150a = new C1386j(context, 2);
                }
                c1386j = c2687b.f9150a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1386j;
    }
}
