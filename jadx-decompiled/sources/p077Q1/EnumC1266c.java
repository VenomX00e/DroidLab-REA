package p077Q1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Q1.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1266c {

    /* JADX INFO: renamed from: i */
    public static final EnumC1266c f4598i;

    /* JADX INFO: renamed from: j */
    public static final EnumC1266c f4599j;

    /* JADX INFO: renamed from: k */
    public static final EnumC1266c f4600k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC1266c[] f4601l;

    static {
        EnumC1266c enumC1266c = new EnumC1266c("DEFAULT", 0);
        f4598i = enumC1266c;
        EnumC1266c enumC1266c2 = new EnumC1266c("VERY_LOW", 1);
        f4599j = enumC1266c2;
        EnumC1266c enumC1266c3 = new EnumC1266c("HIGHEST", 2);
        f4600k = enumC1266c3;
        f4601l = new EnumC1266c[]{enumC1266c, enumC1266c2, enumC1266c3};
    }

    public static EnumC1266c valueOf(String str) {
        return (EnumC1266c) Enum.valueOf(EnumC1266c.class, str);
    }

    public static EnumC1266c[] values() {
        return (EnumC1266c[]) f4601l.clone();
    }
}
