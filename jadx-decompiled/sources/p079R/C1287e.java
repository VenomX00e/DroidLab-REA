package p079R;

import java.util.Arrays;
import java.util.HashMap;
import p176o.C2585D;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: R.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1287e extends C1286d {

    /* JADX INFO: renamed from: o */
    public final C1286d f4672o;

    /* JADX INFO: renamed from: p */
    public boolean f4673p;

    public C1287e(int i4, C1295m c1295m, InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2, C1286d c1286d) {
        super(i4, c1295m, interfaceC3204c, interfaceC3204c2);
        this.f4672o = c1286d;
        c1286d.mo2274k();
    }

    @Override // p079R.C1286d, p079R.AbstractC1290h
    /* JADX INFO: renamed from: c */
    public final void mo2267c() {
        if (this.f4680c) {
            return;
        }
        super.mo2267c();
        if (this.f4673p) {
            return;
        }
        this.f4673p = true;
        this.f4672o.mo2275l();
    }

    @Override // p079R.C1286d
    /* JADX INFO: renamed from: v */
    public final AbstractC1302t mo2282v() {
        C1286d c1286d = this.f4672o;
        if (c1286d.f4671m || c1286d.f4680c) {
            return new C1291i();
        }
        C2585D c2585d = this.f4666h;
        int i4 = this.f4679b;
        HashMap mapM2304c = c2585d != null ? AbstractC1298p.m2304c(c1286d, this, c1286d.mo2269e()) : null;
        Object obj = AbstractC1298p.f4705b;
        synchronized (obj) {
            try {
                AbstractC1298p.m2305d(this);
                if (c2585d == null || c2585d.f8880d == 0) {
                    m2292a();
                } else {
                    AbstractC1302t abstractC1302tM2289y = m2289y(this.f4672o.mo2268d(), mapM2304c, this.f4672o.mo2269e());
                    if (!abstractC1302tM2289y.equals(C1292j.f4682b)) {
                        return abstractC1302tM2289y;
                    }
                    C2585D c2585dMo2283w = this.f4672o.mo2283w();
                    if (c2585dMo2283w != null) {
                        c2585dMo2283w.m4993i(c2585d);
                    } else {
                        this.f4672o.mo2264A(c2585d);
                        this.f4666h = null;
                    }
                }
                if (this.f4672o.mo2268d() < i4) {
                    this.f4672o.m2288u();
                }
                C1286d c1286d2 = this.f4672o;
                c1286d2.mo2279r(c1286d2.mo2269e().m2298c(i4).m2297b(this.f4668j));
                this.f4672o.m2290z(i4);
                C1286d c1286d3 = this.f4672o;
                int i5 = this.f4681d;
                this.f4681d = -1;
                if (i5 >= 0) {
                    int[] iArr = c1286d3.f4669k;
                    AbstractC3284h.m5898e(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i5;
                    c1286d3.f4669k = iArrCopyOf;
                } else {
                    c1286d3.getClass();
                }
                C1286d c1286d4 = this.f4672o;
                C1295m c1295m = this.f4668j;
                c1286d4.getClass();
                synchronized (obj) {
                    c1286d4.f4668j = c1286d4.f4668j.m2300f(c1295m);
                    C1286d c1286d5 = this.f4672o;
                    int[] iArr2 = this.f4669k;
                    c1286d5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c1286d5.f4669k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            AbstractC3284h.m5895b(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        c1286d5.f4669k = iArr2;
                    }
                }
                this.f4671m = true;
                if (!this.f4673p) {
                    this.f4673p = true;
                    this.f4672o.mo2275l();
                }
                return C1292j.f4682b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
