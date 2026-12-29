package p035H;

import p152i3.C2246m;
import p176o.C2582A;
import p176o.C2615x;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: H.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0750u0 extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0752v0 f3038j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f3039k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C2615x f3040l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0750u0(C0752v0 c0752v0, int i4, C2615x c2615x) {
        super(1);
        this.f3038j = c0752v0;
        this.f3039k = i4;
        this.f3040l = c2615x;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        InterfaceC0745s interfaceC0745s;
        InterfaceC0745s interfaceC0745s2;
        int i4;
        InterfaceC0745s interfaceC0745s3 = (InterfaceC0745s) obj;
        C0752v0 c0752v0 = this.f3038j;
        int i5 = c0752v0.f3054e;
        int i6 = this.f3039k;
        if (i5 == i6) {
            C2615x c2615x = c0752v0.f3055f;
            C2615x c2615x2 = this.f3040l;
            if (AbstractC3284h.m5894a(c2615x2, c2615x) && (interfaceC0745s3 instanceof C0753w)) {
                long[] jArr = c2615x2.f8966a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j4 = jArr[i7];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i8 = 8;
                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                            int i10 = 0;
                            while (i10 < i9) {
                                if ((255 & j4) < 128) {
                                    int i11 = (i7 << 3) + i10;
                                    Object obj2 = c2615x2.f8967b[i11];
                                    boolean z4 = c2615x2.f8968c[i11] != i6;
                                    if (z4) {
                                        i4 = i8;
                                        C0753w c0753w = (C0753w) interfaceC0745s3;
                                        c0753w.f3063o.m26p(obj2, c0752v0);
                                        if (obj2 instanceof C0669I) {
                                            C0669I c0669i = (C0669I) obj2;
                                            interfaceC0745s2 = interfaceC0745s3;
                                            if (!((C2582A) c0753w.f3063o.f43j).m4977b(c0669i)) {
                                                c0753w.f3066r.m28r(c0669i);
                                            }
                                            C2582A c2582a = c0752v0.f3056g;
                                            if (c2582a != null) {
                                                c2582a.m4982g(obj2);
                                            }
                                        } else {
                                            interfaceC0745s2 = interfaceC0745s3;
                                        }
                                    } else {
                                        interfaceC0745s2 = interfaceC0745s3;
                                        i4 = i8;
                                    }
                                    if (z4) {
                                        c2615x2.m5069e(i11);
                                    }
                                } else {
                                    interfaceC0745s2 = interfaceC0745s3;
                                    i4 = i8;
                                }
                                j4 >>= i4;
                                i10++;
                                i8 = i4;
                                interfaceC0745s3 = interfaceC0745s2;
                            }
                            interfaceC0745s = interfaceC0745s3;
                            if (i9 != i8) {
                                break;
                            }
                        } else {
                            interfaceC0745s = interfaceC0745s3;
                        }
                        if (i7 == length) {
                            break;
                        }
                        i7++;
                        interfaceC0745s3 = interfaceC0745s;
                    }
                }
            }
        }
        return C2246m.f7694a;
    }
}
