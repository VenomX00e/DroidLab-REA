package androidx.lifecycle;

import java.util.Iterator;
import p206u1.C3174a;

/* JADX INFO: renamed from: androidx.lifecycle.T */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1755T {

    /* JADX INFO: renamed from: a */
    public final C3174a f6101a = new C3174a();

    /* JADX INFO: renamed from: a */
    public final void m3587a() {
        C3174a c3174a = this.f6101a;
        if (c3174a == null || c3174a.f10866d) {
            return;
        }
        c3174a.f10866d = true;
        synchronized (c3174a.f10863a) {
            try {
                Iterator it = c3174a.f10864b.values().iterator();
                while (it.hasNext()) {
                    C3174a.m5807a((AutoCloseable) it.next());
                }
                Iterator it2 = c3174a.f10865c.iterator();
                while (it2.hasNext()) {
                    C3174a.m5807a((AutoCloseable) it2.next());
                }
                c3174a.f10865c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m3588b() {
    }
}
