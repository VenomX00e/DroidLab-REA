package p206u1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import p195s.AbstractC3030Y;

/* JADX INFO: renamed from: u1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3174a {

    /* JADX INFO: renamed from: a */
    public final C3175b f10863a = new C3175b();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f10864b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet f10865c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    public volatile boolean f10866d;

    /* JADX INFO: renamed from: a */
    public static void m5807a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                AbstractC3030Y.m5732c(autoCloseable);
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }
}
