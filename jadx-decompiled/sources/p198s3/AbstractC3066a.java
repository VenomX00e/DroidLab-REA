package p198s3;

/* JADX INFO: renamed from: s3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3066a {

    /* JADX INFO: renamed from: a */
    public static final Integer f10515a;

    static {
        Integer num;
        Integer num2 = null;
        try {
            Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            num = obj instanceof Integer ? (Integer) obj : null;
        } catch (Throwable unused) {
        }
        if (num != null && num.intValue() > 0) {
            num2 = num;
        }
        f10515a = num2;
    }
}
