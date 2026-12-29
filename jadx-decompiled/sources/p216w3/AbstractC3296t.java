package p216w3;

/* JADX INFO: renamed from: w3.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3296t {

    /* JADX INFO: renamed from: a */
    public static final C3297u f11165a;

    static {
        C3297u c3297u = null;
        try {
            c3297u = (C3297u) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c3297u == null) {
            c3297u = new C3297u();
        }
        f11165a = c3297u;
    }

    /* JADX INFO: renamed from: a */
    public static C3280d m5905a(Class cls) {
        f11165a.getClass();
        return new C3280d(cls);
    }
}
