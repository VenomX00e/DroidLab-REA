package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.o */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1775o {

    /* JADX INFO: renamed from: i */
    public static final EnumC1775o f6123i;

    /* JADX INFO: renamed from: j */
    public static final EnumC1775o f6124j;

    /* JADX INFO: renamed from: k */
    public static final EnumC1775o f6125k;

    /* JADX INFO: renamed from: l */
    public static final EnumC1775o f6126l;

    /* JADX INFO: renamed from: m */
    public static final EnumC1775o f6127m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC1775o[] f6128n;

    static {
        EnumC1775o enumC1775o = new EnumC1775o("DESTROYED", 0);
        f6123i = enumC1775o;
        EnumC1775o enumC1775o2 = new EnumC1775o("INITIALIZED", 1);
        f6124j = enumC1775o2;
        EnumC1775o enumC1775o3 = new EnumC1775o("CREATED", 2);
        f6125k = enumC1775o3;
        EnumC1775o enumC1775o4 = new EnumC1775o("STARTED", 3);
        f6126l = enumC1775o4;
        EnumC1775o enumC1775o5 = new EnumC1775o("RESUMED", 4);
        f6127m = enumC1775o5;
        f6128n = new EnumC1775o[]{enumC1775o, enumC1775o2, enumC1775o3, enumC1775o4, enumC1775o5};
    }

    public static EnumC1775o valueOf(String str) {
        return (EnumC1775o) Enum.valueOf(EnumC1775o.class, str);
    }

    public static EnumC1775o[] values() {
        return (EnumC1775o[]) f6128n.clone();
    }
}
