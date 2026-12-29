package p023E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: E2.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0408a {

    /* JADX INFO: renamed from: i */
    public static final EnumC0408a f1970i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0408a f1971j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0408a f1972k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0408a f1973l;

    /* JADX INFO: renamed from: m */
    public static final EnumC0408a f1974m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC0408a[] f1975n;

    static {
        EnumC0408a enumC0408a = new EnumC0408a("IDLE", 0);
        f1970i = enumC0408a;
        EnumC0408a enumC0408a2 = new EnumC0408a("PRESSED", 1);
        f1971j = enumC0408a2;
        EnumC0408a enumC0408a3 = new EnumC0408a("DRAG_AXIS", 2);
        f1972k = enumC0408a3;
        EnumC0408a enumC0408a4 = new EnumC0408a("DRAG_CROSS", 3);
        f1973l = enumC0408a4;
        EnumC0408a enumC0408a5 = new EnumC0408a("CONSUMED", 4);
        f1974m = enumC0408a5;
        f1975n = new EnumC0408a[]{enumC0408a, enumC0408a2, enumC0408a3, enumC0408a4, enumC0408a5};
    }

    public static EnumC0408a valueOf(String str) {
        return (EnumC0408a) Enum.valueOf(EnumC0408a.class, str);
    }

    public static EnumC0408a[] values() {
        return (EnumC0408a[]) f1975n.clone();
    }
}
