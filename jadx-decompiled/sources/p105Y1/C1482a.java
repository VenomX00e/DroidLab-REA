package p105Y1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p023E2.C0417j;
import p074P2.C1235d;
import p077Q1.C1265b;
import p077Q1.EnumC1266c;
import p089T1.C1384h;
import p089T1.C1385i;
import p089T1.C1389m;
import p099W1.C1436a;
import p099W1.C1437b;
import p099W1.C1439d;
import p099W1.C1440e;
import p099W1.C1441f;
import p099W1.C1442g;
import p099W1.EnumC1438c;
import p114a2.C1633a;
import p114a2.C1634b;
import p114a2.C1641i;
import p114a2.InterfaceC1639g;
import p120b2.InterfaceC1843b;
import p129d2.AbstractC2017a;
import p159k1.C2412i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: Y1.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1482a implements InterfaceC1843b, InterfaceC1639g {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5161i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f5162j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5163k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f5164l;

    public /* synthetic */ C1482a(C1641i c1641i, Object obj, C1385i c1385i, int i4) {
        this.f5161i = i4;
        this.f5163k = c1641i;
        this.f5164l = obj;
        this.f5162j = c1385i;
    }

    @Override // p120b2.InterfaceC1843b
    /* JADX INFO: renamed from: a */
    public Object mo172a() {
        C1483b c1483b = (C1483b) this.f5163k;
        C1385i c1385i = (C1385i) this.f5162j;
        C1384h c1384h = (C1384h) this.f5164l;
        C1641i c1641i = (C1641i) c1483b.f5169d;
        c1641i.getClass();
        EnumC1266c enumC1266c = c1385i.f4967c;
        String str = c1384h.f4959a;
        String str2 = c1385i.f4965a;
        String strConcat = "TRuntime.".concat("SQLiteEventStore");
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, "Storing event with priority=" + enumC1266c + ", name=" + str + " for destination " + str2);
        }
        ((Long) c1641i.m3206c(new C1482a(c1641i, (Object) c1384h, c1385i, 2))).getClass();
        c1483b.f5166a.m2743a(c1385i, 1, false);
        return null;
    }

    @Override // p114a2.InterfaceC1639g
    public Object apply(Object obj) throws Throwable {
        Cursor cursor;
        String str;
        long jInsert;
        EnumC1438c enumC1438c;
        int i4 = this.f5161i;
        String str2 = "bytes";
        int i5 = 6;
        int i6 = 5;
        int i7 = 4;
        int i8 = 3;
        EnumC1438c enumC1438c2 = EnumC1438c.f5065l;
        int i9 = 2;
        Object obj2 = this.f5164l;
        Object obj3 = this.f5162j;
        int i10 = 0;
        C1641i c1641i = (C1641i) this.f5163k;
        switch (i4) {
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                C1385i c1385i = (C1385i) obj3;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j4 = cursor2.getLong(0);
                    boolean z4 = cursor2.getInt(7) != 0;
                    C1235d c1235d = new C1235d();
                    c1235d.f4539f = new HashMap();
                    String string = cursor2.getString(1);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    c1235d.f4534a = string;
                    c1235d.f4537d = Long.valueOf(cursor2.getLong(i9));
                    c1235d.f4538e = Long.valueOf(cursor2.getLong(i8));
                    if (z4) {
                        String string2 = cursor2.getString(4);
                        c1235d.f4536c = new C1389m(string2 == null ? C1641i.f5500n : new C1265b(string2), cursor2.getBlob(5));
                        str = str2;
                    } else {
                        String string3 = cursor2.getString(4);
                        C1265b c1265b = string3 == null ? C1641i.f5500n : new C1265b(string3);
                        Cursor cursorQuery = c1641i.m3205a().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j4)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr = new byte[length];
                            int i11 = 0;
                            int length2 = 0;
                            while (i11 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(i11);
                                String str3 = str2;
                                cursor = cursorQuery;
                                try {
                                    System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                    length2 += bArr2.length;
                                    i11++;
                                    cursorQuery = cursor;
                                    str2 = str3;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            str = str2;
                            cursorQuery.close();
                            c1235d.f4536c = new C1389m(c1265b, bArr);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        c1235d.f4535b = Integer.valueOf(cursor2.getInt(6));
                    }
                    arrayList.add(new C1634b(j4, c1385i, c1235d.m2238c()));
                    str2 = str;
                    i8 = 3;
                    i9 = 2;
                }
                return null;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1384h c1384h = (C1384h) obj2;
                C1389m c1389m = c1384h.f4961c;
                String str4 = c1384h.f4959a;
                C1385i c1385i2 = (C1385i) obj3;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = c1641i.m3205a().compileStatement("PRAGMA page_size").simpleQueryForLong() * c1641i.m3205a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C1633a c1633a = c1641i.f5504l;
                if (jSimpleQueryForLong >= c1633a.f5485a) {
                    c1641i.m3208e(1L, enumC1438c2, str4);
                    return -1L;
                }
                Long lM3202b = C1641i.m3202b(sQLiteDatabase, c1385i2);
                if (lM3202b != null) {
                    jInsert = lM3202b.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c1385i2.f4965a);
                    contentValues.put("priority", Integer.valueOf(AbstractC2017a.m4261a(c1385i2.f4967c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = c1385i2.f4966b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i12 = c1633a.f5489e;
                byte[] bArr4 = c1389m.f4976b;
                boolean z5 = bArr4.length <= i12;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str4);
                contentValues2.put("timestamp_ms", Long.valueOf(c1384h.f4962d));
                contentValues2.put("uptime_ms", Long.valueOf(c1384h.f4963e));
                contentValues2.put("payload_encoding", c1389m.f4975a.f4597a);
                contentValues2.put("code", c1384h.f4960b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z5));
                contentValues2.put("payload", z5 ? bArr4 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z5) {
                    int iCeil = (int) Math.ceil(((double) bArr4.length) / ((double) i12));
                    for (int i13 = 1; i13 <= iCeil; i13++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, (i13 - 1) * i12, Math.min(i13 * i12, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i13));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(c1384h.f4964f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                HashMap map = (HashMap) obj3;
                C0417j c0417j = (C0417j) obj2;
                Cursor cursor3 = (Cursor) obj;
                c1641i.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i10);
                    int i14 = cursor3.getInt(1);
                    EnumC1438c enumC1438c3 = EnumC1438c.f5063j;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            enumC1438c3 = EnumC1438c.f5064k;
                        } else if (i14 == 2) {
                            enumC1438c = enumC1438c2;
                        } else if (i14 == 3) {
                            enumC1438c3 = EnumC1438c.f5066m;
                        } else if (i14 == i7) {
                            enumC1438c3 = EnumC1438c.f5067n;
                        } else if (i14 == i6) {
                            enumC1438c3 = EnumC1438c.f5068o;
                        } else if (i14 == i5) {
                            enumC1438c3 = EnumC1438c.f5069p;
                        } else {
                            AbstractC3457a.m6065v("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i14));
                        }
                        enumC1438c = enumC1438c3;
                    } else {
                        enumC1438c = enumC1438c3;
                    }
                    long j5 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new C1439d(j5, enumC1438c));
                    i10 = 0;
                    i5 = 6;
                    i6 = 5;
                    i7 = 4;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i15 = C1440e.f5074c;
                    new ArrayList();
                    ((ArrayList) c0417j.f2044j).add(new C1440e((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jM2648h = c1641i.f5502j.m2648h();
                SQLiteDatabase sQLiteDatabaseM3205a = c1641i.m3205a();
                sQLiteDatabaseM3205a.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseM3205a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        C1442g c1442g = new C1442g(cursorRawQuery.getLong(0), jM2648h);
                        cursorRawQuery.close();
                        sQLiteDatabaseM3205a.setTransactionSuccessful();
                        sQLiteDatabaseM3205a.endTransaction();
                        c0417j.f2043i = c1442g;
                        c0417j.f2045k = new C1437b(new C1441f(c1641i.m3205a().compileStatement("PRAGMA page_size").simpleQueryForLong() * c1641i.m3205a().compileStatement("PRAGMA page_count").simpleQueryForLong(), C1633a.f5484f.f5485a));
                        c0417j.f2046l = (String) c1641i.f5505m.get();
                        return new C1436a((C1442g) c0417j.f2043i, Collections.unmodifiableList((ArrayList) c0417j.f2044j), (C1437b) c0417j.f2045k, (String) c0417j.f2046l);
                    } catch (Throwable th3) {
                        cursorRawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    sQLiteDatabaseM3205a.endTransaction();
                    throw th4;
                }
        }
    }

    public /* synthetic */ C1482a(Object obj, Object obj2, Object obj3, int i4) {
        this.f5161i = i4;
        this.f5163k = obj;
        this.f5162j = obj2;
        this.f5164l = obj3;
    }
}
