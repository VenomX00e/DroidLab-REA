package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.P0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1901P0 extends AbstractC1946i0 implements RandomAccess {

    /* JADX INFO: renamed from: l */
    public static final Object[] f6598l;

    /* JADX INFO: renamed from: m */
    public static final C1901P0 f6599m;

    /* JADX INFO: renamed from: j */
    public Object[] f6600j;

    /* JADX INFO: renamed from: k */
    public int f6601k;

    static {
        Object[] objArr = new Object[0];
        f6598l = objArr;
        f6599m = new C1901P0(objArr, 0, false);
    }

    public C1901P0(Object[] objArr, int i4, boolean z4) {
        super(z4);
        this.f6600j = objArr;
        this.f6601k = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1997z0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC1997z0 mo3874a(int i4) {
        if (i4 >= this.f6601k) {
            return new C1901P0(i4 == 0 ? f6598l : Arrays.copyOf(this.f6600j, i4), this.f6601k, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i5;
        m3989b();
        if (i4 < 0 || i4 > (i5 = this.f6601k)) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, this.f6601k, "Index:", ", Size:"));
        }
        int i6 = i4 + 1;
        Object[] objArr = this.f6600j;
        int length = objArr.length;
        if (i5 < length) {
            System.arraycopy(objArr, i4, objArr, i6, i5 - i4);
        } else {
            Object[] objArr2 = new Object[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f6600j, 0, objArr2, 0, i4);
            System.arraycopy(this.f6600j, i4, objArr2, i6, this.f6601k - i4);
            this.f6600j = objArr2;
        }
        this.f6600j[i4] = obj;
        this.f6601k++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: c */
    public final void m3875c(int i4) {
        if (i4 < 0 || i4 >= this.f6601k) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, this.f6601k, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        m3875c(i4);
        return this.f6600j[i4];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1946i0, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        m3989b();
        m3875c(i4);
        Object[] objArr = this.f6600j;
        Object obj = objArr[i4];
        int i5 = this.f6601k;
        if (i4 < i5 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i5 - i4) - 1);
        }
        this.f6601k--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        m3989b();
        m3875c(i4);
        Object[] objArr = this.f6600j;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6601k;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m3989b();
        int i4 = this.f6601k;
        int length = this.f6600j.length;
        if (i4 == length) {
            this.f6600j = Arrays.copyOf(this.f6600j, Math.max(((length * 3) / 2) + 1, 10));
        }
        Object[] objArr = this.f6600j;
        int i5 = this.f6601k;
        this.f6601k = i5 + 1;
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
