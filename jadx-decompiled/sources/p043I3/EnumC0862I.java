package p043I3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I3.I */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0862I {

    /* JADX INFO: renamed from: i */
    public static final EnumC0862I f3398i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0862I f3399j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0862I f3400k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC0862I[] f3401l;

    static {
        EnumC0862I enumC0862I = new EnumC0862I("START", 0);
        f3398i = enumC0862I;
        EnumC0862I enumC0862I2 = new EnumC0862I("STOP", 1);
        f3399j = enumC0862I2;
        EnumC0862I enumC0862I3 = new EnumC0862I("STOP_AND_RESET_REPLAY_CACHE", 2);
        f3400k = enumC0862I3;
        f3401l = new EnumC0862I[]{enumC0862I, enumC0862I2, enumC0862I3};
    }

    public static EnumC0862I valueOf(String str) {
        return (EnumC0862I) Enum.valueOf(EnumC0862I.class, str);
    }

    public static EnumC0862I[] values() {
        return (EnumC0862I[]) f3401l.clone();
    }
}
