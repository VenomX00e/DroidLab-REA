package p054L;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: L.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1007d extends AbstractC1004a {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f3816k = 1;

    /* JADX INFO: renamed from: l */
    public final Object f3817l;

    public C1007d(Object[] objArr, int i4, int i5) {
        super(i4, i5);
        this.f3817l = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f3816k) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f3817l;
                int i4 = this.f3812i;
                this.f3812i = i4 + 1;
                return objArr[i4];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f3812i++;
                return this.f3817l;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f3816k) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f3817l;
                int i4 = this.f3812i - 1;
                this.f3812i = i4;
                return objArr[i4];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f3812i--;
                return this.f3817l;
        }
    }

    public C1007d(int i4, Object obj) {
        super(i4, 1);
        this.f3817l = obj;
    }
}
