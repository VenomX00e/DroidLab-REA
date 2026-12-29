package p109Z1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import p089T1.C1385i;
import p099W1.EnumC1438c;
import p114a2.C1638f;
import p114a2.C1641i;
import p114a2.InterfaceC1636d;
import p114a2.InterfaceC1639g;
import p120b2.InterfaceC1843b;

/* JADX INFO: renamed from: Z1.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1519i implements InterfaceC1843b, InterfaceC1639g {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f5294i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f5295j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5296k;

    public /* synthetic */ C1519i(long j4, Object obj, Object obj2) {
        this.f5295j = obj;
        this.f5296k = obj2;
        this.f5294i = j4;
    }

    @Override // p120b2.InterfaceC1843b
    /* JADX INFO: renamed from: a */
    public Object mo172a() {
        C1520j c1520j = (C1520j) this.f5295j;
        C1385i c1385i = (C1385i) this.f5296k;
        InterfaceC1636d interfaceC1636d = c1520j.f5299c;
        long jM2648h = c1520j.f5303g.m2648h() + this.f5294i;
        C1641i c1641i = (C1641i) interfaceC1636d;
        c1641i.getClass();
        c1641i.m3206c(new C1638f(jM2648h, c1385i));
        return null;
    }

    @Override // p114a2.InterfaceC1639g
    public Object apply(Object obj) {
        String str = (String) this.f5295j;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i4 = ((EnumC1438c) this.f5296k).f5071i;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i4)});
        try {
            boolean z4 = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j4 = this.f5294i;
            if (z4) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j4 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i4)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i4));
            contentValues.put("events_dropped_count", Long.valueOf(j4));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }
}
