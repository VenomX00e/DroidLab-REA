package p069O2;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.C2272d;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p008B2.C0039g;
import p068O1.C1134M;
import p074P2.C1234c;
import p074P2.C1237f;
import p074P2.C1239h;
import p074P2.InterfaceC1233b;
import p078Q2.C1267a;
import p079R.C1305w;
import p090T2.C1397d;
import p096V2.C1422a;
import p096V2.InterfaceC1423b;
import p100W2.InterfaceC1443a;
import p106Y2.C1488c;
import p106Y2.C1496k;
import p142g3.AbstractC2133a;

/* JADX INFO: renamed from: O2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1169f {

    /* JADX INFO: renamed from: a */
    public AbstractActivityC1166c f4348a;

    /* JADX INFO: renamed from: b */
    public C1234c f4349b;

    /* JADX INFO: renamed from: c */
    public C1176m f4350c;

    /* JADX INFO: renamed from: d */
    public C2272d f4351d;

    /* JADX INFO: renamed from: e */
    public C1305w f4352e;

    /* JADX INFO: renamed from: f */
    public boolean f4353f;

    /* JADX INFO: renamed from: h */
    public boolean f4355h;

    /* JADX INFO: renamed from: i */
    public Integer f4356i;

    /* JADX INFO: renamed from: j */
    public final C1167d f4357j = new C1167d(0, this);

    /* JADX INFO: renamed from: g */
    public boolean f4354g = false;

    public C1169f(AbstractActivityC1166c abstractActivityC1166c) {
        this.f4348a = abstractActivityC1166c;
    }

    /* JADX INFO: renamed from: a */
    public final void m2106a(C1237f c1237f) {
        String strM2095b = this.f4348a.m2095b();
        if (strM2095b == null || strM2095b.isEmpty()) {
            strM2095b = (String) ((C1397d) C0039g.m82H().f98j).f5000d.f4992c;
        }
        C1267a c1267a = new C1267a(strM2095b, this.f4348a.m2097d());
        String strM2098e = this.f4348a.m2098e();
        if (strM2098e == null) {
            AbstractActivityC1166c abstractActivityC1166c = this.f4348a;
            abstractActivityC1166c.getClass();
            strM2098e = m2109d(abstractActivityC1166c.getIntent());
            if (strM2098e == null) {
                strM2098e = "/";
            }
        }
        c1237f.f4543b = c1267a;
        c1237f.f4544c = strM2098e;
        c1237f.f4545d = (List) this.f4348a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    /* JADX INFO: renamed from: b */
    public final void m2107b() {
        if (this.f4348a.m2101h()) {
            throw new AssertionError("The internal FlutterEngine created by " + this.f4348a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        AbstractActivityC1166c abstractActivityC1166c = this.f4348a;
        abstractActivityC1166c.getClass();
        Log.w("FlutterActivity", "FlutterActivity " + abstractActivityC1166c + " connection to the engine " + abstractActivityC1166c.f4343j.f4349b + " evicted by another attaching activity");
        C1169f c1169f = abstractActivityC1166c.f4343j;
        if (c1169f != null) {
            c1169f.m2110e();
            abstractActivityC1166c.f4343j.m2111f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2108c() {
        if (this.f4348a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m2109d(Intent intent) {
        boolean z4;
        Uri data;
        AbstractActivityC1166c abstractActivityC1166c = this.f4348a;
        abstractActivityC1166c.getClass();
        try {
            Bundle bundleM2099f = abstractActivityC1166c.m2099f();
            z4 = (bundleM2099f == null || !bundleM2099f.containsKey("flutter_deeplinking_enabled")) ? true : bundleM2099f.getBoolean("flutter_deeplinking_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            z4 = false;
        }
        if (!z4 || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    /* JADX INFO: renamed from: e */
    public final void m2110e() {
        m2108c();
        C1176m c1176m = this.f4350c;
        if (c1176m != null) {
            c1176m.m2120a();
            C1176m c1176m2 = this.f4350c;
            c1176m2.f4391n.remove(this.f4357j);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2111f() {
        if (this.f4355h) {
            m2108c();
            this.f4348a.getClass();
            this.f4348a.getClass();
            AbstractActivityC1166c abstractActivityC1166c = this.f4348a;
            abstractActivityC1166c.getClass();
            if (abstractActivityC1166c.isChangingConfigurations()) {
                C1134M c1134m = this.f4349b.f4513d;
                if (c1134m.m2047f()) {
                    AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                    try {
                        c1134m.f4195a = true;
                        Iterator it = ((HashMap) c1134m.f4199e).values().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1443a) it.next()).onDetachedFromActivityForConfigChanges();
                        }
                        c1134m.m2045d();
                        Trace.endSection();
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
                }
            } else {
                this.f4349b.f4513d.m2044c();
            }
            C2272d c2272d = this.f4351d;
            if (c2272d != null) {
                c2272d.f7804b.f201k = null;
                this.f4351d = null;
            }
            C1305w c1305w = this.f4352e;
            if (c1305w != null) {
                ((C1496k) c1305w.f4743c).f5212j = null;
                c1305w.f4742b = null;
                this.f4352e = null;
            }
            this.f4348a.getClass();
            C1234c c1234c = this.f4349b;
            if (c1234c != null) {
                C1488c c1488c = c1234c.f4516g;
                c1488c.m2650a(1, c1488c.f5177c);
            }
            if (this.f4348a.m2101h()) {
                C1234c c1234c2 = this.f4349b;
                FlutterJNI flutterJNI = c1234c2.f4510a;
                Iterator it2 = c1234c2.f4531v.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1233b) it2.next()).mo2232a();
                }
                C1134M c1134m2 = c1234c2.f4513d;
                c1134m2.m2046e();
                HashMap map = (HashMap) c1134m2.f4196b;
                for (Class cls : new HashSet(map.keySet())) {
                    InterfaceC1423b interfaceC1423b = (InterfaceC1423b) map.get(cls);
                    if (interfaceC1423b != null) {
                        AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                        try {
                            if (interfaceC1423b instanceof InterfaceC1443a) {
                                if (c1134m2.m2047f()) {
                                    ((InterfaceC1443a) interfaceC1423b).onDetachedFromActivity();
                                }
                                ((HashMap) c1134m2.f4199e).remove(cls);
                            }
                            interfaceC1423b.onDetachedFromEngine((C1422a) c1134m2.f4198d);
                            map.remove(cls);
                            Trace.endSection();
                        } catch (Throwable th3) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
                map.clear();
                C2277i c2277i = c1234c2.f4528s;
                SparseArray sparseArray = c2277i.f7834s;
                while (sparseArray.size() > 0) {
                    c2277i.f7823C.mo2684r(sparseArray.keyAt(0));
                }
                C2276h c2276h = c1234c2.f4529t;
                SparseArray sparseArray2 = c2276h.f7814o;
                while (sparseArray2.size() > 0) {
                    c2276h.f7820u.mo2684r(sparseArray2.keyAt(0));
                }
                c1234c2.f4512c.f4605i.setPlatformMessageHandler(null);
                flutterJNI.removeEngineLifecycleListener(c1234c2.f4533x);
                flutterJNI.setDeferredComponentManager(null);
                flutterJNI.detachFromNativeAndReleaseResources();
                C0039g.m82H().getClass();
                C1234c.f4509z.remove(Long.valueOf(c1234c2.f4532w));
                if (this.f4348a.m2096c() != null) {
                    if (C1239h.f4550c == null) {
                        C1239h.f4550c = new C1239h(1);
                    }
                    C1239h c1239h = C1239h.f4550c;
                    c1239h.f4551a.remove(this.f4348a.m2096c());
                }
                this.f4349b = null;
            }
            this.f4355h = false;
        }
    }
}
