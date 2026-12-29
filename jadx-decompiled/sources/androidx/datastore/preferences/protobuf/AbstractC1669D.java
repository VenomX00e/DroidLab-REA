package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1669D {

    /* JADX INFO: renamed from: a */
    public static final C1668C f5900a;

    /* JADX INFO: renamed from: b */
    public static final C1668C f5901b;

    static {
        C1685U c1685u = C1685U.f5935c;
        C1668C c1668c = null;
        try {
            c1668c = (C1668C) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f5900a = c1668c;
        f5901b = new C1668C();
    }
}
