package io.flutter.embedding.engine.renderer;

import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.InterfaceC2301p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import p069O2.C1167d;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2255h {

    /* JADX INFO: renamed from: a */
    public final FlutterJNI f7735a;

    /* JADX INFO: renamed from: b */
    public Surface f7736b;

    /* JADX INFO: renamed from: c */
    public boolean f7737c;

    /* JADX INFO: renamed from: d */
    public final Handler f7738d;

    /* JADX INFO: renamed from: e */
    public final HashSet f7739e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f7740f;

    /* JADX INFO: renamed from: g */
    public final C1167d f7741g;

    public C2255h(FlutterJNI flutterJNI) {
        new AtomicLong(0L);
        this.f7737c = false;
        this.f7738d = new Handler();
        this.f7739e = new HashSet();
        this.f7740f = new ArrayList();
        C1167d c1167d = new C1167d(2, this);
        this.f7741g = c1167d;
        this.f7735a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(c1167d);
    }

    /* JADX INFO: renamed from: a */
    public final void m4409a(int i4) {
        Iterator it = this.f7739e.iterator();
        while (it.hasNext()) {
            InterfaceC2301p interfaceC2301p = (InterfaceC2301p) ((WeakReference) it.next()).get();
            if (interfaceC2301p != null) {
                interfaceC2301p.onTrimMemory(i4);
            } else {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4410b() {
        ArrayList arrayList = this.f7740f;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((FlutterRenderer$ImageReaderSurfaceProducer) obj).getClass();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4411c() {
        if (this.f7736b != null) {
            this.f7735a.onSurfaceDestroyed();
            if (this.f7737c) {
                this.f7741g.mo2104a();
            }
            this.f7737c = false;
            this.f7736b = null;
        }
    }
}
