package p029F3;

import p053K3.C1003w;
import p159k1.C2412i;
import p171m3.C2541b;
import p171m3.C2543d;
import p171m3.C2548i;
import p171m3.InterfaceC2544e;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2547h;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0608p implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2580i;

    public /* synthetic */ C0608p(int i4) {
        this.f2580i = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C2541b c2541b;
        switch (this.f2580i) {
            case 0:
                return ((InterfaceC2547h) obj).mo1162o((InterfaceC2545f) obj2);
            case 1:
                return ((InterfaceC2547h) obj).mo1162o((InterfaceC2545f) obj2);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                InterfaceC2545f interfaceC2545f = (InterfaceC2545f) obj2;
                if (!(interfaceC2545f instanceof InterfaceC0605n0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? interfaceC2545f : Integer.valueOf(iIntValue + 1);
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                InterfaceC0605n0 interfaceC0605n0 = (InterfaceC0605n0) obj;
                InterfaceC2545f interfaceC2545f2 = (InterfaceC2545f) obj2;
                if (interfaceC0605n0 != null) {
                    return interfaceC0605n0;
                }
                if (interfaceC2545f2 instanceof InterfaceC0605n0) {
                    return (InterfaceC0605n0) interfaceC2545f2;
                }
                return null;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return (C1003w) obj;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) obj;
                InterfaceC2545f interfaceC2545f3 = (InterfaceC2545f) obj2;
                AbstractC3284h.m5898e(str, "acc");
                AbstractC3284h.m5898e(interfaceC2545f3, "element");
                if (str.length() == 0) {
                    return interfaceC2545f3.toString();
                }
                return str + ", " + interfaceC2545f3;
            default:
                InterfaceC2547h interfaceC2547h = (InterfaceC2547h) obj;
                InterfaceC2545f interfaceC2545f4 = (InterfaceC2545f) obj2;
                AbstractC3284h.m5898e(interfaceC2547h, "acc");
                AbstractC3284h.m5898e(interfaceC2545f4, "element");
                InterfaceC2547h interfaceC2547hMo1160f = interfaceC2547h.mo1160f(interfaceC2545f4.getKey());
                C2548i c2548i = C2548i.f8781i;
                if (interfaceC2547hMo1160f == c2548i) {
                    return interfaceC2545f4;
                }
                C2543d c2543d = C2543d.f8780i;
                InterfaceC2544e interfaceC2544e = (InterfaceC2544e) interfaceC2547hMo1160f.mo1163s(c2543d);
                if (interfaceC2544e == null) {
                    c2541b = new C2541b(interfaceC2545f4, interfaceC2547hMo1160f);
                } else {
                    InterfaceC2547h interfaceC2547hMo1160f2 = interfaceC2547hMo1160f.mo1160f(c2543d);
                    if (interfaceC2547hMo1160f2 == c2548i) {
                        return new C2541b(interfaceC2544e, interfaceC2545f4);
                    }
                    c2541b = new C2541b(interfaceC2544e, new C2541b(interfaceC2545f4, interfaceC2547hMo1160f2));
                }
                return c2541b;
        }
    }
}
