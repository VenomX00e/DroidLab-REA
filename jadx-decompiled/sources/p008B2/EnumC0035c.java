package p008B2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: B2.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0035c {

    /* JADX INFO: renamed from: i */
    public static final EnumC0035c f83i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC0035c[] f84j;

    static {
        EnumC0035c enumC0035c = new EnumC0035c("DEFAULT", 0);
        f83i = enumC0035c;
        f84j = new EnumC0035c[]{enumC0035c, new EnumC0035c("SIGNED", 1), new EnumC0035c("FIXED", 2)};
    }

    public static EnumC0035c valueOf(String str) {
        return (EnumC0035c) Enum.valueOf(EnumC0035c.class, str);
    }

    public static EnumC0035c[] values() {
        return (EnumC0035c[]) f84j.clone();
    }
}
