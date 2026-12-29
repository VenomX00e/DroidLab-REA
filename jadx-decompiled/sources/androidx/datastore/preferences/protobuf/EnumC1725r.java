package androidx.datastore.preferences.protobuf;

import p190r.AbstractC2864i;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.r */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1725r {

    /* JADX INFO: renamed from: j */
    public static final EnumC1725r f6026j;

    /* JADX INFO: renamed from: k */
    public static final EnumC1725r f6027k;

    /* JADX INFO: renamed from: l */
    public static final EnumC1725r[] f6028l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ EnumC1725r[] f6029m;

    /* JADX INFO: renamed from: i */
    public final int f6030i;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1725r EF0;

    static {
        EnumC1666A enumC1666A = EnumC1666A.DOUBLE;
        EnumC1725r enumC1725r = new EnumC1725r("DOUBLE", 0, 0, 1, enumC1666A);
        EnumC1666A enumC1666A2 = EnumC1666A.FLOAT;
        EnumC1725r enumC1725r2 = new EnumC1725r("FLOAT", 1, 1, 1, enumC1666A2);
        EnumC1666A enumC1666A3 = EnumC1666A.LONG;
        EnumC1725r enumC1725r3 = new EnumC1725r("INT64", 2, 2, 1, enumC1666A3);
        EnumC1725r enumC1725r4 = new EnumC1725r("UINT64", 3, 3, 1, enumC1666A3);
        EnumC1666A enumC1666A4 = EnumC1666A.INT;
        EnumC1725r enumC1725r5 = new EnumC1725r("INT32", 4, 4, 1, enumC1666A4);
        EnumC1725r enumC1725r6 = new EnumC1725r("FIXED64", 5, 5, 1, enumC1666A3);
        EnumC1725r enumC1725r7 = new EnumC1725r("FIXED32", 6, 6, 1, enumC1666A4);
        EnumC1666A enumC1666A5 = EnumC1666A.BOOLEAN;
        EnumC1725r enumC1725r8 = new EnumC1725r("BOOL", 7, 7, 1, enumC1666A5);
        EnumC1666A enumC1666A6 = EnumC1666A.STRING;
        EnumC1725r enumC1725r9 = new EnumC1725r("STRING", 8, 8, 1, enumC1666A6);
        EnumC1666A enumC1666A7 = EnumC1666A.MESSAGE;
        EnumC1725r enumC1725r10 = new EnumC1725r("MESSAGE", 9, 9, 1, enumC1666A7);
        EnumC1666A enumC1666A8 = EnumC1666A.BYTE_STRING;
        EnumC1725r enumC1725r11 = new EnumC1725r("BYTES", 10, 10, 1, enumC1666A8);
        EnumC1725r enumC1725r12 = new EnumC1725r("UINT32", 11, 11, 1, enumC1666A4);
        EnumC1666A enumC1666A9 = EnumC1666A.ENUM;
        EnumC1725r enumC1725r13 = new EnumC1725r("ENUM", 12, 12, 1, enumC1666A9);
        EnumC1725r enumC1725r14 = new EnumC1725r("SFIXED32", 13, 13, 1, enumC1666A4);
        EnumC1725r enumC1725r15 = new EnumC1725r("SFIXED64", 14, 14, 1, enumC1666A3);
        EnumC1725r enumC1725r16 = new EnumC1725r("SINT32", 15, 15, 1, enumC1666A4);
        EnumC1725r enumC1725r17 = new EnumC1725r("SINT64", 16, 16, 1, enumC1666A3);
        EnumC1725r enumC1725r18 = new EnumC1725r("GROUP", 17, 17, 1, enumC1666A7);
        EnumC1725r enumC1725r19 = new EnumC1725r("DOUBLE_LIST", 18, 18, 2, enumC1666A);
        EnumC1725r enumC1725r20 = new EnumC1725r("FLOAT_LIST", 19, 19, 2, enumC1666A2);
        EnumC1725r enumC1725r21 = new EnumC1725r("INT64_LIST", 20, 20, 2, enumC1666A3);
        EnumC1725r enumC1725r22 = new EnumC1725r("UINT64_LIST", 21, 21, 2, enumC1666A3);
        EnumC1725r enumC1725r23 = new EnumC1725r("INT32_LIST", 22, 22, 2, enumC1666A4);
        EnumC1725r enumC1725r24 = new EnumC1725r("FIXED64_LIST", 23, 23, 2, enumC1666A3);
        EnumC1725r enumC1725r25 = new EnumC1725r("FIXED32_LIST", 24, 24, 2, enumC1666A4);
        EnumC1725r enumC1725r26 = new EnumC1725r("BOOL_LIST", 25, 25, 2, enumC1666A5);
        EnumC1725r enumC1725r27 = new EnumC1725r("STRING_LIST", 26, 26, 2, enumC1666A6);
        EnumC1725r enumC1725r28 = new EnumC1725r("MESSAGE_LIST", 27, 27, 2, enumC1666A7);
        EnumC1725r enumC1725r29 = new EnumC1725r("BYTES_LIST", 28, 28, 2, enumC1666A8);
        EnumC1725r enumC1725r30 = new EnumC1725r("UINT32_LIST", 29, 29, 2, enumC1666A4);
        EnumC1725r enumC1725r31 = new EnumC1725r("ENUM_LIST", 30, 30, 2, enumC1666A9);
        EnumC1725r enumC1725r32 = new EnumC1725r("SFIXED32_LIST", 31, 31, 2, enumC1666A4);
        EnumC1725r enumC1725r33 = new EnumC1725r("SFIXED64_LIST", 32, 32, 2, enumC1666A3);
        EnumC1725r enumC1725r34 = new EnumC1725r("SINT32_LIST", 33, 33, 2, enumC1666A4);
        EnumC1725r enumC1725r35 = new EnumC1725r("SINT64_LIST", 34, 34, 2, enumC1666A3);
        EnumC1725r enumC1725r36 = new EnumC1725r("DOUBLE_LIST_PACKED", 35, 35, 3, enumC1666A);
        f6026j = enumC1725r36;
        EnumC1725r enumC1725r37 = new EnumC1725r("FLOAT_LIST_PACKED", 36, 36, 3, enumC1666A2);
        EnumC1725r enumC1725r38 = new EnumC1725r("INT64_LIST_PACKED", 37, 37, 3, enumC1666A3);
        EnumC1725r enumC1725r39 = new EnumC1725r("UINT64_LIST_PACKED", 38, 38, 3, enumC1666A3);
        EnumC1725r enumC1725r40 = new EnumC1725r("INT32_LIST_PACKED", 39, 39, 3, enumC1666A4);
        EnumC1725r enumC1725r41 = new EnumC1725r("FIXED64_LIST_PACKED", 40, 40, 3, enumC1666A3);
        EnumC1725r enumC1725r42 = new EnumC1725r("FIXED32_LIST_PACKED", 41, 41, 3, enumC1666A4);
        EnumC1725r enumC1725r43 = new EnumC1725r("BOOL_LIST_PACKED", 42, 42, 3, enumC1666A5);
        EnumC1725r enumC1725r44 = new EnumC1725r("UINT32_LIST_PACKED", 43, 43, 3, enumC1666A4);
        EnumC1725r enumC1725r45 = new EnumC1725r("ENUM_LIST_PACKED", 44, 44, 3, enumC1666A9);
        EnumC1725r enumC1725r46 = new EnumC1725r("SFIXED32_LIST_PACKED", 45, 45, 3, enumC1666A4);
        EnumC1725r enumC1725r47 = new EnumC1725r("SFIXED64_LIST_PACKED", 46, 46, 3, enumC1666A3);
        EnumC1725r enumC1725r48 = new EnumC1725r("SINT32_LIST_PACKED", 47, 47, 3, enumC1666A4);
        EnumC1725r enumC1725r49 = new EnumC1725r("SINT64_LIST_PACKED", 48, 48, 3, enumC1666A3);
        f6027k = enumC1725r49;
        f6029m = new EnumC1725r[]{enumC1725r, enumC1725r2, enumC1725r3, enumC1725r4, enumC1725r5, enumC1725r6, enumC1725r7, enumC1725r8, enumC1725r9, enumC1725r10, enumC1725r11, enumC1725r12, enumC1725r13, enumC1725r14, enumC1725r15, enumC1725r16, enumC1725r17, enumC1725r18, enumC1725r19, enumC1725r20, enumC1725r21, enumC1725r22, enumC1725r23, enumC1725r24, enumC1725r25, enumC1725r26, enumC1725r27, enumC1725r28, enumC1725r29, enumC1725r30, enumC1725r31, enumC1725r32, enumC1725r33, enumC1725r34, enumC1725r35, enumC1725r36, enumC1725r37, enumC1725r38, enumC1725r39, enumC1725r40, enumC1725r41, enumC1725r42, enumC1725r43, enumC1725r44, enumC1725r45, enumC1725r46, enumC1725r47, enumC1725r48, enumC1725r49, new EnumC1725r("GROUP_LIST", 49, 49, 2, enumC1666A7), new EnumC1725r("MAP", 50, 50, 4, EnumC1666A.VOID)};
        EnumC1725r[] enumC1725rArrValues = values();
        f6028l = new EnumC1725r[enumC1725rArrValues.length];
        for (EnumC1725r enumC1725r50 : enumC1725rArrValues) {
            f6028l[enumC1725r50.f6030i] = enumC1725r50;
        }
    }

    public EnumC1725r(String str, int i4, int i5, int i6, EnumC1666A enumC1666A) {
        super(str, i4);
        this.f6030i = i5;
        int iM5506d = AbstractC2864i.m5506d(i6);
        if (iM5506d == 1 || iM5506d == 3) {
            enumC1666A.getClass();
        }
        if (i6 == 1) {
            enumC1666A.ordinal();
        }
    }

    public static EnumC1725r valueOf(String str) {
        return (EnumC1725r) Enum.valueOf(EnumC1725r.class, str);
    }

    public static EnumC1725r[] values() {
        return (EnumC1725r[]) f6029m.clone();
    }
}
