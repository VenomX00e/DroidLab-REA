package p102X0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p018D2.C0321m0;
import p068O1.C1125D;
import p088T0.AbstractC1373g;
import p176o.C2590I;
import p176o.C2606o;

/* JADX INFO: renamed from: X0.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1455d {

    /* JADX INFO: renamed from: a */
    public static final C2606o f5102a = new C2606o(16);

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f5103b;

    /* JADX INFO: renamed from: c */
    public static final Object f5104c;

    /* JADX INFO: renamed from: d */
    public static final C2590I f5105d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1458g());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f5103b = threadPoolExecutor;
        f5104c = new Object();
        f5105d = new C2590I(0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    /* JADX INFO: renamed from: a */
    public static C1454c m2553a(String str, Context context, C0321m0 c0321m0, int i4) {
        C2606o c2606o = f5102a;
        Typeface typeface = (Typeface) c2606o.m5027a(str);
        if (typeface != null) {
            return new C1454c(typeface);
        }
        try {
            C1125D c1125dM2552a = AbstractC1452a.m2552a(context, c0321m0);
            C1456e[] c1456eArr = (C1456e[]) c1125dM2552a.f4149b;
            int i5 = c1125dM2552a.f4148a;
            int i6 = 1;
            if (i5 != 0) {
                if (i5 != 1) {
                    i6 = -3;
                    break;
                }
                i6 = -2;
            } else if (c1456eArr != null && c1456eArr.length != 0) {
                i6 = 0;
                for (C1456e c1456e : c1456eArr) {
                    int i7 = c1456e.f5110e;
                    if (i7 != 0) {
                        if (i7 >= 0) {
                            i6 = i7;
                            break;
                        }
                        i6 = -3;
                        break;
                    }
                }
            }
            if (i6 != 0) {
                return new C1454c(i6);
            }
            Typeface typefaceMo2398l = AbstractC1373g.f4925a.mo2398l(context, c1456eArr, i4);
            if (typefaceMo2398l == null) {
                return new C1454c(-3);
            }
            c2606o.m5028b(str, typefaceMo2398l);
            return new C1454c(typefaceMo2398l);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C1454c(-1);
        }
    }
}
