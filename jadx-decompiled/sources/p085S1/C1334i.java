package p085S1;

import java.util.ArrayList;

/* JADX INFO: renamed from: S1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1334i extends AbstractC1340o {

    /* JADX INFO: renamed from: a */
    public final ArrayList f4841a;

    public C1334i(ArrayList arrayList) {
        this.f4841a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1340o)) {
            return false;
        }
        return this.f4841a.equals(((C1334i) ((AbstractC1340o) obj)).f4841a);
    }

    public final int hashCode() {
        return this.f4841a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f4841a + "}";
    }
}
