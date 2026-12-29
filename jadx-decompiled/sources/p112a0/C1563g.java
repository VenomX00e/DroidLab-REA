package p112a0;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: a0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1563g {

    /* JADX INFO: renamed from: a */
    public final Bitmap f5381a;

    public C1563g(Bitmap bitmap) {
        this.f5381a = bitmap;
    }

    /* JADX INFO: renamed from: a */
    public final int m2950a() {
        Bitmap.Config config = this.f5381a.getConfig();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 3;
        }
        return config == Bitmap.Config.HARDWARE ? 4 : 0;
    }
}
