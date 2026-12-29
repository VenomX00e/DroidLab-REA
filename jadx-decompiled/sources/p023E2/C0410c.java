package p023E2;

import p018D2.C0279d3;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: E2.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0410c implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1991i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1992j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f1993k;

    public /* synthetic */ C0410c(int i4, int i5, Object obj) {
        this.f1991i = i5;
        this.f1992j = obj;
        this.f1993k = i4;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f1991i) {
            case 0:
                C0411d c0411d = (C0411d) this.f1992j;
                c0411d.f2015x[this.f1993k] = ((Float) obj).floatValue();
                c0411d.invalidate();
                break;
            case 1:
                C0411d c0411d2 = (C0411d) this.f1992j;
                c0411d2.f2016y[this.f1993k] = ((Float) obj).floatValue();
                c0411d2.invalidate();
                break;
            default:
                ((C0279d3) this.f1992j).m642M(this.f1993k, ((Integer) obj).intValue());
                break;
        }
        return C2246m.f7694a;
    }
}
