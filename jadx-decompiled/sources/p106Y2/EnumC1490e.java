package p106Y2;

import p005B.AbstractC0025a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Y2.e */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1490e {

    /* JADX INFO: renamed from: i */
    public static final EnumC1490e f5179i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC1490e[] f5180j;

    static {
        EnumC1490e enumC1490e = new EnumC1490e("PLAIN_TEXT", 0);
        f5179i = enumC1490e;
        f5180j = new EnumC1490e[]{enumC1490e};
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1490e m2676a(String str) throws NoSuchFieldException {
        for (EnumC1490e enumC1490e : values()) {
            enumC1490e.getClass();
            if ("text/plain".equals(str)) {
                return enumC1490e;
            }
        }
        throw new NoSuchFieldException(AbstractC0025a.m58t("No such ClipboardContentFormat: ", str));
    }

    public static EnumC1490e valueOf(String str) {
        return (EnumC1490e) Enum.valueOf(EnumC1490e.class, str);
    }

    public static EnumC1490e[] values() {
        return (EnumC1490e[]) f5180j.clone();
    }
}
