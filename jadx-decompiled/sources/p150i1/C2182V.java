package p150i1;

import java.io.FileOutputStream;
import p152i3.C2246m;
import p164l1.C2524g;
import p167m.C2528a;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.V */
/* JADX INFO: loaded from: classes.dex */
public final class C2182V extends C2175N {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m4391b(Object obj, AbstractC2666c abstractC2666c) {
        C2181U c2181u;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (abstractC2666c instanceof C2181U) {
            c2181u = (C2181U) abstractC2666c;
            int i4 = c2181u.f7544p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2181u.f7544p = i4 - Integer.MIN_VALUE;
            } else {
                c2181u = new C2181U(this, abstractC2666c);
            }
        } else {
            c2181u = new C2181U(this, abstractC2666c);
        }
        Object obj2 = c2181u.f7542n;
        int i5 = c2181u.f7544p;
        C2246m c2246m = C2246m.f7694a;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj2);
            if (this.f7516b.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.f7515a);
            try {
                C2524g c2524g = C2524g.f8738a;
                C2202h0 c2202h0 = new C2202h0(fileOutputStream3);
                c2181u.f7540l = fileOutputStream3;
                c2181u.f7541m = fileOutputStream3;
                c2181u.f7544p = 1;
                c2524g.m4931b(obj, c2202h0);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (c2246m == enumC2577a) {
                    return enumC2577a;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream2 = c2181u.f7541m;
            fileOutputStream = c2181u.f7540l;
            try {
                AbstractC3457a.m6026U(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    C2528a.m4937f(fileOutputStream, th);
                    throw th3;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        C2528a.m4937f(fileOutputStream, null);
        return c2246m;
    }
}
