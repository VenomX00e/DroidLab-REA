package p103Y;

import p002A1.C0017c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Y.p */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1474p {

    /* JADX INFO: renamed from: i */
    public static final EnumC1474p f5144i;

    /* JADX INFO: renamed from: j */
    public static final EnumC1474p f5145j;

    /* JADX INFO: renamed from: k */
    public static final EnumC1474p f5146k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC1474p[] f5147l;

    static {
        EnumC1474p enumC1474p = new EnumC1474p("Active", 0);
        f5144i = enumC1474p;
        EnumC1474p enumC1474p2 = new EnumC1474p("ActiveParent", 1);
        f5145j = enumC1474p2;
        EnumC1474p enumC1474p3 = new EnumC1474p("Captured", 2);
        EnumC1474p enumC1474p4 = new EnumC1474p("Inactive", 3);
        f5146k = enumC1474p4;
        f5147l = new EnumC1474p[]{enumC1474p, enumC1474p2, enumC1474p3, enumC1474p4};
    }

    public static EnumC1474p valueOf(String str) {
        return (EnumC1474p) Enum.valueOf(EnumC1474p.class, str);
    }

    public static EnumC1474p[] values() {
        return (EnumC1474p[]) f5147l.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2597a() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                throw new C0017c();
            }
        }
        return true;
    }
}
