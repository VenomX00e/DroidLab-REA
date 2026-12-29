package p216w3;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p005B.AbstractC0025a;
import p071P.C1192b;
import p152i3.InterfaceC2236c;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p211v3.InterfaceC3207f;
import p211v3.InterfaceC3208g;
import p211v3.InterfaceC3209h;
import p221x3.InterfaceC3340a;
import p221x3.InterfaceC3341b;
import p221x3.InterfaceC3342c;
import p221x3.InterfaceC3343d;

/* JADX INFO: renamed from: w3.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3298v {
    /* JADX INFO: renamed from: a */
    public static Collection m5907a(LinkedHashSet linkedHashSet) {
        if (!(linkedHashSet instanceof InterfaceC3340a) || (linkedHashSet instanceof InterfaceC3341b)) {
            return linkedHashSet;
        }
        m5912f(linkedHashSet, "kotlin.collections.MutableCollection");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static List m5908b(Object obj) {
        if ((obj instanceof InterfaceC3340a) && !(obj instanceof InterfaceC3342c)) {
            m5912f(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e2) {
            AbstractC3284h.m5901h(e2, AbstractC3298v.class.getName());
            throw e2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Map m5909c(Object obj) {
        if ((obj instanceof InterfaceC3340a) && !(obj instanceof InterfaceC3343d)) {
            m5912f(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            AbstractC3284h.m5901h(e2, AbstractC3298v.class.getName());
            throw e2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m5910d(int i4, Object obj) {
        if (obj == null || m5911e(i4, obj)) {
            return;
        }
        m5912f(obj, "kotlin.jvm.functions.Function" + i4);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5911e(int i4, Object obj) {
        int iMo5131b;
        if (obj instanceof InterfaceC2236c) {
            if (obj instanceof InterfaceC3281e) {
                iMo5131b = ((InterfaceC3281e) obj).mo5131b();
            } else if (obj instanceof InterfaceC3202a) {
                iMo5131b = 0;
            } else if (obj instanceof InterfaceC3204c) {
                iMo5131b = 1;
            } else if (obj instanceof InterfaceC3206e) {
                iMo5131b = 2;
            } else if (obj instanceof InterfaceC3207f) {
                iMo5131b = 3;
            } else if (obj instanceof InterfaceC3208g) {
                iMo5131b = 4;
            } else if (obj instanceof InterfaceC3209h) {
                iMo5131b = 5;
            } else {
                boolean z4 = obj instanceof C1192b;
                if (z4) {
                    iMo5131b = 6;
                } else if (z4) {
                    iMo5131b = 7;
                } else if (z4) {
                    iMo5131b = 8;
                } else if (z4) {
                    iMo5131b = 9;
                } else if (z4) {
                    iMo5131b = 10;
                } else if (z4) {
                    iMo5131b = 11;
                } else if (z4) {
                    iMo5131b = 13;
                } else if (z4) {
                    iMo5131b = 14;
                } else if (z4) {
                    iMo5131b = 15;
                } else if (z4) {
                    iMo5131b = 16;
                } else if (z4) {
                    iMo5131b = 17;
                } else if (z4) {
                    iMo5131b = 18;
                } else if (z4) {
                    iMo5131b = 19;
                } else if (z4) {
                    iMo5131b = 20;
                } else {
                    iMo5131b = z4 ? 21 : -1;
                }
            }
            if (iMo5131b == i4) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static void m5912f(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(AbstractC0025a.m59u(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        AbstractC3284h.m5901h(classCastException, AbstractC3298v.class.getName());
        throw classCastException;
    }
}
