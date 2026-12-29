package p088T0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p003A2.C0020c;
import p011C0.C0072s;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0131r;
import p013C2.RunnableC0136w;
import p018D2.C0321m0;
import p068O1.C1123B;
import p068O1.RunnableC1124C;
import p080R0.AbstractC1312d;
import p084S0.C1321c;
import p084S0.C1323e;
import p084S0.InterfaceC1320b;
import p102X0.AbstractC1455d;
import p102X0.C1454c;
import p102X0.CallableC1453b;
import p162l.C2501q;
import p176o.C2590I;
import p176o.C2606o;

/* JADX INFO: renamed from: T0.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1373g {

    /* JADX INFO: renamed from: a */
    public static final AbstractC1312d f4925a;

    /* JADX INFO: renamed from: b */
    public static final C2606o f4926b;

    static {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            f4925a = new C1376j();
        } else if (i4 >= 28) {
            f4925a = new C1375i();
        } else {
            f4925a = new C1374h();
        }
        f4926b = new C2606o(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX INFO: renamed from: a */
    public static Typeface m2440a(Context context, InterfaceC1320b interfaceC1320b, Resources resources, int i4, String str, int i5, int i6, C2501q c2501q, boolean z4) {
        Typeface typefaceMo2397k;
        Typeface typefaceCreate;
        Typeface typeface;
        int i7 = 24;
        if (interfaceC1320b instanceof C1323e) {
            C1323e c1323e = (C1323e) interfaceC1320b;
            String str2 = c1323e.f4790d;
            typefaceMo2397k = null;
            boolean z5 = false;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (c2501q != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0095V(c2501q, i7, typefaceCreate));
                }
                return typefaceCreate;
            }
            boolean z6 = true;
            if (!z4 ? c2501q != null : c1323e.f4789c != 0) {
                z6 = false;
            }
            int i8 = z4 ? c1323e.f4788b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            int i9 = 17;
            C0020c c0020c = new C0020c(i9, z5);
            c0020c.f43j = c2501q;
            C0321m0 c0321m0 = c1323e.f4787a;
            C0072s c0072s = new C0072s(c0020c, 22, handler);
            if (z6) {
                C2606o c2606o = AbstractC1455d.f5102a;
                String str3 = ((String) c0321m0.f1424n) + "-" + i6;
                typeface = (Typeface) AbstractC1455d.f5102a.m5027a(str3);
                if (typeface != null) {
                    handler.post(new RunnableC0131r(c0020c, i9, typeface));
                    typefaceMo2397k = typeface;
                } else if (i8 == -1) {
                    C1454c c1454cM2553a = AbstractC1455d.m2553a(str3, context, c0321m0, i6);
                    c0072s.m161o(c1454cM2553a);
                    typefaceMo2397k = c1454cM2553a.f5100a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    C1454c c1454c = (C1454c) AbstractC1455d.f5103b.submit(new CallableC1453b(str3, context, c0321m0, i6, 0)).get(i8, TimeUnit.MILLISECONDS);
                                    c0072s.m161o(c1454c);
                                    typefaceMo2397k = c1454c.f5100a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e2) {
                                throw e2;
                            }
                        } catch (ExecutionException e4) {
                            throw new RuntimeException(e4);
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) c0072s.f201k).post(new RunnableC0136w((C0020c) c0072s.f200j, -3));
                    }
                }
            } else {
                C2606o c2606o2 = AbstractC1455d.f5102a;
                String str4 = ((String) c0321m0.f1424n) + "-" + i6;
                typeface = (Typeface) AbstractC1455d.f5102a.m5027a(str4);
                if (typeface != null) {
                    handler.post(new RunnableC0131r(c0020c, i9, typeface));
                    typefaceMo2397k = typeface;
                } else {
                    C1123B c1123b = new C1123B(3, c0072s);
                    synchronized (AbstractC1455d.f5104c) {
                        try {
                            C2590I c2590i = AbstractC1455d.f5105d;
                            ArrayList arrayList = (ArrayList) c2590i.get(str4);
                            if (arrayList != null) {
                                arrayList.add(c1123b);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(c1123b);
                                c2590i.put(str4, arrayList2);
                                CallableC1453b callableC1453b = new CallableC1453b(str4, context, c0321m0, i6, 1);
                                ThreadPoolExecutor threadPoolExecutor = AbstractC1455d.f5103b;
                                C1123B c1123b2 = new C1123B(4, str4);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                RunnableC1124C runnableC1124C = new RunnableC1124C();
                                runnableC1124C.f4145j = callableC1453b;
                                runnableC1124C.f4146k = c1123b2;
                                runnableC1124C.f4147l = handler2;
                                threadPoolExecutor.execute(runnableC1124C);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            typefaceMo2397k = f4925a.mo2397k(context, (C1321c) interfaceC1320b, resources, i6);
            if (c2501q != null) {
                if (typefaceMo2397k != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0095V(c2501q, i7, typefaceMo2397k));
                } else {
                    c2501q.m4847b(-3);
                }
            }
        }
        if (typefaceMo2397k != null) {
            f4926b.m5028b(m2441b(resources, i4, str, i5, i6), typefaceMo2397k);
        }
        return typefaceMo2397k;
    }

    /* JADX INFO: renamed from: b */
    public static String m2441b(Resources resources, int i4, String str, int i5, int i6) {
        return resources.getResourcePackageName(i4) + '-' + str + '-' + i5 + '-' + i4 + '-' + i6;
    }
}
