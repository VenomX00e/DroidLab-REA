package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1689Y {

    /* JADX INFO: renamed from: a */
    public static final Class f5945a;

    /* JADX INFO: renamed from: b */
    public static final C1702f0 f5946b;

    /* JADX INFO: renamed from: c */
    public static final C1702f0 f5947c;

    static {
        Class<?> cls;
        Class<?> cls2;
        C1685U c1685u = C1685U.f5935c;
        C1702f0 c1702f0 = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f5945a = cls;
        try {
            C1685U c1685u2 = C1685U.f5935c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                c1702f0 = (C1702f0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f5946b = c1702f0;
        f5947c = new C1702f0();
    }

    /* JADX INFO: renamed from: a */
    public static int m3381a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3514s0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM3514s0 += C1713l.m3514s0(((Integer) list.get(i4)).intValue());
        }
        return iM3514s0;
    }

    /* JADX INFO: renamed from: b */
    public static int m3382b(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1713l.m3512q0(i4) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m3383c(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1713l.m3512q0(i4) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m3384d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3514s0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM3514s0 += C1713l.m3514s0(((Integer) list.get(i4)).intValue());
        }
        return iM3514s0;
    }

    /* JADX INFO: renamed from: e */
    public static int m3385e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3514s0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM3514s0 += C1713l.m3514s0(((Long) list.get(i4)).longValue());
        }
        return iM3514s0;
    }

    /* JADX INFO: renamed from: f */
    public static int m3386f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3513r0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            int iIntValue = ((Integer) list.get(i4)).intValue();
            iM3513r0 += C1713l.m3513r0((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iM3513r0;
    }

    /* JADX INFO: renamed from: g */
    public static int m3387g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3514s0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            long jLongValue = ((Long) list.get(i4)).longValue();
            iM3514s0 += C1713l.m3514s0((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iM3514s0;
    }

    /* JADX INFO: renamed from: h */
    public static int m3388h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3513r0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM3513r0 += C1713l.m3513r0(((Integer) list.get(i4)).intValue());
        }
        return iM3513r0;
    }

    /* JADX INFO: renamed from: i */
    public static int m3389i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3514s0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM3514s0 += C1713l.m3514s0(((Long) list.get(i4)).longValue());
        }
        return iM3514s0;
    }

    /* JADX INFO: renamed from: j */
    public static Object m3390j(Object obj, int i4, InterfaceC1733w interfaceC1733w, Object obj2, C1702f0 c1702f0) {
        return obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: k */
    public static void m3391k(C1702f0 c1702f0, Object obj, Object obj2) {
        c1702f0.getClass();
        AbstractC1732v abstractC1732v = (AbstractC1732v) obj;
        C1700e0 c1700e0 = abstractC1732v.unknownFields;
        C1700e0 c1700e1 = ((AbstractC1732v) obj2).unknownFields;
        C1700e0 c1700e2 = C1700e0.f5971f;
        if (!c1700e2.equals(c1700e1)) {
            if (c1700e2.equals(c1700e0)) {
                int i4 = c1700e0.f5972a + c1700e1.f5972a;
                int[] iArrCopyOf = Arrays.copyOf(c1700e0.f5973b, i4);
                System.arraycopy(c1700e1.f5973b, 0, iArrCopyOf, c1700e0.f5972a, c1700e1.f5972a);
                Object[] objArrCopyOf = Arrays.copyOf(c1700e0.f5974c, i4);
                System.arraycopy(c1700e1.f5974c, 0, objArrCopyOf, c1700e0.f5972a, c1700e1.f5972a);
                c1700e0 = new C1700e0(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                c1700e0.getClass();
                if (!c1700e1.equals(c1700e2)) {
                    if (!c1700e0.f5976e) {
                        throw new UnsupportedOperationException();
                    }
                    int i5 = c1700e0.f5972a + c1700e1.f5972a;
                    c1700e0.m3420a(i5);
                    System.arraycopy(c1700e1.f5973b, 0, c1700e0.f5973b, c1700e0.f5972a, c1700e1.f5972a);
                    System.arraycopy(c1700e1.f5974c, 0, c1700e0.f5974c, c1700e0.f5972a, c1700e1.f5972a);
                    c1700e0.f5972a = i5;
                }
            }
        }
        abstractC1732v.unknownFields = c1700e0;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m3392l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static void m3393m(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3538x0(i4, ((Boolean) list.get(i5)).booleanValue());
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            Logger logger = C1713l.f6009g;
            i6++;
        }
        c1713l.m3526L0(i6);
        while (i5 < list.size()) {
            c1713l.m3536v0(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
            i5++;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m3394n(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                double dDoubleValue = ((Double) list.get(i5)).doubleValue();
                c1713l.getClass();
                c1713l.m3517C0(Double.doubleToRawLongBits(dDoubleValue), i4);
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Double) list.get(i7)).getClass();
            Logger logger = C1713l.f6009g;
            i6 += 8;
        }
        c1713l.m3526L0(i6);
        while (i5 < list.size()) {
            c1713l.m3518D0(Double.doubleToRawLongBits(((Double) list.get(i5)).doubleValue()));
            i5++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m3395o(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3519E0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int iM3514s0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iM3514s0 += C1713l.m3514s0(((Integer) list.get(i6)).intValue());
        }
        c1713l.m3526L0(iM3514s0);
        while (i5 < list.size()) {
            c1713l.m3520F0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m3396p(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3515A0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Integer) list.get(i7)).getClass();
            Logger logger = C1713l.f6009g;
            i6 += 4;
        }
        c1713l.m3526L0(i6);
        while (i5 < list.size()) {
            c1713l.m3516B0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m3397q(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3517C0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Long) list.get(i7)).getClass();
            Logger logger = C1713l.f6009g;
            i6 += 8;
        }
        c1713l.m3526L0(i6);
        while (i5 < list.size()) {
            c1713l.m3518D0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m3398r(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                float fFloatValue = ((Float) list.get(i5)).floatValue();
                c1713l.getClass();
                c1713l.m3515A0(i4, Float.floatToRawIntBits(fFloatValue));
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Float) list.get(i7)).getClass();
            Logger logger = C1713l.f6009g;
            i6 += 4;
        }
        c1713l.m3526L0(i6);
        while (i5 < list.size()) {
            c1713l.m3516B0(Float.floatToRawIntBits(((Float) list.get(i5)).floatValue()));
            i5++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m3399s(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3519E0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int iM3514s0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iM3514s0 += C1713l.m3514s0(((Integer) list.get(i6)).intValue());
        }
        c1713l.m3526L0(iM3514s0);
        while (i5 < list.size()) {
            c1713l.m3520F0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m3400t(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3527M0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int iM3514s0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iM3514s0 += C1713l.m3514s0(((Long) list.get(i6)).longValue());
        }
        c1713l.m3526L0(iM3514s0);
        while (i5 < list.size()) {
            c1713l.m3528N0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m3401u(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3515A0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Integer) list.get(i7)).getClass();
            Logger logger = C1713l.f6009g;
            i6 += 4;
        }
        c1713l.m3526L0(i6);
        while (i5 < list.size()) {
            c1713l.m3516B0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m3402v(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3517C0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Long) list.get(i7)).getClass();
            Logger logger = C1713l.f6009g;
            i6 += 8;
        }
        c1713l.m3526L0(i6);
        while (i5 < list.size()) {
            c1713l.m3518D0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m3403w(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                int iIntValue = ((Integer) list.get(i5)).intValue();
                c1713l.m3525K0(i4, (iIntValue >> 31) ^ (iIntValue << 1));
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int iM3513r0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int iIntValue2 = ((Integer) list.get(i6)).intValue();
            iM3513r0 += C1713l.m3513r0((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c1713l.m3526L0(iM3513r0);
        while (i5 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i5)).intValue();
            c1713l.m3526L0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i5++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m3404x(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                long jLongValue = ((Long) list.get(i5)).longValue();
                c1713l.m3527M0((jLongValue >> 63) ^ (jLongValue << 1), i4);
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int iM3514s0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            long jLongValue2 = ((Long) list.get(i6)).longValue();
            iM3514s0 += C1713l.m3514s0((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c1713l.m3526L0(iM3514s0);
        while (i5 < list.size()) {
            long jLongValue3 = ((Long) list.get(i5)).longValue();
            c1713l.m3528N0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i5++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m3405y(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3525K0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int iM3513r0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iM3513r0 += C1713l.m3513r0(((Integer) list.get(i6)).intValue());
        }
        c1713l.m3526L0(iM3513r0);
        while (i5 < list.size()) {
            c1713l.m3526L0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m3406z(int i4, List list, C1671F c1671f, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1713l c1713l = (C1713l) c1671f.f5904a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1713l.m3527M0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c1713l.m3524J0(i4, 2);
        int iM3514s0 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iM3514s0 += C1713l.m3514s0(((Long) list.get(i6)).longValue());
        }
        c1713l.m3526L0(iM3514s0);
        while (i5 < list.size()) {
            c1713l.m3528N0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }
}
