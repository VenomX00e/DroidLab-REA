package p054L;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2348k;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1013j extends AbstractC1006c {

    /* JADX INFO: renamed from: j */
    public static final C1013j f3837j = new C1013j(new Object[0]);

    /* JADX INFO: renamed from: i */
    public final Object[] f3838i;

    public C1013j(Object[] objArr) {
        this.f3838i = objArr;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        return this.f3838i.length;
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: c */
    public final AbstractC1006c mo1822c(int i4, Object obj) {
        Object[] objArr = this.f3838i;
        AbstractC1312d.m2380h(i4, objArr.length);
        if (i4 == objArr.length) {
            return mo1823d(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            AbstractC2348k.m4535q0(objArr, objArr2, 0, i4, 6);
            AbstractC2348k.m4533o0(objArr, objArr2, i4 + 1, i4, objArr.length);
            objArr2[i4] = obj;
            return new C1013j(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, size)");
        AbstractC2348k.m4533o0(objArr, objArrCopyOf, i4 + 1, i4, objArr.length - 1);
        objArrCopyOf[i4] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new C1009f(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: d */
    public final AbstractC1006c mo1823d(Object obj) {
        Object[] objArr = this.f3838i;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new C1009f(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[objArr.length] = obj;
        return new C1013j(objArrCopyOf);
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: f */
    public final AbstractC1006c mo1824f(Collection collection) {
        Object[] objArr = this.f3838i;
        if (collection.size() + objArr.length > 32) {
            C1010g c1010gMo1825g = mo1825g();
            c1010gMo1825g.addAll(collection);
            return c1010gMo1825g.m1848d();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new C1013j(objArrCopyOf);
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: g */
    public final C1010g mo1825g() {
        return new C1010g(this, null, this.f3838i, 0);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        AbstractC1312d.m2379g(i4, mo1002b());
        return this.f3838i[i4];
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: h */
    public final AbstractC1006c mo1826h(C1005b c1005b) {
        Object[] objArr = this.f3838i;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z4 = false;
        for (int i4 = 0; i4 < length2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) c1005b.mo64h(obj)).booleanValue()) {
                if (!z4) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, size)");
                    z4 = true;
                    length = i4;
                }
            } else if (z4) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f3837j : new C1013j(AbstractC2348k.m4536r0(objArrCopyOf, 0, length));
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: i */
    public final AbstractC1006c mo1827i(int i4) {
        Object[] objArr = this.f3838i;
        AbstractC1312d.m2379g(i4, objArr.length);
        if (objArr.length == 1) {
            return f3837j;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        AbstractC2348k.m4533o0(objArr, objArrCopyOf, i4, i4 + 1, objArr.length);
        return new C1013j(objArrCopyOf);
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final int indexOf(Object obj) {
        return AbstractC2348k.m4540v0(this.f3838i, obj);
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: j */
    public final AbstractC1006c mo1828j(int i4, Object obj) {
        Object[] objArr = this.f3838i;
        AbstractC1312d.m2379g(i4, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i4] = obj;
        return new C1013j(objArrCopyOf);
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f3838i;
        AbstractC3284h.m5898e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i4 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i4 >= 0) {
                        length = i4;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i5 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i5 < 0) {
                        break;
                    }
                    length2 = i5;
                }
            }
        }
        return -1;
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final ListIterator listIterator(int i4) {
        Object[] objArr = this.f3838i;
        AbstractC1312d.m2380h(i4, objArr.length);
        return new C1007d(objArr, i4, objArr.length);
    }
}
