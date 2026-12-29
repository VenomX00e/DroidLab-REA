package p068O1;

import com.google.android.gms.internal.play_billing.AbstractC1978t;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: O1.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1151o {

    /* JADX INFO: renamed from: a */
    public AbstractC1978t f4302a;

    /* JADX INFO: renamed from: a */
    public void m2088a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Product list cannot be empty.");
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            C1152p c1152p = (C1152p) obj;
            if (!"play_pass_subs".equals(c1152p.f4304b)) {
                hashSet.add(c1152p.f4304b);
            }
        }
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("All products should be of the same product type.");
        }
        this.f4302a = AbstractC1978t.m4041k(arrayList);
    }
}
