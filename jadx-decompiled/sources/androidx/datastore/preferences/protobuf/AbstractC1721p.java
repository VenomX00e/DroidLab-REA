package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1721p {

    /* JADX INFO: renamed from: a */
    public static final C1719o f6021a = new C1719o();

    /* JADX INFO: renamed from: b */
    public static final C1719o f6022b;

    static {
        C1685U c1685u = C1685U.f5935c;
        C1719o c1719o = null;
        try {
            c1719o = (C1719o) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f6022b = c1719o;
    }
}
