package p085S1;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S1.u */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1346u {

    /* JADX INFO: renamed from: i */
    public static final SparseArray f4863i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC1346u[] f4864j;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1346u EF1;

    static {
        EnumC1346u enumC1346u = new EnumC1346u("MOBILE", 0);
        EnumC1346u enumC1346u2 = new EnumC1346u("WIFI", 1);
        EnumC1346u enumC1346u3 = new EnumC1346u("MOBILE_MMS", 2);
        EnumC1346u enumC1346u4 = new EnumC1346u("MOBILE_SUPL", 3);
        EnumC1346u enumC1346u5 = new EnumC1346u("MOBILE_DUN", 4);
        EnumC1346u enumC1346u6 = new EnumC1346u("MOBILE_HIPRI", 5);
        EnumC1346u enumC1346u7 = new EnumC1346u("WIMAX", 6);
        EnumC1346u enumC1346u8 = new EnumC1346u("BLUETOOTH", 7);
        EnumC1346u enumC1346u9 = new EnumC1346u("DUMMY", 8);
        EnumC1346u enumC1346u10 = new EnumC1346u("ETHERNET", 9);
        EnumC1346u enumC1346u11 = new EnumC1346u("MOBILE_FOTA", 10);
        EnumC1346u enumC1346u12 = new EnumC1346u("MOBILE_IMS", 11);
        EnumC1346u enumC1346u13 = new EnumC1346u("MOBILE_CBS", 12);
        EnumC1346u enumC1346u14 = new EnumC1346u("WIFI_P2P", 13);
        EnumC1346u enumC1346u15 = new EnumC1346u("MOBILE_IA", 14);
        EnumC1346u enumC1346u16 = new EnumC1346u("MOBILE_EMERGENCY", 15);
        EnumC1346u enumC1346u17 = new EnumC1346u("PROXY", 16);
        EnumC1346u enumC1346u18 = new EnumC1346u("VPN", 17);
        EnumC1346u enumC1346u19 = new EnumC1346u("NONE", 18);
        f4864j = new EnumC1346u[]{enumC1346u, enumC1346u2, enumC1346u3, enumC1346u4, enumC1346u5, enumC1346u6, enumC1346u7, enumC1346u8, enumC1346u9, enumC1346u10, enumC1346u11, enumC1346u12, enumC1346u13, enumC1346u14, enumC1346u15, enumC1346u16, enumC1346u17, enumC1346u18, enumC1346u19};
        SparseArray sparseArray = new SparseArray();
        f4863i = sparseArray;
        sparseArray.put(0, enumC1346u);
        sparseArray.put(1, enumC1346u2);
        sparseArray.put(2, enumC1346u3);
        sparseArray.put(3, enumC1346u4);
        sparseArray.put(4, enumC1346u5);
        sparseArray.put(5, enumC1346u6);
        sparseArray.put(6, enumC1346u7);
        sparseArray.put(7, enumC1346u8);
        sparseArray.put(8, enumC1346u9);
        sparseArray.put(9, enumC1346u10);
        sparseArray.put(10, enumC1346u11);
        sparseArray.put(11, enumC1346u12);
        sparseArray.put(12, enumC1346u13);
        sparseArray.put(13, enumC1346u14);
        sparseArray.put(14, enumC1346u15);
        sparseArray.put(15, enumC1346u16);
        sparseArray.put(16, enumC1346u17);
        sparseArray.put(17, enumC1346u18);
        sparseArray.put(-1, enumC1346u19);
    }

    public static EnumC1346u valueOf(String str) {
        return (EnumC1346u) Enum.valueOf(EnumC1346u.class, str);
    }

    public static EnumC1346u[] values() {
        return (EnumC1346u[]) f4864j.clone();
    }
}
