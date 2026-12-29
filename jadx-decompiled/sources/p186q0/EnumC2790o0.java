package p186q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2790o0 {

    /* JADX INFO: renamed from: i */
    public static final EnumC2790o0 f9557i;

    /* JADX INFO: renamed from: j */
    public static final EnumC2790o0 f9558j;

    /* JADX INFO: renamed from: k */
    public static final EnumC2790o0 f9559k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC2790o0[] f9560l;

    static {
        EnumC2790o0 enumC2790o0 = new EnumC2790o0("ContinueTraversal", 0);
        f9557i = enumC2790o0;
        EnumC2790o0 enumC2790o1 = new EnumC2790o0("SkipSubtreeAndContinueTraversal", 1);
        f9558j = enumC2790o1;
        EnumC2790o0 enumC2790o2 = new EnumC2790o0("CancelTraversal", 2);
        f9559k = enumC2790o2;
        f9560l = new EnumC2790o0[]{enumC2790o0, enumC2790o1, enumC2790o2};
    }

    public static EnumC2790o0 valueOf(String str) {
        return (EnumC2790o0) Enum.valueOf(EnumC2790o0.class, str);
    }

    public static EnumC2790o0[] values() {
        return (EnumC2790o0[]) f9560l.clone();
    }
}
