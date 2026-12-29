package p081R1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import p003A2.C0020c;
import p003A2.C0022e;
import p005B.AbstractC0025a;
import p074P2.C1235d;
import p085S1.AbstractC1326a;
import p085S1.AbstractC1340o;
import p085S1.AbstractC1342q;
import p085S1.AbstractC1343r;
import p085S1.AbstractC1344s;
import p085S1.AbstractC1347v;
import p085S1.C1327b;
import p085S1.C1328c;
import p085S1.C1329d;
import p085S1.C1330e;
import p085S1.C1331f;
import p085S1.C1332g;
import p085S1.C1333h;
import p085S1.C1334i;
import p085S1.C1335j;
import p085S1.C1336k;
import p085S1.C1337l;
import p085S1.C1339n;
import p085S1.EnumC1345t;
import p085S1.EnumC1346u;
import p089T1.C1384h;
import p093U1.InterfaceC1416f;
import p105Y1.C1485d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: R1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1315c implements InterfaceC1416f {

    /* JADX INFO: renamed from: a */
    public final C0020c f4771a;

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f4772b;

    /* JADX INFO: renamed from: c */
    public final Context f4773c;

    /* JADX INFO: renamed from: d */
    public final URL f4774d;

    /* JADX INFO: renamed from: e */
    public final C1485d f4775e;

    /* JADX INFO: renamed from: f */
    public final C1485d f4776f;

    /* JADX INFO: renamed from: g */
    public final int f4777g;

    public C1315c(Context context, C1485d c1485d, C1485d c1485d2) {
        C0022e c0022e = new C0022e();
        C1328c c1328c = C1328c.f4805a;
        c0022e.m29a(AbstractC1340o.class, c1328c);
        c0022e.m29a(C1334i.class, c1328c);
        C1331f c1331f = C1331f.f4818a;
        c0022e.m29a(AbstractC1344s.class, c1331f);
        c0022e.m29a(C1337l.class, c1331f);
        C1329d c1329d = C1329d.f4807a;
        c0022e.m29a(AbstractC1342q.class, c1329d);
        c0022e.m29a(C1335j.class, c1329d);
        C1327b c1327b = C1327b.f4792a;
        c0022e.m29a(AbstractC1326a.class, c1327b);
        c0022e.m29a(C1333h.class, c1327b);
        C1330e c1330e = C1330e.f4810a;
        c0022e.m29a(AbstractC1343r.class, c1330e);
        c0022e.m29a(C1336k.class, c1330e);
        C1332g c1332g = C1332g.f4826a;
        c0022e.m29a(AbstractC1347v.class, c1332g);
        c0022e.m29a(C1339n.class, c1332g);
        c0022e.f52d = true;
        this.f4771a = new C0020c(0, c0022e);
        this.f4773c = context;
        this.f4772b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f4774d = m2403b(C1313a.f4763c);
        this.f4775e = c1485d2;
        this.f4776f = c1485d;
        this.f4777g = 130000;
    }

    /* JADX INFO: renamed from: b */
    public static URL m2403b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException(AbstractC0025a.m58t("Invalid url: ", str), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00af  */
    /* JADX WARN: Code duplicated, block: B:30:0x010a  */
    /* JADX INFO: renamed from: a */
    public final C1384h m2404a(C1384h c1384h) {
        int type;
        int subtype;
        HashMap map;
        NetworkInfo activeNetworkInfo = this.f4772b.getActiveNetworkInfo();
        C1235d c1235dM2453c = c1384h.m2453c();
        int i4 = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) c1235dM2453c.f4539f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("sdk-version", String.valueOf(i4));
        c1235dM2453c.m2237a("model", Build.MODEL);
        c1235dM2453c.m2237a("hardware", Build.HARDWARE);
        c1235dM2453c.m2237a("device", Build.DEVICE);
        c1235dM2453c.m2237a("product", Build.PRODUCT);
        c1235dM2453c.m2237a("os-uild", Build.ID);
        c1235dM2453c.m2237a("manufacturer", Build.MANUFACTURER);
        c1235dM2453c.m2237a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) c1235dM2453c.f4539f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i5 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = EnumC1346u.f4863i;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) c1235dM2453c.f4539f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = EnumC1345t.f4861i;
                subtype = 100;
            } else if (((EnumC1345t) EnumC1345t.f4861i.get(subtype)) == null) {
            }
            map = (HashMap) c1235dM2453c.f4539f;
            if (map != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            c1235dM2453c.m2237a("country", Locale.getDefault().getCountry());
            c1235dM2453c.m2237a("locale", Locale.getDefault().getLanguage());
            Context context = this.f4773c;
            c1235dM2453c.m2237a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i5 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e2) {
                AbstractC3457a.m6067y("CctTransportBackend", "Unable to find version code for package", e2);
            }
            c1235dM2453c.m2237a("application_build", Integer.toString(i5));
            return c1235dM2453c.m2238c();
        }
        SparseArray sparseArray3 = EnumC1345t.f4861i;
        subtype = 0;
        map = (HashMap) c1235dM2453c.f4539f;
        if (map != null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        c1235dM2453c.m2237a("country", Locale.getDefault().getCountry());
        c1235dM2453c.m2237a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.f4773c;
        c1235dM2453c.m2237a("mcc_mnc", ((TelephonyManager) context2.getSystemService("phone")).getSimOperator());
        i5 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        c1235dM2453c.m2237a("application_build", Integer.toString(i5));
        return c1235dM2453c.m2238c();
    }
}
