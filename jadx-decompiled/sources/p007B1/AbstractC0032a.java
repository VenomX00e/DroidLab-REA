package p007B1;

import android.os.Trace;

/* JADX INFO: renamed from: B1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0032a {
    /* JADX INFO: renamed from: a */
    public static void m73a(int i4, String str) {
        Trace.beginAsyncSection(str, i4);
    }

    /* JADX INFO: renamed from: b */
    public static void m74b(int i4, String str) {
        Trace.endAsyncSection(str, i4);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m75c() {
        return Trace.isEnabled();
    }
}
