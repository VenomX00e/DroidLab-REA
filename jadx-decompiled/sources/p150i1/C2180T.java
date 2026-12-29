package p150i1;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;
import p010C.C0051g;
import p019D3.AbstractC0388i;
import p065N3.C1112c;
import p065N3.InterfaceC1110a;
import p152i3.C2246m;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.T */
/* JADX INFO: loaded from: classes.dex */
public final class C2180T implements InterfaceC2187a {

    /* JADX INFO: renamed from: a */
    public final File f7535a;

    /* JADX INFO: renamed from: b */
    public final C2196e0 f7536b;

    /* JADX INFO: renamed from: c */
    public final C0051g f7537c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f7538d;

    /* JADX INFO: renamed from: e */
    public final C1112c f7539e;

    public C2180T(File file, C2196e0 c2196e0, C0051g c0051g) {
        AbstractC3284h.m5898e(c2196e0, "coordinator");
        this.f7535a = file;
        this.f7536b = c2196e0;
        this.f7537c = c0051g;
        this.f7538d = new AtomicBoolean(false);
        this.f7539e = new C1112c();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: all -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0078, blocks: (B:34:0x0077, B:43:0x0087, B:42:0x0084, B:39:0x007f), top: B:55:0x001e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [i1.T] */
    /* JADX WARN: Type inference failed for: r0v14, types: [i1.T] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [i1.Q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [i1.T] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [i1.q] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX INFO: renamed from: a */
    public final Object m4389a(C2213q c2213q, AbstractC2666c abstractC2666c) throws Throwable {
        ?? c2178q;
        C2175N c2175n;
        Throwable th;
        ?? r6;
        ?? r4;
        if (abstractC2666c instanceof C2178Q) {
            C2178Q c2178q2 = (C2178Q) abstractC2666c;
            int i4 = c2178q2.f7527q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2178q2.f7527q = i4 - Integer.MIN_VALUE;
                c2178q = c2178q2;
            } else {
                c2178q = new C2178Q(this, abstractC2666c);
            }
        } else {
            c2178q = new C2178Q(this, abstractC2666c);
        }
        Object obj = c2178q.f7525o;
        int i5 = c2178q.f7527q;
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2213q = c2178q.f7524n;
                c2175n = c2178q.f7523m;
                c2178q = c2178q.f7522l;
                try {
                    AbstractC3457a.m6026U(obj);
                    r4 = c2178q;
                    r6 = c2213q;
                    try {
                        c2175n.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r6 != 0) {
                        r4.f7539e.m2001e(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        c2175n.close();
                    } catch (Throwable th4) {
                        AbstractC0388i.m942n(th, th4);
                    }
                    throw th;
                }
            }
            AbstractC3457a.m6026U(obj);
            if (this.f7538d.get()) {
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            boolean zM2000d = this.f7539e.m2000d();
            try {
                c2175n = new C2175N(this.f7535a);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zM2000d);
                    c2178q.f7522l = this;
                    c2178q.f7523m = c2175n;
                    c2178q.f7524n = zM2000d;
                    c2178q.f7527q = 1;
                    Object objMo955c = c2213q.mo955c(c2175n, boolValueOf, c2178q);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objMo955c == enumC2577a) {
                        return enumC2577a;
                    }
                    obj = objMo955c;
                    r6 = zM2000d;
                    r4 = this;
                    c2175n.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r6 != 0) {
                        r4.f7539e.m2001e(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    c2213q = zM2000d;
                    c2178q = this;
                    c2175n.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                c2213q = zM2000d;
                c2178q = this;
                if (c2213q != 0) {
                    c2178q.f7539e.m2001e(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (c2213q != 0) {
                c2178q.f7539e.m2001e(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d9 A[Catch: all -> 0x011b, IOException -> 0x011d, TRY_ENTER, TryCatch #7 {all -> 0x011b, blocks: (B:43:0x00d9, B:45:0x00df, B:47:0x00e2, B:53:0x00fa, B:54:0x011a, B:61:0x0128, B:68:0x0135, B:67:0x0132), top: B:94:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00df A[Catch: all -> 0x011b, IOException -> 0x011d, TRY_LEAVE, TryCatch #7 {all -> 0x011b, blocks: (B:43:0x00d9, B:45:0x00df, B:47:0x00e2, B:53:0x00fa, B:54:0x011a, B:61:0x0128, B:68:0x0135, B:67:0x0132), top: B:94:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa A[Catch: all -> 0x011b, IOException -> 0x011d, TRY_ENTER, TryCatch #7 {all -> 0x011b, blocks: (B:43:0x00d9, B:45:0x00df, B:47:0x00e2, B:53:0x00fa, B:54:0x011a, B:61:0x0128, B:68:0x0135, B:67:0x0132), top: B:94:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0128 A[Catch: all -> 0x011b, IOException -> 0x011d, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x011b, blocks: (B:43:0x00d9, B:45:0x00df, B:47:0x00e2, B:53:0x00fa, B:54:0x011a, B:61:0x0128, B:68:0x0135, B:67:0x0132), top: B:94:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x00fa, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.File, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    public final Object m4390b(C2172K c2172k, AbstractC2666c abstractC2666c) throws Throwable {
        C2179S c2179s;
        Object obj;
        C2180T c2180t;
        InterfaceC3206e interfaceC3206e;
        C2182V c2182v;
        Throwable th;
        C2182V c2182v2;
        Object obj2;
        C2180T c2180t2;
        File file;
        if (abstractC2666c instanceof C2179S) {
            c2179s = (C2179S) abstractC2666c;
            int i4 = c2179s.f7534r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2179s.f7534r = i4 - Integer.MIN_VALUE;
            } else {
                c2179s = new C2179S(this, abstractC2666c);
            }
        } else {
            c2179s = new C2179S(this, abstractC2666c);
        }
        Object obj3 = c2179s.f7532p;
        File file2 = c2179s.f7534r;
        boolean z4 = true;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            try {
                try {
                    try {
                        try {
                            if (file2 == 0) {
                                AbstractC3457a.m6026U(obj3);
                                if (this.f7538d.get()) {
                                    throw new IllegalStateException("StorageConnection has already been disposed.");
                                }
                                File file3 = this.f7535a;
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        throw new IOException("Unable to create parent directories of " + file3);
                                    }
                                }
                                c2179s.f7528l = this;
                                c2179s.f7529m = c2172k;
                                C1112c c1112c = this.f7539e;
                                c2179s.f7530n = c1112c;
                                c2179s.f7534r = 1;
                                if (c1112c.m1999c(c2179s) != enumC2577a) {
                                    c2180t = this;
                                    interfaceC3206e = c2172k;
                                    obj = c1112c;
                                }
                                return enumC2577a;
                            }
                            if (file2 != 1) {
                                if (file2 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c2182v2 = c2179s.f7531o;
                                File file4 = (File) c2179s.f7530n;
                                Object obj4 = (InterfaceC1110a) c2179s.f7529m;
                                c2180t2 = c2179s.f7528l;
                                try {
                                    AbstractC3457a.m6026U(obj3);
                                    file = file4;
                                    obj2 = obj4;
                                    try {
                                        c2182v2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file.exists()) {
                                        try {
                                            Files.move(file.toPath(), c2180t2.f7535a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            z4 = false;
                                        }
                                        if (!z4) {
                                            throw new IOException("Unable to rename " + file + " to " + c2180t2.f7535a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    ((C1112c) obj2).m2001e(null);
                                    return C2246m.f7694a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        c2182v2.close();
                                    } catch (Throwable th4) {
                                        AbstractC0388i.m942n(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            InterfaceC1110a interfaceC1110a = (InterfaceC1110a) c2179s.f7530n;
                            InterfaceC3206e interfaceC3206e2 = (InterfaceC3206e) c2179s.f7529m;
                            c2180t = c2179s.f7528l;
                            AbstractC3457a.m6026U(obj3);
                            obj = interfaceC1110a;
                            interfaceC3206e = interfaceC3206e2;
                            c2179s.f7528l = c2180t;
                            c2179s.f7529m = obj;
                            c2179s.f7530n = file2;
                            c2179s.f7531o = c2182v;
                            c2179s.f7534r = 2;
                            if (interfaceC3206e.mo63f(c2182v, c2179s) != enumC2577a) {
                                obj2 = obj;
                                c2180t2 = c2180t;
                                c2182v2 = c2182v;
                                file = file2;
                                c2182v2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (file.exists()) {
                                    Files.move(file.toPath(), c2180t2.f7535a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    if (!z4) {
                                        throw new IOException("Unable to rename " + file + " to " + c2180t2.f7535a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                ((C1112c) obj2).m2001e(null);
                                return C2246m.f7694a;
                            }
                            return enumC2577a;
                        } catch (Throwable th5) {
                            th = th5;
                            c2182v2 = c2182v;
                            c2182v2.close();
                            throw th;
                        }
                        c2182v = new C2182V(file2);
                    } catch (IOException e2) {
                        e = e2;
                        if (file2.exists()) {
                            file2.delete();
                        }
                        throw e;
                    }
                    file2 = new File(c2180t.f7535a.getAbsolutePath() + ".tmp");
                } catch (Throwable th6) {
                    th = th6;
                    ((C1112c) obj).m2001e(null);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = 2;
                ((C1112c) obj).m2001e(null);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            obj = 2;
        }
    }

    @Override // p150i1.InterfaceC2187a
    public final void close() {
        this.f7538d.set(true);
        this.f7537c.mo135a();
    }
}
