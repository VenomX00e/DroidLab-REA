package p061M3;

import java.util.concurrent.TimeUnit;
import p053K3.AbstractC0981a;
import p053K3.AbstractC1001u;

/* JADX INFO: renamed from: M3.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1096k {

    /* JADX INFO: renamed from: a */
    public static final String f4076a;

    /* JADX INFO: renamed from: b */
    public static final long f4077b;

    /* JADX INFO: renamed from: c */
    public static final int f4078c;

    /* JADX INFO: renamed from: d */
    public static final int f4079d;

    /* JADX INFO: renamed from: e */
    public static final long f4080e;

    /* JADX INFO: renamed from: f */
    public static final C1092g f4081f;

    static {
        String property;
        int i4 = AbstractC1001u.f3807a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f4076a = property;
        f4077b = AbstractC0981a.m1788i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i5 = AbstractC1001u.f3807a;
        if (i5 < 2) {
            i5 = 2;
        }
        f4078c = AbstractC0981a.m1789j(i5, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f4079d = AbstractC0981a.m1789j(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f4080e = TimeUnit.SECONDS.toNanos(AbstractC0981a.m1788i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f4081f = C1092g.f4071a;
    }
}
