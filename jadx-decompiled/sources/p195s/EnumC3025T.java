package p195s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: s.T */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3025T {

    /* JADX INFO: renamed from: i */
    public static final EnumC3025T f10377i;

    /* JADX INFO: renamed from: j */
    public static final EnumC3025T f10378j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC3025T[] f10379k;

    static {
        EnumC3025T enumC3025T = new EnumC3025T("Default", 0);
        f10377i = enumC3025T;
        EnumC3025T enumC3025T2 = new EnumC3025T("UserInput", 1);
        f10378j = enumC3025T2;
        f10379k = new EnumC3025T[]{enumC3025T, enumC3025T2, new EnumC3025T("PreventUserInput", 2)};
    }

    public static EnumC3025T valueOf(String str) {
        return (EnumC3025T) Enum.valueOf(EnumC3025T.class, str);
    }

    public static EnumC3025T[] values() {
        return (EnumC3025T[]) f10379k.clone();
    }
}
