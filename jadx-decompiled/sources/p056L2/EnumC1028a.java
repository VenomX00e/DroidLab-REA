package p056L2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: L2.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1028a {

    /* JADX INFO: renamed from: i */
    public static final EnumC1028a f3865i;

    /* JADX INFO: renamed from: j */
    public static final EnumC1028a f3866j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC1028a[] f3867k;

    static {
        EnumC1028a enumC1028a = new EnumC1028a("DYNAMIC", 0);
        f3865i = enumC1028a;
        EnumC1028a enumC1028a2 = new EnumC1028a("DARK", 1);
        EnumC1028a enumC1028a3 = new EnumC1028a("LIGHT", 2);
        EnumC1028a enumC1028a4 = new EnumC1028a("ACCENT", 3);
        f3866j = enumC1028a4;
        f3867k = new EnumC1028a[]{enumC1028a, enumC1028a2, enumC1028a3, enumC1028a4};
    }

    public static EnumC1028a valueOf(String str) {
        return (EnumC1028a) Enum.valueOf(EnumC1028a.class, str);
    }

    public static EnumC1028a[] values() {
        return (EnumC1028a[]) f3867k.clone();
    }
}
