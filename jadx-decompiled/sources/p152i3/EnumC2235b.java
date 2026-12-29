package p152i3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: i3.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2235b {

    /* JADX INFO: renamed from: i */
    public static final EnumC2235b f7680i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC2235b[] f7681j;

    static {
        EnumC2235b enumC2235b = new EnumC2235b("WARNING", 0);
        f7680i = enumC2235b;
        f7681j = new EnumC2235b[]{enumC2235b, new EnumC2235b("ERROR", 1), new EnumC2235b("HIDDEN", 2)};
    }

    public static EnumC2235b valueOf(String str) {
        return (EnumC2235b) Enum.valueOf(EnumC2235b.class, str);
    }

    public static EnumC2235b[] values() {
        return (EnumC2235b[]) f7681j.clone();
    }
}
