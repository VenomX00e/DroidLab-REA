package p078Q2;

import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import p003A2.C0020c;
import p110Z2.C1533l;
import p110Z2.InterfaceC1526e;
import p110Z2.InterfaceC1527f;
import p110Z2.InterfaceC1528g;
import p142g3.AbstractC2133a;
import p146h2.C2148g;

/* JADX INFO: renamed from: Q2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1268b implements InterfaceC1528g {

    /* JADX INFO: renamed from: i */
    public final FlutterJNI f4605i;

    /* JADX INFO: renamed from: j */
    public final AssetManager f4606j;

    /* JADX INFO: renamed from: k */
    public final long f4607k;

    /* JADX INFO: renamed from: l */
    public final C1275i f4608l;

    /* JADX INFO: renamed from: m */
    public final C0020c f4609m;

    /* JADX INFO: renamed from: n */
    public boolean f4610n;

    public C1268b(FlutterJNI flutterJNI, AssetManager assetManager, long j4) {
        this.f4610n = false;
        C2148g c2148g = new C2148g(this);
        this.f4605i = flutterJNI;
        this.f4606j = assetManager;
        this.f4607k = j4;
        C1275i c1275i = new C1275i(flutterJNI);
        this.f4608l = c1275i;
        c1275i.mo13a("flutter/isolate", c2148g, null);
        this.f4609m = new C0020c(14, c1275i);
        if (flutterJNI.isAttached()) {
            this.f4610n = true;
        }
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: a */
    public final void mo13a(String str, InterfaceC1526e interfaceC1526e, C2148g c2148g) {
        this.f4609m.mo13a(str, interfaceC1526e, c2148g);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: b */
    public final void mo14b(String str, InterfaceC1526e interfaceC1526e) {
        this.f4609m.mo14b(str, interfaceC1526e);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: c */
    public final void mo15c(String str, ByteBuffer byteBuffer) {
        this.f4609m.mo15c(str, byteBuffer);
    }

    /* JADX INFO: renamed from: d */
    public final void m2260d(C1267a c1267a, List list) {
        if (this.f4610n) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        AbstractC2133a.m4323b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(c1267a);
            this.f4605i.runBundleAndSnapshotFromLibrary(c1267a.f4602a, c1267a.f4604c, c1267a.f4603b, this.f4606j, list, this.f4607k);
            this.f4610n = true;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: e */
    public final C2148g mo17e(C1533l c1533l) {
        return ((C1275i) this.f4609m.f43j).mo17e(c1533l);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: g */
    public final void mo19g(String str, ByteBuffer byteBuffer, InterfaceC1527f interfaceC1527f) {
        this.f4609m.mo19g(str, byteBuffer, interfaceC1527f);
    }
}
