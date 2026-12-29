package p013C2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: C2.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0123l0 {

    /* JADX INFO: renamed from: i */
    public static final EnumC0123l0 f363i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0123l0 f364j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0123l0 f365k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0123l0 f366l;

    /* JADX INFO: renamed from: m */
    public static final EnumC0123l0 f367m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC0123l0[] f368n;

    static {
        EnumC0123l0 enumC0123l0 = new EnumC0123l0("TOP", 0);
        f363i = enumC0123l0;
        EnumC0123l0 enumC0123l1 = new EnumC0123l0("BOTTOM", 1);
        f364j = enumC0123l1;
        EnumC0123l0 enumC0123l2 = new EnumC0123l0("MIDDLE", 2);
        f365k = enumC0123l2;
        EnumC0123l0 enumC0123l3 = new EnumC0123l0("BOTH_REACHED", 3);
        f366l = enumC0123l3;
        EnumC0123l0 enumC0123l4 = new EnumC0123l0("UNKNOWN", 4);
        f367m = enumC0123l4;
        f368n = new EnumC0123l0[]{enumC0123l0, enumC0123l1, enumC0123l2, enumC0123l3, enumC0123l4};
    }

    public static EnumC0123l0 valueOf(String str) {
        return (EnumC0123l0) Enum.valueOf(EnumC0123l0.class, str);
    }

    public static EnumC0123l0[] values() {
        return (EnumC0123l0[]) f368n.clone();
    }
}
