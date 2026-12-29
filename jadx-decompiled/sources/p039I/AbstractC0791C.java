package p039I;

import p035H.C0678M0;
import p035H.C0751v;
import p162l.C2488j0;
import p216w3.AbstractC3296t;

/* JADX INFO: renamed from: I.C */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0791C {

    /* JADX INFO: renamed from: a */
    public final int f3173a;

    /* JADX INFO: renamed from: b */
    public final int f3174b;

    public AbstractC0791C(int i4, int i5) {
        this.f3173a = i4;
        this.f3174b = i5;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v);

    /* JADX INFO: renamed from: b */
    public String mo1573b(int i4) {
        return "IntParameter(" + i4 + ')';
    }

    /* JADX INFO: renamed from: c */
    public String mo1574c(int i4) {
        return "ObjectParameter(" + i4 + ')';
    }

    public final String toString() {
        String strM5890b = AbstractC3296t.m5905a(getClass()).m5890b();
        return strM5890b == null ? "" : strM5890b;
    }

    public /* synthetic */ AbstractC0791C(int i4, int i5, int i6) {
        this((i6 & 1) != 0 ? 0 : i4, (i6 & 2) != 0 ? 0 : i5);
    }
}
