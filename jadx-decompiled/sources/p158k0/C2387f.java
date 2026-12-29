package p158k0;

import java.util.concurrent.CancellationException;
import p009B3.C0044d;
import p029F3.InterfaceC0588f;
import p044J.C0902d;
import p110Z2.C1522a;
import p152i3.C2246m;
import p159k1.C2412i;
import p176o.C2604m;
import p177o0.InterfaceC2644j;
import p199t.C3108h;
import p217x.C3316i;

/* JADX INFO: renamed from: k0.f */
/* JADX INFO: loaded from: classes.dex */
public class C2387f {

    /* JADX INFO: renamed from: a */
    public final C0902d f8297a;

    public C2387f(int i4) {
        switch (i4) {
            case 1:
                this.f8297a = new C0902d(new C3108h[16]);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                this.f8297a = new C0902d(new C3316i[16]);
                break;
            default:
                this.f8297a = new C0902d(new C2386e[16]);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo4700a(C2604m c2604m, InterfaceC2644j interfaceC2644j, C1522a c1522a, boolean z4) {
        C0902d c0902d = this.f8297a;
        int i4 = c0902d.f3519k;
        if (i4 <= 0) {
            return false;
        }
        Object[] objArr = c0902d.f3517i;
        int i5 = 0;
        boolean z5 = false;
        do {
            z5 = ((C2386e) objArr[i5]).mo4700a(c2604m, interfaceC2644j, c1522a, z4) || z5;
            i5++;
        } while (i5 < i4);
        return z5;
    }

    /* JADX INFO: renamed from: b */
    public void m4706b(CancellationException cancellationException) {
        C0902d c0902d = this.f8297a;
        int i4 = c0902d.f3519k;
        InterfaceC0588f[] interfaceC0588fArr = new InterfaceC0588f[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            interfaceC0588fArr[i5] = ((C3108h) c0902d.f3517i[i5]).f10658b;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            interfaceC0588fArr[i6].mo1166l(cancellationException);
        }
        if (!c0902d.m1684l()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo4701c(C1522a c1522a) {
        C0902d c0902d = this.f8297a;
        int i4 = c0902d.f3519k;
        while (true) {
            i4--;
            if (-1 >= i4) {
                return;
            }
            if (((C2386e) c0902d.f3517i[i4]).f8290c.f4148a == 0) {
                c0902d.m1687o(i4);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4707d() {
        int i4 = 0;
        while (true) {
            C0902d c0902d = this.f8297a;
            if (i4 >= c0902d.f3519k) {
                return;
            }
            C2386e c2386e = (C2386e) c0902d.f3517i[i4];
            if (c2386e.f8289b.f4914u) {
                i4++;
                c2386e.m4707d();
            } else {
                c2386e.m4702f();
                c0902d.m1687o(i4);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m4708e() {
        C0902d c0902d = this.f8297a;
        int i4 = 0;
        int i5 = new C0044d(0, c0902d.f3519k - 1, 1).f108j;
        if (i5 >= 0) {
            while (true) {
                ((C3108h) c0902d.f3517i[i4]).f10658b.resumeWith(C2246m.f7694a);
                if (i4 == i5) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        c0902d.m1680h();
    }
}
