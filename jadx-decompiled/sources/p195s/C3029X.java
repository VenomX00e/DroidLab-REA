package p195s;

import p011C0.C0058e;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1509f;
import p112a0.AbstractC1545D;
import p112a0.C1543B;
import p112a0.InterfaceC1552K;
import p152i3.C2246m;
import p159k1.C2412i;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p199t.C3117l0;
import p199t.C3121n0;

/* JADX INFO: renamed from: s.X */
/* JADX INFO: loaded from: classes.dex */
public final class C3029X implements InterfaceC3035b0, InterfaceC1552K {

    /* JADX INFO: renamed from: j */
    public static final C3029X f10394j = new C3029X(0);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f10395i;

    public /* synthetic */ C3029X(int i4) {
        this.f10395i = i4;
    }

    @Override // p195s.InterfaceC3035b0
    /* JADX INFO: renamed from: a */
    public boolean mo5726a() {
        return false;
    }

    @Override // p195s.InterfaceC3035b0
    /* JADX INFO: renamed from: b */
    public long mo5727b(long j4, int i4, C0058e c0058e) {
        c0058e.getClass();
        C3121n0 c3121n0 = (C3121n0) c0058e.f166k;
        return new C1506c(C3121n0.m5764a(c3121n0, c3121n0.f10722g, j4, c3121n0.f10721f)).f5254a;
    }

    @Override // p195s.InterfaceC3035b0
    /* JADX INFO: renamed from: c */
    public InterfaceC1364l mo5728c() {
        return C1361i.f4901a;
    }

    @Override // p112a0.InterfaceC1552K
    /* JADX INFO: renamed from: d */
    public AbstractC1545D mo1d(long j4, EnumC0914j enumC0914j, InterfaceC0906b interfaceC0906b) {
        switch (this.f10395i) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                float fMo1702K = interfaceC0906b.mo1702K(AbstractC3057x.f10501a);
                return new C1543B(new C1507d(0.0f, -fMo1702K, C1509f.m2739d(j4), C1509f.m2737b(j4) + fMo1702K));
            default:
                float fMo1702K2 = interfaceC0906b.mo1702K(AbstractC3057x.f10501a);
                return new C1543B(new C1507d(-fMo1702K2, 0.0f, C1509f.m2739d(j4) + fMo1702K2, C1509f.m2737b(j4)));
        }
    }

    @Override // p195s.InterfaceC3035b0
    /* JADX INFO: renamed from: e */
    public Object mo5729e(long j4, C3117l0 c3117l0, InterfaceC2542c interfaceC2542c) {
        C3117l0 c3117l1 = new C3117l0(c3117l0.f10703p, interfaceC2542c);
        c3117l1.f10702o = j4;
        C2246m c2246m = C2246m.f7694a;
        Object objMo585n = c3117l1.mo585n(c2246m);
        return objMo585n == EnumC2577a.f8847i ? objMo585n : c2246m;
    }
}
