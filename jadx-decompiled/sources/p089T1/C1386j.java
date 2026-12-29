package p089T1;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p003A2.C0020c;
import p008B2.C0039g;
import p011C0.C0072s;
import p013C2.RunnableC0108e;
import p018D2.C0321m0;
import p018D2.C0357u0;
import p023E2.C0417j;
import p054L.C1008e;
import p095V1.C1420a;
import p105Y1.C1485d;
import p110Z2.C1522a;
import p114a2.C1637e;
import p147h3.InterfaceC2156a;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p173n1.InterfaceC2563h;
import p173n1.ThreadFactoryC2556a;

/* JADX INFO: renamed from: T1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1386j implements InterfaceC2563h {

    /* JADX INFO: renamed from: a */
    public Context f4968a;

    public C1386j(Context context, int i4) {
        switch (i4) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                this.f4968a = context;
                break;
            default:
                this.f4968a = context.getApplicationContext();
                break;
        }
    }

    @Override // p173n1.InterfaceC2563h
    /* JADX INFO: renamed from: a */
    public void mo2455a(AbstractC2362y abstractC2362y) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC2556a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0108e(this, abstractC2362y, threadPoolExecutor, 8));
    }

    /* JADX INFO: renamed from: b */
    public C1387k m2456b() {
        Context context = this.f4968a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        C1387k c1387k = new C1387k();
        c1387k.f4969i = C1420a.m2523a(AbstractC1390n.f4977a);
        C1008e c1008e = new C1008e(context);
        c1387k.f4970j = c1008e;
        c1387k.f4971k = C1420a.m2523a(new C0072s(c1008e, 21, new C0020c(18, c1008e)));
        C1008e c1008e2 = c1387k.f4970j;
        c1387k.f4972l = new C1637e(c1008e2, 1);
        InterfaceC2156a interfaceC2156aM2523a = C1420a.m2523a(new C1522a(3, c1387k.f4972l, C1420a.m2523a(new C1637e(c1008e2, 0)), false));
        c1387k.f4973m = interfaceC2156aM2523a;
        C1485d c1485d = new C1485d(0);
        C1008e c1008e3 = c1387k.f4970j;
        C0039g c0039g = new C0039g(c1008e3, interfaceC2156aM2523a, c1485d, 17);
        InterfaceC2156a interfaceC2156a = c1387k.f4969i;
        InterfaceC2156a interfaceC2156a2 = c1387k.f4971k;
        C0321m0 c0321m0 = new C0321m0(interfaceC2156a, interfaceC2156a2, c0039g, interfaceC2156aM2523a, interfaceC2156aM2523a);
        C0357u0 c0357u0 = new C0357u0();
        c0357u0.f1787i = c1008e3;
        c0357u0.f1788j = interfaceC2156a2;
        c0357u0.f1789k = interfaceC2156aM2523a;
        c0357u0.f1790l = c0039g;
        c0357u0.f1791m = interfaceC2156a;
        c0357u0.f1792n = interfaceC2156aM2523a;
        c0357u0.f1793o = interfaceC2156aM2523a;
        c1387k.f4974n = C1420a.m2523a(new C0039g(c0321m0, c0357u0, new C0417j(interfaceC2156a, interfaceC2156aM2523a, c0039g, interfaceC2156aM2523a), 16));
        return c1387k;
    }
}
