package p068O1;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Trace;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1921a;
import com.google.android.gms.internal.play_billing.InterfaceC1927c;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import p013C2.C0090P;
import p013C2.RunnableC0104c;
import p090T2.C1396c;
import p090T2.C1397d;
import p142g3.AbstractC2133a;
import p159k1.C2412i;

/* JADX INFO: renamed from: O1.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC1156t implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4316a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4317b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4318c;

    public /* synthetic */ CallableC1156t(C1139c c1139c, Object obj, int i4) {
        this.f4316a = i4;
        this.f4317b = c1139c;
        this.f4318c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        InterfaceC1927c interfaceC1927c;
        InterfaceC1927c interfaceC1927c2;
        InterfaceC1927c interfaceC1927c3;
        String str;
        String str2;
        String[] strArr;
        int i4 = 0;
        switch (this.f4316a) {
            case 0:
                C1139c c1139c = (C1139c) this.f4317b;
                C0090P c0090p = (C0090P) this.f4318c;
                c1139c.getClass();
                try {
                    if (!c1139c.m2081w()) {
                        AbstractC1987w.m4069h("BillingClient", "Service disconnected.");
                        C1144h c1144h = AbstractC1131J.f4173j;
                        c1139c.m2060I(2, 13, c1144h);
                        c0090p.m177g(c1144h);
                    } else if (c1139c.f4246v) {
                        synchronized (c1139c.f4225a) {
                            interfaceC1927c = c1139c.f4233i;
                            break;
                        }
                        if (interfaceC1927c == null) {
                            c1139c.m2072n(c0090p, AbstractC1131J.f4173j, 107, null);
                        } else {
                            String packageName = c1139c.f4231g.getPackageName();
                            String str3 = c1139c.f4227c;
                            String str4 = c1139c.f4228d;
                            long jLongValue = c1139c.f4223F.longValue();
                            int i5 = AbstractC1987w.f6721a;
                            Bundle bundle = new Bundle();
                            AbstractC1987w.m4063b(bundle, str3, str4, jLongValue);
                            ((C1921a) interfaceC1927c).m3934n(packageName, bundle, new BinderC1161y(c0090p, c1139c.f4232h, c1139c.f4237m, (byte) 0));
                        }
                    } else {
                        AbstractC1987w.m4069h("BillingClient", "Current client doesn't support get billing config.");
                        C1144h c1144h2 = AbstractC1131J.f4187x;
                        c1139c.m2060I(32, 13, c1144h2);
                        c0090p.m177g(c1144h2);
                    }
                } catch (DeadObjectException e2) {
                    c1139c.m2072n(c0090p, AbstractC1131J.f4173j, 62, e2);
                } catch (Exception e4) {
                    c1139c.m2072n(c0090p, AbstractC1131J.f4171h, 62, e4);
                }
                return null;
            case 1:
                C1139c c1139c2 = (C1139c) this.f4317b;
                C0090P c0090p2 = (C0090P) this.f4318c;
                c1139c2.getClass();
                try {
                    if (!c1139c2.m2081w()) {
                        c1139c2.m2071m(c0090p2, AbstractC1131J.f4173j, 2, null);
                    } else if (c1139c2.f4249y) {
                        synchronized (c1139c2.f4225a) {
                            interfaceC1927c2 = c1139c2.f4233i;
                            break;
                        }
                        if (interfaceC1927c2 == null) {
                            c1139c2.m2071m(c0090p2, AbstractC1131J.f4173j, 107, null);
                        } else {
                            String packageName2 = c1139c2.f4231g.getPackageName();
                            String str5 = c1139c2.f4227c;
                            String str6 = c1139c2.f4228d;
                            long jLongValue2 = c1139c2.f4223F.longValue();
                            int i6 = AbstractC1987w.f6721a;
                            Bundle bundle2 = new Bundle();
                            AbstractC1987w.m4063b(bundle2, str5, str6, jLongValue2);
                            ((C1921a) interfaceC1927c2).m3932l(packageName2, bundle2, new BinderC1161y(c0090p2, c1139c2.f4232h, c1139c2.f4237m));
                        }
                    } else {
                        AbstractC1987w.m4069h("BillingClient", "Current client doesn't support alternative billing only.");
                        c1139c2.m2071m(c0090p2, AbstractC1131J.f4161C, 66, null);
                    }
                } catch (DeadObjectException e5) {
                    c1139c2.m2071m(c0090p2, AbstractC1131J.f4173j, 70, e5);
                } catch (Exception e6) {
                    c1139c2.m2071m(c0090p2, AbstractC1131J.f4171h, 70, e6);
                }
                return null;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1139c c1139c3 = (C1139c) this.f4317b;
                C0090P c0090p3 = (C0090P) this.f4318c;
                c1139c3.getClass();
                try {
                    if (!c1139c3.m2081w()) {
                        c1139c3.m2069k(c0090p3, AbstractC1131J.f4173j, 2, null);
                    } else if (c1139c3.f4249y) {
                        synchronized (c1139c3.f4225a) {
                            interfaceC1927c3 = c1139c3.f4233i;
                            break;
                        }
                        if (interfaceC1927c3 == null) {
                            c1139c3.m2069k(c0090p3, AbstractC1131J.f4173j, 107, null);
                        } else {
                            String packageName3 = c1139c3.f4231g.getPackageName();
                            String str7 = c1139c3.f4227c;
                            String str8 = c1139c3.f4228d;
                            long jLongValue3 = c1139c3.f4223F.longValue();
                            int i7 = AbstractC1987w.f6721a;
                            Bundle bundle3 = new Bundle();
                            AbstractC1987w.m4063b(bundle3, str7, str8, jLongValue3);
                            ((C1921a) interfaceC1927c3).m3935o(packageName3, bundle3, new BinderC1161y(c0090p3, c1139c3.f4232h, c1139c3.f4237m, (char) 0));
                        }
                    } else {
                        AbstractC1987w.m4069h("BillingClient", "Current client doesn't support alternative billing only.");
                        c1139c3.m2069k(c0090p3, AbstractC1131J.f4161C, 66, null);
                    }
                } catch (DeadObjectException e7) {
                    c1139c3.m2069k(c0090p3, AbstractC1131J.f4173j, 69, e7);
                } catch (Exception e8) {
                    c1139c3.m2069k(c0090p3, AbstractC1131J.f4171h, 69, e8);
                }
                return null;
            default:
                C1397d c1397d = (C1397d) this.f4318c;
                Context context = (Context) this.f4317b;
                AbstractC2133a.m4323b("FlutterLoader initTask");
                try {
                    try {
                        FlutterJNI flutterJNI = c1397d.f5001e;
                        flutterJNI.loadLibrary(context);
                        flutterJNI.updateRefreshRate();
                        c1397d.f5002f.execute(new RunnableC0104c(19, this));
                        File filesDir = context.getFilesDir();
                        if (filesDir == null) {
                            filesDir = new File(context.getDataDir().getPath(), "files");
                        }
                        String path = filesDir.getPath();
                        File codeCacheDir = context.getCodeCacheDir();
                        if (codeCacheDir == null) {
                            codeCacheDir = context.getCacheDir();
                        }
                        if (codeCacheDir == null) {
                            codeCacheDir = new File(context.getDataDir().getPath(), "cache");
                        }
                        String path2 = codeCacheDir.getPath();
                        File dir = context.getDir("flutter", 0);
                        if (dir == null) {
                            dir = new File(context.getDataDir().getPath(), "app_flutter");
                        }
                        dir.getPath();
                        C1396c c1396c = new C1396c(path, path2);
                        Trace.endSection();
                        return c1396c;
                    } catch (UnsatisfiedLinkError e9) {
                        if (!e9.toString().contains("couldn't find \"libflutter.so\"") && !e9.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                            throw e9;
                        }
                        String property = System.getProperty("os.arch");
                        File file = new File((String) c1397d.f5000d.f4994e);
                        String[] list = file.list();
                        ArrayList arrayList = new ArrayList();
                        String[] strArr2 = Build.SUPPORTED_ABIS;
                        int length = strArr2.length;
                        int i8 = 0;
                        while (i8 < length) {
                            String str9 = strArr2[i8];
                            StringBuilder sb = new StringBuilder();
                            sb.append("!");
                            String str10 = File.separator;
                            sb.append(str10);
                            sb.append("lib");
                            sb.append(str10);
                            sb.append(str9);
                            String string = sb.toString();
                            String[] strArr3 = context.getApplicationInfo().splitSourceDirs;
                            ArrayList arrayList2 = new ArrayList();
                            if (strArr3 != null) {
                                int length2 = strArr3.length;
                                int i9 = i4;
                                while (i9 < length2) {
                                    arrayList2.add(strArr3[i9] + string);
                                    i9++;
                                    list = list;
                                }
                                strArr = list;
                                arrayList.addAll(arrayList2);
                            } else {
                                strArr = list;
                            }
                            String str11 = context.getApplicationInfo().sourceDir;
                            if (str11 != null && !str11.isEmpty()) {
                                arrayList.add(str11 + string);
                            }
                            i8++;
                            list = strArr;
                            i4 = 0;
                        }
                        String[] strArr4 = list;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: ");
                        sb2.append(property);
                        sb2.append(", and the native libraries directory (with path ");
                        sb2.append(file.getAbsolutePath());
                        sb2.append(") ");
                        if (file.exists()) {
                            str = "contains the following files: " + Arrays.toString(strArr4);
                        } else {
                            str = "does not exist";
                        }
                        sb2.append(str);
                        if (arrayList.isEmpty()) {
                            str2 = "";
                        } else {
                            str2 = ", and the split and source libraries directory (with path(s) " + arrayList + ")";
                        }
                        sb2.append(str2);
                        sb2.append(".");
                        throw new UnsupportedOperationException(sb2.toString(), e9);
                    }
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
        }
    }

    public CallableC1156t(C1397d c1397d, Context context) {
        this.f4316a = 3;
        this.f4318c = c1397d;
        this.f4317b = context;
    }
}
