package androidx.datastore.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s0 */
/* JADX INFO: loaded from: classes.dex */
public class EnumC1728s0 {

    /* JADX INFO: renamed from: k */
    public static final C1720o0 f6033k;

    /* JADX INFO: renamed from: l */
    public static final C1722p0 f6034l;

    /* JADX INFO: renamed from: m */
    public static final C1724q0 f6035m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC1728s0[] f6036n;

    /* JADX INFO: renamed from: i */
    public final EnumC1730t0 f6037i;

    /* JADX INFO: renamed from: j */
    public final int f6038j;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1728s0 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1728s0 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1728s0 EF2;

    static {
        EnumC1728s0 enumC1728s0 = new EnumC1728s0("DOUBLE", 0, EnumC1730t0.DOUBLE, 1);
        EnumC1728s0 enumC1728s1 = new EnumC1728s0("FLOAT", 1, EnumC1730t0.FLOAT, 5);
        EnumC1730t0 enumC1730t0 = EnumC1730t0.LONG;
        EnumC1728s0 enumC1728s2 = new EnumC1728s0("INT64", 2, enumC1730t0, 0);
        EnumC1728s0 enumC1728s3 = new EnumC1728s0("UINT64", 3, enumC1730t0, 0);
        EnumC1730t0 enumC1730t1 = EnumC1730t0.INT;
        EnumC1728s0 enumC1728s4 = new EnumC1728s0("INT32", 4, enumC1730t1, 0);
        EnumC1728s0 enumC1728s5 = new EnumC1728s0("FIXED64", 5, enumC1730t0, 1);
        EnumC1728s0 enumC1728s6 = new EnumC1728s0("FIXED32", 6, enumC1730t1, 5);
        EnumC1728s0 enumC1728s7 = new EnumC1728s0("BOOL", 7, EnumC1730t0.BOOLEAN, 0);
        C1720o0 c1720o0 = new C1720o0("STRING", 8, EnumC1730t0.STRING, 2);
        f6033k = c1720o0;
        EnumC1730t0 enumC1730t2 = EnumC1730t0.MESSAGE;
        C1722p0 c1722p0 = new C1722p0("GROUP", 9, enumC1730t2, 3);
        f6034l = c1722p0;
        C1724q0 c1724q0 = new C1724q0("MESSAGE", 10, enumC1730t2, 2);
        f6035m = c1724q0;
        f6036n = new EnumC1728s0[]{enumC1728s0, enumC1728s1, enumC1728s2, enumC1728s3, enumC1728s4, enumC1728s5, enumC1728s6, enumC1728s7, c1720o0, c1722p0, c1724q0, new C1726r0("BYTES", 11, EnumC1730t0.BYTE_STRING, 2), new EnumC1728s0("UINT32", 12, enumC1730t1, 0), new EnumC1728s0("ENUM", 13, EnumC1730t0.ENUM, 0), new EnumC1728s0("SFIXED32", 14, enumC1730t1, 5), new EnumC1728s0("SFIXED64", 15, enumC1730t0, 1), new EnumC1728s0("SINT32", 16, enumC1730t1, 0), new EnumC1728s0("SINT64", 17, enumC1730t0, 0)};
    }

    public EnumC1728s0(String str, int i4, EnumC1730t0 enumC1730t0, int i5) {
        super(str, i4);
        this.f6037i = enumC1730t0;
        this.f6038j = i5;
    }

    public static EnumC1728s0 valueOf(String str) {
        return (EnumC1728s0) Enum.valueOf(EnumC1728s0.class, str);
    }

    public static EnumC1728s0[] values() {
        return (EnumC1728s0[]) f6036n.clone();
    }
}
