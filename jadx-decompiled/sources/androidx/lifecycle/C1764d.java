package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1764d {

    /* JADX INFO: renamed from: c */
    public static final C1764d f6115c = new C1764d();

    /* JADX INFO: renamed from: a */
    public final HashMap f6116a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f6117b = new HashMap();

    /* JADX INFO: renamed from: b */
    public static void m3592b(HashMap map, C1763c c1763c, EnumC1774n enumC1774n, Class cls) {
        EnumC1774n enumC1774n2 = (EnumC1774n) map.get(c1763c);
        if (enumC1774n2 == null || enumC1774n == enumC1774n2) {
            if (enumC1774n2 == null) {
                map.put(c1763c, enumC1774n);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c1763c.f6114b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC1774n2 + ", new value " + enumC1774n);
    }

    /* JADX INFO: renamed from: a */
    public final C1762b m3593a(Class cls, Method[] methodArr) {
        int i4;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f6116a;
        if (superclass != null) {
            C1762b c1762bM3593a = (C1762b) map2.get(superclass);
            if (c1762bM3593a == null) {
                c1762bM3593a = m3593a(superclass, null);
            }
            map.putAll(c1762bM3593a.f6112b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C1762b c1762bM3593a2 = (C1762b) map2.get(cls2);
            if (c1762bM3593a2 == null) {
                c1762bM3593a2 = m3593a(cls2, null);
            }
            for (Map.Entry entry : c1762bM3593a2.f6112b.entrySet()) {
                m3592b(map, (C1763c) entry.getKey(), (EnumC1774n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z4 = false;
        for (Method method : methodArr) {
            InterfaceC1739C interfaceC1739C = (InterfaceC1739C) method.getAnnotation(InterfaceC1739C.class);
            if (interfaceC1739C != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i4 = 0;
                } else {
                    if (!InterfaceC1783w.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i4 = 1;
                }
                EnumC1774n enumC1774nValue = interfaceC1739C.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC1774n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC1774nValue != EnumC1774n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i4 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m3592b(map, new C1763c(i4, method), enumC1774nValue, cls);
                z4 = true;
            }
        }
        C1762b c1762b = new C1762b(map);
        map2.put(cls, c1762b);
        this.f6117b.put(cls, Boolean.valueOf(z4));
        return c1762b;
    }
}
