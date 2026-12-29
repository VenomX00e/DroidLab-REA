package p045J0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: J0.j */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0914j {

    /* JADX INFO: renamed from: i */
    public static final EnumC0914j f3546i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0914j f3547j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC0914j[] f3548k;

    static {
        EnumC0914j enumC0914j = new EnumC0914j("Ltr", 0);
        f3546i = enumC0914j;
        EnumC0914j enumC0914j2 = new EnumC0914j("Rtl", 1);
        f3547j = enumC0914j2;
        f3548k = new EnumC0914j[]{enumC0914j, enumC0914j2};
    }

    public static EnumC0914j valueOf(String str) {
        return (EnumC0914j) Enum.valueOf(EnumC0914j.class, str);
    }

    public static EnumC0914j[] values() {
        return (EnumC0914j[]) f3548k.clone();
    }
}
