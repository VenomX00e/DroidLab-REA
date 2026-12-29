package p009B3;

import java.util.Iterator;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: B3.b */
/* JADX INFO: loaded from: classes.dex */
public class C0042b implements Iterable, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final int f107i;

    /* JADX INFO: renamed from: j */
    public final int f108j;

    /* JADX INFO: renamed from: k */
    public final int f109k;

    public C0042b(int i4, int i5, int i6) {
        if (i6 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i6 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f107i = i4;
        if (i6 > 0) {
            if (i4 < i5) {
                int i7 = i5 % i6;
                int i8 = i4 % i6;
                int i9 = ((i7 < 0 ? i7 + i6 : i7) - (i8 < 0 ? i8 + i6 : i8)) % i6;
                i5 -= i9 < 0 ? i9 + i6 : i9;
            }
        } else {
            if (i6 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i4 > i5) {
                int i10 = -i6;
                int i11 = i4 % i10;
                int i12 = i5 % i10;
                int i13 = ((i11 < 0 ? i11 + i10 : i11) - (i12 < 0 ? i12 + i10 : i12)) % i10;
                i5 += i13 < 0 ? i13 + i10 : i13;
            }
        }
        this.f108j = i5;
        this.f109k = i6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0042b)) {
            return false;
        }
        if (isEmpty() && ((C0042b) obj).isEmpty()) {
            return true;
        }
        C0042b c0042b = (C0042b) obj;
        return this.f107i == c0042b.f107i && this.f108j == c0042b.f108j && this.f109k == c0042b.f109k;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f107i * 31) + this.f108j) * 31) + this.f109k;
    }

    public boolean isEmpty() {
        int i4 = this.f109k;
        int i5 = this.f108j;
        int i6 = this.f107i;
        if (i4 > 0) {
            return i6 > i5;
        }
        return i6 < i5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0043c(this.f107i, this.f108j, this.f109k);
    }

    public String toString() {
        StringBuilder sb;
        int i4 = this.f108j;
        int i5 = this.f107i;
        int i6 = this.f109k;
        if (i6 > 0) {
            sb = new StringBuilder();
            sb.append(i5);
            sb.append("..");
            sb.append(i4);
            sb.append(" step ");
            sb.append(i6);
        } else {
            sb = new StringBuilder();
            sb.append(i5);
            sb.append(" downTo ");
            sb.append(i4);
            sb.append(" step ");
            sb.append(-i6);
        }
        return sb.toString();
    }
}
