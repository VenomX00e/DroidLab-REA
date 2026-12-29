package p069O2;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.renderer.C2255h;

/* JADX INFO: renamed from: O2.h */
/* JADX INFO: loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC1171h implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1172i f4365a;

    public TextureViewSurfaceTextureListenerC1171h(C1172i c1172i) {
        this.f4365a = c1172i;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
        C1172i c1172i = this.f4365a;
        c1172i.f4366i = true;
        if (c1172i.f4368k == null || c1172i.f4367j) {
            return;
        }
        c1172i.m2119e();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C1172i c1172i = this.f4365a;
        c1172i.f4366i = false;
        C2255h c2255h = c1172i.f4368k;
        if (c2255h != null && !c1172i.f4367j) {
            if (c2255h == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            c2255h.m4411c();
            Surface surface = c1172i.f4369l;
            if (surface != null) {
                surface.release();
                c1172i.f4369l = null;
            }
        }
        Surface surface2 = c1172i.f4369l;
        if (surface2 == null) {
            return true;
        }
        surface2.release();
        c1172i.f4369l = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
        C1172i c1172i = this.f4365a;
        C2255h c2255h = c1172i.f4368k;
        if (c2255h == null || c1172i.f4367j) {
            return;
        }
        if (c2255h == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        c2255h.f7735a.onSurfaceChanged(i4, i5);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
