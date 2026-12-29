package p028F2;

import p019D3.AbstractC0388i;
import p035H.C0713d;
import p035H.C0741q;
import p087T.InterfaceC1364l;
import p152i3.C2246m;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: F2.Z */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0500Z implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2333i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f2334j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC1364l f2335k;

    public /* synthetic */ C0500Z(long j4, InterfaceC1364l interfaceC1364l, int i4, int i5) {
        this.f2333i = i5;
        this.f2334j = j4;
        this.f2335k = interfaceC1364l;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        int i4 = this.f2333i;
        C0741q c0741q = (C0741q) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                AbstractC0388i.m934f(this.f2334j, this.f2335k, c0741q, C0713d.m1379Q(55));
                break;
            default:
                AbstractC0388i.m932d(this.f2334j, this.f2335k, c0741q, C0713d.m1379Q(55));
                break;
        }
        return C2246m.f7694a;
    }
}
