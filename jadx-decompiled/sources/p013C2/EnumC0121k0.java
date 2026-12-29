package p013C2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: C2.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0121k0 {

    /* JADX INFO: renamed from: i */
    public static final EnumC0121k0 f353i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0121k0 f354j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0121k0 f355k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0121k0 f356l;

    /* JADX INFO: renamed from: m */
    public static final EnumC0121k0 f357m;

    /* JADX INFO: renamed from: n */
    public static final EnumC0121k0 f358n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ EnumC0121k0[] f359o;

    static {
        EnumC0121k0 enumC0121k0 = new EnumC0121k0("NONE", 0);
        f353i = enumC0121k0;
        EnumC0121k0 enumC0121k1 = new EnumC0121k0("TOGGLE_WIFI", 1);
        f354j = enumC0121k1;
        EnumC0121k0 enumC0121k2 = new EnumC0121k0("TOGGLE_BLUETOOTH", 2);
        f355k = enumC0121k2;
        EnumC0121k0 enumC0121k3 = new EnumC0121k0("TOGGLE_MOBILE_DATA", 3);
        f356l = enumC0121k3;
        EnumC0121k0 enumC0121k4 = new EnumC0121k0("TOGGLE_LOCATION", 4);
        f357m = enumC0121k4;
        EnumC0121k0 enumC0121k5 = new EnumC0121k0("CONFIRM_MOBILE_DATA_DIALOG", 5);
        f358n = enumC0121k5;
        f359o = new EnumC0121k0[]{enumC0121k0, enumC0121k1, enumC0121k2, enumC0121k3, enumC0121k4, enumC0121k5};
    }

    public static EnumC0121k0 valueOf(String str) {
        return (EnumC0121k0) Enum.valueOf(EnumC0121k0.class, str);
    }

    public static EnumC0121k0[] values() {
        return (EnumC0121k0[]) f359o.clone();
    }
}
