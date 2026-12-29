package p043I3;

import p029F3.C0590g;
import p048J3.AbstractC0939b;
import p048J3.AbstractC0941d;
import p171m3.InterfaceC2542c;

/* JADX INFO: renamed from: I3.H */
/* JADX INFO: loaded from: classes.dex */
public final class C0861H extends AbstractC0941d {

    /* JADX INFO: renamed from: a */
    public long f3396a;

    /* JADX INFO: renamed from: b */
    public C0590g f3397b;

    @Override // p048J3.AbstractC0941d
    /* JADX INFO: renamed from: a */
    public final boolean mo1668a(AbstractC0939b abstractC0939b) {
        C0859F c0859f = (C0859F) abstractC0939b;
        if (this.f3396a >= 0) {
            return false;
        }
        long j4 = c0859f.f3389q;
        if (j4 < c0859f.f3390r) {
            c0859f.f3390r = j4;
        }
        this.f3396a = j4;
        return true;
    }

    @Override // p048J3.AbstractC0941d
    /* JADX INFO: renamed from: b */
    public final InterfaceC2542c[] mo1669b(AbstractC0939b abstractC0939b) {
        long j4 = this.f3396a;
        this.f3396a = -1L;
        this.f3397b = null;
        return ((C0859F) abstractC0939b).m1658v(j4);
    }
}
