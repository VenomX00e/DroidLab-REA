package p053K3;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import p019D3.AbstractC0387h;
import p019D3.C0380a;
import p019D3.C0389j;
import p034G3.C0649b;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: K3.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0984d {

    /* JADX INFO: renamed from: a */
    public static final List f3772a;

    static {
        try {
            Iterator it = Arrays.asList(new C0649b()).iterator();
            AbstractC3284h.m5898e(it, "<this>");
            f3772a = AbstractC0387h.m901e0(new C0380a(new C0389j(it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
