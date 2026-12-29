package p035H;

import android.os.Looper;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: H.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0707b {

    /* JADX INFO: renamed from: a */
    public static final long f2922a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f2923b = 0;

    static {
        long id;
        AbstractC2686a.m5179I(C0704a.f2919k);
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        f2922a = id;
    }
}
