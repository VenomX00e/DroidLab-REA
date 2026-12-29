package p142g3;

import android.os.Trace;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: g3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2133a implements AutoCloseable {
    /* JADX INFO: renamed from: a */
    public static String m4322a(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    /* JADX INFO: renamed from: b */
    public static void m4323b(String str) {
        Trace.beginSection(AbstractC2686a.m5186R(m4322a(str)));
    }
}
