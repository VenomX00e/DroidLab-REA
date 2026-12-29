package p006B0;

import java.util.Map;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: B0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0031c {

    /* JADX INFO: renamed from: a */
    public int[] f78a;

    /* JADX INFO: renamed from: b */
    public Object[] f79b;

    /* JADX INFO: renamed from: c */
    public int f80c;

    /* JADX INFO: renamed from: a */
    public final int m71a(int i4, Object obj) {
        int i5;
        int i6 = this.f80c;
        if (i6 == 0) {
            return -1;
        }
        int[] iArr = this.f78a;
        int i7 = i6 - 1;
        int i8 = 0;
        while (true) {
            if (i8 > i7) {
                i5 = ~i8;
                break;
            }
            i5 = (i8 + i7) >>> 1;
            int i9 = iArr[i5];
            if (i9 >= i4) {
                if (i9 <= i4) {
                    break;
                }
                i7 = i5 - 1;
            } else {
                i8 = i5 + 1;
            }
        }
        if (i5 < 0 || AbstractC3284h.m5894a(obj, this.f79b[i5 << 1])) {
            return i5;
        }
        int i10 = i5 + 1;
        while (i10 < i6 && this.f78a[i10] == i4) {
            if (AbstractC3284h.m5894a(obj, this.f79b[i10 << 1])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = i5 - 1; i11 >= 0 && this.f78a[i11] == i4; i11--) {
            if (AbstractC3284h.m5894a(obj, this.f79b[i11 << 1])) {
                return i11;
            }
        }
        return ~i10;
    }

    /* JADX INFO: renamed from: b */
    public final int m72b() {
        int i4;
        int i5 = this.f80c;
        if (i5 == 0) {
            return -1;
        }
        int[] iArr = this.f78a;
        int i6 = i5 - 1;
        int i7 = 0;
        while (true) {
            if (i7 > i6) {
                i4 = ~i7;
                break;
            }
            i4 = (i7 + i6) >>> 1;
            int i8 = iArr[i4];
            if (i8 >= 0) {
                if (i8 <= 0) {
                    break;
                }
                i6 = i4 - 1;
            } else {
                i7 = i4 + 1;
            }
        }
        if (i4 < 0 || this.f79b[i4 << 1] == null) {
            return i4;
        }
        int i9 = i4 + 1;
        while (i9 < i5 && this.f78a[i9] == 0) {
            if (this.f79b[i9 << 1] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = i4 - 1; i10 >= 0 && this.f78a[i10] == 0; i10--) {
            if (this.f79b[i10 << 1] == null) {
                return i10;
            }
        }
        return ~i9;
    }

    public final boolean equals(Object obj) {
        int i4;
        if (this != obj) {
            try {
                if (!(obj instanceof C0031c)) {
                    if ((obj instanceof Map) && this.f80c == ((Map) obj).size()) {
                        int i5 = this.f80c;
                        for (0; i4 < i5; i4 + 1) {
                            Object[] objArr = this.f79b;
                            int i6 = i4 << 1;
                            Object obj2 = objArr[i6];
                            Object obj3 = objArr[i6 + 1];
                            Object obj4 = ((Map) obj).get(obj2);
                            if (obj3 == null) {
                                i4 = (obj4 == null && ((Map) obj).containsKey(obj2)) ? i4 + 1 : 0;
                            } else if (obj3.equals(obj4)) {
                            }
                        }
                    }
                    return false;
                }
                C0031c c0031c = (C0031c) obj;
                int i7 = this.f80c;
                if (i7 == c0031c.f80c) {
                    for (int i8 = 0; i8 < i7; i8++) {
                        Object[] objArr2 = this.f79b;
                        int i9 = i8 << 1;
                        Object obj5 = objArr2[i9];
                        Object obj6 = objArr2[i9 + 1];
                        int iM72b = obj5 == null ? c0031c.m72b() : c0031c.m71a(obj5.hashCode(), obj5);
                        Object obj7 = iM72b >= 0 ? c0031c.f79b[(iM72b << 1) + 1] : null;
                        if (obj6 == null) {
                            if (obj7 == null) {
                                if ((obj5 == null ? c0031c.m72b() : c0031c.m71a(obj5.hashCode(), obj5)) >= 0) {
                                }
                            }
                        } else if (obj6.equals(obj7)) {
                        }
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return true;
    }

    public final int hashCode() {
        int[] iArr = this.f78a;
        Object[] objArr = this.f79b;
        int i4 = this.f80c;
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

    public final String toString() {
        int i4 = this.f80c;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i4 * 28);
        sb.append('{');
        int i5 = this.f80c;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            int i7 = i6 << 1;
            Object obj = this.f79b[i7];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f79b[i7 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
