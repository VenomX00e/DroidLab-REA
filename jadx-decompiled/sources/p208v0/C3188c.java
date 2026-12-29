package p208v0;

import p045J0.C0912h;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: v0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3188c extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public ScrollCaptureCallbackC3191f f10877l;

    /* JADX INFO: renamed from: m */
    public Object f10878m;

    /* JADX INFO: renamed from: n */
    public C0912h f10879n;

    /* JADX INFO: renamed from: o */
    public int f10880o;

    /* JADX INFO: renamed from: p */
    public int f10881p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f10882q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ScrollCaptureCallbackC3191f f10883r;

    /* JADX INFO: renamed from: s */
    public int f10884s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3188c(ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f, AbstractC2666c abstractC2666c) {
        super(abstractC2666c);
        this.f10883r = scrollCaptureCallbackC3191f;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f10882q = obj;
        this.f10884s |= Integer.MIN_VALUE;
        return ScrollCaptureCallbackC3191f.m5810a(this.f10883r, null, null, this);
    }
}
