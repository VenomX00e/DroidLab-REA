package p023E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: E2.s */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0426s {

    /* JADX INFO: renamed from: i */
    public static final EnumC0426s f2103i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0426s f2104j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0426s f2105k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0426s f2106l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ EnumC0426s[] f2107m;

    static {
        EnumC0426s enumC0426s = new EnumC0426s("LEFT", 0);
        f2103i = enumC0426s;
        EnumC0426s enumC0426s2 = new EnumC0426s("RIGHT", 1);
        f2104j = enumC0426s2;
        EnumC0426s enumC0426s3 = new EnumC0426s("TOP", 2);
        f2105k = enumC0426s3;
        EnumC0426s enumC0426s4 = new EnumC0426s("BOTTOM", 3);
        f2106l = enumC0426s4;
        f2107m = new EnumC0426s[]{enumC0426s, enumC0426s2, enumC0426s3, enumC0426s4};
    }

    public static EnumC0426s valueOf(String str) {
        return (EnumC0426s) Enum.valueOf(EnumC0426s.class, str);
    }

    public static EnumC0426s[] values() {
        return (EnumC0426s[]) f2107m.clone();
    }
}
