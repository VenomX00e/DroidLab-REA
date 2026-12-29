package p053K3;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p061M3.C1086a;

/* JADX INFO: renamed from: K3.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0996p {
    private volatile AtomicReferenceArray<Object> array;

    public C0996p(int i4) {
        this.array = new AtomicReferenceArray<>(i4);
    }

    /* JADX INFO: renamed from: a */
    public final int m1810a() {
        return this.array.length();
    }

    /* JADX INFO: renamed from: b */
    public final Object m1811b(int i4) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i4 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i4);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m1812c(int i4, C1086a c1086a) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i4 < length) {
            atomicReferenceArray.set(i4, c1086a);
            return;
        }
        int i5 = i4 + 1;
        int i6 = length * 2;
        if (i5 < i6) {
            i5 = i6;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i5);
        for (int i7 = 0; i7 < length; i7++) {
            atomicReferenceArray2.set(i7, atomicReferenceArray.get(i7));
        }
        atomicReferenceArray2.set(i4, c1086a);
        this.array = atomicReferenceArray2;
    }
}
