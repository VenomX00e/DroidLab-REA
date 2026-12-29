package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1988w0 extends AbstractC1946i0 implements RandomAccess, InterfaceC1994y0 {

    /* JADX INFO: renamed from: l */
    public static final int[] f6722l;

    /* JADX INFO: renamed from: m */
    public static final C1988w0 f6723m;

    /* JADX INFO: renamed from: j */
    public int[] f6724j;

    /* JADX INFO: renamed from: k */
    public int f6725k;

    static {
        int[] iArr = new int[0];
        f6722l = iArr;
        f6723m = new C1988w0(iArr, 0, false);
    }

    public C1988w0(int[] iArr, int i4, boolean z4) {
        super(z4);
        this.f6724j = iArr;
        this.f6725k = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1997z0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC1997z0 mo3874a(int i4) {
        if (i4 >= this.f6725k) {
            return new C1988w0(i4 == 0 ? f6722l : Arrays.copyOf(this.f6724j, i4), this.f6725k, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i5;
        int iIntValue = ((Integer) obj).intValue();
        m3989b();
        if (i4 < 0 || i4 > (i5 = this.f6725k)) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, this.f6725k, "Index:", ", Size:"));
        }
        int i6 = i4 + 1;
        int[] iArr = this.f6724j;
        int length = iArr.length;
        if (i5 < length) {
            System.arraycopy(iArr, i4, iArr, i6, i5 - i4);
        } else {
            int[] iArr2 = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f6724j, 0, iArr2, 0, i4);
            System.arraycopy(this.f6724j, i4, iArr2, i6, this.f6725k - i4);
            this.f6724j = iArr2;
        }
        this.f6724j[i4] = iIntValue;
        this.f6725k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1946i0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m3989b();
        Charset charset = AbstractC1861A0.f6498a;
        collection.getClass();
        if (!(collection instanceof C1988w0)) {
            return super.addAll(collection);
        }
        C1988w0 c1988w0 = (C1988w0) collection;
        int i4 = c1988w0.f6725k;
        if (i4 == 0) {
            return false;
        }
        int i5 = this.f6725k;
        if (Integer.MAX_VALUE - i5 < i4) {
            throw new OutOfMemoryError();
        }
        int i6 = i5 + i4;
        int[] iArr = this.f6724j;
        if (i6 > iArr.length) {
            this.f6724j = Arrays.copyOf(iArr, i6);
        }
        System.arraycopy(c1988w0.f6724j, 0, this.f6724j, this.f6725k, c1988w0.f6725k);
        this.f6725k = i6;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final int m4072c(int i4) {
        m4074f(i4);
        return this.f6724j[i4];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m4073d(int i4) {
        m3989b();
        int i5 = this.f6725k;
        int length = this.f6724j.length;
        if (i5 == length) {
            int[] iArr = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f6724j, 0, iArr, 0, this.f6725k);
            this.f6724j = iArr;
        }
        int[] iArr2 = this.f6724j;
        int i6 = this.f6725k;
        this.f6725k = i6 + 1;
        iArr2[i6] = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1946i0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1988w0)) {
            return super.equals(obj);
        }
        C1988w0 c1988w0 = (C1988w0) obj;
        if (this.f6725k != c1988w0.f6725k) {
            return false;
        }
        int[] iArr = c1988w0.f6724j;
        for (int i4 = 0; i4 < this.f6725k; i4++) {
            if (this.f6724j[i4] != iArr[i4]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m4074f(int i4) {
        if (i4 < 0 || i4 >= this.f6725k) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, this.f6725k, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i4) {
        m4074f(i4);
        return Integer.valueOf(this.f6724j[i4]);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1946i0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = 1;
        for (int i5 = 0; i5 < this.f6725k; i5++) {
            i4 = (i4 * 31) + this.f6724j[i5];
        }
        return i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i4 = this.f6725k;
        for (int i5 = 0; i5 < i4; i5++) {
            if (this.f6724j[i5] == iIntValue) {
                return i5;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1946i0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        m3989b();
        m4074f(i4);
        int[] iArr = this.f6724j;
        int i5 = iArr[i4];
        int i6 = this.f6725k;
        if (i4 < i6 - 1) {
            System.arraycopy(iArr, i4 + 1, iArr, i4, (i6 - i4) - 1);
        }
        this.f6725k--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i5);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i5) {
        m3989b();
        if (i5 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f6724j;
        System.arraycopy(iArr, i5, iArr, i4, this.f6725k - i5);
        this.f6725k -= i5 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m3989b();
        m4074f(i4);
        int[] iArr = this.f6724j;
        int i5 = iArr[i4];
        iArr[i4] = iIntValue;
        return Integer.valueOf(i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6725k;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m4073d(((Integer) obj).intValue());
        return true;
    }
}
