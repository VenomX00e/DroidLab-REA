package p028F2;

import p019D3.AbstractC0388i;
import p035H.C0713d;
import p035H.C0741q;
import p080R0.AbstractC1312d;
import p087T.InterfaceC1364l;
import p111a.AbstractC1541a;
import p152i3.C2246m;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0503b implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2342i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0497W f2343j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC1364l f2344k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f2345l;

    public /* synthetic */ C0503b(C0497W c0497w, InterfaceC1364l interfaceC1364l, int i4, int i5) {
        this.f2342i = i5;
        this.f2343j = c0497w;
        this.f2344k = interfaceC1364l;
        this.f2345l = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        int i4 = this.f2342i;
        C0741q c0741q = (C0741q) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                AbstractC2686a.m5189a(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 1:
                AbstractC3457a.m6032a(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC1312d.m2373a(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC1541a.m2821c(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                AbstractC0388i.m928a(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                AbstractC2686a.m5190b(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC1312d.m2375c(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                AbstractC1541a.m2828h(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                AbstractC2686a.m5191c(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 9:
                AbstractC3457a.m6038d(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 10:
                AbstractC0475E.m1054a(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 11:
                AbstractC1312d.m2376d(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 12:
                AbstractC1541a.m2829i(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 13:
                AbstractC0388i.m935g(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 14:
                AbstractC0487L.m1074a(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 15:
                AbstractC3457a.m6044g(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 16:
                AbstractC1541a.m2830j(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 17:
                AbstractC2686a.m5194f(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 18:
                AbstractC3457a.m6048i(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 19:
                AbstractC1312d.m2377e(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 20:
                AbstractC0538s0.m1080a(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            case 21:
                AbstractC1541a.m2832l(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
            default:
                AbstractC0484I0.m1073a(this.f2343j, this.f2344k, c0741q, C0713d.m1379Q(this.f2345l | 1));
                break;
        }
        return C2246m.f7694a;
    }
}
