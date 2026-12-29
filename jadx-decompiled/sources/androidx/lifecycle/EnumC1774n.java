package androidx.lifecycle;

import p159k1.C2412i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.n */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1774n {
    private static final /* synthetic */ EnumC1774n[] $VALUES;
    public static final C1772l Companion;
    public static final EnumC1774n ON_ANY;
    public static final EnumC1774n ON_CREATE;
    public static final EnumC1774n ON_DESTROY;
    public static final EnumC1774n ON_PAUSE;
    public static final EnumC1774n ON_RESUME;
    public static final EnumC1774n ON_START;
    public static final EnumC1774n ON_STOP;

    static {
        EnumC1774n enumC1774n = new EnumC1774n("ON_CREATE", 0);
        ON_CREATE = enumC1774n;
        EnumC1774n enumC1774n2 = new EnumC1774n("ON_START", 1);
        ON_START = enumC1774n2;
        EnumC1774n enumC1774n3 = new EnumC1774n("ON_RESUME", 2);
        ON_RESUME = enumC1774n3;
        EnumC1774n enumC1774n4 = new EnumC1774n("ON_PAUSE", 3);
        ON_PAUSE = enumC1774n4;
        EnumC1774n enumC1774n5 = new EnumC1774n("ON_STOP", 4);
        ON_STOP = enumC1774n5;
        EnumC1774n enumC1774n6 = new EnumC1774n("ON_DESTROY", 5);
        ON_DESTROY = enumC1774n6;
        EnumC1774n enumC1774n7 = new EnumC1774n("ON_ANY", 6);
        ON_ANY = enumC1774n7;
        $VALUES = new EnumC1774n[]{enumC1774n, enumC1774n2, enumC1774n3, enumC1774n4, enumC1774n5, enumC1774n6, enumC1774n7};
        Companion = new C1772l();
    }

    public static EnumC1774n valueOf(String str) {
        return (EnumC1774n) Enum.valueOf(EnumC1774n.class, str);
    }

    public static EnumC1774n[] values() {
        return (EnumC1774n[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC1775o m3596a() {
        switch (AbstractC1773m.f6122a[ordinal()]) {
            case 1:
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return EnumC1775o.f6125k;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return EnumC1775o.f6126l;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return EnumC1775o.f6127m;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC1775o.f6123i;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
