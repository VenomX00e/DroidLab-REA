package p068O1;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.C1785y;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p003A2.C0020c;
import p011C0.C0072s;
import p013C2.C0090P;
import p069O2.AbstractActivityC1166c;
import p069O2.C1169f;
import p074P2.C1234c;
import p074P2.C1235d;
import p074P2.C1239h;
import p078Q2.C1268b;
import p096V2.C1422a;
import p096V2.InterfaceC1423b;
import p100W2.InterfaceC1443a;
import p106Y2.C1496k;
import p110Z2.C1522a;
import p142g3.AbstractC2133a;

/* JADX INFO: renamed from: O1.M */
/* JADX INFO: loaded from: classes.dex */
public final class C1134M {

    /* JADX INFO: renamed from: a */
    public boolean f4195a;

    /* JADX INFO: renamed from: b */
    public final Object f4196b;

    /* JADX INFO: renamed from: c */
    public final Object f4197c;

    /* JADX INFO: renamed from: d */
    public final Object f4198d;

    /* JADX INFO: renamed from: e */
    public final Object f4199e;

    /* JADX INFO: renamed from: f */
    public Object f4200f;

    /* JADX INFO: renamed from: g */
    public Object f4201g;

    public C1134M(Context context, C1496k c1496k, C0090P c0090p, C0072s c0072s) {
        this.f4196b = context;
        this.f4197c = c1496k;
        this.f4198d = c0090p;
        this.f4199e = c0072s;
        this.f4200f = new C1133L(this, true);
        this.f4201g = new C1133L(this, false);
    }

    /* JADX INFO: renamed from: a */
    public void m2042a(InterfaceC1423b interfaceC1423b) {
        HashMap map = (HashMap) this.f4196b;
        AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#add ".concat(interfaceC1423b.getClass().getSimpleName()));
        try {
            if (map.containsKey(interfaceC1423b.getClass())) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + interfaceC1423b + ") but it was already registered with this FlutterEngine (" + ((C1234c) this.f4197c) + ").");
                Trace.endSection();
                return;
            }
            interfaceC1423b.toString();
            map.put(interfaceC1423b.getClass(), interfaceC1423b);
            interfaceC1423b.onAttachedToEngine((C1422a) this.f4198d);
            if (interfaceC1423b instanceof InterfaceC1443a) {
                InterfaceC1443a interfaceC1443a = (InterfaceC1443a) interfaceC1423b;
                ((HashMap) this.f4199e).put(interfaceC1423b.getClass(), interfaceC1443a);
                if (m2047f()) {
                    interfaceC1443a.onAttachedToActivity((C1235d) this.f4201g);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m2043b(AbstractActivityC1166c abstractActivityC1166c, C1785y c1785y) {
        C1235d c1235d = new C1235d();
        c1235d.f4535b = new HashSet();
        c1235d.f4536c = new HashSet();
        c1235d.f4537d = new HashSet();
        c1235d.f4538e = new HashSet();
        new HashSet();
        c1235d.f4539f = new HashSet();
        c1235d.f4534a = abstractActivityC1166c;
        new HiddenLifecycleReference(c1785y);
        this.f4201g = c1235d;
        if (abstractActivityC1166c.getIntent() != null) {
            abstractActivityC1166c.getIntent().getBooleanExtra("enable-software-rendering", false);
        }
        C1234c c1234c = (C1234c) this.f4197c;
        c1234c.f4528s.getClass();
        C1522a c1522a = c1234c.f4530u;
        C2255h c2255h = c1234c.f4511b;
        C1268b c1268b = c1234c.f4512c;
        C2277i c2277i = (C2277i) c1522a.f5312j;
        if (c2277i.f7825j != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        c2277i.f7825j = abstractActivityC1166c;
        c2277i.f7828m = c2255h;
        c2277i.f7830o = new C1496k(c1268b, 0);
        C2276h c2276h = (C2276h) c1522a.f5313k;
        if (c2276h.f7809j != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        c2276h.f7809j = abstractActivityC1166c;
        C0020c c0020c = new C0020c(c1268b, 29);
        c2276h.f7812m = c0020c;
        c0020c.f43j = c2276h.f7820u;
        c2277i.f7830o.f5212j = c1522a;
        for (InterfaceC1443a interfaceC1443a : ((HashMap) this.f4199e).values()) {
            if (this.f4195a) {
                interfaceC1443a.onReattachedToActivityForConfigChanges((C1235d) this.f4201g);
            } else {
                interfaceC1443a.onAttachedToActivity((C1235d) this.f4201g);
            }
        }
        this.f4195a = false;
    }

    /* JADX INFO: renamed from: c */
    public void m2044c() {
        if (!m2047f()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        AbstractC2133a.m4323b("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator it = ((HashMap) this.f4199e).values().iterator();
            while (it.hasNext()) {
                ((InterfaceC1443a) it.next()).onDetachedFromActivity();
            }
            m2045d();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m2045d() {
        C1234c c1234c = (C1234c) this.f4197c;
        C2277i c2277i = c1234c.f4528s;
        C1496k c1496k = c2277i.f7830o;
        if (c1496k != null) {
            c1496k.f5212j = null;
        }
        c2277i.m4433b();
        c2277i.f7830o = null;
        c2277i.f7825j = null;
        c2277i.f7828m = null;
        C2276h c2276h = c1234c.f4529t;
        C0020c c0020c = c2276h.f7812m;
        if (c0020c != null) {
            c0020c.f43j = null;
        }
        Surface surface = c2276h.f7818s;
        if (surface != null) {
            surface.release();
            c2276h.f7818s = null;
            c2276h.f7819t = null;
        }
        c2276h.f7812m = null;
        c2276h.f7809j = null;
        this.f4200f = null;
        this.f4201g = null;
    }

    /* JADX INFO: renamed from: e */
    public void m2046e() {
        if (m2047f()) {
            m2044c();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m2047f() {
        return ((C1169f) this.f4200f) != null;
    }

    public C1134M(Context context, C1234c c1234c) {
        this.f4196b = new HashMap();
        this.f4199e = new HashMap();
        this.f4195a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.f4197c = c1234c;
        C1268b c1268b = c1234c.f4512c;
        C1239h c1239h = c1234c.f4528s.f7824i;
        this.f4198d = new C1422a(context, c1234c, c1268b);
    }
}
