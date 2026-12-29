package p029F3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: F3.w */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0622w {

    /* JADX INFO: renamed from: i */
    public static final EnumC0622w f2595i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0622w f2596j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0622w f2597k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0622w f2598l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ EnumC0622w[] f2599m;

    static {
        EnumC0622w enumC0622w = new EnumC0622w("DEFAULT", 0);
        f2595i = enumC0622w;
        EnumC0622w enumC0622w2 = new EnumC0622w("LAZY", 1);
        f2596j = enumC0622w2;
        EnumC0622w enumC0622w3 = new EnumC0622w("ATOMIC", 2);
        f2597k = enumC0622w3;
        EnumC0622w enumC0622w4 = new EnumC0622w("UNDISPATCHED", 3);
        f2598l = enumC0622w4;
        f2599m = new EnumC0622w[]{enumC0622w, enumC0622w2, enumC0622w3, enumC0622w4};
    }

    public static EnumC0622w valueOf(String str) {
        return (EnumC0622w) Enum.valueOf(EnumC0622w.class, str);
    }

    public static EnumC0622w[] values() {
        return (EnumC0622w[]) f2599m.clone();
    }
}
