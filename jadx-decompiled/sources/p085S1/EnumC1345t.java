package p085S1;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S1.t */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1345t {

    /* JADX INFO: renamed from: i */
    public static final SparseArray f4861i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC1345t[] f4862j;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1345t EF1;

    static {
        EnumC1345t enumC1345t = new EnumC1345t("UNKNOWN_MOBILE_SUBTYPE", 0);
        EnumC1345t enumC1345t2 = new EnumC1345t("GPRS", 1);
        EnumC1345t enumC1345t3 = new EnumC1345t("EDGE", 2);
        EnumC1345t enumC1345t4 = new EnumC1345t("UMTS", 3);
        EnumC1345t enumC1345t5 = new EnumC1345t("CDMA", 4);
        EnumC1345t enumC1345t6 = new EnumC1345t("EVDO_0", 5);
        EnumC1345t enumC1345t7 = new EnumC1345t("EVDO_A", 6);
        EnumC1345t enumC1345t8 = new EnumC1345t("RTT", 7);
        EnumC1345t enumC1345t9 = new EnumC1345t("HSDPA", 8);
        EnumC1345t enumC1345t10 = new EnumC1345t("HSUPA", 9);
        EnumC1345t enumC1345t11 = new EnumC1345t("HSPA", 10);
        EnumC1345t enumC1345t12 = new EnumC1345t("IDEN", 11);
        EnumC1345t enumC1345t13 = new EnumC1345t("EVDO_B", 12);
        EnumC1345t enumC1345t14 = new EnumC1345t("LTE", 13);
        EnumC1345t enumC1345t15 = new EnumC1345t("EHRPD", 14);
        EnumC1345t enumC1345t16 = new EnumC1345t("HSPAP", 15);
        EnumC1345t enumC1345t17 = new EnumC1345t("GSM", 16);
        EnumC1345t enumC1345t18 = new EnumC1345t("TD_SCDMA", 17);
        EnumC1345t enumC1345t19 = new EnumC1345t("IWLAN", 18);
        EnumC1345t enumC1345t20 = new EnumC1345t("LTE_CA", 19);
        f4862j = new EnumC1345t[]{enumC1345t, enumC1345t2, enumC1345t3, enumC1345t4, enumC1345t5, enumC1345t6, enumC1345t7, enumC1345t8, enumC1345t9, enumC1345t10, enumC1345t11, enumC1345t12, enumC1345t13, enumC1345t14, enumC1345t15, enumC1345t16, enumC1345t17, enumC1345t18, enumC1345t19, enumC1345t20, new EnumC1345t("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f4861i = sparseArray;
        sparseArray.put(0, enumC1345t);
        sparseArray.put(1, enumC1345t2);
        sparseArray.put(2, enumC1345t3);
        sparseArray.put(3, enumC1345t4);
        sparseArray.put(4, enumC1345t5);
        sparseArray.put(5, enumC1345t6);
        sparseArray.put(6, enumC1345t7);
        sparseArray.put(7, enumC1345t8);
        sparseArray.put(8, enumC1345t9);
        sparseArray.put(9, enumC1345t10);
        sparseArray.put(10, enumC1345t11);
        sparseArray.put(11, enumC1345t12);
        sparseArray.put(12, enumC1345t13);
        sparseArray.put(13, enumC1345t14);
        sparseArray.put(14, enumC1345t15);
        sparseArray.put(15, enumC1345t16);
        sparseArray.put(16, enumC1345t17);
        sparseArray.put(17, enumC1345t18);
        sparseArray.put(18, enumC1345t19);
        sparseArray.put(19, enumC1345t20);
    }

    public static EnumC1345t valueOf(String str) {
        return (EnumC1345t) Enum.valueOf(EnumC1345t.class, str);
    }

    public static EnumC1345t[] values() {
        return (EnumC1345t[]) f4862j.clone();
    }
}
