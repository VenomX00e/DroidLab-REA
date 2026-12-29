package p184p3;

import java.io.Serializable;
import p005B.AbstractC0025a;
import p156j3.AbstractC2342e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: p3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2688a extends AbstractC2342e implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Enum[] f9151i;

    public C2688a(Enum[] enumArr) {
        this.f9151i = enumArr;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        return this.f9151i.length;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    @Override // p156j3.AbstractC2338a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Enum r4;
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        AbstractC3284h.m5898e(r5, "element");
        int iOrdinal = r5.ordinal();
        if (iOrdinal >= 0) {
            Enum[] enumArr = this.f9151i;
            if (iOrdinal < enumArr.length) {
                r4 = enumArr[iOrdinal];
            } else {
                r4 = null;
            }
        } else {
            r4 = null;
        }
        return r4 == r5;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Enum[] enumArr = this.f9151i;
        int length = enumArr.length;
        if (i4 < 0 || i4 >= length) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, length, "index: ", ", size: "));
        }
        return enumArr[i4];
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    @Override // p156j3.AbstractC2342e, java.util.List
    public final int indexOf(Object obj) {
        Enum r4;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        AbstractC3284h.m5898e(r5, "element");
        int iOrdinal = r5.ordinal();
        if (iOrdinal >= 0) {
            Enum[] enumArr = this.f9151i;
            if (iOrdinal < enumArr.length) {
                r4 = enumArr[iOrdinal];
            } else {
                r4 = null;
            }
        } else {
            r4 = null;
        }
        if (r4 == r5) {
            return iOrdinal;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    @Override // p156j3.AbstractC2342e, java.util.List
    public final int lastIndexOf(Object obj) {
        Enum r4;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        AbstractC3284h.m5898e(r5, "element");
        int iOrdinal = r5.ordinal();
        if (iOrdinal >= 0) {
            Enum[] enumArr = this.f9151i;
            if (iOrdinal < enumArr.length) {
                r4 = enumArr[iOrdinal];
            } else {
                r4 = null;
            }
        } else {
            r4 = null;
        }
        if (r4 == r5) {
            return iOrdinal;
        }
        return -1;
    }
}
