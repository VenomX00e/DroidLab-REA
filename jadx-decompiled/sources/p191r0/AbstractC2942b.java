package p191r0;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2942b {

    /* JADX INFO: renamed from: a */
    public String f10068a;

    /* JADX INFO: renamed from: b */
    public final int[] f10069b = new int[2];

    /* JADX INFO: renamed from: a */
    public abstract int[] mo5591a(int i4);

    /* JADX INFO: renamed from: b */
    public final int[] m5592b(int i4, int i5) {
        if (i4 < 0 || i5 < 0 || i4 == i5) {
            return null;
        }
        int[] iArr = this.f10069b;
        iArr[0] = i4;
        iArr[1] = i5;
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    public final String m5593c() {
        String str = this.f10068a;
        if (str != null) {
            return str;
        }
        AbstractC3284h.m5903j("text");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public abstract int[] mo5594d(int i4);
}
