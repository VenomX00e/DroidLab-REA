package p154j0;

import p008B2.C0039g;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: j0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2312c extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f8030l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0039g f8031m;

    /* JADX INFO: renamed from: n */
    public int f8032n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2312c(C0039g c0039g, AbstractC2666c abstractC2666c) {
        super(abstractC2666c);
        this.f8031m = c0039g;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f8030l = obj;
        this.f8032n |= Integer.MIN_VALUE;
        return this.f8031m.m126z(0L, this);
    }
}
