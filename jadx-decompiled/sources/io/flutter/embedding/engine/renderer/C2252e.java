package io.flutter.embedding.engine.renderer;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2252e {

    /* JADX INFO: renamed from: a */
    public final ImageReader f7707a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f7708b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public boolean f7709c = false;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ FlutterRenderer$ImageReaderSurfaceProducer f7710d;

    public C2252e(FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer, ImageReader imageReader) {
        this.f7710d = flutterRenderer$ImageReaderSurfaceProducer;
        this.f7707a = imageReader;
        imageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: io.flutter.embedding.engine.renderer.d
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader2) {
                Image imageAcquireLatestImage;
                C2252e c2252e = this.f7706a;
                FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer2 = c2252e.f7710d;
                try {
                    imageAcquireLatestImage = imageReader2.acquireLatestImage();
                } catch (IllegalStateException e2) {
                    Log.e("ImageReaderSurfaceProducer", "onImageAvailable acquireLatestImage failed: " + e2);
                    imageAcquireLatestImage = null;
                }
                if (imageAcquireLatestImage == null) {
                    return;
                }
                if (flutterRenderer$ImageReaderSurfaceProducer2.released || c2252e.f7709c) {
                    imageAcquireLatestImage.close();
                } else {
                    flutterRenderer$ImageReaderSurfaceProducer2.onImage(imageReader2, imageAcquireLatestImage);
                }
            }
        }, new Handler(Looper.getMainLooper()));
    }
}
