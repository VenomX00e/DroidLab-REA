package p176o;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.I */
/* JADX INFO: loaded from: classes.dex */
public class C2590I {

    /* JADX INFO: renamed from: i */
    public int[] f8886i;

    /* JADX INFO: renamed from: j */
    public Object[] f8887j;

    /* JADX INFO: renamed from: k */
    public int f8888k;

    public C2590I(int i4) {
        this.f8886i = i4 == 0 ? AbstractC2673a.f9075a : new int[i4];
        this.f8887j = i4 == 0 ? AbstractC2673a.f9077c : new Object[i4 << 1];
    }

    /* JADX INFO: renamed from: a */
    public final int m5002a(Object obj) {
        int i4 = this.f8888k * 2;
        Object[] objArr = this.f8887j;
        if (obj == null) {
            for (int i5 = 1; i5 < i4; i5 += 2) {
                if (objArr[i5] == null) {
                    return i5 >> 1;
                }
            }
            return -1;
        }
        for (int i6 = 1; i6 < i4; i6 += 2) {
            if (obj.equals(objArr[i6])) {
                return i6 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final int m5003b(int i4, Object obj) {
        int i5 = this.f8888k;
        if (i5 == 0) {
            return -1;
        }
        int iM5132a = AbstractC2673a.m5132a(i5, i4, this.f8886i);
        if (iM5132a < 0 || AbstractC3284h.m5894a(obj, this.f8887j[iM5132a << 1])) {
            return iM5132a;
        }
        int i6 = iM5132a + 1;
        while (i6 < i5 && this.f8886i[i6] == i4) {
            if (AbstractC3284h.m5894a(obj, this.f8887j[i6 << 1])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = iM5132a - 1; i7 >= 0 && this.f8886i[i7] == i4; i7--) {
            if (AbstractC3284h.m5894a(obj, this.f8887j[i7 << 1])) {
                return i7;
            }
        }
        return ~i6;
    }

    /* JADX INFO: renamed from: c */
    public final int m5004c(Object obj) {
        return obj == null ? m5005d() : m5003b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.f8888k > 0) {
            this.f8886i = AbstractC2673a.f9075a;
            this.f8887j = AbstractC2673a.f9077c;
            this.f8888k = 0;
        }
        if (this.f8888k > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m5004c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m5002a(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m5005d() {
        int i4 = this.f8888k;
        if (i4 == 0) {
            return -1;
        }
        int iM5132a = AbstractC2673a.m5132a(i4, 0, this.f8886i);
        if (iM5132a < 0 || this.f8887j[iM5132a << 1] == null) {
            return iM5132a;
        }
        int i5 = iM5132a + 1;
        while (i5 < i4 && this.f8886i[i5] == 0) {
            if (this.f8887j[i5 << 1] == null) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iM5132a - 1; i6 >= 0 && this.f8886i[i6] == 0; i6--) {
            if (this.f8887j[i6 << 1] == null) {
                return i6;
            }
        }
        return ~i5;
    }

    /* JADX INFO: renamed from: e */
    public final Object m5006e(int i4) {
        boolean z4 = false;
        if (i4 >= 0 && i4 < this.f8888k) {
            z4 = true;
        }
        if (z4) {
            return this.f8887j[i4 << 1];
        }
        AbstractC2673a.m5134c("Expected index to be within 0..size()-1, but was " + i4);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C2590I) {
                int i4 = this.f8888k;
                if (i4 != ((C2590I) obj).f8888k) {
                    return false;
                }
                C2590I c2590i = (C2590I) obj;
                for (int i5 = 0; i5 < i4; i5++) {
                    Object objM5006e = m5006e(i5);
                    Object objM5009h = m5009h(i5);
                    Object obj2 = c2590i.get(objM5006e);
                    if (objM5009h == null) {
                        if (obj2 != null || !c2590i.containsKey(objM5006e)) {
                            return false;
                        }
                    } else if (!objM5009h.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f8888k != ((Map) obj).size()) {
                return false;
            }
            int i6 = this.f8888k;
            for (int i7 = 0; i7 < i6; i7++) {
                Object objM5006e2 = m5006e(i7);
                Object objM5009h2 = m5009h(i7);
                Object obj3 = ((Map) obj).get(objM5006e2);
                if (objM5009h2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objM5006e2)) {
                        return false;
                    }
                } else if (!objM5009h2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Object m5007f(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f8888k)) {
            AbstractC2673a.m5134c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        Object[] objArr = this.f8887j;
        int i6 = i4 << 1;
        Object obj = objArr[i6 + 1];
        if (i5 <= 1) {
            clear();
            return obj;
        }
        int i7 = i5 - 1;
        int[] iArr = this.f8886i;
        if (iArr.length <= 8 || i5 >= iArr.length / 3) {
            if (i4 < i7) {
                int i8 = i4 + 1;
                AbstractC2348k.m4532n0(i4, i8, i5, iArr, iArr);
                Object[] objArr2 = this.f8887j;
                AbstractC2348k.m4533o0(objArr2, objArr2, i6, i8 << 1, i5 << 1);
            }
            Object[] objArr3 = this.f8887j;
            int i9 = i7 << 1;
            objArr3[i9] = null;
            objArr3[i9 + 1] = null;
        } else {
            int i10 = i5 > 8 ? i5 + (i5 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f8886i = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8887j, i10 << 1);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f8887j = objArrCopyOf;
            if (i5 != this.f8888k) {
                throw new ConcurrentModificationException();
            }
            if (i4 > 0) {
                AbstractC2348k.m4532n0(0, 0, i4, iArr, this.f8886i);
                AbstractC2348k.m4533o0(objArr, this.f8887j, 0, 0, i6);
            }
            if (i4 < i7) {
                int i11 = i4 + 1;
                AbstractC2348k.m4532n0(i4, i11, i5, iArr, this.f8886i);
                AbstractC2348k.m4533o0(objArr, this.f8887j, i6, i11 << 1, i5 << 1);
            }
        }
        if (i5 != this.f8888k) {
            throw new ConcurrentModificationException();
        }
        this.f8888k = i7;
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public final Object m5008g(int i4, Object obj) {
        boolean z4 = false;
        if (i4 >= 0 && i4 < this.f8888k) {
            z4 = true;
        }
        if (!z4) {
            AbstractC2673a.m5134c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        int i5 = (i4 << 1) + 1;
        Object[] objArr = this.f8887j;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int iM5004c = m5004c(obj);
        if (iM5004c >= 0) {
            return this.f8887j[(iM5004c << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iM5004c = m5004c(obj);
        return iM5004c >= 0 ? this.f8887j[(iM5004c << 1) + 1] : obj2;
    }

    /* JADX INFO: renamed from: h */
    public final Object m5009h(int i4) {
        boolean z4 = false;
        if (i4 >= 0 && i4 < this.f8888k) {
            z4 = true;
        }
        if (z4) {
            return this.f8887j[(i4 << 1) + 1];
        }
        AbstractC2673a.m5134c("Expected index to be within 0..size()-1, but was " + i4);
        throw null;
    }

    public final int hashCode() {
        int[] iArr = this.f8886i;
        Object[] objArr = this.f8887j;
        int i4 = this.f8888k;
        int i5 = 1;
        int i6 = 0;
        int iHashCode = 0;
        while (i6 < i4) {
            Object obj = objArr[i5];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i6];
            i6++;
            i5 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.f8888k <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i4 = this.f8888k;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iM5003b = obj != null ? m5003b(iHashCode, obj) : m5005d();
        if (iM5003b >= 0) {
            int i5 = (iM5003b << 1) + 1;
            Object[] objArr = this.f8887j;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        int i6 = ~iM5003b;
        int[] iArr = this.f8886i;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f8886i = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8887j, i7 << 1);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f8887j = objArrCopyOf;
            if (i4 != this.f8888k) {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr2 = this.f8886i;
            int i8 = i6 + 1;
            AbstractC2348k.m4532n0(i8, i6, i4, iArr2, iArr2);
            Object[] objArr2 = this.f8887j;
            AbstractC2348k.m4533o0(objArr2, objArr2, i8 << 1, i6 << 1, this.f8888k << 1);
        }
        int i9 = this.f8888k;
        if (i4 == i9) {
            int[] iArr3 = this.f8886i;
            if (i6 < iArr3.length) {
                iArr3[i6] = iHashCode;
                Object[] objArr3 = this.f8887j;
                int i10 = i6 << 1;
                objArr3[i10] = obj;
                objArr3[i10 + 1] = obj2;
                this.f8888k = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iM5004c = m5004c(obj);
        if (iM5004c >= 0) {
            return m5007f(iM5004c);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iM5004c = m5004c(obj);
        if (iM5004c >= 0) {
            return m5008g(iM5004c, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f8888k;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8888k * 28);
        sb.append('{');
        int i4 = this.f8888k;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object objM5006e = m5006e(i5);
            if (objM5006e != sb) {
                sb.append(objM5006e);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objM5009h = m5009h(i5);
            if (objM5009h != sb) {
                sb.append(objM5009h);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iM5004c = m5004c(obj);
        if (iM5004c < 0 || !AbstractC3284h.m5894a(obj2, m5009h(iM5004c))) {
            return false;
        }
        m5007f(iM5004c);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iM5004c = m5004c(obj);
        if (iM5004c < 0 || !AbstractC3284h.m5894a(obj2, m5009h(iM5004c))) {
            return false;
        }
        m5008g(iM5004c, obj3);
        return true;
    }
}
