package p035H;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import p029F3.AbstractC0624y;
import p029F3.C0601l0;
import p053K3.C0983c;
import p171m3.InterfaceC2547h;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: H.W */
/* JADX INFO: loaded from: classes.dex */
public final class C0696W implements InterfaceC0664F0 {

    /* JADX INFO: renamed from: i */
    public final InterfaceC3206e f2890i;

    /* JADX INFO: renamed from: j */
    public final C0983c f2891j;

    /* JADX INFO: renamed from: k */
    public C0601l0 f2892k;

    public C0696W(InterfaceC2547h interfaceC2547h, InterfaceC3206e interfaceC3206e) {
        this.f2890i = interfaceC3206e;
        this.f2891j = AbstractC0624y.m1199b(interfaceC2547h);
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: a */
    public final void mo1255a() throws IllegalAccessException, InvocationTargetException {
        C0601l0 c0601l0 = this.f2892k;
        if (c0601l0 != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            c0601l0.mo1112a(cancellationException);
        }
        this.f2892k = AbstractC0624y.m1215r(this.f2891j, null, this.f2890i, 3);
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: b */
    public final void mo1256b() throws IllegalAccessException, InvocationTargetException {
        C0601l0 c0601l0 = this.f2892k;
        if (c0601l0 != null) {
            c0601l0.mo1137A(new C0700Y());
        }
        this.f2892k = null;
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: c */
    public final void mo1257c() throws IllegalAccessException, InvocationTargetException {
        C0601l0 c0601l0 = this.f2892k;
        if (c0601l0 != null) {
            c0601l0.mo1137A(new C0700Y());
        }
        this.f2892k = null;
    }
}
