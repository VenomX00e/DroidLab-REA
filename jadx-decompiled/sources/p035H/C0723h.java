package p035H;

import java.util.ArrayList;
import p010C.C0051g;
import p029F3.C0590g;
import p156j3.AbstractC2350m;
import p163l0.AbstractC2517d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2546g;
import p171m3.InterfaceC2547h;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0723h implements InterfaceC0705a0 {

    /* JADX INFO: renamed from: i */
    public final C0051g f2942i;

    /* JADX INFO: renamed from: k */
    public Throwable f2944k;

    /* JADX INFO: renamed from: j */
    public final Object f2943j = new Object();

    /* JADX INFO: renamed from: l */
    public ArrayList f2945l = new ArrayList();

    /* JADX INFO: renamed from: m */
    public ArrayList f2946m = new ArrayList();

    /* JADX INFO: renamed from: n */
    public final C0716e f2947n = new C0716e(0);

    public C0723h(C0051g c0051g) {
        this.f2942i = c0051g;
    }

    /* JADX INFO: renamed from: d */
    public final void m1407d(long j4) {
        Object objM6062s;
        synchronized (this.f2943j) {
            try {
                ArrayList arrayList = this.f2945l;
                this.f2945l = this.f2946m;
                this.f2946m = arrayList;
                this.f2947n.set(0);
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    C0719f c0719f = (C0719f) arrayList.get(i4);
                    C0590g c0590g = c0719f.f2936b;
                    try {
                        objM6062s = c0719f.f2935a.mo64h(Long.valueOf(j4));
                    } catch (Throwable th) {
                        objM6062s = AbstractC3457a.m6062s(th);
                    }
                    c0590g.resumeWith(objM6062s);
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    public final InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4921n(this, interfaceC2546g);
    }

    @Override // p035H.InterfaceC0705a0
    /* JADX INFO: renamed from: g */
    public final Object mo1285g(InterfaceC3204c interfaceC3204c, InterfaceC2542c interfaceC2542c) {
        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(interfaceC2542c));
        c0590g.m1181r();
        C0719f c0719f = new C0719f(c0590g, interfaceC3204c);
        synchronized (this.f2943j) {
            Throwable th = this.f2944k;
            if (th != null) {
                c0590g.resumeWith(AbstractC3457a.m6062s(th));
            } else {
                boolean zIsEmpty = this.f2945l.isEmpty();
                this.f2945l.add(c0719f);
                if (zIsEmpty) {
                    this.f2947n.set(1);
                }
                c0590g.m1183t(new C0721g(this, 0, c0719f));
                if (zIsEmpty) {
                    try {
                        this.f2942i.mo135a();
                    } catch (Throwable th2) {
                        synchronized (this.f2943j) {
                            try {
                                if (this.f2944k == null) {
                                    this.f2944k = th2;
                                    ArrayList arrayList = this.f2945l;
                                    int size = arrayList.size();
                                    for (int i4 = 0; i4 < size; i4++) {
                                        ((C0719f) arrayList.get(i4)).f2936b.resumeWith(AbstractC3457a.m6062s(th2));
                                    }
                                    this.f2945l.clear();
                                    this.f2947n.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        return c0590g.m1180q();
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: i */
    public final Object mo1161i(Object obj, InterfaceC3206e interfaceC3206e) {
        return interfaceC3206e.mo63f(obj, this);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: o */
    public final InterfaceC2547h mo1162o(InterfaceC2547h interfaceC2547h) {
        return AbstractC2517d.m4923p(this, interfaceC2547h);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: s */
    public final InterfaceC2545f mo1163s(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4919l(this, interfaceC2546g);
    }
}
