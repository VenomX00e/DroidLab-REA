package p156j3;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: j3.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2354q extends AbstractC2353p {
    /* JADX INFO: renamed from: K */
    public static void m4599K(List list, Comparator comparator) {
        AbstractC3284h.m5898e(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
