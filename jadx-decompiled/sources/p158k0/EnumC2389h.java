package p158k0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: k0.h */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2389h {

    /* JADX INFO: renamed from: i */
    public static final EnumC2389h f8300i;

    /* JADX INFO: renamed from: j */
    public static final EnumC2389h f8301j;

    /* JADX INFO: renamed from: k */
    public static final EnumC2389h f8302k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC2389h[] f8303l;

    static {
        EnumC2389h enumC2389h = new EnumC2389h("Initial", 0);
        f8300i = enumC2389h;
        EnumC2389h enumC2389h2 = new EnumC2389h("Main", 1);
        f8301j = enumC2389h2;
        EnumC2389h enumC2389h3 = new EnumC2389h("Final", 2);
        f8302k = enumC2389h3;
        f8303l = new EnumC2389h[]{enumC2389h, enumC2389h2, enumC2389h3};
    }

    public static EnumC2389h valueOf(String str) {
        return (EnumC2389h) Enum.valueOf(EnumC2389h.class, str);
    }

    public static EnumC2389h[] values() {
        return (EnumC2389h[]) f8303l.clone();
    }
}
