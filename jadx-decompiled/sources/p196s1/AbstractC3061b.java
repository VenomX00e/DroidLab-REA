package p196s1;

import androidx.lifecycle.InterfaceC1783w;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import p035H.AbstractC0746s0;
import p035H.C0709b1;
import p152i3.C2241h;
import p152i3.InterfaceC2234a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s1.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3061b {

    /* JADX INFO: renamed from: a */
    public static final AbstractC0746s0 f10510a;

    static {
        Object objM6062s;
        try {
            ClassLoader classLoader = InterfaceC1783w.class.getClassLoader();
            AbstractC3284h.m5895b(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC0746s0) {
                        objM6062s = (AbstractC0746s0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i4] instanceof InterfaceC2234a)) {
                    i4++;
                }
                objM6062s = null;
                break;
            }
        } catch (Throwable th) {
            objM6062s = AbstractC3457a.m6062s(th);
        }
        AbstractC0746s0 c0709b1 = (AbstractC0746s0) (objM6062s instanceof C2241h ? null : objM6062s);
        if (c0709b1 == null) {
            c0709b1 = new C0709b1(C3060a.f10509j);
        }
        f10510a = c0709b1;
    }
}
