package p047J2;

import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: J2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0935p {

    /* JADX INFO: renamed from: a */
    public int f3629a;

    /* JADX INFO: renamed from: b */
    public long f3630b;

    /* JADX INFO: renamed from: c */
    public int f3631c;

    /* JADX INFO: renamed from: d */
    public long f3632d;

    /* JADX INFO: renamed from: a */
    public final void m1753a(long j4, int i4, InterfaceC3202a interfaceC3202a) {
        int i5 = this.f3629a;
        if (i5 == 0 || i5 == i4 || j4 - this.f3630b >= 400) {
            this.f3629a = i4;
            this.f3630b = j4;
            return;
        }
        this.f3629a = 0;
        this.f3630b = 0L;
        if (j4 - this.f3632d < 1800) {
            int i6 = this.f3631c + 1;
            this.f3631c = i6;
            if (i6 >= 2) {
                interfaceC3202a.mo135a();
                this.f3631c = 0;
                this.f3632d = 0L;
                return;
            }
        } else {
            this.f3631c = 1;
        }
        this.f3632d = j4;
    }
}
