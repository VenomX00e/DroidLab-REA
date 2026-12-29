package p029F3;

/* JADX INFO: renamed from: F3.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0607o0 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f2579a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static AbstractC0567O m1191a() {
        ThreadLocal threadLocal = f2579a;
        AbstractC0567O abstractC0567O = (AbstractC0567O) threadLocal.get();
        if (abstractC0567O != null) {
            return abstractC0567O;
        }
        C0584d c0584d = new C0584d(Thread.currentThread());
        threadLocal.set(c0584d);
        return c0584d;
    }
}
