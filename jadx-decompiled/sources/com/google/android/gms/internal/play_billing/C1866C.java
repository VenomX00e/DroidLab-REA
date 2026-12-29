package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p079R.C1305w;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.C */
/* JADX INFO: loaded from: classes.dex */
public final class C1866C implements Map, Serializable {

    /* JADX INFO: renamed from: o */
    public static final C1866C f6503o = new C1866C(0, null, new Object[0]);

    /* JADX INFO: renamed from: i */
    public transient C1996z f6504i;

    /* JADX INFO: renamed from: j */
    public transient C1860A f6505j;

    /* JADX INFO: renamed from: k */
    public transient C1863B f6506k;

    /* JADX INFO: renamed from: l */
    public final transient Object f6507l;

    /* JADX INFO: renamed from: m */
    public final transient Object[] f6508m;

    /* JADX INFO: renamed from: n */
    public final transient int f6509n;

    public C1866C(int i4, Object obj, Object[] objArr) {
        this.f6507l = obj;
        this.f6508m = objArr;
        this.f6509n = i4;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01be  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /* JADX INFO: renamed from: a */
    public static C1866C m3810a(int i4, Object[] objArr, C1305w c1305w) {
        int iHighestOneBit;
        boolean z4;
        int i5;
        char c2;
        ?? r4;
        char c4;
        short[] sArr;
        boolean z5;
        int i6;
        ?? r16;
        boolean z6;
        ?? r5;
        Object[] objArr2;
        C1981u c1981u;
        boolean z7;
        int i7 = i4;
        Object[] objArrCopyOf = objArr;
        if (i7 == 0) {
            return f6503o;
        }
        C1981u c1981u2 = null;
        ?? r6 = 0;
        C1981u c1981u3 = null;
        C1981u c1981u4 = null;
        boolean z8 = false;
        int i8 = 1;
        if (i7 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new C1866C(1, null, objArrCopyOf);
        }
        AbstractC1541a.m2820b0(i7, objArrCopyOf.length >> 1);
        char c5 = 2;
        int iMax = Math.max(i7, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i7 != 1) {
            int i9 = iHighestOneBit - 1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i10 = 0;
                int i11 = 0;
                while (i10 < i7) {
                    int i12 = i11 + i11;
                    int i13 = i10 + i10;
                    Object obj = objArrCopyOf[i13];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i13 ^ i8];
                    Objects.requireNonNull(obj2);
                    int iM6031Z = AbstractC3457a.m6031Z(obj.hashCode());
                    while (true) {
                        int i14 = iM6031Z & i9;
                        z5 = z8;
                        i6 = i8;
                        int i15 = bArr[i14] & 255;
                        if (i15 == 255) {
                            bArr[i14] = (byte) i12;
                            if (i11 < i10) {
                                objArrCopyOf[i12] = obj;
                                objArrCopyOf[i12 ^ 1] = obj2;
                            }
                            i11++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i15 == true ? 1 : 0])) {
                            int i16 = ~i15;
                            Object obj3 = objArrCopyOf[i16 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            C1981u c1981u5 = new C1981u(obj, obj2, obj3);
                            objArrCopyOf[i16 == true ? 1 : 0] = obj2;
                            c1981u3 = c1981u5;
                            break;
                        }
                        iM6031Z = i14 + 1;
                        z8 = z5;
                        i8 = i6;
                    }
                    i10++;
                    z8 = z5;
                    i8 = i6;
                }
                z4 = z8;
                i5 = i8;
                if (i11 == i7) {
                    c2 = 2;
                    r4 = bArr;
                    r16 = z4;
                } else {
                    sArr = new Object[3];
                    sArr[z4 ? 1 : 0] = bArr;
                    sArr[i5] = Integer.valueOf(i11);
                    sArr[2] = c1981u3;
                    r6 = sArr;
                    z7 = z4;
                }
            } else {
                z4 = false;
                i5 = 1;
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i17 = 0;
                    for (int i18 = 0; i18 < i7; i18++) {
                        int i19 = i17 + i17;
                        int i20 = i18 + i18;
                        Object obj4 = objArrCopyOf[i20];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i20 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iM6031Z2 = AbstractC3457a.m6031Z(obj4.hashCode());
                        while (true) {
                            int i21 = iM6031Z2 & i9;
                            char c6 = (char) sArr[i21];
                            if (c6 == 65535) {
                                sArr[i21] = (short) i19;
                                if (i17 < i18) {
                                    objArrCopyOf[i19] = obj4;
                                    objArrCopyOf[i19 ^ 1] = obj5;
                                }
                                i17++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[c6])) {
                                int i22 = c6 ^ 1;
                                Object obj6 = objArrCopyOf[i22 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                C1981u c1981u6 = new C1981u(obj4, obj5, obj6);
                                objArrCopyOf[i22 == true ? 1 : 0] = obj5;
                                c1981u4 = c1981u6;
                                break;
                            }
                            iM6031Z2 = i21 + 1;
                        }
                    }
                    if (i17 == i7) {
                        r6 = sArr;
                        z7 = z4;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i17), c1981u4};
                        z7 = z4;
                    }
                } else {
                    int[] iArr = new int[iHighestOneBit];
                    Arrays.fill(iArr, -1);
                    int i23 = 0;
                    int i24 = 0;
                    while (i23 < i7) {
                        int i25 = i24 + i24;
                        int i26 = i23 + i23;
                        Object obj7 = objArrCopyOf[i26];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i26 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iM6031Z3 = AbstractC3457a.m6031Z(obj7.hashCode());
                        while (true) {
                            int i27 = iM6031Z3 & i9;
                            int i28 = iArr[i27];
                            if (i28 == -1) {
                                iArr[i27] = i25;
                                if (i24 < i23) {
                                    objArrCopyOf[i25] = obj7;
                                    objArrCopyOf[i25 ^ 1] = obj8;
                                }
                                i24++;
                                c4 = c5;
                                break;
                            }
                            c4 = c5;
                            if (obj7.equals(objArrCopyOf[i28])) {
                                int i29 = i28 ^ 1;
                                Object obj9 = objArrCopyOf[i29];
                                Objects.requireNonNull(obj9);
                                C1981u c1981u7 = new C1981u(obj7, obj8, obj9);
                                objArrCopyOf[i29] = obj8;
                                c1981u2 = c1981u7;
                                break;
                            }
                            iM6031Z3 = i27 + 1;
                            c5 = c4;
                        }
                        i23++;
                        c5 = c4;
                    }
                    c2 = c5;
                    if (i24 == i7) {
                        r4 = iArr;
                        r16 = z4;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i24);
                        objArr3[c2] = c1981u2;
                        r4 = objArr3;
                        r16 = z4;
                    }
                }
            }
            z6 = r4 instanceof Object[];
            r5 = r4;
            if (z6) {
                objArr2 = (Object[]) r4;
                c1981u = (C1981u) objArr2[c2];
                if (c1305w != null) {
                    throw c1981u.m4044a();
                }
                c1305w.f4743c = c1981u;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i5]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                r5 = obj10;
                i7 = iIntValue;
            }
            return new C1866C(i7, r5, objArrCopyOf);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        z7 = false;
        i7 = 1;
        i5 = 1;
        c2 = 2;
        r4 = r6;
        r16 = z7;
        z6 = r4 instanceof Object[];
        r5 = r4;
        if (z6) {
            objArr2 = (Object[]) r4;
            c1981u = (C1981u) objArr2[c2];
            if (c1305w != null) {
                throw c1981u.m4044a();
            }
            c1305w.f4743c = c1981u;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i5]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r5 = obj11;
            i7 = iIntValue2;
        }
        return new C1866C(i7, r5, objArrCopyOf);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        C1863B c1863b = this.f6506k;
        if (c1863b == null) {
            c1863b = new C1863B(this.f6508m, 1, this.f6509n);
            this.f6506k = c1863b;
        }
        return c1863b.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C1996z c1996z = this.f6504i;
        if (c1996z != null) {
            return c1996z;
        }
        C1996z c1996z2 = new C1996z(this, this.f6508m, this.f6509n);
        this.f6504i = c1996z2;
        return c1996z2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i4 = this.f6509n;
            Object[] objArr = this.f6508m;
            if (i4 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f6507l;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iM6031Z = AbstractC3457a.m6031Z(obj.hashCode());
                    while (true) {
                        int i5 = iM6031Z & length;
                        int i6 = bArr[i5] & 255;
                        if (i6 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i6])) {
                            obj2 = objArr[i6 ^ 1];
                        } else {
                            iM6031Z = i5 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iM6031Z2 = AbstractC3457a.m6031Z(obj.hashCode());
                    while (true) {
                        int i7 = iM6031Z2 & length2;
                        char c2 = (char) sArr[i7];
                        if (c2 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c2])) {
                            obj2 = objArr[c2 ^ 1];
                        } else {
                            iM6031Z2 = i7 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iM6031Z3 = AbstractC3457a.m6031Z(obj.hashCode());
                    while (true) {
                        int i8 = iM6031Z3 & length3;
                        int i9 = iArr[i8];
                        if (i9 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i9])) {
                            obj2 = objArr[i9 ^ 1];
                        } else {
                            iM6031Z3 = i8 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C1996z c1996z = this.f6504i;
        if (c1996z == null) {
            c1996z = new C1996z(this, this.f6508m, this.f6509n);
            this.f6504i = c1996z;
        }
        Iterator it = c1996z.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1860A c1860a = this.f6505j;
        if (c1860a != null) {
            return c1860a;
        }
        C1860A c1860a2 = new C1860A(this, new C1863B(this.f6508m, 0, this.f6509n));
        this.f6505j = c1860a2;
        return c1860a2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f6509n;
    }

    public final String toString() {
        int i4 = this.f6509n;
        if (i4 < 0) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "size cannot be negative but was: "));
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i4) * 8, 1073741824L));
        sb.append('{');
        boolean z4 = true;
        for (Map.Entry entry : (C1996z) entrySet()) {
            if (!z4) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z4 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C1863B c1863b = this.f6506k;
        if (c1863b != null) {
            return c1863b;
        }
        C1863B c1863b2 = new C1863B(this.f6508m, 1, this.f6509n);
        this.f6506k = c1863b2;
        return c1863b2;
    }
}
