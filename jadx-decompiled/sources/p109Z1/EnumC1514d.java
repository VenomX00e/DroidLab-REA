package p109Z1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Z1.d */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1514d {

    /* JADX INFO: renamed from: i */
    public static final EnumC1514d f5277i;

    /* JADX INFO: renamed from: j */
    public static final EnumC1514d f5278j;

    /* JADX INFO: renamed from: k */
    public static final EnumC1514d f5279k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC1514d[] f5280l;

    static {
        EnumC1514d enumC1514d = new EnumC1514d("NETWORK_UNMETERED", 0);
        f5277i = enumC1514d;
        EnumC1514d enumC1514d2 = new EnumC1514d("DEVICE_IDLE", 1);
        f5278j = enumC1514d2;
        EnumC1514d enumC1514d3 = new EnumC1514d("DEVICE_CHARGING", 2);
        f5279k = enumC1514d3;
        f5280l = new EnumC1514d[]{enumC1514d, enumC1514d2, enumC1514d3};
    }

    public static EnumC1514d valueOf(String str) {
        return (EnumC1514d) Enum.valueOf(EnumC1514d.class, str);
    }

    public static EnumC1514d[] values() {
        return (EnumC1514d[]) f5280l.clone();
    }
}
