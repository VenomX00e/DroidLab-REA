package p223y0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: y0.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3388d {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f11462a = 0;

    static {
        new C3387c("", null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static final ArrayList m5961a(List list, int i4, int i5) {
        if (i4 > i5) {
            throw new IllegalArgumentException(("start (" + i4 + ") should be less than or equal to end (" + i5 + ')').toString());
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = list.get(i6);
                C3386b c3386b = (C3386b) obj;
                if (m5962b(i4, i5, c3386b.f11455b, c3386b.f11456c)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                C3386b c3386b2 = (C3386b) arrayList.get(i7);
                arrayList2.add(new C3386b(c3386b2.f11454a, Math.max(i4, c3386b2.f11455b) - i4, Math.min(i5, c3386b2.f11456c) - i4, c3386b2.f11457d));
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0027  */
    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x002c  */
    /* JADX WARN: Code duplicated, block: B:24:0x002e  */
    /* JADX INFO: renamed from: b */
    public static final boolean m5962b(int i4, int i5, int i6, int i7) {
        boolean z4;
        boolean z5;
        if (Math.max(i4, i6) >= Math.min(i5, i7)) {
            if (i4 > i6 || i7 > i5) {
                if (i6 <= i4 && i5 <= i7) {
                    if (i7 == i5) {
                        if (i4 == i5) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (i6 == i7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z4 == z5) {
                        }
                    }
                }
                return false;
            }
            if (i5 == i7) {
                if ((i6 == i7) != (i4 == i5)) {
                    if (i6 <= i4) {
                        if (i7 == i5) {
                            if (i4 == i5) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (i6 == i7) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z4 == z5) {
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
