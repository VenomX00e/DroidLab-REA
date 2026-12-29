package p218x0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x0.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3334a {

    /* JADX INFO: renamed from: i */
    public static final EnumC3334a f11262i;

    /* JADX INFO: renamed from: j */
    public static final EnumC3334a f11263j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC3334a[] f11264k;

    static {
        EnumC3334a enumC3334a = new EnumC3334a("On", 0);
        f11262i = enumC3334a;
        EnumC3334a enumC3334a2 = new EnumC3334a("Off", 1);
        f11263j = enumC3334a2;
        f11264k = new EnumC3334a[]{enumC3334a, enumC3334a2, new EnumC3334a("Indeterminate", 2)};
    }

    public static EnumC3334a valueOf(String str) {
        return (EnumC3334a) Enum.valueOf(EnumC3334a.class, str);
    }

    public static EnumC3334a[] values() {
        return (EnumC3334a[]) f11264k.clone();
    }
}
