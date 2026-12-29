package androidx.datastore.preferences.protobuf;

import p159k1.C2412i;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.H */
/* JADX INFO: loaded from: classes.dex */
public final class C1673H {

    /* JADX INFO: renamed from: a */
    public final C1672G f5908a;

    /* JADX INFO: renamed from: b */
    public final Object f5909b;

    public C1673H(EnumC1728s0 enumC1728s0, EnumC1728s0 enumC1728s1, C2412i c2412i) {
        this.f5908a = new C1672G(enumC1728s0, enumC1728s1, c2412i);
        this.f5909b = c2412i;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0100  */
    /* JADX WARN: Code duplicated, block: B:41:0x0109  */
    /* JADX WARN: Code duplicated, block: B:43:0x010f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:45:0x0131  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Code duplicated, block: B:49:0x0141  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:51:0x015a  */
    /* JADX WARN: Code duplicated, block: B:53:0x015e  */
    /* JADX WARN: Code duplicated, block: B:55:0x016c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0174  */
    /* JADX WARN: Code duplicated, block: B:57:0x0181  */
    /* JADX WARN: Code duplicated, block: B:58:0x018a  */
    /* JADX WARN: Code duplicated, block: B:60:0x018e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01be  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01db  */
    /* JADX INFO: renamed from: a */
    public static int m3331a(C1672G c1672g, Object obj, Object obj2) {
        int iM3514s0;
        int size;
        int iM3513r0;
        int i4;
        EnumC1728s0 enumC1728s0;
        int iM3512q0;
        int size2;
        int iM3513r1;
        EnumC1728s0 enumC1728s1 = c1672g.f5905a;
        int i5 = C1723q.f6023c;
        int iM3514s1 = 1;
        int iM3512q1 = C1713l.m3512q0(1);
        C1722p0 c1722p0 = EnumC1728s0.f6034l;
        if (enumC1728s1 == c1722p0) {
            iM3512q1 *= 2;
        }
        switch (enumC1728s1.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iM3514s0 = 8;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue >> 31) ^ (iIntValue << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue >> 63) ^ (jLongValue << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                iM3514s0 = 4;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                iM3514s0 = C1713l.m3514s0(((Long) obj).longValue());
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                iM3514s0 = C1713l.m3514s0(((Long) obj).longValue());
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                iM3514s0 = C1713l.m3514s0(((Integer) obj).intValue());
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                ((Long) obj).getClass();
                iM3514s0 = 8;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj).getClass();
                iM3514s0 = 4;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                iM3514s0 = 1;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                if (obj instanceof C1703g) {
                    size = ((C1703g) obj).size();
                    iM3513r0 = C1713l.m3513r0(size);
                    iM3514s0 = size + iM3513r0;
                } else {
                    iM3514s0 = C1713l.m3511p0((String) obj);
                }
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 9:
                iM3514s0 = ((AbstractC1732v) ((AbstractC1691a) obj)).mo3415a(null);
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 10:
                size = ((AbstractC1732v) ((AbstractC1691a) obj)).mo3415a(null);
                iM3513r0 = C1713l.m3513r0(size);
                iM3514s0 = size + iM3513r0;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 11:
                if (obj instanceof C1703g) {
                    size = ((C1703g) obj).size();
                    iM3513r0 = C1713l.m3513r0(size);
                } else {
                    size = ((byte[]) obj).length;
                    iM3513r0 = C1713l.m3513r0(size);
                }
                iM3514s0 = size + iM3513r0;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 12:
                iM3514s0 = C1713l.m3513r0(((Integer) obj).intValue());
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 13:
                iM3514s0 = C1713l.m3514s0(((Integer) obj).intValue());
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 14:
                ((Integer) obj).getClass();
                iM3514s0 = 4;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 15:
                ((Long) obj).getClass();
                iM3514s0 = 8;
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                iM3514s0 = C1713l.m3513r0((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue17 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 17:
                long jLongValue18 = ((Long) obj).longValue();
                iM3514s0 = C1713l.m3514s0((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                i4 = iM3514s0 + iM3512q1;
                enumC1728s0 = c1672g.f5906b;
                iM3512q0 = C1713l.m3512q0(2);
                if (enumC1728s0 == c1722p0) {
                    iM3512q0 *= 2;
                }
                switch (enumC1728s0.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        iM3514s1 = C1713l.m3514s0(((Long) obj2).longValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM3514s1 + iM3512q0 + i4;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                            iM3514s1 = iM3513r1 + size2;
                        } else {
                            iM3514s1 = C1713l.m3511p0((String) obj2);
                        }
                        return iM3514s1 + iM3512q0 + i4;
                    case 9:
                        iM3514s1 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        return iM3514s1 + iM3512q0 + i4;
                    case 10:
                        size2 = ((AbstractC1732v) ((AbstractC1691a) obj2)).mo3415a(null);
                        iM3513r1 = C1713l.m3513r0(size2);
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 11:
                        if (obj2 instanceof C1703g) {
                            size2 = ((C1703g) obj2).size();
                            iM3513r1 = C1713l.m3513r0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3513r1 = C1713l.m3513r0(size2);
                        }
                        iM3514s1 = iM3513r1 + size2;
                        return iM3514s1 + iM3512q0 + i4;
                    case 12:
                        iM3514s1 = C1713l.m3513r0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 13:
                        iM3514s1 = C1713l.m3514s0(((Integer) obj2).intValue());
                        return iM3514s1 + iM3512q0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM3514s1 = 4;
                        return iM3514s1 + iM3512q0 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3514s1 = 8;
                        return iM3514s1 + iM3512q0 + i4;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iM3514s1 = C1713l.m3513r0((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iM3514s1 = C1713l.m3514s0((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iM3514s1 + iM3512q0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
