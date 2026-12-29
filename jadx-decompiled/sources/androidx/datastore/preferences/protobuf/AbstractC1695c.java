package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1695c {

    /* JADX INFO: renamed from: a */
    public static final Class f5962a;

    /* JADX INFO: renamed from: b */
    public static final boolean f5963b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f5962a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f5963b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3419a() {
        return (f5962a == null || f5963b) ? false : true;
    }
}
