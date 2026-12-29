package p019D3;

import java.util.Iterator;
import p024E3.C0432b;
import p024E3.C0433c;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: D3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0390k implements Iterable, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0433c f1912i;

    public C0390k(C0433c c0433c) {
        this.f1912i = c0433c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0432b(this.f1912i);
    }
}
