package p089T1;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import p008B2.C0039g;
import p013C2.RunnableC0104c;
import p077Q1.C1265b;
import p081R1.C1313a;
import p105Y1.C1485d;
import p105Y1.InterfaceC1484c;
import p109Z1.C1520j;
import p109Z1.C1521k;

/* JADX INFO: renamed from: T1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1393q {

    /* JADX INFO: renamed from: e */
    public static volatile C1387k f4981e;

    /* JADX INFO: renamed from: a */
    public final C1485d f4982a;

    /* JADX INFO: renamed from: b */
    public final C1485d f4983b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1484c f4984c;

    /* JADX INFO: renamed from: d */
    public final C1520j f4985d;

    public C1393q(C1485d c1485d, C1485d c1485d2, InterfaceC1484c interfaceC1484c, C1520j c1520j, C1521k c1521k) {
        this.f4982a = c1485d;
        this.f4983b = c1485d2;
        this.f4984c = interfaceC1484c;
        this.f4985d = c1520j;
        c1521k.f5306a.execute(new RunnableC0104c(21, c1521k));
    }

    /* JADX INFO: renamed from: a */
    public static C1393q m2457a() {
        C1387k c1387k = f4981e;
        if (c1387k != null) {
            return (C1393q) c1387k.f4974n.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: b */
    public static void m2458b(Context context) {
        if (f4981e == null) {
            synchronized (C1393q.class) {
                try {
                    if (f4981e == null) {
                        C1386j c1386j = new C1386j();
                        context.getClass();
                        c1386j.f4968a = context;
                        f4981e = c1386j.m2456b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C0039g m2459c(InterfaceC1388l interfaceC1388l) {
        byte[] bytes;
        Set setUnmodifiableSet = interfaceC1388l != null ? Collections.unmodifiableSet(C1313a.f4764d) : Collections.singleton(new C1265b("proto"));
        C0039g c0039gM2454a = C1385i.m2454a();
        interfaceC1388l.getClass();
        c0039gM2454a.f98j = "cct";
        C1313a c1313a = (C1313a) interfaceC1388l;
        String str = c1313a.f4766a;
        String str2 = c1313a.f4767b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        }
        c0039gM2454a.f99k = bytes;
        return new C0039g(setUnmodifiableSet, c0039gM2454a.m122v(), this, 14);
    }
}
