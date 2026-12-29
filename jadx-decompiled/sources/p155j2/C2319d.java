package p155j2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p110Z2.C1522a;
import p146h2.C2142a;
import p146h2.C2145d;
import p151i2.AbstractC2228f;
import p156j3.AbstractC2360w;
import p160k2.C2414B;
import p160k2.C2422g;
import p160k2.C2423h;
import p160k2.C2424i;
import p170m2.C2538c;
import p176o.C2597f;
import p183p2.AbstractC2686a;
import p197s2.AbstractC3064c;
import p197s2.HandlerC3065d;

/* JADX INFO: renamed from: j2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2319d implements Handler.Callback {

    /* JADX INFO: renamed from: o */
    public static final Status f8060o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: p */
    public static final Status f8061p = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: q */
    public static final Object f8062q = new Object();

    /* JADX INFO: renamed from: r */
    public static C2319d f8063r;

    /* JADX INFO: renamed from: a */
    public long f8064a;

    /* JADX INFO: renamed from: b */
    public boolean f8065b;

    /* JADX INFO: renamed from: c */
    public C2424i f8066c;

    /* JADX INFO: renamed from: d */
    public C2538c f8067d;

    /* JADX INFO: renamed from: e */
    public final Context f8068e;

    /* JADX INFO: renamed from: f */
    public final C2145d f8069f;

    /* JADX INFO: renamed from: g */
    public final C1522a f8070g;

    /* JADX INFO: renamed from: h */
    public final AtomicInteger f8071h;

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f8072i;

    /* JADX INFO: renamed from: j */
    public final ConcurrentHashMap f8073j;

    /* JADX INFO: renamed from: k */
    public final C2597f f8074k;

    /* JADX INFO: renamed from: l */
    public final C2597f f8075l;

    /* JADX INFO: renamed from: m */
    public final HandlerC3065d f8076m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f8077n;

    public C2319d(Context context, Looper looper) {
        C2145d c2145d = C2145d.f7412c;
        this.f8064a = 10000L;
        this.f8065b = false;
        this.f8071h = new AtomicInteger(1);
        this.f8072i = new AtomicInteger(0);
        this.f8073j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f8074k = new C2597f(0);
        this.f8075l = new C2597f(0);
        this.f8077n = true;
        this.f8068e = context;
        HandlerC3065d handlerC3065d = new HandlerC3065d(looper, this);
        Looper.getMainLooper();
        this.f8076m = handlerC3065d;
        this.f8069f = c2145d;
        this.f8070g = new C1522a(14);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC2360w.f8142d == null) {
            AbstractC2360w.f8142d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (AbstractC2360w.f8142d.booleanValue()) {
            this.f8077n = false;
        }
        handlerC3065d.sendMessage(handlerC3065d.obtainMessage(6));
    }

    /* JADX INFO: renamed from: c */
    public static Status m4495c(C2317b c2317b, C2142a c2142a) {
        return new Status(17, "API: " + ((String) c2317b.f8052b.f5313k) + " is not available on this device. Connection failed with: " + String.valueOf(c2142a), c2142a.f7403k, c2142a);
    }

    /* JADX INFO: renamed from: e */
    public static C2319d m4496e(Context context) {
        C2319d c2319d;
        HandlerThread handlerThread;
        synchronized (f8062q) {
            if (f8063r == null) {
                synchronized (C2414B.f8362g) {
                    try {
                        handlerThread = C2414B.f8364i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            C2414B.f8364i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = C2414B.f8364i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = C2145d.f7411b;
                f8063r = new C2319d(applicationContext, looper);
            }
            c2319d = f8063r;
        }
        return c2319d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4497a() {
        if (this.f8065b) {
            return false;
        }
        C2423h c2423h = (C2423h) C2422g.m4761b().f8406a;
        if (c2423h != null && !c2423h.f8408j) {
            return false;
        }
        int i4 = ((SparseIntArray) this.f8070g.f5312j).get(203400000, -1);
        return i4 == -1 || i4 == 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4498b(C2142a c2142a, int i4) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        C2145d c2145d = this.f8069f;
        Context context = this.f8068e;
        c2145d.getClass();
        synchronized (AbstractC2686a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = AbstractC2686a.f9143a;
            if (context2 == null || (bool = AbstractC2686a.f9144b) == null || context2 != applicationContext) {
                AbstractC2686a.f9144b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                AbstractC2686a.f9144b = Boolean.valueOf(zIsInstantApp);
                AbstractC2686a.f9143a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (!zBooleanValue) {
            int i5 = c2142a.f7402j;
            if ((i5 == 0 || c2142a.f7403k == null) ? false : true) {
                activity = c2142a.f7403k;
            } else {
                Intent intentM4332a = c2145d.m4332a(i5, context, null);
                activity = intentM4332a != null ? PendingIntent.getActivity(context, 0, intentM4332a, 201326592) : null;
            }
            if (activity != null) {
                int i6 = c2142a.f7402j;
                int i7 = GoogleApiActivity.f6464j;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i4);
                intent.putExtra("notify_manager", true);
                c2145d.m4330f(context, i6, PendingIntent.getActivity(context, 0, intent, AbstractC3064c.f10514a | 134217728));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final C2326k m4499d(AbstractC2228f abstractC2228f) {
        C2317b c2317b = abstractC2228f.f7675e;
        ConcurrentHashMap concurrentHashMap = this.f8073j;
        C2326k c2326k = (C2326k) concurrentHashMap.get(c2317b);
        if (c2326k == null) {
            c2326k = new C2326k(this, abstractC2228f);
            concurrentHashMap.put(c2317b, c2326k);
        }
        if (c2326k.f8080b.mo3792i()) {
            this.f8075l.add(c2317b);
        }
        c2326k.m4510m();
        return c2326k;
    }

    /* JADX INFO: renamed from: f */
    public final void m4500f(C2142a c2142a, int i4) {
        if (m4498b(c2142a, i4)) {
            return;
        }
        HandlerC3065d handlerC3065d = this.f8076m;
        handlerC3065d.sendMessage(handlerC3065d.obtainMessage(5, i4, 0, c2142a));
    }

    /* JADX WARN: Code duplicated, block: B:172:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:174:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:176:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:178:0x03e0  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v7 j2.k, still in use, count: 2, list:
          (r2v7 j2.k) from 0x039c: IGET (r2v7 j2.k) A[WRAPPED] j2.k.g int
          (r2v7 j2.k) from 0x03a2: PHI (r2 I:??) = (r2v4 j2.k), (r2v7 j2.k) binds: [B:170:0x03a1, B:228:0x03a2] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r13) {
        /*
            Method dump skipped, instruction units count: 1212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p155j2.C2319d.handleMessage(android.os.Message):boolean");
    }
}
