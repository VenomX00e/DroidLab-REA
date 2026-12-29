package p189q3;

import java.lang.reflect.Method;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2822a {

    /* JADX INFO: renamed from: a */
    public static final Method f9625a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        AbstractC3284h.m5895b(methods);
        int length = methods.length;
        int i4 = 0;
        while (true) {
            method = null;
            if (i4 >= length) {
                break;
            }
            Method method2 = methods[i4];
            if (AbstractC3284h.m5894a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                AbstractC3284h.m5897d(parameterTypes, "getParameterTypes(...)");
                if (AbstractC3284h.m5894a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i4++;
        }
        f9625a = method;
        int length2 = methods.length;
        for (int i5 = 0; i5 < length2 && !AbstractC3284h.m5894a(methods[i5].getName(), "getSuppressed"); i5++) {
        }
    }
}
