package p186q0;

import p035H.C0751v;
import p044J.C0902d;
import p087T.AbstractC1363k;
import p087T.InterfaceC1362j;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.S */
/* JADX INFO: loaded from: classes.dex */
public final class C2753S {

    /* JADX INFO: renamed from: a */
    public AbstractC1363k f9450a;

    /* JADX INFO: renamed from: b */
    public int f9451b;

    /* JADX INFO: renamed from: c */
    public C0902d f9452c;

    /* JADX INFO: renamed from: d */
    public C0902d f9453d;

    /* JADX INFO: renamed from: e */
    public boolean f9454e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0751v f9455f;

    public C2753S(C0751v c0751v, AbstractC1363k abstractC1363k, int i4, C0902d c0902d, C0902d c0902d2, boolean z4) {
        this.f9455f = c0751v;
        this.f9450a = abstractC1363k;
        this.f9451b = i4;
        this.f9452c = c0902d;
        this.f9453d = c0902d2;
        this.f9454e = z4;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5361a(int i4, int i5) {
        C0902d c0902d = this.f9452c;
        int i6 = this.f9451b;
        InterfaceC1362j interfaceC1362j = (InterfaceC1362j) c0902d.f3517i[i4 + i6];
        InterfaceC1362j interfaceC1362j2 = (InterfaceC1362j) this.f9453d.f3517i[i6 + i5];
        C2754T c2754t = AbstractC2755U.f9456a;
        return AbstractC3284h.m5894a(interfaceC1362j, interfaceC1362j2) || interfaceC1362j.getClass() == interfaceC1362j2.getClass();
    }
}
