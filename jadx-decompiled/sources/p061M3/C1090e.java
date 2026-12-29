package p061M3;

/* JADX INFO: renamed from: M3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1090e extends AbstractC1093h {

    /* JADX INFO: renamed from: l */
    public static final C1090e f4070l;

    static {
        int i4 = AbstractC1096k.f4078c;
        int i5 = AbstractC1096k.f4079d;
        long j4 = AbstractC1096k.f4080e;
        String str = AbstractC1096k.f4076a;
        C1090e c1090e = new C1090e();
        c1090e.f4072k = new ExecutorC1088c(i4, i5, j4, str);
        f4070l = c1090e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p029F3.AbstractC0612r
    public final String toString() {
        return "Dispatchers.Default";
    }
}
