package io.flutter.view;

import android.graphics.SurfaceTexture;

/* JADX INFO: loaded from: classes.dex */
public interface TextureRegistry$SurfaceTextureEntry {
    /* JADX INFO: renamed from: id */
    /* synthetic */ long m4451id();

    /* synthetic */ void release();

    default void setOnFrameConsumedListener(InterfaceC2300o interfaceC2300o) {
    }

    default void setOnTrimMemoryListener(InterfaceC2301p interfaceC2301p) {
    }

    SurfaceTexture surfaceTexture();
}
