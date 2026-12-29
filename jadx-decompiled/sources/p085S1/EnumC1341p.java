package p085S1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S1.p */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1341p {

    /* JADX INFO: renamed from: i */
    public static final EnumC1341p f4859i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC1341p[] f4860j;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1341p EF0;

    static {
        EnumC1341p enumC1341p = new EnumC1341p("UNKNOWN", 0);
        EnumC1341p enumC1341p2 = new EnumC1341p("ANDROID_FIREBASE", 1);
        f4859i = enumC1341p2;
        f4860j = new EnumC1341p[]{enumC1341p, enumC1341p2};
    }

    public static EnumC1341p valueOf(String str) {
        return (EnumC1341p) Enum.valueOf(EnumC1341p.class, str);
    }

    public static EnumC1341p[] values() {
        return (EnumC1341p[]) f4860j.clone();
    }
}
