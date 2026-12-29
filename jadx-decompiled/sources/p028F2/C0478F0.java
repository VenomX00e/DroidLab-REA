package p028F2;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
import p024E3.AbstractC0431a;
import p029F3.InterfaceC0620v;
import p043I3.C0870Q;
import p152i3.C2239f;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p167m.C2528a;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.F0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0478F0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Context f2237m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0478F0(Context context, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2237m = context;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0478F0 c0478f0 = (C0478F0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0478f0.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0478F0(this.f2237m, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C2239f c2239f;
        LocationManager locationManager;
        AbstractC3457a.m6026U(obj);
        C0870Q c0870q = C0480G0.f2243a;
        Context context = this.f2237m;
        AbstractC3284h.m5895b(context);
        if (context.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0 || (locationManager = (LocationManager) context.getSystemService(LocationManager.class)) == null) {
            c2239f = null;
            break;
        }
        Iterator it = AbstractC2348k.m4531m0(new String[]{"network", "gps", "passive"}).iterator();
        while (true) {
            if (!it.hasNext()) {
                c2239f = null;
                break;
            }
            try {
                Location lastKnownLocation = locationManager.getLastKnownLocation((String) it.next());
                if (lastKnownLocation != null) {
                    c2239f = new C2239f(Double.valueOf(lastKnownLocation.getLatitude()), Double.valueOf(lastKnownLocation.getLongitude()));
                    break;
                }
                continue;
            } catch (Exception unused) {
            }
        }
        if (c2239f != null) {
            try {
                URLConnection uRLConnectionOpenConnection = new URL("https://api.open-meteo.com/v1/forecast?latitude=" + c2239f.f7683i + "&longitude=" + c2239f.f7684j + "&current=temperature_2m,weather_code,wind_speed_10m").openConnection();
                AbstractC3284h.m5896c(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setConnectTimeout(8000);
                httpsURLConnection.setReadTimeout(8000);
                InputStream inputStream = httpsURLConnection.getInputStream();
                AbstractC3284h.m5897d(inputStream, "getInputStream(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC0431a.f2122a), 8192);
                try {
                    StringWriter stringWriter = new StringWriter();
                    char[] cArr = new char[8192];
                    for (int i4 = bufferedReader.read(cArr); i4 >= 0; i4 = bufferedReader.read(cArr)) {
                        stringWriter.write(cArr, 0, i4);
                    }
                    String string = stringWriter.toString();
                    AbstractC3284h.m5897d(string, "toString(...)");
                    bufferedReader.close();
                    JSONObject jSONObject = new JSONObject(string).getJSONObject("current");
                    C0870Q c0870q2 = C0480G0.f2243a;
                    C2239f c2239fM1069a = C0480G0.m1069a(jSONObject.getInt("weather_code"));
                    String str = (String) c2239fM1069a.f7683i;
                    String str2 = (String) c2239fM1069a.f7684j;
                    C0870Q c0870q3 = C0480G0.f2243a;
                    C0482H0 c0482h0 = new C0482H0(AbstractC3457a.m6020O(jSONObject.getDouble("temperature_2m")), AbstractC3457a.m6020O(jSONObject.getDouble("wind_speed_10m")), str, str2);
                    c0870q3.getClass();
                    c0870q3.m1671g(null, c0482h0);
                    C0480G0.f2245c = System.currentTimeMillis();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C2528a.m4937f(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Exception unused2) {
            }
        }
        return C2246m.f7694a;
    }
}
