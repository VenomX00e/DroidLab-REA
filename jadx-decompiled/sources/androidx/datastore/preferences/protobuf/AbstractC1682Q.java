package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1682Q {

    /* JADX INFO: renamed from: a */
    public static final C1681P f5933a;

    /* JADX INFO: renamed from: b */
    public static final C1681P f5934b;

    static {
        C1685U c1685u = C1685U.f5935c;
        C1681P c1681p = null;
        try {
            c1681p = (C1681P) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f5933a = c1681p;
        f5934b = new C1681P();
    }
}
