package p109Z1;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p013C2.C0090P;
import p018D2.C0357u0;
import p074P2.C1235d;
import p077Q1.C1265b;
import p081R1.C1313a;
import p081R1.C1314b;
import p081R1.C1315c;
import p085S1.C1333h;
import p085S1.C1334i;
import p085S1.C1335j;
import p085S1.C1336k;
import p085S1.C1337l;
import p085S1.C1339n;
import p085S1.EnumC1345t;
import p085S1.EnumC1346u;
import p085S1.EnumC1348w;
import p089T1.AbstractC1391o;
import p089T1.C1384h;
import p089T1.C1385i;
import p089T1.C1389m;
import p093U1.C1411a;
import p093U1.C1415e;
import p093U1.InterfaceC1416f;
import p099W1.C1436a;
import p099W1.EnumC1438c;
import p105Y1.C1485d;
import p114a2.C1634b;
import p114a2.C1638f;
import p114a2.C1641i;
import p114a2.InterfaceC1635c;
import p114a2.InterfaceC1636d;
import p120b2.InterfaceC1843b;
import p120b2.InterfaceC1844c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: Z1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1520j {

    /* JADX INFO: renamed from: a */
    public final Context f5297a;

    /* JADX INFO: renamed from: b */
    public final C1415e f5298b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1636d f5299c;

    /* JADX INFO: renamed from: d */
    public final C1513c f5300d;

    /* JADX INFO: renamed from: e */
    public final Executor f5301e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1844c f5302f;

    /* JADX INFO: renamed from: g */
    public final C1485d f5303g;

    /* JADX INFO: renamed from: h */
    public final C1485d f5304h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC1635c f5305i;

    public C1520j(Context context, C1415e c1415e, InterfaceC1636d interfaceC1636d, C1513c c1513c, Executor executor, InterfaceC1844c interfaceC1844c, C1485d c1485d, C1485d c1485d2, InterfaceC1635c interfaceC1635c) {
        this.f5297a = context;
        this.f5298b = c1415e;
        this.f5299c = interfaceC1636d;
        this.f5300d = c1513c;
        this.f5301e = executor;
        this.f5302f = interfaceC1844c;
        this.f5303g = c1485d;
        this.f5304h = c1485d2;
        this.f5305i = interfaceC1635c;
    }

    /* JADX INFO: renamed from: a */
    public final void m2745a(final C1385i c1385i, int i4) {
        byte[] bArr;
        long j4;
        C1411a c1411a;
        String str;
        C1411a c1411a2;
        int i5;
        C1314b c1314bM173b;
        String str2;
        Integer numValueOf;
        C0357u0 c0357u0;
        final C1520j c1520j = this;
        final C1385i c1385i2 = c1385i;
        byte[] bArr2 = c1385i2.f4966b;
        InterfaceC1416f interfaceC1416fM2508a = c1520j.f5298b.m2508a(c1385i2.f4965a);
        long jMax = 0;
        while (true) {
            final int i6 = 0;
            InterfaceC1843b interfaceC1843b = new InterfaceC1843b(c1520j) { // from class: Z1.f

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C1520j f5285j;

                {
                    this.f5285j = c1520j;
                }

                @Override // p120b2.InterfaceC1843b
                /* JADX INFO: renamed from: a */
                public final Object mo172a() {
                    Boolean bool;
                    switch (i6) {
                        case 0:
                            C1385i c1385i3 = c1385i2;
                            C1641i c1641i = (C1641i) this.f5285j.f5299c;
                            SQLiteDatabase sQLiteDatabaseM3205a = c1641i.m3205a();
                            sQLiteDatabaseM3205a.beginTransaction();
                            try {
                                Long lM3202b = C1641i.m3202b(sQLiteDatabaseM3205a, c1385i3);
                                if (lM3202b == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = c1641i.m3205a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM3202b.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseM3205a.setTransactionSuccessful();
                                sQLiteDatabaseM3205a.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseM3205a.endTransaction();
                                throw th2;
                            }
                        default:
                            C1641i c1641i2 = (C1641i) this.f5285j.f5299c;
                            c1641i2.getClass();
                            return (Iterable) c1641i2.m3206c(new C1518h(c1641i2, 2, c1385i2));
                    }
                }
            };
            C1641i c1641i = (C1641i) c1520j.f5302f;
            if (!((Boolean) c1641i.m3209f(interfaceC1843b)).booleanValue()) {
                c1641i.m3209f(new C1519i(jMax, c1520j, c1385i2));
                return;
            }
            final int i7 = 1;
            final Iterable iterable = (Iterable) c1641i.m3209f(new InterfaceC1843b(c1520j) { // from class: Z1.f

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C1520j f5285j;

                {
                    this.f5285j = c1520j;
                }

                @Override // p120b2.InterfaceC1843b
                /* JADX INFO: renamed from: a */
                public final Object mo172a() {
                    Boolean bool;
                    switch (i7) {
                        case 0:
                            C1385i c1385i3 = c1385i2;
                            C1641i c1641i2 = (C1641i) this.f5285j.f5299c;
                            SQLiteDatabase sQLiteDatabaseM3205a = c1641i2.m3205a();
                            sQLiteDatabaseM3205a.beginTransaction();
                            try {
                                Long lM3202b = C1641i.m3202b(sQLiteDatabaseM3205a, c1385i3);
                                if (lM3202b == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = c1641i2.m3205a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM3202b.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseM3205a.setTransactionSuccessful();
                                sQLiteDatabaseM3205a.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseM3205a.endTransaction();
                                throw th2;
                            }
                        default:
                            C1641i c1641i3 = (C1641i) this.f5285j.f5299c;
                            c1641i3.getClass();
                            return (Iterable) c1641i3.m3206c(new C1518h(c1641i3, 2, c1385i2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (interfaceC1416fM2508a == null) {
                AbstractC3457a.m6065v("Uploader", "Unknown backend for %s, deleting event batch for it...", c1385i2);
                c1411a2 = new C1411a(-1L, 3);
                bArr = bArr2;
                j4 = jMax;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1634b) it.next()).f5492c);
                }
                if (bArr2 != null) {
                    InterfaceC1635c interfaceC1635c = c1520j.f5305i;
                    Objects.requireNonNull(interfaceC1635c);
                    C1436a c1436a = (C1436a) c1641i.m3209f(new C0090P(6, interfaceC1635c));
                    C1235d c1235d = new C1235d();
                    c1235d.f4539f = new HashMap();
                    c1235d.f4537d = Long.valueOf(c1520j.f5303g.m2648h());
                    c1235d.f4538e = Long.valueOf(c1520j.f5304h.m2648h());
                    c1235d.f4534a = "GDT_CLIENT_METRICS";
                    C1265b c1265b = new C1265b("proto");
                    c1436a.getClass();
                    C0039g c0039g = AbstractC1391o.f4978a;
                    c0039g.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        c0039g.m86D(c1436a, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    c1235d.f4536c = new C1389m(c1265b, byteArrayOutputStream.toByteArray());
                    arrayList.add(((C1315c) interfaceC1416fM2508a).m2404a(c1235d.m2238c()));
                }
                C1315c c1315c = (C1315c) interfaceC1416fM2508a;
                HashMap map = new HashMap();
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    C1384h c1384h = (C1384h) obj;
                    String str3 = c1384h.f4959a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(c1384h);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c1384h);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    C1384h c1384h2 = (C1384h) ((List) entry.getValue()).get(0);
                    EnumC1348w enumC1348w = EnumC1348w.f4865i;
                    long jM2648h = c1315c.f4776f.m2648h();
                    long jM2648h2 = c1315c.f4775e.m2648h();
                    C1335j c1335j = new C1335j(new C1333h(Integer.valueOf(c1384h2.m2452b("sdk-version")), c1384h2.m2451a("model"), c1384h2.m2451a("hardware"), c1384h2.m2451a("device"), c1384h2.m2451a("product"), c1384h2.m2451a("os-uild"), c1384h2.m2451a("manufacturer"), c1384h2.m2451a("fingerprint"), c1384h2.m2451a("locale"), c1384h2.m2451a("country"), c1384h2.m2451a("mcc_mnc"), c1384h2.m2451a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (C1384h c1384h3 : (List) entry.getValue()) {
                        byte[] bArr3 = bArr2;
                        C1389m c1389m = c1384h3.f4961c;
                        C1265b c1265b2 = c1389m.f4975a;
                        byte[] bArr4 = c1389m.f4976b;
                        long j5 = jMax;
                        if (c1265b2.equals(new C1265b("proto"))) {
                            c0357u0 = new C0357u0();
                            c0357u0.f1790l = bArr4;
                        } else {
                            if (c1265b2.equals(new C1265b("json"))) {
                                String str4 = new String(bArr4, Charset.forName("UTF-8"));
                                C0357u0 c0357u1 = new C0357u0();
                                c0357u1.f1791m = str4;
                                c0357u0 = c0357u1;
                            } else {
                                String strConcat = "TRuntime.".concat("CctTransportBackend");
                                if (Log.isLoggable(strConcat, 5)) {
                                    Log.w(strConcat, "Received event of unsupported encoding " + c1265b2 + ". Skipping...");
                                }
                            }
                            bArr2 = bArr3;
                            jMax = j5;
                        }
                        c0357u0.f1787i = Long.valueOf(c1384h3.f4962d);
                        c0357u0.f1789k = Long.valueOf(c1384h3.f4963e);
                        String str5 = (String) c1384h3.f4964f.get("tz-offset");
                        c0357u0.f1792n = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        c0357u0.f1793o = new C1339n((EnumC1346u) EnumC1346u.f4863i.get(c1384h3.m2452b("net-type")), (EnumC1345t) EnumC1345t.f4861i.get(c1384h3.m2452b("mobile-subtype")));
                        Integer num = c1384h3.f4960b;
                        if (num != null) {
                            c0357u0.f1788j = num;
                        }
                        String strM47i = ((Long) c0357u0.f1787i) == null ? " eventTimeMs" : "";
                        if (((Long) c0357u0.f1789k) == null) {
                            strM47i = strM47i.concat(" eventUptimeMs");
                        }
                        if (((Long) c0357u0.f1792n) == null) {
                            strM47i = AbstractC0025a.m47i(strM47i, " timezoneOffsetSeconds");
                        }
                        if (!strM47i.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strM47i));
                        }
                        arrayList4.add(new C1336k(((Long) c0357u0.f1787i).longValue(), (Integer) c0357u0.f1788j, ((Long) c0357u0.f1789k).longValue(), (byte[]) c0357u0.f1790l, (String) c0357u0.f1791m, ((Long) c0357u0.f1792n).longValue(), (C1339n) c0357u0.f1793o));
                        bArr2 = bArr3;
                        jMax = j5;
                    }
                    arrayList3.add(new C1337l(jM2648h, jM2648h2, c1335j, numValueOf, str2, arrayList4));
                    bArr2 = bArr2;
                }
                bArr = bArr2;
                j4 = jMax;
                C1334i c1334i = new C1334i(arrayList3);
                URL urlM2403b = c1315c.f4774d;
                if (bArr != null) {
                    try {
                        C1313a c1313aM2402a = C1313a.m2402a(bArr);
                        str = c1313aM2402a.f4767b;
                        if (str == null) {
                            str = null;
                        }
                        String str6 = c1313aM2402a.f4766a;
                        if (str6 != null) {
                            urlM2403b = C1315c.m2403b(str6);
                        }
                    } catch (IllegalArgumentException unused3) {
                        c1411a = new C1411a(-1L, 3);
                    }
                } else {
                    str = null;
                }
                try {
                    int i9 = 12;
                    C0039g c0039g2 = new C0039g(urlM2403b, c1334i, str, i9);
                    C0090P c0090p = new C0090P(4, c1315c);
                    int i10 = 5;
                    do {
                        c1314bM173b = c0090p.m173b(c0039g2);
                        URL url = c1314bM173b.f4769b;
                        if (url != null) {
                            AbstractC3457a.m6065v("CctTransportBackend", "Following redirect to: %s", url);
                            c0039g2 = new C0039g(url, (C1334i) c0039g2.f99k, (String) c0039g2.f100l, i9);
                        } else {
                            c0039g2 = null;
                        }
                        if (c0039g2 == null) {
                            break;
                        } else {
                            i10--;
                        }
                    } while (i10 >= 1);
                    int i11 = c1314bM173b.f4768a;
                    if (i11 == 200) {
                        c1411a2 = new C1411a(c1314bM173b.f4770c, 1);
                    } else {
                        if (i11 >= 500 || i11 == 404) {
                            c1411a = new C1411a(-1L, 2);
                        } else if (i11 == 400) {
                            try {
                                c1411a = new C1411a(-1L, 4);
                            } catch (IOException e2) {
                                e = e2;
                                AbstractC3457a.m6067y("CctTransportBackend", "Could not make request to the backend", e);
                                i5 = 2;
                                c1411a2 = new C1411a(-1L, 2);
                            }
                        } else {
                            c1411a = new C1411a(-1L, 3);
                        }
                        c1411a2 = c1411a;
                    }
                } catch (IOException e4) {
                    e = e4;
                }
            }
            i5 = 2;
            int i12 = c1411a2.f5011a;
            if (i12 == i5) {
                final long j6 = j4;
                c1641i.m3209f(new InterfaceC1843b() { // from class: Z1.g
                    @Override // p120b2.InterfaceC1843b
                    /* JADX INFO: renamed from: a */
                    public final Object mo172a() {
                        C1520j c1520j2 = this.f5287i;
                        C1641i c1641i2 = (C1641i) c1520j2.f5299c;
                        c1641i2.getClass();
                        Iterable iterable2 = iterable;
                        if (iterable2.iterator().hasNext()) {
                            String str7 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + C1641i.m3203g(iterable2);
                            SQLiteDatabase sQLiteDatabaseM3205a = c1641i2.m3205a();
                            sQLiteDatabaseM3205a.beginTransaction();
                            try {
                                sQLiteDatabaseM3205a.compileStatement(str7).execute();
                                Cursor cursorRawQuery = sQLiteDatabaseM3205a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        c1641i2.m3208e(cursorRawQuery.getInt(0), EnumC1438c.f5067n, cursorRawQuery.getString(1));
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                cursorRawQuery.close();
                                sQLiteDatabaseM3205a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                                sQLiteDatabaseM3205a.setTransactionSuccessful();
                                sQLiteDatabaseM3205a.endTransaction();
                            } catch (Throwable th2) {
                                sQLiteDatabaseM3205a.endTransaction();
                                throw th2;
                            }
                        }
                        c1641i2.m3206c(new C1638f(c1520j2.f5303g.m2648h() + j6, c1385i));
                        return null;
                    }
                });
                this.f5300d.m2743a(c1385i, i4 + 1, true);
                return;
            }
            c1520j = this;
            c1385i2 = c1385i;
            jMax = j4;
            c1641i.m3209f(new C1518h(c1520j, 0, iterable));
            if (i12 == 1) {
                jMax = Math.max(jMax, c1411a2.f5012b);
                if (bArr != null) {
                    c1641i.m3209f(new C0090P(8, c1520j));
                }
            } else if (i12 == 4) {
                HashMap map2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str7 = ((C1634b) it2.next()).f5492c.f4959a;
                    if (map2.containsKey(str7)) {
                        map2.put(str7, Integer.valueOf(((Integer) map2.get(str7)).intValue() + 1));
                    } else {
                        map2.put(str7, 1);
                    }
                }
                c1641i.m3209f(new C1518h(c1520j, 1, map2));
            }
            bArr2 = bArr;
        }
    }
}
