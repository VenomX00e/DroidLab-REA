package p133e3;

/* JADX INFO: renamed from: e3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2055a extends RuntimeException {

    /* JADX INFO: renamed from: i */
    public final String f7124i;

    /* JADX INFO: renamed from: j */
    public final String f7125j;

    /* JADX INFO: renamed from: k */
    public final Object f7126k;

    public C2055a(String str, String str2, String str3) {
        this.f7124i = str;
        this.f7125j = str2;
        this.f7126k = str3;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f7125j;
    }
}
