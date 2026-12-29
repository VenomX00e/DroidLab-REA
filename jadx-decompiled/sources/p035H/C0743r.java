package p035H;

import java.util.Comparator;
import p152i3.C2239f;
import p159k1.C2412i;
import p186q0.C2736A;
import p213w0.C3248i;
import p213w0.C3252m;
import p213w0.C3255p;
import p213w0.C3259t;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0743r implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3027a;

    public /* synthetic */ C0743r(int i4) {
        this.f3027a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3027a) {
            case 0:
                return AbstractC3284h.m5900g(((C0688S) obj).f2866b, ((C0688S) obj2).f2866b);
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    byte b4 = bArr[i4];
                    byte b5 = bArr2[i4];
                    if (b4 != b5) {
                        return b4 - b5;
                    }
                }
                return 0;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C2736A c2736a = (C2736A) obj;
                C2736A c2736a2 = (C2736A) obj2;
                float f = c2736a.f9310D.f9417r.f9379F;
                float f4 = c2736a2.f9310D.f9417r.f9379F;
                return f == f4 ? AbstractC3284h.m5900g(c2736a.m5258r(), c2736a2.m5258r()) : Float.compare(f, f4);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C3252m c3252m = (C3252m) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                C3248i c3248i = ((C3252m) obj).f11039d;
                C3259t c3259t = C3255p.f11075n;
                Object obj3 = c3248i.f11031i.get(c3259t);
                if (obj3 == null) {
                    obj3 = objValueOf;
                }
                float fFloatValue = ((Number) obj3).floatValue();
                Object obj4 = c3252m.f11039d.f11031i.get(c3259t);
                if (obj4 != null) {
                    objValueOf = obj4;
                }
                return Float.compare(fFloatValue, ((Number) objValueOf).floatValue());
            default:
                C2239f c2239f = (C2239f) obj;
                C2239f c2239f2 = (C2239f) obj2;
                return (((Number) c2239f.f7684j).intValue() - ((Number) c2239f.f7683i).intValue()) - (((Number) c2239f2.f7684j).intValue() - ((Number) c2239f2.f7683i).intValue());
        }
    }
}
