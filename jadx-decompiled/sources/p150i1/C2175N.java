package p150i1;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import p164l1.C2519b;
import p164l1.C2524g;
import p167m.C2528a;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.N */
/* JADX INFO: loaded from: classes.dex */
public class C2175N implements InterfaceC2187a {

    /* JADX INFO: renamed from: a */
    public final File f7515a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f7516b = new AtomicBoolean(false);

    public C2175N(File file) {
        this.f7515a = file;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [i1.N] */
    /* JADX WARN: Type inference failed for: r9v0, types: [i1.N, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [i1.N] */
    /* JADX INFO: renamed from: a */
    public static Object m4388a(C2175N c2175n, AbstractC2666c abstractC2666c) {
        C2174M c2174m;
        Throwable th;
        Closeable closeable;
        FileInputStream fileInputStream;
        Throwable th2;
        if (abstractC2666c instanceof C2174M) {
            c2174m = (C2174M) abstractC2666c;
            int i4 = c2174m.f7514p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2174m.f7514p = i4 - Integer.MIN_VALUE;
            } else {
                c2174m = new C2174M(c2175n, abstractC2666c);
            }
        } else {
            c2174m = new C2174M(c2175n, abstractC2666c);
        }
        Object obj = c2174m.f7512n;
        ?? r4 = c2174m.f7514p;
        C2524g c2524g = C2524g.f8738a;
        boolean z4 = true;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (r4 != 0) {
                if (r4 == 1) {
                    fileInputStream = c2174m.f7511m;
                    r4 = (C2175N) c2174m.f7510l;
                    try {
                        AbstractC3457a.m6026U(obj);
                        C2528a.m4937f(fileInputStream, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            C2528a.m4937f(fileInputStream, th2);
                            throw th4;
                        }
                    }
                }
                if (r4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) c2174m.f7510l;
                try {
                    AbstractC3457a.m6026U(obj);
                    C2528a.m4937f(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        C2528a.m4937f(closeable, th);
                        throw th6;
                    }
                }
            }
            AbstractC3457a.m6026U(obj);
            if (c2175n.f7516b.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(c2175n.f7515a);
                try {
                    c2174m.f7510l = c2175n;
                    c2174m.f7511m = fileInputStream2;
                    c2174m.f7514p = 1;
                    C2519b c2519bM4930a = c2524g.m4930a(fileInputStream2);
                    if (c2519bM4930a != enumC2577a) {
                        fileInputStream = fileInputStream2;
                        obj = c2519bM4930a;
                        C2528a.m4937f(fileInputStream, null);
                        return obj;
                    }
                } catch (Throwable th7) {
                    r4 = c2175n;
                    fileInputStream = fileInputStream2;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!c2175n.f7515a.exists()) {
                    return new C2519b(z4);
                }
                FileInputStream fileInputStream3 = new FileInputStream(c2175n.f7515a);
                try {
                    c2174m.f7510l = fileInputStream3;
                    c2174m.f7511m = null;
                    c2174m.f7514p = 2;
                    C2519b c2519bM4930a2 = c2524g.m4930a(fileInputStream3);
                    if (c2519bM4930a2 != enumC2577a) {
                        obj = c2519bM4930a2;
                        closeable = fileInputStream3;
                        C2528a.m4937f(closeable, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream3;
                    throw th;
                }
            }
            return enumC2577a;
        } catch (FileNotFoundException unused2) {
            c2175n = r4;
        }
    }

    @Override // p150i1.InterfaceC2187a
    public final void close() {
        this.f7516b.set(true);
    }
}
