package p109Z1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p008B2.C0039g;
import p011C0.C0072s;
import p035H.C0742q0;
import p068O1.C1144h;
import p068O1.C1146j;
import p068O1.C1147k;
import p068O1.C1148l;
import p068O1.C1149m;
import p068O1.C1150n;
import p068O1.C1153q;
import p074P2.C1235d;
import p077Q1.EnumC1266c;
import p089T1.C1385i;
import p099W1.EnumC1438c;
import p114a2.C1633a;
import p114a2.C1634b;
import p114a2.C1640h;
import p114a2.C1641i;
import p114a2.InterfaceC1639g;
import p120b2.InterfaceC1843b;
import p133e3.C2050J;
import p133e3.C2051K;
import p133e3.C2054N;
import p133e3.C2057c;
import p133e3.C2065k;
import p133e3.C2073s;
import p133e3.C2074t;
import p133e3.C2075u;
import p133e3.C2078x;
import p133e3.C2079y;
import p133e3.C2080z;
import p133e3.EnumC2041A;
import p133e3.EnumC2048H;
import p156j3.AbstractC2351n;
import p156j3.C2357t;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: Z1.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1518h implements InterfaceC1843b, InterfaceC1639g {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5291i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f5292j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5293k;

    public /* synthetic */ C1518h(Object obj, int i4, Object obj2) {
        this.f5291i = i4;
        this.f5292j = obj;
        this.f5293k = obj2;
    }

    @Override // p120b2.InterfaceC1843b
    /* JADX INFO: renamed from: a */
    public Object mo172a() {
        switch (this.f5291i) {
            case 0:
                C1520j c1520j = (C1520j) this.f5292j;
                Iterable iterable = (Iterable) this.f5293k;
                C1641i c1641i = (C1641i) c1520j.f5299c;
                c1641i.getClass();
                if (iterable.iterator().hasNext()) {
                    c1641i.m3205a().compileStatement("DELETE FROM events WHERE _id in " + C1641i.m3203g(iterable)).execute();
                    break;
                }
                break;
            default:
                C1520j c1520j2 = (C1520j) this.f5292j;
                for (Map.Entry entry : ((HashMap) this.f5293k).entrySet()) {
                    ((C1641i) c1520j2.f5305i).m3208e(((Integer) entry.getValue()).intValue(), EnumC1438c.f5068o, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // p114a2.InterfaceC1639g
    public Object apply(Object obj) {
        C1641i c1641i = (C1641i) this.f5292j;
        C1385i c1385i = (C1385i) this.f5293k;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C1633a c1633a = c1641i.f5504l;
        ArrayList arrayListM3207d = c1641i.m3207d(sQLiteDatabase, c1385i, c1633a.f5486b);
        for (EnumC1266c enumC1266c : EnumC1266c.values()) {
            if (enumC1266c != c1385i.f4967c) {
                int size = c1633a.f5486b - arrayListM3207d.size();
                if (size <= 0) {
                    break;
                }
                C0039g c0039gM2454a = C1385i.m2454a();
                c0039gM2454a.m97P(c1385i.f4965a);
                if (enumC1266c == null) {
                    throw new NullPointerException("Null priority");
                }
                c0039gM2454a.f100l = enumC1266c;
                c0039gM2454a.f99k = c1385i.f4966b;
                arrayListM3207d.addAll(c1641i.m3207d(sQLiteDatabase, c0039gM2454a.m122v(), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i4 = 0; i4 < arrayListM3207d.size(); i4++) {
            sb.append(((C1634b) arrayListM3207d.get(i4)).f5490a);
            if (i4 < arrayListM3207d.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j4 = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j4));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j4), hashSet);
                }
                hashSet.add(new C1640h(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListM3207d.listIterator();
        while (listIterator.hasNext()) {
            C1634b c1634b = (C1634b) listIterator.next();
            long j5 = c1634b.f5490a;
            if (map.containsKey(Long.valueOf(j5))) {
                C1235d c1235dM2453c = c1634b.f5492c.m2453c();
                for (C1640h c1640h : (Set) map.get(Long.valueOf(j5))) {
                    c1235dM2453c.m2237a(c1640h.f5498a, c1640h.f5499b);
                }
                listIterator.set(new C1634b(j5, c1634b.f5491b, c1235dM2453c.m2238c()));
            }
        }
        return arrayListM3207d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: b */
    public void m2744b(C1144h c1144h, C0072s c0072s) {
        C2357t c2357t;
        List list;
        ?? arrayList;
        C2075u c2075u;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C2075u c2075u2;
        C2065k c2065k = (C2065k) this.f5292j;
        C2057c c2057c = (C2057c) this.f5293k;
        c2065k.getClass();
        List<C1150n> list2 = (List) c0072s.f200j;
        if (list2 != null) {
            for (C1150n c1150n : list2) {
                c2065k.f7150n.put(c1150n.f4293c, c1150n);
            }
        }
        C2073s c2073sM5202q = AbstractC2686a.m5202q(c1144h);
        C2357t c2357t2 = C2357t.f8136i;
        if (list2 != null) {
            ArrayList arrayList5 = new ArrayList(AbstractC2351n.m4598J(list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C1150n c1150n2 = (C1150n) it.next();
                AbstractC3284h.m5898e(c1150n2, "detail");
                String str = c1150n2.f4297g;
                AbstractC3284h.m5897d(str, "getDescription(...)");
                String str2 = c1150n2.f4296f;
                AbstractC3284h.m5897d(str2, "getName(...)");
                String str3 = c1150n2.f4293c;
                AbstractC3284h.m5897d(str3, "getProductId(...)");
                String str4 = c1150n2.f4294d;
                AbstractC3284h.m5897d(str4, "getProductType(...)");
                boolean zEquals = str4.equals("inapp");
                EnumC2041A enumC2041A = EnumC2041A.f7061k;
                if (!zEquals && str4.equals("subs")) {
                    enumC2041A = EnumC2041A.f7062l;
                }
                EnumC2041A enumC2041A2 = enumC2041A;
                String str5 = c1150n2.f4295e;
                AbstractC3284h.m5897d(str5, "getTitle(...)");
                C1147k c1147kM2087a = c1150n2.m2087a();
                Iterator it2 = it;
                C2357t c2357t3 = c2357t2;
                if (c1147kM2087a == null) {
                    c2075u = null;
                } else {
                    long j4 = c1147kM2087a.f4273b;
                    String str6 = c1147kM2087a.f4272a;
                    AbstractC3284h.m5897d(str6, "getFormattedPrice(...)");
                    String str7 = c1147kM2087a.f4274c;
                    AbstractC3284h.m5897d(str7, "getPriceCurrencyCode(...)");
                    c2075u = new C2075u(j4, str6, str7);
                }
                ArrayList arrayList6 = c1150n2.f4301k;
                if (arrayList6 != null) {
                    arrayList2 = new ArrayList();
                    int size = arrayList6.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList6.get(i4);
                        int i5 = i4 + 1;
                        ArrayList arrayList7 = arrayList6;
                        C1147k c1147k = (C1147k) obj;
                        if (c1147k == null) {
                            c2075u2 = null;
                        } else {
                            long j5 = c1147k.f4273b;
                            String str8 = c1147k.f4272a;
                            AbstractC3284h.m5897d(str8, "getFormattedPrice(...)");
                            String str9 = c1147k.f4274c;
                            AbstractC3284h.m5897d(str9, "getPriceCurrencyCode(...)");
                            c2075u2 = new C2075u(j5, str8, str9);
                        }
                        if (c2075u2 != null) {
                            arrayList2.add(c2075u2);
                        }
                        c2075u = c2075u;
                        arrayList6 = arrayList7;
                        str3 = str3;
                        size = size;
                        i4 = i5;
                    }
                } else {
                    arrayList2 = null;
                }
                C2075u c2075u3 = c2075u;
                String str10 = str3;
                ArrayList arrayList8 = c1150n2.f4300j;
                if (arrayList8 != null) {
                    ArrayList arrayList9 = new ArrayList(AbstractC2351n.m4598J(arrayList8));
                    int size2 = arrayList8.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList8.get(i6);
                        int i7 = i6 + 1;
                        C1149m c1149m = (C1149m) obj2;
                        AbstractC3284h.m5898e(c1149m, "subscriptionOfferDetails");
                        String str11 = c1149m.f4285a;
                        ArrayList arrayList10 = arrayList8;
                        AbstractC3284h.m5897d(str11, "getBasePlanId(...)");
                        String str12 = c1149m.f4286b;
                        String str13 = c1149m.f4287c;
                        int i8 = size2;
                        AbstractC3284h.m5897d(str13, "getOfferToken(...)");
                        ArrayList arrayList11 = c1149m.f4289e;
                        AbstractC3284h.m5897d(arrayList11, "getOfferTags(...)");
                        C0742q0 c0742q0 = c1149m.f4288d;
                        AbstractC3284h.m5897d(c0742q0, "getPricingPhases(...)");
                        ArrayList arrayList12 = c0742q0.f3026i;
                        AbstractC3284h.m5897d(arrayList12, "getPricingPhaseList(...)");
                        ArrayList arrayList13 = new ArrayList(AbstractC2351n.m4598J(arrayList12));
                        int size3 = arrayList12.size();
                        ArrayList arrayList14 = arrayList2;
                        int i9 = 0;
                        while (i9 < size3) {
                            Object obj3 = arrayList12.get(i9);
                            int i10 = i9 + 1;
                            ArrayList arrayList15 = arrayList12;
                            C1148l c1148l = (C1148l) obj3;
                            AbstractC3284h.m5895b(c1148l);
                            int i11 = size3;
                            long j6 = c1148l.f4283e;
                            int i12 = c1148l.f4284f;
                            EnumC2048H enumC2048H = i12 != 1 ? i12 != 2 ? EnumC2048H.f7101m : EnumC2048H.f7099k : EnumC2048H.f7100l;
                            long j7 = c1148l.f4280b;
                            String str14 = c1148l.f4282d;
                            AbstractC3284h.m5897d(str14, "getBillingPeriod(...)");
                            String str15 = c1148l.f4279a;
                            AbstractC3284h.m5897d(str15, "getFormattedPrice(...)");
                            String str16 = c1148l.f4281c;
                            AbstractC3284h.m5897d(str16, "getPriceCurrencyCode(...)");
                            arrayList13.add(new C2078x(j6, enumC2048H, j7, str14, str15, str16));
                            size3 = i11;
                            arrayList12 = arrayList15;
                            i9 = i10;
                        }
                        C1146j c1146j = c1149m.f4290f;
                        arrayList9.add(new C2050J(str11, str12, str13, arrayList11, arrayList13, c1146j == null ? null : new C2074t(c1146j.f4270b, c1146j.f4271c)));
                        arrayList8 = arrayList10;
                        size2 = i8;
                        i6 = i7;
                        arrayList2 = arrayList14;
                        enumC2041A2 = enumC2041A2;
                    }
                    arrayList3 = arrayList2;
                    arrayList4 = arrayList9;
                } else {
                    arrayList3 = arrayList2;
                    arrayList4 = null;
                }
                arrayList5.add(new C2079y(str, str2, str10, enumC2041A2, str5, c2075u3, arrayList3, arrayList4));
                it = it2;
                c2357t2 = c2357t3;
            }
            c2357t = c2357t2;
            list = arrayList5;
        } else {
            c2357t = c2357t2;
            list = c2357t;
        }
        List<C1153q> list3 = (List) c0072s.f201k;
        if (list3 != null) {
            arrayList = new ArrayList(AbstractC2351n.m4598J(list3));
            for (C1153q c1153q : list3) {
                AbstractC3284h.m5898e(c1153q, "unfetchedProduct");
                String str17 = c1153q.f4306b;
                AbstractC3284h.m5897d(str17, "getProductId(...)");
                arrayList.add(new C2051K(str17));
            }
        } else {
            arrayList = c2357t;
        }
        C2054N.m4296a(new C2080z(c2073sM5202q, list, arrayList), c2057c);
    }
}
