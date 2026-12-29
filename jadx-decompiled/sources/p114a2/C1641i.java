package p114a2;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import p077Q1.C1265b;
import p089T1.C1385i;
import p099W1.EnumC1438c;
import p105Y1.C1482a;
import p105Y1.C1485d;
import p109Z1.C1519i;
import p120b2.C1842a;
import p120b2.InterfaceC1843b;
import p120b2.InterfaceC1844c;
import p129d2.AbstractC2017a;
import p147h3.InterfaceC2156a;

/* JADX INFO: renamed from: a2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1641i implements InterfaceC1636d, InterfaceC1844c, InterfaceC1635c {

    /* JADX INFO: renamed from: n */
    public static final C1265b f5500n = new C1265b("proto");

    /* JADX INFO: renamed from: i */
    public final C1643k f5501i;

    /* JADX INFO: renamed from: j */
    public final C1485d f5502j;

    /* JADX INFO: renamed from: k */
    public final C1485d f5503k;

    /* JADX INFO: renamed from: l */
    public final C1633a f5504l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2156a f5505m;

    public C1641i(C1485d c1485d, C1485d c1485d2, C1633a c1633a, C1643k c1643k, InterfaceC2156a interfaceC2156a) {
        this.f5501i = c1643k;
        this.f5502j = c1485d;
        this.f5503k = c1485d2;
        this.f5504l = c1633a;
        this.f5505m = interfaceC2156a;
    }

    /* JADX INFO: renamed from: b */
    public static Long m3202b(SQLiteDatabase sQLiteDatabase, C1385i c1385i) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c1385i.f4965a, String.valueOf(AbstractC2017a.m4261a(c1385i.f4967c))));
        byte[] bArr = c1385i.f4966b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m3203g(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C1634b) it.next()).f5490a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public static Object m3204h(Cursor cursor, InterfaceC1639g interfaceC1639g) {
        try {
            return interfaceC1639g.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase m3205a() {
        C1643k c1643k = this.f5501i;
        Objects.requireNonNull(c1643k);
        C1485d c1485d = this.f5503k;
        long jM2648h = c1485d.m2648h();
        while (true) {
            try {
                return c1643k.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (c1485d.m2648h() >= ((long) this.f5504l.f5487c) + jM2648h) {
                    throw new C1842a("Timed out while trying to open db.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m3206c(InterfaceC1639g interfaceC1639g) {
        SQLiteDatabase sQLiteDatabaseM3205a = m3205a();
        sQLiteDatabaseM3205a.beginTransaction();
        try {
            Object objApply = interfaceC1639g.apply(sQLiteDatabaseM3205a);
            sQLiteDatabaseM3205a.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM3205a.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5501i.close();
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m3207d(SQLiteDatabase sQLiteDatabase, C1385i c1385i, int i4) {
        ArrayList arrayList = new ArrayList();
        Long lM3202b = m3202b(sQLiteDatabase, c1385i);
        if (lM3202b == null) {
            return arrayList;
        }
        m3204h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lM3202b.toString()}, null, null, null, String.valueOf(i4)), new C1482a(this, (Object) arrayList, c1385i, 1));
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final void m3208e(long j4, EnumC1438c enumC1438c, String str) {
        m3206c(new C1519i(j4, str, enumC1438c));
    }

    /* JADX INFO: renamed from: f */
    public final Object m3209f(InterfaceC1843b interfaceC1843b) {
        SQLiteDatabase sQLiteDatabaseM3205a = m3205a();
        C1485d c1485d = this.f5503k;
        long jM2648h = c1485d.m2648h();
        while (true) {
            try {
                sQLiteDatabaseM3205a.beginTransaction();
                try {
                    Object objMo172a = interfaceC1843b.mo172a();
                    sQLiteDatabaseM3205a.setTransactionSuccessful();
                    return objMo172a;
                } finally {
                    sQLiteDatabaseM3205a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (c1485d.m2648h() >= ((long) this.f5504l.f5487c) + jM2648h) {
                    throw new C1842a("Timed out while trying to acquire the lock.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
