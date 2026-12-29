package p114a2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import p077Q1.EnumC1266c;
import p089T1.C1385i;
import p099W1.EnumC1438c;
import p129d2.AbstractC2017a;

/* JADX INFO: renamed from: a2.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1638f implements InterfaceC1639g {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5495i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f5496j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5497k;

    public /* synthetic */ C1638f(long j4, C1385i c1385i) {
        this.f5496j = j4;
        this.f5497k = c1385i;
    }

    @Override // p114a2.InterfaceC1639g
    public final Object apply(Object obj) {
        switch (this.f5495i) {
            case 0:
                C1641i c1641i = (C1641i) this.f5497k;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                c1641i.getClass();
                String[] strArr = {String.valueOf(this.f5496j)};
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        c1641i.m3208e(cursorRawQuery.getInt(0), EnumC1438c.f5064k, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
            default:
                C1385i c1385i = (C1385i) this.f5497k;
                SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(this.f5496j));
                String str = c1385i.f4965a;
                EnumC1266c enumC1266c = c1385i.f4967c;
                if (sQLiteDatabase2.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC2017a.m4261a(enumC1266c))}) < 1) {
                    contentValues.put("backend_name", c1385i.f4965a);
                    contentValues.put("priority", Integer.valueOf(AbstractC2017a.m4261a(enumC1266c)));
                    sQLiteDatabase2.insert("transport_contexts", null, contentValues);
                }
                return null;
        }
    }

    public /* synthetic */ C1638f(C1641i c1641i, long j4) {
        this.f5497k = c1641i;
        this.f5496j = j4;
    }
}
