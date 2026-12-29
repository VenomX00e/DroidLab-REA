package p185q;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q.w */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2732w {

    /* JADX INFO: renamed from: i */
    public static final EnumC2732w f9290i;

    /* JADX INFO: renamed from: j */
    public static final EnumC2732w f9291j;

    /* JADX INFO: renamed from: k */
    public static final EnumC2732w f9292k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC2732w[] f9293l;

    static {
        EnumC2732w enumC2732w = new EnumC2732w("PreEnter", 0);
        f9290i = enumC2732w;
        EnumC2732w enumC2732w2 = new EnumC2732w("Visible", 1);
        f9291j = enumC2732w2;
        EnumC2732w enumC2732w3 = new EnumC2732w("PostExit", 2);
        f9292k = enumC2732w3;
        f9293l = new EnumC2732w[]{enumC2732w, enumC2732w2, enumC2732w3};
    }

    public static EnumC2732w valueOf(String str) {
        return (EnumC2732w) Enum.valueOf(EnumC2732w.class, str);
    }

    public static EnumC2732w[] values() {
        return (EnumC2732w[]) f9293l.clone();
    }
}
