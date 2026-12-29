package p068O1;

import p013C2.RunnableC0131r;
import p146h2.C2142a;
import p155j2.C2317b;
import p155j2.C2319d;
import p155j2.C2326k;
import p160k2.InterfaceC2417b;

/* JADX INFO: renamed from: O1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1142f implements InterfaceC2417b {

    /* JADX INFO: renamed from: a */
    public boolean f4256a;

    /* JADX INFO: renamed from: b */
    public Object f4257b;

    /* JADX INFO: renamed from: c */
    public Object f4258c;

    /* JADX INFO: renamed from: d */
    public Object f4259d;

    /* JADX INFO: renamed from: e */
    public Object f4260e;

    /* JADX INFO: renamed from: f */
    public Object f4261f;

    @Override // p160k2.InterfaceC2417b
    /* JADX INFO: renamed from: a */
    public void mo2083a(C2142a c2142a) {
        ((C2319d) this.f4261f).f8076m.post(new RunnableC0131r(19, this, c2142a, false));
    }

    /* JADX INFO: renamed from: b */
    public void m2084b(C2142a c2142a) {
        C2326k c2326k = (C2326k) ((C2319d) this.f4261f).f8073j.get((C2317b) this.f4258c);
        if (c2326k != null) {
            c2326k.m4513p(c2142a);
        }
    }
}
