package p085S1;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S1.w */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1348w {

    /* JADX INFO: renamed from: i */
    public static final EnumC1348w f4865i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC1348w[] f4866j;

    static {
        EnumC1348w enumC1348w = new EnumC1348w("DEFAULT", 0);
        f4865i = enumC1348w;
        EnumC1348w enumC1348w2 = new EnumC1348w("UNMETERED_ONLY", 1);
        EnumC1348w enumC1348w3 = new EnumC1348w("UNMETERED_OR_DAILY", 2);
        EnumC1348w enumC1348w4 = new EnumC1348w("FAST_IF_RADIO_AWAKE", 3);
        EnumC1348w enumC1348w5 = new EnumC1348w("NEVER", 4);
        EnumC1348w enumC1348w6 = new EnumC1348w("UNRECOGNIZED", 5);
        f4866j = new EnumC1348w[]{enumC1348w, enumC1348w2, enumC1348w3, enumC1348w4, enumC1348w5, enumC1348w6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC1348w);
        sparseArray.put(1, enumC1348w2);
        sparseArray.put(2, enumC1348w3);
        sparseArray.put(3, enumC1348w4);
        sparseArray.put(4, enumC1348w5);
        sparseArray.put(-1, enumC1348w6);
    }

    public static EnumC1348w valueOf(String str) {
        return (EnumC1348w) Enum.valueOf(EnumC1348w.class, str);
    }

    public static EnumC1348w[] values() {
        return (EnumC1348w[]) f4866j.clone();
    }
}
