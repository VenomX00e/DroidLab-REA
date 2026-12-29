package p061M3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M3.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1087b {

    /* JADX INFO: renamed from: i */
    public static final EnumC1087b f4051i;

    /* JADX INFO: renamed from: j */
    public static final EnumC1087b f4052j;

    /* JADX INFO: renamed from: k */
    public static final EnumC1087b f4053k;

    /* JADX INFO: renamed from: l */
    public static final EnumC1087b f4054l;

    /* JADX INFO: renamed from: m */
    public static final EnumC1087b f4055m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC1087b[] f4056n;

    static {
        EnumC1087b enumC1087b = new EnumC1087b("CPU_ACQUIRED", 0);
        f4051i = enumC1087b;
        EnumC1087b enumC1087b2 = new EnumC1087b("BLOCKING", 1);
        f4052j = enumC1087b2;
        EnumC1087b enumC1087b3 = new EnumC1087b("PARKING", 2);
        f4053k = enumC1087b3;
        EnumC1087b enumC1087b4 = new EnumC1087b("DORMANT", 3);
        f4054l = enumC1087b4;
        EnumC1087b enumC1087b5 = new EnumC1087b("TERMINATED", 4);
        f4055m = enumC1087b5;
        f4056n = new EnumC1087b[]{enumC1087b, enumC1087b2, enumC1087b3, enumC1087b4, enumC1087b5};
    }

    public static EnumC1087b valueOf(String str) {
        return (EnumC1087b) Enum.valueOf(EnumC1087b.class, str);
    }

    public static EnumC1087b[] values() {
        return (EnumC1087b[]) f4056n.clone();
    }
}
