package p053K3;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import p019D3.AbstractC0387h;
import p019D3.C0380a;
import p019D3.C0389j;
import p034G3.AbstractC0652e;
import p034G3.C0648a;
import p034G3.C0651d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: K3.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0994n {

    /* JADX INFO: renamed from: a */
    public static final C0651d f3799a;

    static {
        String property;
        int i4 = AbstractC1001u.f3807a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new C0648a()).iterator();
            AbstractC3284h.m5898e(it, "<this>");
            Iterator it2 = AbstractC0387h.m901e0(new C0380a(new C0389j(it))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    ((C0648a) next).getClass();
                    do {
                        ((C0648a) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            }
            if (((C0648a) next) == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null) {
                throw new IllegalStateException("The main looper is not available");
            }
            f3799a = new C0651d(AbstractC0652e.m1254a(mainLooper));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
