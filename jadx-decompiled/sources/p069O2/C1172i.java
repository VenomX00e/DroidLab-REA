package p069O2;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.embedding.engine.renderer.InterfaceC2258k;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: O2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1172i extends TextureView implements InterfaceC2258k {

    /* JADX INFO: renamed from: i */
    public boolean f4366i;

    /* JADX INFO: renamed from: j */
    public boolean f4367j;

    /* JADX INFO: renamed from: k */
    public C2255h f4368k;

    /* JADX INFO: renamed from: l */
    public Surface f4369l;

    /* JADX INFO: renamed from: m */
    public final boolean f4370m;

    public C1172i(AbstractActivityC1166c abstractActivityC1166c) {
        super(abstractActivityC1166c, null);
        this.f4366i = false;
        this.f4367j = false;
        this.f4370m = false;
        setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC1171h(this));
        this.f4370m = AbstractC1541a.m2807M(getContext());
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    /* JADX INFO: renamed from: a */
    public final void mo2113a() {
        if (this.f4368k == null) {
            Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            C2255h c2255h = this.f4368k;
            if (c2255h == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            c2255h.m4411c();
            Surface surface = this.f4369l;
            if (surface != null) {
                surface.release();
                this.f4369l = null;
            }
        }
        this.f4368k = null;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    /* JADX INFO: renamed from: b */
    public final void mo2114b() {
        if (this.f4368k == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f4366i) {
            m2119e();
        }
        this.f4367j = false;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    /* JADX INFO: renamed from: c */
    public final void mo2115c(C2255h c2255h) {
        C2255h c2255h2 = this.f4368k;
        if (c2255h2 != null) {
            c2255h2.m4411c();
        }
        this.f4368k = c2255h;
        mo2114b();
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    /* JADX INFO: renamed from: d */
    public final void mo2116d() {
        if (this.f4368k == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f4367j = true;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2119e() {
        if (this.f4368k == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f4369l;
        if (surface != null) {
            surface.release();
            this.f4369l = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f4369l = surface2;
        C2255h c2255h = this.f4368k;
        boolean z4 = this.f4367j;
        FlutterJNI flutterJNI = c2255h.f7735a;
        if (!z4) {
            c2255h.m4411c();
        }
        c2255h.f7736b = surface2;
        if (z4) {
            flutterJNI.onSurfaceWindowChanged(surface2);
        } else {
            flutterJNI.onSurfaceCreated(surface2);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    public C2255h getAttachedRenderer() {
        return this.f4368k;
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        if (!this.f4370m) {
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i4), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i5), View.MeasureSpec.getMode(i5) == 0 ? 1 : 0));
    }

    public void setRenderSurface(Surface surface) {
        this.f4369l = surface;
    }
}
