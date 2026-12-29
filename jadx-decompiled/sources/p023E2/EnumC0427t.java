package p023E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: E2.t */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0427t {

    /* JADX INFO: renamed from: i */
    public static final EnumC0427t f2108i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0427t f2109j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0427t f2110k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0427t f2111l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ EnumC0427t[] f2112m;

    static {
        EnumC0427t enumC0427t = new EnumC0427t("LEFT", 0);
        f2108i = enumC0427t;
        EnumC0427t enumC0427t2 = new EnumC0427t("RIGHT", 1);
        f2109j = enumC0427t2;
        EnumC0427t enumC0427t3 = new EnumC0427t("TOP", 2);
        f2110k = enumC0427t3;
        EnumC0427t enumC0427t4 = new EnumC0427t("BOTTOM", 3);
        f2111l = enumC0427t4;
        f2112m = new EnumC0427t[]{enumC0427t, enumC0427t2, enumC0427t3, enumC0427t4};
    }

    public static EnumC0427t valueOf(String str) {
        return (EnumC0427t) Enum.valueOf(EnumC0427t.class, str);
    }

    public static EnumC0427t[] values() {
        return (EnumC0427t[]) f2112m.clone();
    }
}
