package p038H3;

import p029F3.C0590g;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: H3.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0783p implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0590g f3168i;

    public C0783p(C0590g c0590g) {
        this.f3168i = c0590g;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C0590g c0590g = this.f3168i;
        C2246m c2246m = C2246m.f7694a;
        c0590g.resumeWith(c2246m);
        return c2246m;
    }
}
