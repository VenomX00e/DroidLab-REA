package p027F1;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import p051K1.C0970b;
import p152i3.C2246m;
import p216w3.AbstractC3284h;
import p216w3.C3280d;

/* JADX INFO: renamed from: F1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0460c implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public final C3280d f2177a;

    /* JADX INFO: renamed from: b */
    public final C0970b f2178b;

    public C0460c(C3280d c3280d, C0970b c0970b) {
        this.f2177a = c3280d;
        this.f2178b = c0970b;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String strM5899f;
        AbstractC3284h.m5898e(obj, "obj");
        AbstractC3284h.m5898e(method, "method");
        boolean zM5894a = AbstractC3284h.m5894a(method.getName(), "accept");
        C0970b c0970b = this.f2178b;
        if (!zM5894a || objArr == null || objArr.length != 1) {
            if (AbstractC3284h.m5894a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            if (AbstractC3284h.m5894a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(c0970b.hashCode());
            }
            if (AbstractC3284h.m5894a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return c0970b.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
        Object obj2 = objArr[0];
        C3280d c3280d = this.f2177a;
        if (c3280d.m5891c(obj2)) {
            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            c0970b.mo64h(obj2);
            return C2246m.f7694a;
        }
        StringBuilder sb = new StringBuilder("Value cannot be cast to ");
        Class cls = c3280d.f11153a;
        AbstractC3284h.m5898e(cls, "jClass");
        String strM5899f2 = null;
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            if (cls.isArray()) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (strM5899f = AbstractC3284h.m5899f(componentType.getName())) != null) {
                    strM5899f2 = strM5899f.concat("Array");
                }
                if (strM5899f2 == null) {
                    strM5899f2 = "kotlin.Array";
                }
            } else {
                strM5899f2 = AbstractC3284h.m5899f(cls.getName());
                if (strM5899f2 == null) {
                    strM5899f2 = cls.getCanonicalName();
                }
            }
        }
        sb.append(strM5899f2);
        throw new ClassCastException(sb.toString());
    }
}
