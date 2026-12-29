package p028F2;

import p035H.C0713d;
import p035H.C0741q;
import p111a.AbstractC1541a;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: F2.w */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0545w implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2487i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ char f2488j;

    public /* synthetic */ C0545w(char c2, int i4, int i5) {
        this.f2487i = i5;
        this.f2488j = c2;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        int i4 = this.f2487i;
        C0741q c0741q = (C0741q) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                AbstractC1541a.m2826g(this.f2488j, c0741q, C0713d.m1379Q(1));
                break;
            case 1:
                AbstractC0487L.m1075b(this.f2488j, c0741q, C0713d.m1379Q(1));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC0476E0.m1065k(this.f2488j, c0741q, C0713d.m1379Q(1));
                break;
            default:
                AbstractC0476E0.m1059e(this.f2488j, c0741q, C0713d.m1379Q(1));
                break;
        }
        return C2246m.f7694a;
    }
}
