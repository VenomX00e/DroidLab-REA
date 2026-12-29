package p177o0;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2650p implements InterfaceC2659y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2659y f9037b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2654t f9038c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f9039d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC2659y f9040e;

    public /* synthetic */ C2650p(InterfaceC2659y interfaceC2659y, C2654t c2654t, int i4, InterfaceC2659y interfaceC2659y2, int i5) {
        this.f9036a = i5;
        this.f9038c = c2654t;
        this.f9039d = i4;
        this.f9040e = interfaceC2659y2;
        this.f9037b = interfaceC2659y;
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: b */
    public final Map mo5112b() {
        switch (this.f9036a) {
            case 0:
                break;
        }
        return this.f9037b.mo5112b();
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: c */
    public final void mo5113c() {
        boolean z4;
        switch (this.f9036a) {
            case 0:
                int i4 = this.f9039d;
                C2654t c2654t = this.f9038c;
                c2654t.f9049m = i4;
                this.f9040e.mo5113c();
                Set setEntrySet = c2654t.f9056t.entrySet();
                AbstractC3284h.m5898e(setEntrySet, "<this>");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    InterfaceC2629L interfaceC2629L = (InterfaceC2629L) entry.getValue();
                    int iM1683k = c2654t.f9057u.m1683k(key);
                    if (iM1683k < 0 || iM1683k >= c2654t.f9049m) {
                        interfaceC2629L.mo5089a();
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        it.remove();
                    }
                }
                break;
            default:
                int i5 = this.f9039d;
                C2654t c2654t2 = this.f9038c;
                c2654t2.f9048l = i5;
                this.f9040e.mo5113c();
                c2654t2.m5116d(c2654t2.f9048l);
                break;
        }
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: d */
    public final InterfaceC3204c mo5114d() {
        switch (this.f9036a) {
            case 0:
                break;
        }
        return this.f9037b.mo5114d();
    }

    @Override // p177o0.InterfaceC2659y
    public final int getHeight() {
        switch (this.f9036a) {
            case 0:
                break;
        }
        return this.f9037b.getHeight();
    }

    @Override // p177o0.InterfaceC2659y
    public final int getWidth() {
        switch (this.f9036a) {
            case 0:
                break;
        }
        return this.f9037b.getWidth();
    }
}
