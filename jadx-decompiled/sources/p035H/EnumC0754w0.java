package p035H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: H.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0754w0 {

    /* JADX INFO: renamed from: i */
    public static final EnumC0754w0 f3075i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0754w0 f3076j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0754w0 f3077k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0754w0 f3078l;

    /* JADX INFO: renamed from: m */
    public static final EnumC0754w0 f3079m;

    /* JADX INFO: renamed from: n */
    public static final EnumC0754w0 f3080n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ EnumC0754w0[] f3081o;

    static {
        EnumC0754w0 enumC0754w0 = new EnumC0754w0("ShutDown", 0);
        f3075i = enumC0754w0;
        EnumC0754w0 enumC0754w1 = new EnumC0754w0("ShuttingDown", 1);
        f3076j = enumC0754w1;
        EnumC0754w0 enumC0754w2 = new EnumC0754w0("Inactive", 2);
        f3077k = enumC0754w2;
        EnumC0754w0 enumC0754w3 = new EnumC0754w0("InactivePendingWork", 3);
        f3078l = enumC0754w3;
        EnumC0754w0 enumC0754w4 = new EnumC0754w0("Idle", 4);
        f3079m = enumC0754w4;
        EnumC0754w0 enumC0754w5 = new EnumC0754w0("PendingWork", 5);
        f3080n = enumC0754w5;
        f3081o = new EnumC0754w0[]{enumC0754w0, enumC0754w1, enumC0754w2, enumC0754w3, enumC0754w4, enumC0754w5};
    }

    public static EnumC0754w0 valueOf(String str) {
        return (EnumC0754w0) Enum.valueOf(EnumC0754w0.class, str);
    }

    public static EnumC0754w0[] values() {
        return (EnumC0754w0[]) f3081o.clone();
    }
}
