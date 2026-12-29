package p056L2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: L2.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1029b {

    /* JADX INFO: renamed from: i */
    public static final EnumC1029b f3868i;

    /* JADX INFO: renamed from: j */
    public static final EnumC1029b f3869j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC1029b[] f3870k;

    static {
        EnumC1029b enumC1029b = new EnumC1029b("GRID", 0);
        f3868i = enumC1029b;
        EnumC1029b enumC1029b2 = new EnumC1029b("COVER", 1);
        f3869j = enumC1029b2;
        f3870k = new EnumC1029b[]{enumC1029b, enumC1029b2};
    }

    public static EnumC1029b valueOf(String str) {
        return (EnumC1029b) Enum.valueOf(EnumC1029b.class, str);
    }

    public static EnumC1029b[] values() {
        return (EnumC1029b[]) f3870k.clone();
    }
}
