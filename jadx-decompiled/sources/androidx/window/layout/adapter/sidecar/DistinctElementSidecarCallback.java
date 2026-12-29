package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
import p055L1.AbstractC1016b;
import p055L1.C1021g;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* JADX INFO: renamed from: b */
    public SidecarDeviceState f6246b;

    /* JADX INFO: renamed from: d */
    public final C1021g f6248d;

    /* JADX INFO: renamed from: e */
    public final SidecarInterface.SidecarCallback f6249e;

    /* JADX INFO: renamed from: a */
    public final Object f6245a = new Object();

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f6247c = new WeakHashMap();

    public DistinctElementSidecarCallback(C1021g c1021g, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f6248d = c1021g;
        this.f6249e = sidecarCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (p055L1.AbstractC1016b.m1875b(r2) == p055L1.AbstractC1016b.m1875b(r4)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f6245a) {
            try {
                C1021g c1021g = this.f6248d;
                SidecarDeviceState sidecarDeviceState2 = this.f6246b;
                c1021g.getClass();
                if (!AbstractC3284h.m5894a(sidecarDeviceState2, sidecarDeviceState)) {
                    if (sidecarDeviceState2 == null) {
                    }
                    this.f6246b = sidecarDeviceState;
                    this.f6249e.onDeviceStateChanged(sidecarDeviceState);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        boolean zM1883b;
        synchronized (this.f6245a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f6247c.get(iBinder);
                this.f6248d.getClass();
                if (AbstractC3284h.m5894a(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    zM1883b = true;
                } else {
                    zM1883b = (sidecarWindowLayoutInfo2 == null || sidecarWindowLayoutInfo == null) ? false : C1021g.m1883b(AbstractC1016b.m1876c(sidecarWindowLayoutInfo2), AbstractC1016b.m1876c(sidecarWindowLayoutInfo));
                }
                if (zM1883b) {
                    return;
                }
                this.f6247c.put(iBinder, sidecarWindowLayoutInfo);
                this.f6249e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
