package p164l1;

import androidx.datastore.preferences.protobuf.AbstractC1732v;
import androidx.datastore.preferences.protobuf.AbstractC1734x;
import androidx.datastore.preferences.protobuf.C1703g;
import androidx.datastore.preferences.protobuf.C1713l;
import androidx.datastore.preferences.protobuf.C1736z;
import androidx.datastore.preferences.protobuf.InterfaceC1733w;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import p002A1.C0017c;
import p150i1.C2189b;
import p150i1.C2202h0;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2360w;
import p159k1.C2406c;
import p159k1.C2408e;
import p159k1.C2409f;
import p159k1.C2410g;
import p159k1.C2411h;
import p159k1.C2412i;
import p190r.AbstractC2864i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: l1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2524g {

    /* JADX INFO: renamed from: a */
    public static final C2524g f8738a = new C2524g();

    /* JADX INFO: renamed from: a */
    public final C2519b m4930a(FileInputStream fileInputStream) throws C2189b {
        byte[] bArr;
        try {
            C2408e c2408eM4733o = C2408e.m4733o(fileInputStream);
            C2519b c2519b = new C2519b(false);
            AbstractC2522e[] abstractC2522eArr = (AbstractC2522e[]) Arrays.copyOf(new AbstractC2522e[0], 0);
            AbstractC3284h.m5898e(abstractC2522eArr, "pairs");
            c2519b.m4927b();
            if (abstractC2522eArr.length > 0) {
                AbstractC2522e abstractC2522e = abstractC2522eArr[0];
                throw null;
            }
            Map mapM4734m = c2408eM4733o.m4734m();
            AbstractC3284h.m5897d(mapM4734m, "preferencesProto.preferencesMap");
            for (Map.Entry entry : mapM4734m.entrySet()) {
                String str = (String) entry.getKey();
                C2412i c2412i = (C2412i) entry.getValue();
                AbstractC3284h.m5897d(str, "name");
                AbstractC3284h.m5897d(c2412i, "value");
                int iM4751C = c2412i.m4751C();
                switch (iM4751C == 0 ? -1 : AbstractC2523f.f8737a[AbstractC2864i.m5506d(iM4751C)]) {
                    case -1:
                        throw new C2189b("Value case is null.", null);
                    case 0:
                    default:
                        throw new C0017c();
                    case 1:
                        c2519b.m4929d(new C2521d(str), Boolean.valueOf(c2412i.m4752t()));
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        c2519b.m4929d(new C2521d(str), Float.valueOf(c2412i.m4755x()));
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        c2519b.m4929d(new C2521d(str), Double.valueOf(c2412i.m4754w()));
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        c2519b.m4929d(new C2521d(str), Integer.valueOf(c2412i.m4756y()));
                        break;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        c2519b.m4929d(new C2521d(str), Long.valueOf(c2412i.m4757z()));
                        break;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        C2521d c2521d = new C2521d(str);
                        String strM4749A = c2412i.m4749A();
                        AbstractC3284h.m5897d(strM4749A, "value.string");
                        c2519b.m4929d(c2521d, strM4749A);
                        break;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        C2521d c2521d2 = new C2521d(str);
                        InterfaceC1733w interfaceC1733wM4738n = c2412i.m4750B().m4738n();
                        AbstractC3284h.m5897d(interfaceC1733wM4738n, "value.stringSet.stringsList");
                        c2519b.m4929d(c2521d2, AbstractC2349l.m4562h0(interfaceC1733wM4738n));
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        C2521d c2521d3 = new C2521d(str);
                        C1703g c1703gM4753u = c2412i.m4753u();
                        int size = c1703gM4753u.size();
                        if (size == 0) {
                            bArr = AbstractC1734x.f6053b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c1703gM4753u.mo3425f(bArr2, size);
                            bArr = bArr2;
                        }
                        AbstractC3284h.m5897d(bArr, "value.bytes.toByteArray()");
                        c2519b.m4929d(c2521d3, bArr);
                        break;
                    case 9:
                        throw new C2189b("Value not set.", null);
                }
            }
            return new C2519b(AbstractC2360w.m4619r(c2519b.m4926a()), true);
        } catch (C1736z e2) {
            throw new C2189b("Unable to parse preferences proto.", e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4931b(Object obj, C2202h0 c2202h0) throws IOException {
        AbstractC1732v abstractC1732vM3547a;
        Map mapM4926a = ((C2519b) obj).m4926a();
        C2406c c2406cM4732n = C2408e.m4732n();
        for (Map.Entry entry : mapM4926a.entrySet()) {
            C2521d c2521d = (C2521d) entry.getKey();
            Object value = entry.getValue();
            String str = c2521d.f8736a;
            if (value instanceof Boolean) {
                C2411h c2411hM4739D = C2412i.m4739D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                c2411hM4739D.m3549c();
                C2412i.m4745q((C2412i) c2411hM4739D.f6040j, zBooleanValue);
                abstractC1732vM3547a = c2411hM4739D.m3547a();
            } else if (value instanceof Float) {
                C2411h c2411hM4739D2 = C2412i.m4739D();
                float fFloatValue = ((Number) value).floatValue();
                c2411hM4739D2.m3549c();
                C2412i.m4746r((C2412i) c2411hM4739D2.f6040j, fFloatValue);
                abstractC1732vM3547a = c2411hM4739D2.m3547a();
            } else if (value instanceof Double) {
                C2411h c2411hM4739D3 = C2412i.m4739D();
                double dDoubleValue = ((Number) value).doubleValue();
                c2411hM4739D3.m3549c();
                C2412i.m4743o((C2412i) c2411hM4739D3.f6040j, dDoubleValue);
                abstractC1732vM3547a = c2411hM4739D3.m3547a();
            } else if (value instanceof Integer) {
                C2411h c2411hM4739D4 = C2412i.m4739D();
                int iIntValue = ((Number) value).intValue();
                c2411hM4739D4.m3549c();
                C2412i.m4747s((C2412i) c2411hM4739D4.f6040j, iIntValue);
                abstractC1732vM3547a = c2411hM4739D4.m3547a();
            } else if (value instanceof Long) {
                C2411h c2411hM4739D5 = C2412i.m4739D();
                long jLongValue = ((Number) value).longValue();
                c2411hM4739D5.m3549c();
                C2412i.m4740l((C2412i) c2411hM4739D5.f6040j, jLongValue);
                abstractC1732vM3547a = c2411hM4739D5.m3547a();
            } else if (value instanceof String) {
                C2411h c2411hM4739D6 = C2412i.m4739D();
                c2411hM4739D6.m3549c();
                C2412i.m4741m((C2412i) c2411hM4739D6.f6040j, (String) value);
                abstractC1732vM3547a = c2411hM4739D6.m3547a();
            } else if (value instanceof Set) {
                C2411h c2411hM4739D7 = C2412i.m4739D();
                C2409f c2409fM4737o = C2410g.m4737o();
                AbstractC3284h.m5896c(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                c2409fM4737o.m3549c();
                C2410g.m4735l((C2410g) c2409fM4737o.f6040j, (Set) value);
                c2411hM4739D7.m3549c();
                C2412i.m4742n((C2412i) c2411hM4739D7.f6040j, (C2410g) c2409fM4737o.m3547a());
                abstractC1732vM3547a = c2411hM4739D7.m3547a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                C2411h c2411hM4739D8 = C2412i.m4739D();
                byte[] bArr = (byte[]) value;
                C1703g c1703g = C1703g.f5979k;
                C1703g c1703gM3431d = C1703g.m3431d(bArr, 0, bArr.length);
                c2411hM4739D8.m3549c();
                C2412i.m4744p((C2412i) c2411hM4739D8.f6040j, c1703gM3431d);
                abstractC1732vM3547a = c2411hM4739D8.m3547a();
            }
            c2406cM4732n.getClass();
            str.getClass();
            c2406cM4732n.m3549c();
            C2408e.m4731l((C2408e) c2406cM4732n.f6040j).put(str, (C2412i) abstractC1732vM3547a);
        }
        C2408e c2408e = (C2408e) c2406cM4732n.m3547a();
        int iMo3415a = c2408e.mo3415a(null);
        Logger logger = C1713l.f6009g;
        if (iMo3415a > 4096) {
            iMo3415a = 4096;
        }
        C1713l c1713l = new C1713l(c2202h0, iMo3415a);
        c2408e.mo3416b(c1713l);
        if (c1713l.f6014e > 0) {
            c1713l.m3534t0();
        }
    }
}
