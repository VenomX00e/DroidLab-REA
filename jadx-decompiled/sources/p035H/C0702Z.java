package p035H;

import p043I3.C0870Q;
import p048J3.AbstractC0940c;
import p049K.InterfaceC0965b;
import p053K3.C1000t;
import p057M.C1036c;
import p057M.C1046m;
import p062N.C1099a;
import p062N.C1100b;
import p066O.C1120b;
import p159k1.C2412i;
import p171m3.InterfaceC2546g;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C0702Z implements InterfaceC2546g, InterfaceC0687R0 {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ C0702Z f2910j = new C0702Z(0);

    /* JADX INFO: renamed from: k */
    public static final C0702Z f2911k = new C0702Z(1);

    /* JADX INFO: renamed from: l */
    public static final C0702Z f2912l = new C0702Z(2);

    /* JADX INFO: renamed from: m */
    public static final C0702Z f2913m = new C0702Z(3);

    /* JADX INFO: renamed from: n */
    public static final C0702Z f2914n = new C0702Z(4);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2915i;

    public /* synthetic */ C0702Z(int i4) {
        this.f2915i = i4;
    }

    /* JADX INFO: renamed from: b */
    public static final void m1361b(C0702Z c0702z) {
        C0870Q c0870q;
        Object obj;
        C1100b c1100b;
        C0870Q c0870q2 = C0662E0.f2752v;
        do {
            c0870q = C0662E0.f2752v;
            obj = (InterfaceC0965b) c0870q.getValue();
            c1100b = (C1100b) obj;
            C1036c c1036cM1903a = c1100b.f4093k;
            C1099a c1099a = (C1099a) c1036cM1903a.get(c0702z);
            if (c1099a != null) {
                Object obj2 = c1099a.f4088a;
                Object obj3 = c1099a.f4089b;
                C1046m c1046m = c1036cM1903a.f3887i;
                C1046m c1046mM1928v = c1046m.m1928v(c0702z != null ? c0702z.hashCode() : 0, 0, c0702z);
                if (c1046m != c1046mM1928v) {
                    c1036cM1903a = c1046mM1928v == null ? C1036c.f3886k : new C1036c(c1046mM1928v, c1036cM1903a.f3888j - 1);
                }
                C1120b c1120b = C1120b.f4135a;
                if (obj2 != c1120b) {
                    Object obj4 = c1036cM1903a.get(obj2);
                    AbstractC3284h.m5895b(obj4);
                    c1036cM1903a = c1036cM1903a.m1903a(obj2, new C1099a(((C1099a) obj4).f4088a, obj3));
                }
                if (obj3 != c1120b) {
                    Object obj5 = c1036cM1903a.get(obj3);
                    AbstractC3284h.m5895b(obj5);
                    c1036cM1903a = c1036cM1903a.m1903a(obj3, new C1099a(obj2, ((C1099a) obj5).f4089b));
                }
                Object obj6 = obj2 != c1120b ? c1100b.f4091i : obj3;
                if (obj3 != c1120b) {
                    obj2 = c1100b.f4092j;
                }
                c1100b = new C1100b(obj6, obj2, c1036cM1903a);
            }
            if (obj == c1100b) {
                return;
            }
            C1000t c1000t = AbstractC0940c.f3660b;
            if (obj == null) {
                obj = c1000t;
            }
        } while (!c0870q.m1671g(obj, c1100b));
    }

    @Override // p035H.InterfaceC0687R0
    /* JADX INFO: renamed from: a */
    public boolean mo1360a(Object obj, Object obj2) {
        switch (this.f2915i) {
            case 1:
                return false;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return obj == obj2;
            default:
                return AbstractC3284h.m5894a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f2915i) {
            case 1:
                return "NeverEqualPolicy";
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return "ReferentialEqualityPolicy";
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
            default:
                return super.toString();
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return "StructuralEqualityPolicy";
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return "Empty";
        }
    }
}
