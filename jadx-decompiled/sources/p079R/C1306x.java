package p079R;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p087T.AbstractC1363k;
import p159k1.C2412i;
import p161k3.C2442a;
import p161k3.C2443b;
import p186q0.C2789o;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: R.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1306x implements ListIterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f4744i;

    /* JADX INFO: renamed from: j */
    public int f4745j;

    /* JADX INFO: renamed from: k */
    public int f4746k;

    /* JADX INFO: renamed from: l */
    public int f4747l;

    /* JADX INFO: renamed from: m */
    public final Object f4748m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1306x(C2789o c2789o, int i4, int i5) {
        this(c2789o, (i5 & 1) != 0 ? 0 : i4, 0, c2789o.f9555l);
        this.f4744i = 3;
    }

    /* JADX INFO: renamed from: a */
    public void m2348a() {
        if (((AbstractList) ((C2442a) this.f4748m).f8466m).modCount != this.f4747l) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f4744i) {
            case 0:
                m2350c();
                C1301s c1301s = (C1301s) this.f4748m;
                c1301s.add(this.f4745j + 1, obj);
                this.f4746k = -1;
                this.f4745j++;
                this.f4747l = c1301s.m2326g();
                return;
            case 1:
                m2348a();
                C2442a c2442a = (C2442a) this.f4748m;
                int i4 = this.f4745j;
                this.f4745j = i4 + 1;
                c2442a.add(i4, obj);
                this.f4746k = -1;
                this.f4747l = ((AbstractList) c2442a).modCount;
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                m2349b();
                C2443b c2443b = (C2443b) this.f4748m;
                int i5 = this.f4745j;
                this.f4745j = i5 + 1;
                c2443b.add(i5, obj);
                this.f4746k = -1;
                this.f4747l = ((AbstractList) c2443b).modCount;
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m2349b() {
        if (((AbstractList) ((C2443b) this.f4748m)).modCount != this.f4747l) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m2350c() {
        if (((C1301s) this.f4748m).m2326g() != this.f4747l) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4744i) {
            case 0:
                return this.f4745j < ((C1301s) this.f4748m).size() - 1;
            case 1:
                return this.f4745j < ((C2442a) this.f4748m).f8464k;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return this.f4745j < ((C2443b) this.f4748m).f8469j;
            default:
                return this.f4745j < this.f4747l;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f4744i) {
            case 0:
                return this.f4745j >= 0;
            case 1:
                return this.f4745j > 0;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return this.f4745j > 0;
            default:
                return this.f4745j > this.f4746k;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f4744i) {
            case 0:
                m2350c();
                int i4 = this.f4745j + 1;
                this.f4746k = i4;
                C1301s c1301s = (C1301s) this.f4748m;
                AbstractC1302t.m2328a(i4, c1301s.size());
                Object obj = c1301s.get(i4);
                this.f4745j = i4;
                return obj;
            case 1:
                m2348a();
                int i5 = this.f4745j;
                C2442a c2442a = (C2442a) this.f4748m;
                if (i5 >= c2442a.f8464k) {
                    throw new NoSuchElementException();
                }
                this.f4745j = i5 + 1;
                this.f4746k = i5;
                return c2442a.f8462i[c2442a.f8463j + i5];
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                m2349b();
                int i6 = this.f4745j;
                C2443b c2443b = (C2443b) this.f4748m;
                if (i6 >= c2443b.f8469j) {
                    throw new NoSuchElementException();
                }
                this.f4745j = i6 + 1;
                this.f4746k = i6;
                return c2443b.f8468i[i6];
            default:
                Object[] objArr = ((C2789o) this.f4748m).f9552i;
                int i7 = this.f4745j;
                this.f4745j = i7 + 1;
                Object obj2 = objArr[i7];
                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (AbstractC1363k) obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f4744i) {
            case 0:
                return this.f4745j + 1;
            case 1:
                return this.f4745j;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return this.f4745j;
            default:
                return this.f4745j - this.f4746k;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f4744i) {
            case 0:
                m2350c();
                int i4 = this.f4745j;
                C1301s c1301s = (C1301s) this.f4748m;
                AbstractC1302t.m2328a(i4, c1301s.size());
                int i5 = this.f4745j;
                this.f4746k = i5;
                Object obj = c1301s.get(i5);
                this.f4745j--;
                return obj;
            case 1:
                m2348a();
                int i6 = this.f4745j;
                if (i6 <= 0) {
                    throw new NoSuchElementException();
                }
                int i7 = i6 - 1;
                this.f4745j = i7;
                this.f4746k = i7;
                C2442a c2442a = (C2442a) this.f4748m;
                return c2442a.f8462i[c2442a.f8463j + i7];
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                m2349b();
                int i8 = this.f4745j;
                if (i8 <= 0) {
                    throw new NoSuchElementException();
                }
                int i9 = i8 - 1;
                this.f4745j = i9;
                this.f4746k = i9;
                return ((C2443b) this.f4748m).f8468i[i9];
            default:
                Object[] objArr = ((C2789o) this.f4748m).f9552i;
                int i10 = this.f4745j - 1;
                this.f4745j = i10;
                Object obj2 = objArr[i10];
                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (AbstractC1363k) obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i4;
        switch (this.f4744i) {
            case 0:
                return this.f4745j;
            case 1:
                i4 = this.f4745j;
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                i4 = this.f4745j;
                break;
            default:
                i4 = this.f4745j - this.f4746k;
                break;
        }
        return i4 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f4744i) {
            case 0:
                m2350c();
                C1301s c1301s = (C1301s) this.f4748m;
                c1301s.remove(this.f4745j);
                this.f4745j--;
                this.f4746k = -1;
                this.f4747l = c1301s.m2326g();
                return;
            case 1:
                C2442a c2442a = (C2442a) this.f4748m;
                m2348a();
                int i4 = this.f4746k;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                c2442a.mo1847c(i4);
                this.f4745j = this.f4746k;
                this.f4746k = -1;
                this.f4747l = ((AbstractList) c2442a).modCount;
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C2443b c2443b = (C2443b) this.f4748m;
                m2349b();
                int i5 = this.f4746k;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                c2443b.mo1847c(i5);
                this.f4745j = this.f4746k;
                this.f4746k = -1;
                this.f4747l = ((AbstractList) c2443b).modCount;
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f4744i) {
            case 0:
                C1301s c1301s = (C1301s) this.f4748m;
                m2350c();
                int i4 = this.f4746k;
                if (i4 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                c1301s.set(i4, obj);
                this.f4747l = c1301s.m2326g();
                return;
            case 1:
                m2348a();
                int i5 = this.f4746k;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C2442a) this.f4748m).set(i5, obj);
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                m2349b();
                int i6 = this.f4746k;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C2443b) this.f4748m).set(i6, obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1306x(C2789o c2789o, int i4, int i5, int i6) {
        this.f4744i = 3;
        this.f4748m = c2789o;
        this.f4745j = i4;
        this.f4746k = i5;
        this.f4747l = i6;
    }

    public C1306x(C2443b c2443b, int i4) {
        this.f4744i = 2;
        this.f4748m = c2443b;
        this.f4745j = i4;
        this.f4746k = -1;
        this.f4747l = ((AbstractList) c2443b).modCount;
    }

    public C1306x(C1301s c1301s, int i4) {
        this.f4744i = 0;
        this.f4748m = c1301s;
        this.f4745j = i4 - 1;
        this.f4746k = -1;
        this.f4747l = c1301s.m2326g();
    }

    public C1306x(C2442a c2442a, int i4) {
        this.f4744i = 1;
        this.f4748m = c2442a;
        this.f4745j = i4;
        this.f4746k = -1;
        this.f4747l = ((AbstractList) c2442a).modCount;
    }
}
