package p190r;

/* JADX INFO: renamed from: r.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2866j {

    /* JADX INFO: renamed from: a */
    public final C2872m f9814a;

    /* JADX INFO: renamed from: b */
    public final int f9815b;

    public C2866j(C2872m c2872m, int i4) {
        this.f9814a = c2872m;
        this.f9815b = i4;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
        int i4 = this.f9815b;
        if (i4 != 1) {
            str = i4 != 2 ? "null" : "Finished";
        } else {
            str = "BoundReached";
        }
        sb.append(str);
        sb.append(", endState=");
        sb.append(this.f9814a);
        sb.append(')');
        return sb.toString();
    }
}
