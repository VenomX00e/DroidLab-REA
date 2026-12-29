package p171m3;

import p163l0.AbstractC2517d;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: m3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2540a implements InterfaceC2545f {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2546g f8777i;

    public AbstractC2540a(InterfaceC2546g interfaceC2546g) {
        this.f8777i = interfaceC2546g;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    public /* bridge */ InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4921n(this, interfaceC2546g);
    }

    @Override // p171m3.InterfaceC2545f
    public final InterfaceC2546g getKey() {
        return this.f8777i;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: i */
    public final Object mo1161i(Object obj, InterfaceC3206e interfaceC3206e) {
        return interfaceC3206e.mo63f(obj, this);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: o */
    public final /* bridge */ InterfaceC2547h mo1162o(InterfaceC2547h interfaceC2547h) {
        return AbstractC2517d.m4923p(this, interfaceC2547h);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: s */
    public /* bridge */ InterfaceC2545f mo1163s(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4919l(this, interfaceC2546g);
    }
}
