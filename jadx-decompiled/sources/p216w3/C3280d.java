package p216w3;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p014C3.InterfaceC0141b;
import p024E3.AbstractC0437g;
import p071P.C1192b;
import p152i3.C2239f;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2360w;
import p156j3.C2358u;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3203b;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3205d;
import p211v3.InterfaceC3206e;
import p211v3.InterfaceC3207f;
import p211v3.InterfaceC3208g;
import p211v3.InterfaceC3209h;

/* JADX INFO: renamed from: w3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3280d implements InterfaceC0141b, InterfaceC3279c {

    /* JADX INFO: renamed from: b */
    public static final Map f11152b;

    /* JADX INFO: renamed from: a */
    public final Class f11153a;

    static {
        Map mapM4613l;
        List listM4531m0 = AbstractC2348k.m4531m0(new Class[]{InterfaceC3202a.class, InterfaceC3204c.class, InterfaceC3206e.class, InterfaceC3207f.class, InterfaceC3208g.class, InterfaceC3209h.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, InterfaceC3203b.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, C1192b.class, InterfaceC3205d.class});
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM4531m0));
        int i4 = 0;
        for (Object obj : listM4531m0) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                AbstractC2350m.m4568F();
                throw null;
            }
            arrayList.add(new C2239f((Class) obj, Integer.valueOf(i4)));
            i4 = i5;
        }
        int size = arrayList.size();
        if (size == 0) {
            mapM4613l = C2358u.f8137i;
        } else if (size != 1) {
            mapM4613l = new LinkedHashMap(AbstractC2360w.m4612k(arrayList.size()));
            int size2 = arrayList.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                C2239f c2239f = (C2239f) obj2;
                mapM4613l.put(c2239f.f7683i, c2239f.f7684j);
            }
        } else {
            mapM4613l = AbstractC2360w.m4613l((C2239f) arrayList.get(0));
        }
        f11152b = mapM4613l;
    }

    public C3280d(Class cls) {
        AbstractC3284h.m5898e(cls, "jClass");
        this.f11153a = cls;
    }

    @Override // p216w3.InterfaceC3279c
    /* JADX INFO: renamed from: a */
    public final Class mo5889a() {
        return this.f11153a;
    }

    /* JADX INFO: renamed from: b */
    public final String m5890b() {
        String strM5902i;
        Class cls = this.f11153a;
        AbstractC3284h.m5898e(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strM5902i2 = AbstractC3284h.m5902i(cls.getName());
                return strM5902i2 == null ? cls.getSimpleName() : strM5902i2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strM5902i = AbstractC3284h.m5902i(componentType.getName())) != null) {
                strConcat = strM5902i.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return AbstractC0437g.m1004A0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return AbstractC0437g.m1004A0(simpleName, enclosingConstructor.getName() + '$');
        }
        int iM1016o0 = AbstractC0437g.m1016o0(simpleName, '$', 0, 6);
        if (iM1016o0 == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iM1016o0 + 1, simpleName.length());
        AbstractC3284h.m5897d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5891c(Object obj) {
        Class clsM4609h = this.f11153a;
        AbstractC3284h.m5898e(clsM4609h, "jClass");
        Map map = f11152b;
        AbstractC3284h.m5896c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(clsM4609h);
        if (num != null) {
            return AbstractC3298v.m5911e(num.intValue(), obj);
        }
        if (clsM4609h.isPrimitive()) {
            clsM4609h = AbstractC2360w.m4609h(AbstractC3296t.m5905a(clsM4609h));
        }
        return clsM4609h.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C3280d) && AbstractC2360w.m4609h(this).equals(AbstractC2360w.m4609h((InterfaceC0141b) obj));
    }

    public final int hashCode() {
        return AbstractC2360w.m4609h(this).hashCode();
    }

    public final String toString() {
        return this.f11153a.toString() + " (Kotlin reflection is not available)";
    }
}
