package p013C2;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import p018D2.C0281e0;
import p018D2.C0286f0;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p186q0.C2736A;
import p213w0.C3252m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0105c0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f297a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Comparator f298b;

    public C0105c0(Comparator comparator) {
        this.f297a = 2;
        this.f298b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f297a) {
            case 0:
                int iCompare = ((C0110f) this.f298b).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                Object obj3 = ((Map) obj).get("name");
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null) {
                    str = "";
                }
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                Object obj4 = ((Map) obj2).get("name");
                String str2 = obj4 instanceof String ? (String) obj4 : null;
                String lowerCase2 = (str2 != null ? str2 : "").toLowerCase(locale);
                AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                return AbstractC2362y.m4633d(lowerCase, lowerCase2);
            case 1:
                int iCompare2 = ((C0281e0) this.f298b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : AbstractC2362y.m4633d(Long.valueOf(((C0286f0) obj2).f1150c), Long.valueOf(((C0286f0) obj).f1150c));
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                int iCompare3 = this.f298b.compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                return C2736A.f9306P.compare(((C3252m) obj).f11038c, ((C3252m) obj2).f11038c);
            default:
                int iCompare4 = ((C0105c0) this.f298b).compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : AbstractC2362y.m4633d(Integer.valueOf(((C3252m) obj).f11042g), Integer.valueOf(((C3252m) obj2).f11042g));
        }
    }

    public /* synthetic */ C0105c0(Comparator comparator, int i4) {
        this.f297a = i4;
        this.f298b = comparator;
    }
}
