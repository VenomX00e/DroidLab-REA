package p150i1;

import java.io.FileOutputStream;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: i1.U */
/* JADX INFO: loaded from: classes.dex */
public final class C2181U extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public FileOutputStream f7540l;

    /* JADX INFO: renamed from: m */
    public FileOutputStream f7541m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f7542n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2182V f7543o;

    /* JADX INFO: renamed from: p */
    public int f7544p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2181U(C2182V c2182v, AbstractC2666c abstractC2666c) {
        super(abstractC2666c);
        this.f7543o = c2182v;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7542n = obj;
        this.f7544p |= Integer.MIN_VALUE;
        return this.f7543o.m4391b(null, this);
    }
}
