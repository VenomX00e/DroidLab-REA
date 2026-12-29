package p035H;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: H.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0710c {

    /* JADX INFO: renamed from: a */
    public int f2924a;

    public C0710c(int i4) {
        this.f2924a = i4;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1362a() {
        return this.f2924a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        return AbstractC0025a.m50l(sb, this.f2924a, " }");
    }
}
