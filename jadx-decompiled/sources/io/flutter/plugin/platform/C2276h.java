package io.flutter.plugin.platform;

import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.C2294i;
import java.util.ArrayList;
import p003A2.C0020c;
import p011C0.C0072s;
import p069O2.AbstractActivityC1166c;
import p069O2.C1176m;
import p074P2.C1239h;
import p106Y2.C1496k;

/* JADX INFO: renamed from: io.flutter.plugin.platform.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2276h implements InterfaceC2275g {

    /* JADX INFO: renamed from: i */
    public C1239h f7808i;

    /* JADX INFO: renamed from: j */
    public AbstractActivityC1166c f7809j;

    /* JADX INFO: renamed from: k */
    public C1176m f7810k;

    /* JADX INFO: renamed from: m */
    public C0020c f7812m;

    /* JADX INFO: renamed from: l */
    public FlutterJNI f7811l = null;

    /* JADX INFO: renamed from: s */
    public Surface f7818s = null;

    /* JADX INFO: renamed from: t */
    public SurfaceControl f7819t = null;

    /* JADX INFO: renamed from: u */
    public final C1496k f7820u = new C1496k(27, this);

    /* JADX INFO: renamed from: n */
    public final C2269a f7813n = new C2269a();

    /* JADX INFO: renamed from: o */
    public final SparseArray f7814o = new SparseArray();

    /* JADX INFO: renamed from: p */
    public final SparseArray f7815p = new SparseArray();

    /* JADX INFO: renamed from: q */
    public final ArrayList f7816q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public final ArrayList f7817r = new ArrayList();

    public C2276h() {
        if (C0072s.f198l == null) {
            C0072s.f198l = new C0072s(17);
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: c */
    public final void mo2755c(C2294i c2294i) {
        this.f7813n.f7799a = c2294i;
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: f */
    public final boolean mo2756f(int i4) {
        return false;
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: l */
    public final void mo2759l(int i4) {
        if (this.f7814o.get(i4) != null) {
            throw new ClassCastException();
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: n */
    public final void mo2760n() {
        this.f7813n.f7799a = null;
    }
}
