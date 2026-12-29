package p013C2;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.C0020c;
import p003A2.C0022e;
import p003A2.C0023f;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p011C0.C0072s;
import p018D2.C0344r;
import p023E2.C0417j;
import p033G2.C0641j;
import p068O1.C1144h;
import p068O1.C1154r;
import p079R.AbstractC1298p;
import p081R1.C1314b;
import p081R1.C1315c;
import p085S1.C1334i;
import p085S1.C1338m;
import p089T1.C1385i;
import p099W1.C1436a;
import p105Y1.C1482a;
import p109Z1.C1520j;
import p109Z1.C1521k;
import p110Z2.InterfaceC1525d;
import p110Z2.InterfaceC1534m;
import p114a2.C1638f;
import p114a2.C1641i;
import p114a2.InterfaceC1635c;
import p114a2.InterfaceC1636d;
import p120b2.InterfaceC1843b;
import p129d2.AbstractC2017a;
import p133e3.C2046F;
import p133e3.C2052L;
import p133e3.C2053M;
import p133e3.C2054N;
import p133e3.C2057c;
import p133e3.C2060f;
import p133e3.C2061g;
import p133e3.C2067m;
import p133e3.C2070p;
import p133e3.EnumC2041A;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p225y2.C3451b;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.P */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0090P implements InterfaceC1525d, InterfaceC1843b {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f261i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f262j;

    public /* synthetic */ C0090P(int i4, Object obj) {
        this.f261i = i4;
        this.f262j = obj;
    }

    @Override // p120b2.InterfaceC1843b
    /* JADX INFO: renamed from: a */
    public Object mo172a() {
        int i4 = this.f261i;
        int i5 = 3;
        Object obj = this.f262j;
        switch (i4) {
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C1641i c1641i = (C1641i) ((InterfaceC1635c) obj);
                c1641i.getClass();
                int i6 = C1436a.f5057e;
                C0417j c0417j = new C0417j();
                c0417j.f2043i = null;
                c0417j.f2044j = new ArrayList();
                c0417j.f2045k = null;
                c0417j.f2046l = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseM3205a = c1641i.m3205a();
                sQLiteDatabaseM3205a.beginTransaction();
                try {
                    C1436a c1436a = (C1436a) C1641i.m3204h(sQLiteDatabaseM3205a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new C1482a(c1641i, map, c0417j, i5));
                    sQLiteDatabaseM3205a.setTransactionSuccessful();
                    return c1436a;
                } finally {
                    sQLiteDatabaseM3205a.endTransaction();
                }
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C1641i c1641i2 = (C1641i) ((InterfaceC1636d) obj);
                Integer num = (Integer) c1641i2.m3206c(new C1638f(c1641i2, c1641i2.f5502j.m2648h() - c1641i2.f5504l.f5488d));
                num.getClass();
                return num;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C1641i c1641i3 = (C1641i) ((C1520j) obj).f5305i;
                SQLiteDatabase sQLiteDatabaseM3205a2 = c1641i3.m3205a();
                sQLiteDatabaseM3205a2.beginTransaction();
                try {
                    sQLiteDatabaseM3205a2.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseM3205a2.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c1641i3.f5502j.m2648h()).execute();
                    sQLiteDatabaseM3205a2.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseM3205a2.endTransaction();
                }
            default:
                C1521k c1521k = (C1521k) obj;
                SQLiteDatabase sQLiteDatabaseM3205a3 = ((C1641i) c1521k.f5307b).m3205a();
                sQLiteDatabaseM3205a3.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseM3205a3.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            C0039g c0039gM2454a = C1385i.m2454a();
                            c0039gM2454a.m97P(cursorRawQuery.getString(1));
                            c0039gM2454a.f100l = AbstractC2017a.m4262b(cursorRawQuery.getInt(2));
                            String string = cursorRawQuery.getString(3);
                            c0039gM2454a.f99k = string == null ? null : Base64.decode(string, 0);
                            arrayList.add(c0039gM2454a.m122v());
                            break;
                        }
                        cursorRawQuery.close();
                        sQLiteDatabaseM3205a3.setTransactionSuccessful();
                        sQLiteDatabaseM3205a3.endTransaction();
                        int size = arrayList.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj2 = arrayList.get(i7);
                            i7++;
                            c1521k.f5308c.m2743a((C1385i) obj2, 1, false);
                        }
                        return null;
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseM3205a3.endTransaction();
                    throw th2;
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public C1314b m173b(C0039g c0039g) throws IOException {
        C1315c c1315c = (C1315c) this.f262j;
        URL url = (URL) c0039g.f98j;
        String strConcat = "TRuntime.".concat("CctTransportBackend");
        if (Log.isLoggable(strConcat, 4)) {
            Log.i(strConcat, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c1315c.f4777g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.8 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) c0039g.f100l;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    C0020c c0020c = c1315c.f4771a;
                    C1334i c1334i = (C1334i) c0039g.f99k;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    C0022e c0022e = (C0022e) c0020c.f43j;
                    C0023f c0023f = new C0023f(bufferedWriter, c0022e.f49a, c0022e.f50b, c0022e.f51c, c0022e.f52d);
                    c0023f.m34e(c1334i);
                    c0023f.m36g();
                    c0023f.f54b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strConcat2 = "TRuntime.".concat("CctTransportBackend");
                    if (Log.isLoggable(strConcat2, 4)) {
                        Log.i(strConcat2, String.format("Status Code: %d", numValueOf));
                    }
                    AbstractC3457a.m6065v("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    AbstractC3457a.m6065v("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C1314b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new C1314b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            C1314b c1314b = new C1314b(responseCode, null, C1338m.m2409a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f4856a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c1314b;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (ConnectException e2) {
            e = e2;
            AbstractC3457a.m6067y("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C1314b(500, null, 0L);
        } catch (UnknownHostException e4) {
            e = e4;
            AbstractC3457a.m6067y("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C1314b(500, null, 0L);
        } catch (IOException e5) {
            e = e5;
            AbstractC3457a.m6067y("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C1314b(400, null, 0L);
        } catch (C3451b e6) {
            e = e6;
            AbstractC3457a.m6067y("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C1314b(400, null, 0L);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: c */
    public void m174c() {
        InterfaceC3206e interfaceC3206e = (InterfaceC3206e) this.f262j;
        synchronized (AbstractC1298p.f4705b) {
            ?? r4 = AbstractC1298p.f4710g;
            AbstractC3284h.m5898e(r4, "<this>");
            ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(r4));
            boolean z4 = false;
            for (Object obj : r4) {
                boolean z5 = true;
                if (!z4 && AbstractC3284h.m5894a(obj, interfaceC3206e)) {
                    z4 = true;
                    z5 = false;
                }
                if (z5) {
                    arrayList.add(obj);
                }
            }
            AbstractC1298p.f4710g = arrayList;
        }
    }

    @Override // p110Z2.InterfaceC1525d
    /* JADX INFO: renamed from: d */
    public void mo157d(Object obj) {
        C0090P c0090p = (C0090P) this.f262j;
        boolean z4 = false;
        if (obj != null) {
            try {
                z4 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e2) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e2);
            }
        }
        ((C0641j) c0090p.f262j).m1240a(z4);
    }

    /* JADX INFO: renamed from: e */
    public void m175e(C1144h c1144h) {
        C2054N.m4296a(AbstractC2686a.m5202q(c1144h), (C2057c) this.f262j);
    }

    /* JADX INFO: renamed from: f */
    public void m176f(C1144h c1144h) {
        C2057c c2057c = (C2057c) this.f262j;
        AbstractC3284h.m5898e(c1144h, "result");
        C2054N.m4296a(new C2067m(AbstractC2686a.m5202q(c1144h), ""), c2057c);
    }

    /* JADX INFO: renamed from: g */
    public void m177g(C1144h c1144h) {
        C2057c c2057c = (C2057c) this.f262j;
        AbstractC3284h.m5898e(c1144h, "result");
        C2054N.m4296a(new C2070p(AbstractC2686a.m5202q(c1144h), ""), c2057c);
    }

    /* JADX INFO: renamed from: h */
    public void m178h(C1144h c1144h, List list) {
        C2054N.m4296a(new C2046F(AbstractC2686a.m5202q(c1144h), AbstractC2686a.m5203r(list)), (C2057c) this.f262j);
    }

    /* JADX INFO: renamed from: i */
    public void m179i(C0072s c0072s) {
        C2061g c2061g = (C2061g) this.f262j;
        JSONObject jSONObject = (JSONObject) c0072s.f200j;
        String strOptString = jSONObject.optString("originalExternalTransactionId");
        Object obj = null;
        if (strOptString.isEmpty()) {
            strOptString = null;
        }
        String strOptString2 = jSONObject.optString("externalTransactionToken");
        AbstractC3284h.m5897d(strOptString2, "getExternalTransactionToken(...)");
        ArrayList arrayList = (ArrayList) c0072s.f201k;
        AbstractC3284h.m5897d(arrayList, "getProducts(...)");
        ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(arrayList));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            C1154r c1154r = (C1154r) obj2;
            AbstractC3284h.m5898e(c1154r, "product");
            String str = c1154r.f4309a;
            AbstractC3284h.m5897d(str, "getId(...)");
            String str2 = c1154r.f4311c;
            String str3 = c1154r.f4310b;
            AbstractC3284h.m5897d(str3, "getType(...)");
            boolean zEquals = str3.equals("inapp");
            EnumC2041A enumC2041A = EnumC2041A.f7061k;
            if (!zEquals && str3.equals("subs")) {
                enumC2041A = EnumC2041A.f7062l;
            }
            arrayList2.add(new C2053M(str, str2, enumC2041A));
        }
        C2052L c2052l = new C2052L(strOptString, strOptString2, arrayList2);
        C0128o c0128o = new C0128o(9, new C0344r(12));
        c2061g.getClass();
        String strM58t = AbstractC0025a.m58t("dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling", "");
        new C0417j(c2061g.f7138a, strM58t, (InterfaceC1534m) C2061g.f7137b.getValue(), obj).m982n(AbstractC2350m.m4591t(c2052l), new C2060f(c0128o, strM58t, 2));
    }
}
