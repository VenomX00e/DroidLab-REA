package p127d0;

import android.view.Surface;
import android.view.SurfaceControl;
import android.view.WindowInsets;

/* JADX INFO: renamed from: d0.f */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2007f {
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Surface m4229f(SurfaceControl surfaceControl) {
        return new Surface(surfaceControl);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ SurfaceControl.Builder m4230g() {
        return new SurfaceControl.Builder();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ SurfaceControl.Transaction m4231h() {
        return new SurfaceControl.Transaction();
    }

    /* JADX INFO: renamed from: j */
    public static /* bridge */ /* synthetic */ SurfaceControl.Transaction m4233j(Object obj) {
        return (SurfaceControl.Transaction) obj;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ WindowInsets.Builder m4235l(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m4236m() {
    }
}
