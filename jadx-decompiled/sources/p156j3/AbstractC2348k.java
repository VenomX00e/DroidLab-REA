package p156j3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: j3.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2348k extends AbstractC3457a {
    /* JADX INFO: renamed from: m0 */
    public static List m4531m0(Object[] objArr) {
        AbstractC3284h.m5898e(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        AbstractC3284h.m5897d(listAsList, "asList(...)");
        return listAsList;
    }

    /* JADX INFO: renamed from: n0 */
    public static void m4532n0(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        AbstractC3284h.m5898e(iArr, "<this>");
        AbstractC3284h.m5898e(iArr2, "destination");
        System.arraycopy(iArr, i5, iArr2, i4, i6 - i5);
    }

    /* JADX INFO: renamed from: o0 */
    public static void m4533o0(Object[] objArr, Object[] objArr2, int i4, int i5, int i6) {
        AbstractC3284h.m5898e(objArr, "<this>");
        AbstractC3284h.m5898e(objArr2, "destination");
        System.arraycopy(objArr, i5, objArr2, i4, i6 - i5);
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ void m4534p0(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = iArr.length;
        }
        m4532n0(i4, 0, i5, iArr, iArr2);
    }

    /* JADX INFO: renamed from: q0 */
    public static /* synthetic */ void m4535q0(Object[] objArr, Object[] objArr2, int i4, int i5, int i6) {
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        m4533o0(objArr, objArr2, 0, i4, i5);
    }

    /* JADX INFO: renamed from: r0 */
    public static Object[] m4536r0(Object[] objArr, int i4, int i5) {
        AbstractC3284h.m5898e(objArr, "<this>");
        int length = objArr.length;
        if (i5 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i4, i5);
            AbstractC3284h.m5897d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i5 + ") is greater than size (" + length + ").");
    }

    /* JADX INFO: renamed from: s0 */
    public static void m4537s0(Object[] objArr, int i4, int i5) {
        AbstractC3284h.m5898e(objArr, "<this>");
        Arrays.fill(objArr, i4, i5, (Object) null);
    }

    /* JADX INFO: renamed from: t0 */
    public static void m4538t0(long[] jArr) {
        int length = jArr.length;
        AbstractC3284h.m5898e(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    /* JADX INFO: renamed from: u0 */
    public static ArrayList m4539u0(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v0 */
    public static int m4540v0(Object[] objArr, Object obj) {
        int i4 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i4 < length) {
                if (objArr[i4] == null) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i4 < length2) {
            if (obj.equals(objArr[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: w0 */
    public static List m4541w0(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new C2346i(objArr, false)) : AbstractC2350m.m4591t(objArr[0]);
        }
        return C2357t.f8136i;
    }
}
