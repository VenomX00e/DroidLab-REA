package p156j3;

import java.util.Collection;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: j3.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2351n extends AbstractC2350m {
    /* JADX INFO: renamed from: J */
    public static int m4598J(Iterable iterable) {
        AbstractC3284h.m5898e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
