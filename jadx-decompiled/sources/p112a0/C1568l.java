package p112a0;

import android.graphics.BlendModeColorFilter;
import p159k1.C2412i;

/* JADX INFO: renamed from: a0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1568l {

    /* JADX INFO: renamed from: a */
    public static final C1568l f5390a = new C1568l();

    /* JADX INFO: renamed from: a */
    public final BlendModeColorFilter m2959a(long j4, int i4) {
        AbstractC1558b.m2912i();
        return AbstractC1558b.m2908e(AbstractC1570n.m2977r(j4), AbstractC1570n.m2974o(i4));
    }

    /* JADX INFO: renamed from: b */
    public final C1567k m2960b(BlendModeColorFilter blendModeColorFilter) {
        int i4;
        long color = ((long) blendModeColorFilter.getColor()) << 32;
        int i5 = C1574r.f5404h;
        switch (AbstractC1559c.f5376a[blendModeColorFilter.getMode().ordinal()]) {
            case 1:
                i4 = 0;
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                i4 = 1;
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                i4 = 2;
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
            default:
                i4 = 3;
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                i4 = 4;
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                i4 = 5;
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                i4 = 6;
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                i4 = 7;
                break;
            case 9:
                i4 = 8;
                break;
            case 10:
                i4 = 9;
                break;
            case 11:
                i4 = 10;
                break;
            case 12:
                i4 = 11;
                break;
            case 13:
                i4 = 12;
                break;
            case 14:
                i4 = 13;
                break;
            case 15:
                i4 = 14;
                break;
            case 16:
                i4 = 15;
                break;
            case 17:
                i4 = 16;
                break;
            case 18:
                i4 = 17;
                break;
            case 19:
                i4 = 18;
                break;
            case 20:
                i4 = 19;
                break;
            case 21:
                i4 = 20;
                break;
            case 22:
                i4 = 21;
                break;
            case 23:
                i4 = 22;
                break;
            case 24:
                i4 = 23;
                break;
            case 25:
                i4 = 24;
                break;
            case 26:
                i4 = 25;
                break;
            case 27:
                i4 = 26;
                break;
            case 28:
                i4 = 27;
                break;
            case 29:
                i4 = 28;
                break;
        }
        return new C1567k(color, i4, blendModeColorFilter);
    }
}
