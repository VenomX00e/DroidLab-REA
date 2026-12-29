package p028F2;

import p035H.C0713d;
import p035H.C0741q;
import p111a.AbstractC1541a;
import p152i3.C2246m;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: F2.x */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0547x implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2493i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2494j;

    public /* synthetic */ C0547x(int i4, int i5, int i6) {
        this.f2493i = i6;
        this.f2494j = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        int i4 = this.f2493i;
        C0741q c0741q = (C0741q) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                AbstractC1541a.m2819b(this.f2494j, c0741q, C0713d.m1379Q(1));
                break;
            default:
                AbstractC0476E0.m1057c(this.f2494j, c0741q, C0713d.m1379Q(1));
                break;
        }
        return C2246m.f7694a;
    }
}
