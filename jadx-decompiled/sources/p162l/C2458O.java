package p162l;

/* JADX INFO: renamed from: l.O */
/* JADX INFO: loaded from: classes.dex */
public final class C2458O {

    /* JADX INFO: renamed from: a */
    public int f8534a;

    /* JADX INFO: renamed from: b */
    public int f8535b;

    /* JADX INFO: renamed from: c */
    public int f8536c;

    /* JADX INFO: renamed from: d */
    public int f8537d;

    /* JADX INFO: renamed from: e */
    public int f8538e;

    /* JADX INFO: renamed from: f */
    public int f8539f;

    /* JADX INFO: renamed from: g */
    public boolean f8540g;

    /* JADX INFO: renamed from: h */
    public boolean f8541h;

    /* JADX INFO: renamed from: a */
    public final void m4807a(int i4, int i5) {
        this.f8536c = i4;
        this.f8537d = i5;
        this.f8541h = true;
        if (this.f8540g) {
            if (i5 != Integer.MIN_VALUE) {
                this.f8534a = i5;
            }
            if (i4 != Integer.MIN_VALUE) {
                this.f8535b = i4;
                return;
            }
            return;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f8534a = i4;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f8535b = i5;
        }
    }
}
