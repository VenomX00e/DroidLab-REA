package p038H3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: H3.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0768a {

    /* JADX INFO: renamed from: i */
    public static final EnumC0768a f3119i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0768a f3120j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0768a f3121k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC0768a[] f3122l;

    static {
        EnumC0768a enumC0768a = new EnumC0768a("SUSPEND", 0);
        f3119i = enumC0768a;
        EnumC0768a enumC0768a2 = new EnumC0768a("DROP_OLDEST", 1);
        f3120j = enumC0768a2;
        EnumC0768a enumC0768a3 = new EnumC0768a("DROP_LATEST", 2);
        f3121k = enumC0768a3;
        f3122l = new EnumC0768a[]{enumC0768a, enumC0768a2, enumC0768a3};
    }

    public static EnumC0768a valueOf(String str) {
        return (EnumC0768a) Enum.valueOf(EnumC0768a.class, str);
    }

    public static EnumC0768a[] values() {
        return (EnumC0768a[]) f3122l.clone();
    }
}
