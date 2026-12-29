package p150i1;

import java.io.FileInputStream;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: i1.M */
/* JADX INFO: loaded from: classes.dex */
public final class C2174M extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public Object f7510l;

    /* JADX INFO: renamed from: m */
    public FileInputStream f7511m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f7512n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2175N f7513o;

    /* JADX INFO: renamed from: p */
    public int f7514p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2174M(C2175N c2175n, AbstractC2666c abstractC2666c) {
        super(abstractC2666c);
        this.f7513o = c2175n;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7512n = obj;
        this.f7514p |= Integer.MIN_VALUE;
        return C2175N.m4388a(this.f7513o, this);
    }
}
