package p191r0;

import java.lang.reflect.Method;
import p011C0.InterfaceC0056c;
import p158k0.InterfaceC2392k;
import p171m3.InterfaceC2546g;

/* JADX INFO: renamed from: r0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2961k0 implements InterfaceC2546g, InterfaceC2392k, InterfaceC0056c, InterfaceC2991z0, InterfaceC2989y0 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ C2961k0 f10137i = new C2961k0();

    /* JADX INFO: renamed from: j */
    public static final C2910J0 f10138j = new C2910J0();

    /* JADX INFO: renamed from: a */
    public static final boolean m5641a() {
        Class cls = C2974r.f10181F0;
        try {
            if (C2974r.f10181F0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C2974r.f10181F0 = cls2;
                C2974r.f10182G0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C2974r.f10182G0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
