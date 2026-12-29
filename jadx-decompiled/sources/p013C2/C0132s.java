package p013C2;

import android.hardware.camera2.CameraManager;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0132s extends CameraManager.TorchCallback {
    @Override // android.hardware.camera2.CameraManager.TorchCallback
    public final void onTorchModeChanged(String str, boolean z4) {
        AbstractC3284h.m5898e(str, "cameraId");
        super.onTorchModeChanged(str, z4);
        GestureDetectionService.f6735O0 = z4;
        Log.d("GestureDetection", "Torch mode changed: cameraId=" + str + ", enabled=" + z4);
    }
}
