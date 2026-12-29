package com.google.android.gms.internal.play_billing;

import p106Y2.AbstractC1489d;
import p159k1.C2412i;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1940g0 implements InterfaceC1991x0 {

    /* JADX INFO: renamed from: b */
    public static final C1940g0 f6644b = new C1940g0(0);

    /* JADX INFO: renamed from: c */
    public static final C1940g0 f6645c = new C1940g0(1);

    /* JADX INFO: renamed from: d */
    public static final C1940g0 f6646d = new C1940g0(2);

    /* JADX INFO: renamed from: e */
    public static final C1940g0 f6647e = new C1940g0(3);

    /* JADX INFO: renamed from: f */
    public static final C1940g0 f6648f = new C1940g0(4);

    /* JADX INFO: renamed from: g */
    public static final C1940g0 f6649g = new C1940g0(5);

    /* JADX INFO: renamed from: h */
    public static final C1940g0 f6650h = new C1940g0(6);

    /* JADX INFO: renamed from: i */
    public static final C1940g0 f6651i = new C1940g0(7);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6652a;

    public /* synthetic */ C1940g0(int i4) {
        this.f6652a = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1991x0
    /* JADX INFO: renamed from: a */
    public final boolean mo3978a(int i4) {
        EnumC1953k1 enumC1953k1;
        switch (this.f6652a) {
            case 0:
                switch (i4) {
                    case 0:
                    case 1:
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        return true;
                    default:
                        return false;
                }
            case 1:
                switch (i4) {
                    default:
                        switch (i4) {
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                                break;
                            default:
                                return false;
                        }
                    case 0:
                    case 1:
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        return true;
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return AbstractC1489d.m2654d(i4) != 0;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                if (i4 == 0) {
                    enumC1953k1 = EnumC1953k1.f6662j;
                } else if (i4 == 1) {
                    enumC1953k1 = EnumC1953k1.f6663k;
                } else if (i4 != 2) {
                    enumC1953k1 = i4 != 3 ? null : EnumC1953k1.f6665m;
                } else {
                    enumC1953k1 = EnumC1953k1.f6664l;
                }
                return enumC1953k1 != null;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                switch (i4) {
                    case 0:
                    case 1:
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        return true;
                    case 14:
                    case 15:
                    case 16:
                    default:
                        return false;
                }
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                switch (i4) {
                    case 0:
                    case 1:
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        return true;
                    default:
                        return false;
                }
            default:
                return i4 == 0 || i4 == 1;
        }
    }
}
