package p199t;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t.L */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3080L {

    /* JADX INFO: renamed from: i */
    public static final EnumC3080L f10571i;

    /* JADX INFO: renamed from: j */
    public static final EnumC3080L f10572j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC3080L[] f10573k;

    static {
        EnumC3080L enumC3080L = new EnumC3080L("Vertical", 0);
        f10571i = enumC3080L;
        EnumC3080L enumC3080L2 = new EnumC3080L("Horizontal", 1);
        f10572j = enumC3080L2;
        f10573k = new EnumC3080L[]{enumC3080L, enumC3080L2};
    }

    public static EnumC3080L valueOf(String str) {
        return (EnumC3080L) Enum.valueOf(EnumC3080L.class, str);
    }

    public static EnumC3080L[] values() {
        return (EnumC3080L[]) f10573k.clone();
    }
}
