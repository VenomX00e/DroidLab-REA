package p175n3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: n3.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2577a {

    /* JADX INFO: renamed from: i */
    public static final EnumC2577a f8847i;

    /* JADX INFO: renamed from: j */
    public static final EnumC2577a f8848j;

    /* JADX INFO: renamed from: k */
    public static final EnumC2577a f8849k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC2577a[] f8850l;

    static {
        EnumC2577a enumC2577a = new EnumC2577a("COROUTINE_SUSPENDED", 0);
        f8847i = enumC2577a;
        EnumC2577a enumC2577a2 = new EnumC2577a("UNDECIDED", 1);
        f8848j = enumC2577a2;
        EnumC2577a enumC2577a3 = new EnumC2577a("RESUMED", 2);
        f8849k = enumC2577a3;
        f8850l = new EnumC2577a[]{enumC2577a, enumC2577a2, enumC2577a3};
    }

    public static EnumC2577a valueOf(String str) {
        return (EnumC2577a) Enum.valueOf(EnumC2577a.class, str);
    }

    public static EnumC2577a[] values() {
        return (EnumC2577a[]) f8850l.clone();
    }
}
