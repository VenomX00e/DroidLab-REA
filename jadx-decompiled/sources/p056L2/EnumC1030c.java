package p056L2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: L2.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1030c {

    /* JADX INFO: renamed from: i */
    public static final EnumC1030c f3871i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC1030c[] f3872j;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1030c EF0;

    static {
        EnumC1030c enumC1030c = new EnumC1030c("CIRCLE", 0);
        EnumC1030c enumC1030c2 = new EnumC1030c("SQUARE", 1);
        EnumC1030c enumC1030c3 = new EnumC1030c("SQUIRCLE", 2);
        f3871i = enumC1030c3;
        f3872j = new EnumC1030c[]{enumC1030c, enumC1030c2, enumC1030c3, new EnumC1030c("FLOWER", 3), new EnumC1030c("SCALLOP", 4), new EnumC1030c("CLOVER", 5), new EnumC1030c("HEXAGON", 6)};
    }

    public static EnumC1030c valueOf(String str) {
        return (EnumC1030c) Enum.valueOf(EnumC1030c.class, str);
    }

    public static EnumC1030c[] values() {
        return (EnumC1030c[]) f3872j.clone();
    }
}
