package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C1711k;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.S0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1906S0 {

    /* JADX INFO: renamed from: a */
    public static final C1979t0 f6608a;

    static {
        C1899O0 c1899o0 = C1899O0.f6595c;
        f6608a = new C1979t0(6);
    }

    /* JADX INFO: renamed from: a */
    public static void m3877a(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!(list instanceof C1988w0)) {
            if (!z4) {
                while (i5 < list.size()) {
                    int iIntValue = ((Integer) list.get(i5)).intValue();
                    c1964o0.m4029i0(i4, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i5++;
                }
                return;
            }
            c1964o0.m4028h0(i4, 2);
            int iM4017W = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                int iIntValue2 = ((Integer) list.get(i6)).intValue();
                iM4017W += C1964o0.m4017W((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            c1964o0.m4030j0(iM4017W);
            while (i5 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i5)).intValue();
                c1964o0.m4030j0((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i5++;
            }
            return;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        if (!z4) {
            while (i5 < c1988w0.f6725k) {
                int iM4072c = c1988w0.m4072c(i5);
                c1964o0.m4029i0(i4, (iM4072c >> 31) ^ (iM4072c + iM4072c));
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int iM4017W2 = 0;
        for (int i7 = 0; i7 < c1988w0.f6725k; i7++) {
            int iM4072c2 = c1988w0.m4072c(i7);
            iM4017W2 += C1964o0.m4017W((iM4072c2 >> 31) ^ (iM4072c2 + iM4072c2));
        }
        c1964o0.m4030j0(iM4017W2);
        while (i5 < c1988w0.f6725k) {
            int iM4072c3 = c1988w0.m4072c(i5);
            c1964o0.m4030j0((iM4072c3 >> 31) ^ (iM4072c3 + iM4072c3));
            i5++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3878b(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                long jLongValue = ((Long) list.get(i5)).longValue();
                c1964o0.m4031k0((jLongValue >> 63) ^ (jLongValue + jLongValue), i4);
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int iM4018X = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            long jLongValue2 = ((Long) list.get(i6)).longValue();
            iM4018X += C1964o0.m4018X((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        c1964o0.m4030j0(iM4018X);
        while (i5 < list.size()) {
            long jLongValue3 = ((Long) list.get(i5)).longValue();
            c1964o0.m4032l0((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i5++;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3879c(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!(list instanceof C1988w0)) {
            if (!z4) {
                while (i5 < list.size()) {
                    c1964o0.m4029i0(i4, ((Integer) list.get(i5)).intValue());
                    i5++;
                }
                return;
            }
            c1964o0.m4028h0(i4, 2);
            int iM4017W = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                iM4017W += C1964o0.m4017W(((Integer) list.get(i6)).intValue());
            }
            c1964o0.m4030j0(iM4017W);
            while (i5 < list.size()) {
                c1964o0.m4030j0(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        if (!z4) {
            while (i5 < c1988w0.f6725k) {
                c1964o0.m4029i0(i4, c1988w0.m4072c(i5));
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int iM4017W2 = 0;
        for (int i7 = 0; i7 < c1988w0.f6725k; i7++) {
            iM4017W2 += C1964o0.m4017W(c1988w0.m4072c(i7));
        }
        c1964o0.m4030j0(iM4017W2);
        while (i5 < c1988w0.f6725k) {
            c1964o0.m4030j0(c1988w0.m4072c(i5));
            i5++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m3880d(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1964o0.m4031k0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int iM4018X = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iM4018X += C1964o0.m4018X(((Long) list.get(i6)).longValue());
        }
        c1964o0.m4030j0(iM4018X);
        while (i5 < list.size()) {
            c1964o0.m4032l0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3881e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static int m3882f(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1988w0)) {
            int iM4018X = 0;
            while (i4 < size) {
                iM4018X += C1964o0.m4018X(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iM4018X;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        int iM4018X2 = 0;
        while (i4 < size) {
            iM4018X2 += C1964o0.m4018X(c1988w0.m4072c(i4));
            i4++;
        }
        return iM4018X2;
    }

    /* JADX INFO: renamed from: g */
    public static int m3883g(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1964o0.m4017W(i4 << 3) + 4) * size;
    }

    /* JADX INFO: renamed from: h */
    public static int m3884h(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1964o0.m4017W(i4 << 3) + 8) * size;
    }

    /* JADX INFO: renamed from: i */
    public static int m3885i(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1988w0)) {
            int iM4018X = 0;
            while (i4 < size) {
                iM4018X += C1964o0.m4018X(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iM4018X;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        int iM4018X2 = 0;
        while (i4 < size) {
            iM4018X2 += C1964o0.m4018X(c1988w0.m4072c(i4));
            i4++;
        }
        return iM4018X2;
    }

    /* JADX INFO: renamed from: j */
    public static int m3886j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM4018X = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM4018X += C1964o0.m4018X(((Long) list.get(i4)).longValue());
        }
        return iM4018X;
    }

    /* JADX INFO: renamed from: k */
    public static int m3887k(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1988w0)) {
            int iM4017W = 0;
            while (i4 < size) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                iM4017W += C1964o0.m4017W((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i4++;
            }
            return iM4017W;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        int iM4017W2 = 0;
        while (i4 < size) {
            int iM4072c = c1988w0.m4072c(i4);
            iM4017W2 += C1964o0.m4017W((iM4072c >> 31) ^ (iM4072c + iM4072c));
            i4++;
        }
        return iM4017W2;
    }

    /* JADX INFO: renamed from: l */
    public static int m3888l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM4018X = 0;
        for (int i4 = 0; i4 < size; i4++) {
            long jLongValue = ((Long) list.get(i4)).longValue();
            iM4018X += C1964o0.m4018X((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iM4018X;
    }

    /* JADX INFO: renamed from: m */
    public static int m3889m(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1988w0)) {
            int iM4017W = 0;
            while (i4 < size) {
                iM4017W += C1964o0.m4017W(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iM4017W;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        int iM4017W2 = 0;
        while (i4 < size) {
            iM4017W2 += C1964o0.m4017W(c1988w0.m4072c(i4));
            i4++;
        }
        return iM4017W2;
    }

    /* JADX INFO: renamed from: n */
    public static int m3890n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM4018X = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM4018X += C1964o0.m4018X(((Long) list.get(i4)).longValue());
        }
        return iM4018X;
    }

    /* JADX INFO: renamed from: o */
    public static Object m3891o(Object obj, int i4, int i5, Object obj2, C1979t0 c1979t0) {
        Object obj3 = obj2;
        if (obj2 == null) {
            c1979t0.getClass();
            AbstractC1985v0 abstractC1985v0 = (AbstractC1985v0) obj;
            C1912V0 c1912v0 = abstractC1985v0.zzc;
            obj3 = c1912v0;
            if (c1912v0 == C1912V0.f6620f) {
                C1912V0 c1912v0M3904b = C1912V0.m3904b();
                abstractC1985v0.zzc = c1912v0M3904b;
                obj3 = c1912v0M3904b;
            }
        }
        ((C1912V0) obj3).m3906c(i4 << 3, Long.valueOf(i5));
        return obj3;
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
    /* JADX INFO: renamed from: p */
    public static void m3892p(Object obj, Object obj2) {
        AbstractC1985v0 abstractC1985v0 = (AbstractC1985v0) obj;
        C1912V0 c1912v0 = abstractC1985v0.zzc;
        C1912V0 c1912v1 = ((AbstractC1985v0) obj2).zzc;
        C1912V0 c1912v2 = C1912V0.f6620f;
        if (!c1912v2.equals(c1912v1)) {
            if (c1912v2.equals(c1912v0)) {
                int i4 = c1912v0.f6621a + c1912v1.f6621a;
                int[] iArrCopyOf = Arrays.copyOf(c1912v0.f6622b, i4);
                System.arraycopy(c1912v1.f6622b, 0, iArrCopyOf, c1912v0.f6621a, c1912v1.f6621a);
                Object[] objArrCopyOf = Arrays.copyOf(c1912v0.f6623c, i4);
                System.arraycopy(c1912v1.f6623c, 0, objArrCopyOf, c1912v0.f6621a, c1912v1.f6621a);
                c1912v0 = new C1912V0(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                c1912v0.getClass();
                if (!c1912v1.equals(c1912v2)) {
                    if (!c1912v0.f6625e) {
                        throw new UnsupportedOperationException();
                    }
                    int i5 = c1912v0.f6621a + c1912v1.f6621a;
                    c1912v0.m3908e(i5);
                    System.arraycopy(c1912v1.f6622b, 0, c1912v0.f6622b, c1912v0.f6621a, c1912v1.f6621a);
                    System.arraycopy(c1912v1.f6623c, 0, c1912v0.f6623c, c1912v0.f6621a, c1912v1.f6621a);
                    c1912v0.f6621a = i5;
                }
            }
        }
        abstractC1985v0.zzc = c1912v0;
    }

    /* JADX INFO: renamed from: q */
    public static void m3893q(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                byte bBooleanValue = ((Boolean) list.get(i5)).booleanValue();
                c1964o0.m4030j0(i4 << 3);
                int i6 = c1964o0.f6691h;
                try {
                    int i7 = i6 + 1;
                    try {
                        c1964o0.f6689f[i6] = bBooleanValue;
                        c1964o0.f6691h = i7;
                        i5++;
                    } catch (IndexOutOfBoundsException e2) {
                        e = e2;
                        i6 = i7;
                        throw new C1711k(i6, c1964o0.f6690g, 1, e);
                    }
                } catch (IndexOutOfBoundsException e4) {
                    e = e4;
                }
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            ((Boolean) list.get(i9)).getClass();
            i8++;
        }
        c1964o0.m4030j0(i8);
        while (i5 < list.size()) {
            byte bBooleanValue2 = ((Boolean) list.get(i5)).booleanValue();
            int i10 = c1964o0.f6691h;
            try {
                int i11 = i10 + 1;
                try {
                    c1964o0.f6689f[i10] = bBooleanValue2;
                    c1964o0.f6691h = i11;
                    i5++;
                } catch (IndexOutOfBoundsException e5) {
                    e = e5;
                    i10 = i11;
                    throw new C1711k(i10, c1964o0.f6690g, 1, e);
                }
            } catch (IndexOutOfBoundsException e6) {
                e = e6;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m3894r(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1964o0.m4023c0(Double.doubleToRawLongBits(((Double) list.get(i5)).doubleValue()), i4);
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Double) list.get(i7)).getClass();
            i6 += 8;
        }
        c1964o0.m4030j0(i6);
        while (i5 < list.size()) {
            c1964o0.m4024d0(Double.doubleToRawLongBits(((Double) list.get(i5)).doubleValue()));
            i5++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m3895s(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!(list instanceof C1988w0)) {
            if (!z4) {
                while (i5 < list.size()) {
                    c1964o0.m4025e0(i4, ((Integer) list.get(i5)).intValue());
                    i5++;
                }
                return;
            }
            c1964o0.m4028h0(i4, 2);
            int iM4018X = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                iM4018X += C1964o0.m4018X(((Integer) list.get(i6)).intValue());
            }
            c1964o0.m4030j0(iM4018X);
            while (i5 < list.size()) {
                c1964o0.m4026f0(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        if (!z4) {
            while (i5 < c1988w0.f6725k) {
                c1964o0.m4025e0(i4, c1988w0.m4072c(i5));
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int iM4018X2 = 0;
        for (int i7 = 0; i7 < c1988w0.f6725k; i7++) {
            iM4018X2 += C1964o0.m4018X(c1988w0.m4072c(i7));
        }
        c1964o0.m4030j0(iM4018X2);
        while (i5 < c1988w0.f6725k) {
            c1964o0.m4026f0(c1988w0.m4072c(i5));
            i5++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m3896t(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!(list instanceof C1988w0)) {
            if (!z4) {
                while (i5 < list.size()) {
                    c1964o0.m4021a0(i4, ((Integer) list.get(i5)).intValue());
                    i5++;
                }
                return;
            }
            c1964o0.m4028h0(i4, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Integer) list.get(i7)).getClass();
                i6 += 4;
            }
            c1964o0.m4030j0(i6);
            while (i5 < list.size()) {
                c1964o0.m4022b0(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        if (!z4) {
            while (i5 < c1988w0.f6725k) {
                c1964o0.m4021a0(i4, c1988w0.m4072c(i5));
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int i8 = 0;
        for (int i9 = 0; i9 < c1988w0.f6725k; i9++) {
            c1988w0.m4072c(i9);
            i8 += 4;
        }
        c1964o0.m4030j0(i8);
        while (i5 < c1988w0.f6725k) {
            c1964o0.m4022b0(c1988w0.m4072c(i5));
            i5++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m3897u(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1964o0.m4023c0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Long) list.get(i7)).getClass();
            i6 += 8;
        }
        c1964o0.m4030j0(i6);
        while (i5 < list.size()) {
            c1964o0.m4024d0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m3898v(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1964o0.m4021a0(i4, Float.floatToRawIntBits(((Float) list.get(i5)).floatValue()));
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Float) list.get(i7)).getClass();
            i6 += 4;
        }
        c1964o0.m4030j0(i6);
        while (i5 < list.size()) {
            c1964o0.m4022b0(Float.floatToRawIntBits(((Float) list.get(i5)).floatValue()));
            i5++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m3899w(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!(list instanceof C1988w0)) {
            if (!z4) {
                while (i5 < list.size()) {
                    c1964o0.m4025e0(i4, ((Integer) list.get(i5)).intValue());
                    i5++;
                }
                return;
            }
            c1964o0.m4028h0(i4, 2);
            int iM4018X = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                iM4018X += C1964o0.m4018X(((Integer) list.get(i6)).intValue());
            }
            c1964o0.m4030j0(iM4018X);
            while (i5 < list.size()) {
                c1964o0.m4026f0(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        if (!z4) {
            while (i5 < c1988w0.f6725k) {
                c1964o0.m4025e0(i4, c1988w0.m4072c(i5));
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int iM4018X2 = 0;
        for (int i7 = 0; i7 < c1988w0.f6725k; i7++) {
            iM4018X2 += C1964o0.m4018X(c1988w0.m4072c(i7));
        }
        c1964o0.m4030j0(iM4018X2);
        while (i5 < c1988w0.f6725k) {
            c1964o0.m4026f0(c1988w0.m4072c(i5));
            i5++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m3900x(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1964o0.m4031k0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int iM4018X = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iM4018X += C1964o0.m4018X(((Long) list.get(i6)).longValue());
        }
        c1964o0.m4030j0(iM4018X);
        while (i5 < list.size()) {
            c1964o0.m4032l0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m3901y(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!(list instanceof C1988w0)) {
            if (!z4) {
                while (i5 < list.size()) {
                    c1964o0.m4021a0(i4, ((Integer) list.get(i5)).intValue());
                    i5++;
                }
                return;
            }
            c1964o0.m4028h0(i4, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Integer) list.get(i7)).getClass();
                i6 += 4;
            }
            c1964o0.m4030j0(i6);
            while (i5 < list.size()) {
                c1964o0.m4022b0(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        C1988w0 c1988w0 = (C1988w0) list;
        if (!z4) {
            while (i5 < c1988w0.f6725k) {
                c1964o0.m4021a0(i4, c1988w0.m4072c(i5));
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int i8 = 0;
        for (int i9 = 0; i9 < c1988w0.f6725k; i9++) {
            c1988w0.m4072c(i9);
            i8 += 4;
        }
        c1964o0.m4030j0(i8);
        while (i5 < c1988w0.f6725k) {
            c1964o0.m4022b0(c1988w0.m4072c(i5));
            i5++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m3902z(int i4, List list, C1879G0 c1879g0, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1964o0 c1964o0 = (C1964o0) c1879g0.f6544a;
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                c1964o0.m4023c0(((Long) list.get(i5)).longValue(), i4);
                i5++;
            }
            return;
        }
        c1964o0.m4028h0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Long) list.get(i7)).getClass();
            i6 += 8;
        }
        c1964o0.m4030j0(i6);
        while (i5 < list.size()) {
            c1964o0.m4024d0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }
}
