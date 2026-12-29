package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.V */
/* JADX INFO: loaded from: classes.dex */
public final class C1686V extends AbstractC1693b implements RandomAccess {

    /* JADX INFO: renamed from: l */
    public static final C1686V f5938l = new C1686V(new Object[0], 0, false);

    /* JADX INFO: renamed from: j */
    public Object[] f5939j;

    /* JADX INFO: renamed from: k */
    public int f5940k;

    public C1686V(Object[] objArr, int i4, boolean z4) {
        this.f5957i = z4;
        this.f5939j = objArr;
        this.f5940k = i4;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m3417b();
        int i4 = this.f5940k;
        Object[] objArr = this.f5939j;
        if (i4 == objArr.length) {
            this.f5939j = Arrays.copyOf(objArr, ((i4 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f5939j;
        int i5 = this.f5940k;
        this.f5940k = i5 + 1;
        objArr2[i5] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m3378c(int i4) {
        if (i4 < 0 || i4 >= this.f5940k) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "Index:", ", Size:");
            sbM2668r.append(this.f5940k);
            throw new IndexOutOfBoundsException(sbM2668r.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public final C1686V m3379d(int i4) {
        if (i4 >= this.f5940k) {
            return new C1686V(Arrays.copyOf(this.f5939j, i4), this.f5940k, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        m3378c(i4);
        return this.f5939j[i4];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1693b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        m3417b();
        m3378c(i4);
        Object[] objArr = this.f5939j;
        Object obj = objArr[i4];
        int i5 = this.f5940k;
        if (i4 < i5 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i5 - i4) - 1);
        }
        this.f5940k--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        m3417b();
        m3378c(i4);
        Object[] objArr = this.f5939j;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5940k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i5;
        m3417b();
        if (i4 >= 0 && i4 <= (i5 = this.f5940k)) {
            Object[] objArr = this.f5939j;
            if (i5 < objArr.length) {
                System.arraycopy(objArr, i4, objArr, i4 + 1, i5 - i4);
            } else {
                Object[] objArr2 = new Object[((i5 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i4);
                System.arraycopy(this.f5939j, i4, objArr2, i4 + 1, this.f5940k - i4);
                this.f5939j = objArr2;
            }
            this.f5939j[i4] = obj;
            this.f5940k++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "Index:", ", Size:");
        sbM2668r.append(this.f5940k);
        throw new IndexOutOfBoundsException(sbM2668r.toString());
    }
}
