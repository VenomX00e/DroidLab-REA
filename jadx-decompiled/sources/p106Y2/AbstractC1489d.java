package p106Y2;

import com.google.android.gms.internal.play_billing.C1964o0;
import java.util.ArrayList;
import p005B.AbstractC0025a;
import p035H.C0741q;
import p111a.AbstractC1541a;
import p159k1.C2412i;
import p186q0.C2769e;
import p190r.AbstractC2864i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: Y2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1489d {
    /* JADX INFO: renamed from: a */
    public static int m2651a(String str) throws NoSuchFieldException {
        String str2;
        for (int i4 : AbstractC2864i.m5507e(2)) {
            if (i4 == 1) {
                str2 = "Brightness.light";
            } else {
                if (i4 != 2) {
                    throw null;
                }
                str2 = "Brightness.dark";
            }
            if (str2.equals(str)) {
                return i4;
            }
        }
        throw new NoSuchFieldException(AbstractC0025a.m58t("No such Brightness: ", str));
    }

    /* JADX INFO: renamed from: b */
    public static int m2652b(String str) throws NoSuchFieldException {
        for (int i4 : AbstractC2864i.m5507e(8)) {
            String str2 = null;
            switch (i4) {
                case 1:
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    str2 = "HapticFeedbackType.lightImpact";
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    str2 = "HapticFeedbackType.mediumImpact";
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    str2 = "HapticFeedbackType.heavyImpact";
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    str2 = "HapticFeedbackType.selectionClick";
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = "HapticFeedbackType.successNotification";
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    str2 = "HapticFeedbackType.warningNotification";
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    str2 = "HapticFeedbackType.errorNotification";
                    break;
                default:
                    throw null;
            }
            if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                return i4;
            }
        }
        throw new NoSuchFieldException(AbstractC0025a.m58t("No such HapticFeedbackType: ", str));
    }

    /* JADX INFO: renamed from: c */
    public static int m2653c(String str) throws NoSuchFieldException {
        String str2;
        for (int i4 : AbstractC2864i.m5507e(3)) {
            if (i4 == 1) {
                str2 = "SystemSoundType.click";
            } else if (i4 == 2) {
                str2 = "SystemSoundType.tick";
            } else {
                if (i4 != 3) {
                    throw null;
                }
                str2 = "SystemSoundType.alert";
            }
            if (str2.equals(str)) {
                return i4;
            }
        }
        throw new NoSuchFieldException(AbstractC0025a.m58t("No such SoundType: ", str));
    }

    /* JADX INFO: renamed from: d */
    public static int m2654d(int i4) {
        if (i4 == 90) {
            return 81;
        }
        if (i4 == 91) {
            return 82;
        }
        if (i4 == 93) {
            return 84;
        }
        if (i4 == 94) {
            return 85;
        }
        switch (i4) {
            case 0:
                return 1;
            case 1:
                return 2;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return 3;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return 4;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return 5;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return 6;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return 7;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return 8;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            case 15:
                return 16;
            case 16:
                return 17;
            case 17:
                return 18;
            case 18:
                return 19;
            case 19:
                return 20;
            case 20:
                return 21;
            case 21:
                return 22;
            case 22:
                return 23;
            case 23:
                return 24;
            case 24:
                return 25;
            case 25:
                return 26;
            case 26:
                return 27;
            case 27:
                return 28;
            case 28:
                return 29;
            case 29:
                return 30;
            case 30:
                return 31;
            case 31:
                return 32;
            case 32:
                return 33;
            case 33:
                return 34;
            case 34:
                return 35;
            case 35:
                return 36;
            case 36:
                return 37;
            case 37:
                return 38;
            case 38:
                return 39;
            case 39:
                return 40;
            case 40:
                return 41;
            case 41:
                return 42;
            case 42:
                return 43;
            case 43:
                return 44;
            case 44:
                return 45;
            case 45:
                return 46;
            case 46:
                return 47;
            case 47:
                return 48;
            case 48:
                return 49;
            case 49:
                return 50;
            case 50:
                return 51;
            case 51:
                return 52;
            case 52:
                return 53;
            case 53:
                return 54;
            case 54:
                return 55;
            case 55:
                return 56;
            case 56:
                return 57;
            case 57:
                return 58;
            case 58:
                return 59;
            case 59:
                return 60;
            case 60:
                return 61;
            case 61:
                return 62;
            case 62:
                return 63;
            case 63:
                return 64;
            case 64:
                return 65;
            case 65:
                return 66;
            case 66:
                return 67;
            case 67:
                return 68;
            case 68:
                return 69;
            case 69:
                return 70;
            case 70:
                return 71;
            case 71:
                return 72;
            case 72:
                return 73;
            case 73:
                return 74;
            case 74:
                return 75;
            case 75:
                return 76;
            case 76:
                return 77;
            case 77:
                return 78;
            case 78:
                return 79;
            case 79:
                return 80;
            default:
                switch (i4) {
                    case 96:
                        return 87;
                    case 97:
                        return 88;
                    case 98:
                        return 89;
                    case 99:
                        return 90;
                    case 100:
                        return 91;
                    case 101:
                        return 92;
                    case 102:
                        return 83;
                    case 103:
                        return 86;
                    case 104:
                        return 93;
                    case 105:
                        return 94;
                    case 106:
                        return 95;
                    case 107:
                        return 96;
                    case 108:
                        return 97;
                    case 109:
                        return 98;
                    case 110:
                        return 99;
                    case 111:
                        return 100;
                    case 112:
                        return 101;
                    case 113:
                        return 102;
                    case 114:
                        return 103;
                    case 115:
                        return 104;
                    case 116:
                        return 105;
                    case 117:
                        return 106;
                    case 118:
                        return 107;
                    case 119:
                        return 108;
                    case 120:
                        return 109;
                    case 121:
                        return 110;
                    case 122:
                        return 111;
                    case 123:
                        return 112;
                    case 124:
                        return 113;
                    case 125:
                        return 114;
                    case 126:
                        return 117;
                    case 127:
                        return 119;
                    case 128:
                        return 120;
                    case 129:
                        return 121;
                    case 130:
                        return 122;
                    case 131:
                        return 123;
                    case 132:
                        return 124;
                    case 133:
                        return 125;
                    case 134:
                        return 126;
                    case 135:
                        return 127;
                    case 136:
                        return 128;
                    case 137:
                        return 129;
                    case 138:
                        return 130;
                    case 139:
                        return 131;
                    case 140:
                        return 132;
                    case 141:
                        return 133;
                    case 142:
                        return 134;
                    case 143:
                        return 135;
                    case 144:
                        return 136;
                    case 145:
                        return 115;
                    case 146:
                        return 116;
                    case 147:
                        return 118;
                    case 148:
                        return 137;
                    case 149:
                        return 138;
                    default:
                        return 0;
                }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m2655e(int i4) {
        switch (i4) {
            case 1:
                return 1;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return 2;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return 4;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return 8;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return 16;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return 32;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return 64;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return 128;
            case 9:
                return 256;
            case 10:
                return 512;
            case 11:
                return 1024;
            case 12:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return 8192;
            case 15:
                return 16384;
            case 16:
                return 32768;
            case 17:
                return 65536;
            case 18:
                return 131072;
            case 19:
                return 262144;
            case 20:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case 24:
                return 8388608;
            case 25:
                return 16777216;
            case 26:
                return 33554432;
            case 27:
                return 67108864;
            case 28:
                return 134217728;
            case 29:
                return 268435456;
            case 30:
                return 536870912;
            case 31:
                return 1073741824;
            case 32:
                return Integer.MIN_VALUE;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m2656f(int i4) {
        switch (i4) {
            case 1:
                return 0;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return 1;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return 2;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return 3;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return 4;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return 5;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return 6;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return 7;
            case 9:
                return 8;
            case 10:
                return 9;
            case 11:
                return 10;
            case 12:
                return 11;
            case 13:
                return 12;
            case 14:
                return 13;
            case 15:
                return 14;
            case 16:
                return 15;
            case 17:
                return 16;
            case 18:
                return 17;
            case 19:
                return 18;
            case 20:
                return 19;
            case 21:
                return 20;
            case 22:
                return 21;
            case 23:
                return 22;
            case 24:
                return 23;
            case 25:
                return 24;
            case 26:
                return 25;
            case 27:
                return 26;
            case 28:
                return 27;
            case 29:
                return 28;
            case 30:
                return 29;
            case 31:
                return 30;
            case 32:
                return 31;
            case 33:
                return 32;
            case 34:
                return 33;
            case 35:
                return 34;
            case 36:
                return 35;
            case 37:
                return 36;
            case 38:
                return 37;
            case 39:
                return 38;
            case 40:
                return 39;
            case 41:
                return 40;
            case 42:
                return 41;
            case 43:
                return 42;
            case 44:
                return 43;
            case 45:
                return 44;
            case 46:
                return 45;
            case 47:
                return 46;
            case 48:
                return 47;
            case 49:
                return 48;
            case 50:
                return 49;
            case 51:
                return 50;
            case 52:
                return 51;
            case 53:
                return 52;
            case 54:
                return 53;
            case 55:
                return 54;
            case 56:
                return 55;
            case 57:
                return 56;
            case 58:
                return 57;
            case 59:
                return 58;
            case 60:
                return 59;
            case 61:
                return 60;
            case 62:
                return 61;
            case 63:
                return 62;
            case 64:
                return 63;
            case 65:
                return 64;
            case 66:
                return 65;
            case 67:
                return 66;
            case 68:
                return 67;
            case 69:
                return 68;
            case 70:
                return 69;
            case 71:
                return 70;
            case 72:
                return 71;
            case 73:
                return 72;
            case 74:
                return 73;
            case 75:
                return 74;
            case 76:
                return 75;
            case 77:
                return 76;
            case 78:
                return 77;
            case 79:
                return 78;
            case 80:
                return 79;
            case 81:
                return 90;
            case 82:
                return 91;
            case 83:
                return 102;
            case 84:
                return 93;
            case 85:
                return 94;
            case 86:
                return 103;
            case 87:
                return 96;
            case 88:
                return 97;
            case 89:
                return 98;
            case 90:
                return 99;
            case 91:
                return 100;
            case 92:
                return 101;
            case 93:
                return 104;
            case 94:
                return 105;
            case 95:
                return 106;
            case 96:
                return 107;
            case 97:
                return 108;
            case 98:
                return 109;
            case 99:
                return 110;
            case 100:
                return 111;
            case 101:
                return 112;
            case 102:
                return 113;
            case 103:
                return 114;
            case 104:
                return 115;
            case 105:
                return 116;
            case 106:
                return 117;
            case 107:
                return 118;
            case 108:
                return 119;
            case 109:
                return 120;
            case 110:
                return 121;
            case 111:
                return 122;
            case 112:
                return 123;
            case 113:
                return 124;
            case 114:
                return 125;
            case 115:
                return 145;
            case 116:
                return 146;
            case 117:
                return 126;
            case 118:
                return 147;
            case 119:
                return 127;
            case 120:
                return 128;
            case 121:
                return 129;
            case 122:
                return 130;
            case 123:
                return 131;
            case 124:
                return 132;
            case 125:
                return 133;
            case 126:
                return 134;
            case 127:
                return 135;
            case 128:
                return 136;
            case 129:
                return 137;
            case 130:
                return 138;
            case 131:
                return 139;
            case 132:
                return 140;
            case 133:
                return 141;
            case 134:
                return 142;
            case 135:
                return 143;
            case 136:
                return 144;
            case 137:
                return 148;
            case 138:
                return 149;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static float m2657g(float f, float f4, float f5, float f6) {
        return (f5 - (f * f4)) * f6;
    }

    /* JADX INFO: renamed from: h */
    public static int m2658h(float f, int i4, int i5) {
        return (Float.hashCode(f) + i4) * i5;
    }

    /* JADX INFO: renamed from: i */
    public static int m2659i(int i4, int i5, int i6) {
        return C1964o0.m4017W(i4) + i5 + i6;
    }

    /* JADX INFO: renamed from: j */
    public static int m2660j(int i4, int i5, int i6, int i7) {
        return C1964o0.m4017W(i4) + i5 + i6 + i7;
    }

    /* JADX INFO: renamed from: k */
    public static int m2661k(int i4, int i5, String str) {
        return (AbstractC1541a.m2798D(str) + i4) * i5;
    }

    /* JADX INFO: renamed from: l */
    public static int m2662l(int i4, int i5, boolean z4) {
        return (Boolean.hashCode(z4) + i4) * i5;
    }

    /* JADX INFO: renamed from: m */
    public static int m2663m(long j4, int i4, int i5) {
        return (Long.hashCode(j4) + i4) * i5;
    }

    /* JADX INFO: renamed from: n */
    public static ClassCastException m2664n(int i4, ArrayList arrayList) {
        arrayList.get(i4).getClass();
        return new ClassCastException();
    }

    /* JADX INFO: renamed from: o */
    public static String m2665o(int i4, String str) {
        return str + i4;
    }

    /* JADX INFO: renamed from: p */
    public static String m2666p(String str, Throwable th, String str2, String str3) {
        return str + th + str2 + str3;
    }

    /* JADX INFO: renamed from: q */
    public static String m2667q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: r */
    public static StringBuilder m2668r(int i4, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i4);
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: s */
    public static void m2669s(int i4, int i5, int i6, int i7, int i8) {
        AbstractC3457a.m6042f(i4);
        AbstractC3457a.m6042f(i5);
        AbstractC3457a.m6042f(i6);
        AbstractC3457a.m6042f(i7);
        AbstractC3457a.m6042f(i8);
    }

    /* JADX INFO: renamed from: t */
    public static void m2670t(int i4, C0741q c0741q, int i5, C2769e c2769e) {
        c0741q.m1457b0(Integer.valueOf(i4));
        c0741q.m1456b(Integer.valueOf(i5), c2769e);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m2671u(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: v */
    public static float m2672v(float f, float f4, float f5, float f6) {
        return ((f - f4) * f5) + f6;
    }

    /* JADX INFO: renamed from: w */
    public static float m2673w(float f, float f4, float f5, float f6) {
        return ((f - f4) / f5) + f6;
    }

    /* JADX INFO: renamed from: x */
    public static float m2674x(float f, float f4, float f5, float f6) {
        return ((f * f4) + f5) * f6;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ String m2675y(int i4) {
        if (i4 == 1) {
            return "Measuring";
        }
        if (i4 == 2) {
            return "LookaheadMeasuring";
        }
        if (i4 == 3) {
            return "LayingOut";
        }
        if (i4 != 4) {
            return i4 != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }
}
