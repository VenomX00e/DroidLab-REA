package io.flutter.view;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public interface TextureRegistry$SurfaceProducer {
    Surface getForcedNewSurface();

    int getHeight();

    Surface getSurface();

    int getWidth();

    boolean handlesCropAndRotation();

    /* JADX INFO: renamed from: id */
    /* synthetic */ long mo4407id();

    /* synthetic */ void release();

    void scheduleFrame();

    void setCallback(InterfaceC2302q interfaceC2302q);

    void setSize(int i4, int i5);
}
