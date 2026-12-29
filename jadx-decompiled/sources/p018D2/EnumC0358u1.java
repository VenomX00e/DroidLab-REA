package p018D2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: D2.u1 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0358u1 {

    /* JADX INFO: renamed from: i */
    public static final EnumC0358u1 f1794i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0358u1 f1795j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0358u1 f1796k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC0358u1[] f1797l;

    static {
        EnumC0358u1 enumC0358u1 = new EnumC0358u1("PINCH_IN", 0);
        f1794i = enumC0358u1;
        EnumC0358u1 enumC0358u2 = new EnumC0358u1("PINCH_OUT", 1);
        f1795j = enumC0358u2;
        EnumC0358u1 enumC0358u3 = new EnumC0358u1("NONE", 2);
        f1796k = enumC0358u3;
        f1797l = new EnumC0358u1[]{enumC0358u1, enumC0358u2, enumC0358u3};
    }

    public static EnumC0358u1 valueOf(String str) {
        return (EnumC0358u1) Enum.valueOf(EnumC0358u1.class, str);
    }

    public static EnumC0358u1[] values() {
        return (EnumC0358u1[]) f1797l.clone();
    }
}
