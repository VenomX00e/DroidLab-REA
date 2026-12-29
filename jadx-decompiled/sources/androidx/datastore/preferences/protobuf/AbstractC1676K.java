package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.K */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1676K {

    /* JADX INFO: renamed from: a */
    public static final C1675J f5912a;

    /* JADX INFO: renamed from: b */
    public static final C1675J f5913b;

    static {
        C1685U c1685u = C1685U.f5935c;
        C1675J c1675j = null;
        try {
            c1675j = (C1675J) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f5912a = c1675j;
        f5913b = new C1675J();
    }
}
