package p074P2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import java.util.HashMap;
import java.util.HashSet;
import p003A2.C0020c;
import p008B2.C0039g;
import p011C0.C0072s;
import p019D3.AbstractC0388i;
import p068O1.C1134M;
import p078Q2.C1268b;
import p080R0.AbstractC1312d;
import p090T2.C1397d;
import p105Y1.C1485d;
import p106Y2.C1486a;
import p106Y2.C1487b;
import p106Y2.C1488c;
import p106Y2.C1496k;
import p106Y2.C1498m;
import p106Y2.C1500o;
import p110Z2.C1522a;
import p115a3.C1644a;
import p125c3.C1855a;
import p142g3.InterfaceC2134b;

/* JADX INFO: renamed from: P2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1234c implements InterfaceC2134b {

    /* JADX INFO: renamed from: y */
    public static long f4508y = 1;

    /* JADX INFO: renamed from: z */
    public static final HashMap f4509z = new HashMap();

    /* JADX INFO: renamed from: a */
    public final FlutterJNI f4510a;

    /* JADX INFO: renamed from: b */
    public final C2255h f4511b;

    /* JADX INFO: renamed from: c */
    public final C1268b f4512c;

    /* JADX INFO: renamed from: d */
    public final C1134M f4513d;

    /* JADX INFO: renamed from: e */
    public final C1644a f4514e;

    /* JADX INFO: renamed from: f */
    public final C0039g f4515f;

    /* JADX INFO: renamed from: g */
    public final C1488c f4516g;

    /* JADX INFO: renamed from: h */
    public final C0020c f4517h;

    /* JADX INFO: renamed from: i */
    public final C1486a f4518i;

    /* JADX INFO: renamed from: j */
    public final C1486a f4519j;

    /* JADX INFO: renamed from: k */
    public final C1498m f4520k;

    /* JADX INFO: renamed from: l */
    public final C0072s f4521l;

    /* JADX INFO: renamed from: m */
    public final C1496k f4522m;

    /* JADX INFO: renamed from: n */
    public final C1496k f4523n;

    /* JADX INFO: renamed from: o */
    public final C1500o f4524o;

    /* JADX INFO: renamed from: p */
    public final C1496k f4525p;

    /* JADX INFO: renamed from: q */
    public final C1487b f4526q;

    /* JADX INFO: renamed from: r */
    public final C0072s f4527r;

    /* JADX INFO: renamed from: s */
    public final C2277i f4528s;

    /* JADX INFO: renamed from: t */
    public final C2276h f4529t;

    /* JADX INFO: renamed from: u */
    public final C1522a f4530u;

    /* JADX INFO: renamed from: w */
    public final long f4532w;

    /* JADX INFO: renamed from: v */
    public final HashSet f4531v = new HashSet();

    /* JADX INFO: renamed from: x */
    public final C1232a f4533x = new C1232a(this);

    public C1234c(Context context, FlutterJNI flutterJNI, C2277i c2277i, boolean z4, boolean z5) throws Exception {
        AssetManager assets;
        long j4 = f4508y;
        f4508y = 1 + j4;
        this.f4532w = j4;
        f4509z.put(Long.valueOf(j4), this);
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        C0039g c0039gM82H = C0039g.m82H();
        if (flutterJNI == null) {
            Object obj = c0039gM82H.f99k;
            flutterJNI = new FlutterJNI();
        }
        this.f4510a = flutterJNI;
        C1268b c1268b = new C1268b(flutterJNI, assets, this.f4532w);
        this.f4512c = c1268b;
        flutterJNI.setPlatformMessageHandler(c1268b.f4608l);
        C0039g.m82H().getClass();
        this.f4515f = new C0039g(c1268b, flutterJNI);
        new C1485d(c1268b);
        this.f4516g = new C1488c(c1268b);
        C0072s c0072s = new C0072s(c1268b, 24);
        this.f4517h = new C0020c(c1268b, 25);
        this.f4518i = new C1486a(c1268b, 1);
        this.f4519j = new C1486a(c1268b, 0);
        this.f4521l = new C0072s(c1268b, 25);
        C0072s c0072s2 = new C0072s(c1268b, context.getPackageManager());
        this.f4520k = new C1498m(c1268b, z5);
        this.f4522m = new C1496k(c1268b, 4);
        this.f4523n = new C1496k(c1268b, 6);
        C1500o c1500o = new C1500o(c1268b);
        this.f4524o = c1500o;
        this.f4525p = new C1496k(c1268b, 8);
        this.f4526q = new C1487b(c1268b);
        this.f4527r = new C0072s(c1268b, 28);
        C1644a c1644a = new C1644a(context, c0072s);
        this.f4514e = c1644a;
        C1397d c1397d = (C1397d) c0039gM82H.f98j;
        if (!flutterJNI.isAttached()) {
            c1397d.m2470c(context.getApplicationContext());
            c1397d.m2469a(context, null);
        }
        C2276h c2276h = new C2276h();
        c2276h.f7808i = c2277i.f7824i;
        c2276h.f7811l = flutterJNI;
        c2277i.f7827l = flutterJNI;
        flutterJNI.addEngineLifecycleListener(this.f4533x);
        flutterJNI.setPlatformViewsController(c2277i);
        flutterJNI.setPlatformViewsController2(c2276h);
        flutterJNI.setLocalizationPlugin(c1644a);
        c0039gM82H.getClass();
        flutterJNI.setDeferredComponentManager(null);
        flutterJNI.setSettingsChannel(c1500o);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f4511b = new C2255h(flutterJNI);
        this.f4528s = c2277i;
        this.f4529t = c2276h;
        C1522a c1522a = new C1522a(7, false);
        c1522a.f5312j = c2277i;
        c1522a.f5313k = c2276h;
        this.f4530u = c1522a;
        C1134M c1134m = new C1134M(context.getApplicationContext(), this);
        this.f4513d = c1134m;
        c1644a.m3212b(context.getResources().getConfiguration());
        if (z4 && c1397d.f5000d.f4990a) {
            AbstractC1312d.m2363I(this);
        }
        AbstractC0388i.m945q(context, this);
        c1134m.m2042a(new C1855a(c0072s2));
    }
}
