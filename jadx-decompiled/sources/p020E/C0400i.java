package p020E;

import p035H.C0713d;
import p035H.C0741q;
import p087T.InterfaceC1364l;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: E.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0400i extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC3202a f1935j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC1364l f1936k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f1937l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f1938m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f1939n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f1940o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC3204c f1941p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0400i(InterfaceC3202a interfaceC3202a, InterfaceC1364l interfaceC1364l, long j4, long j5, int i4, float f, InterfaceC3204c interfaceC3204c, int i5) {
        super(2);
        this.f1935j = interfaceC3202a;
        this.f1936k = interfaceC1364l;
        this.f1937l = j4;
        this.f1938m = j5;
        this.f1939n = i4;
        this.f1940o = f;
        this.f1941p = interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iM1379Q = C0713d.m1379Q(3457);
        AbstractC0401j.m956a(this.f1935j, this.f1936k, this.f1937l, this.f1938m, this.f1939n, this.f1940o, this.f1941p, (C0741q) obj, iM1379Q);
        return C2246m.f7694a;
    }
}
