package p178o1;

import java.nio.ByteBuffer;
import p155j2.C2316a;

/* JADX INFO: renamed from: o1.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2663c {

    /* JADX INFO: renamed from: a */
    public int f9063a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer f9064b;

    /* JADX INFO: renamed from: c */
    public int f9065c;

    /* JADX INFO: renamed from: d */
    public int f9066d;

    public AbstractC2663c() {
        if (C2316a.f8047j == null) {
            C2316a.f8047j = new C2316a(6);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m5124a(int i4) {
        if (i4 < this.f9066d) {
            return this.f9064b.getShort(this.f9065c + i4);
        }
        return 0;
    }
}
