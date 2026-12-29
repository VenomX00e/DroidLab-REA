package p192r1;

import java.util.List;
import p176o.C2598g;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2994c extends AbstractC2996e {

    /* JADX INFO: renamed from: b */
    public final long f10303b;

    /* JADX INFO: renamed from: c */
    public final long f10304c;

    /* JADX INFO: renamed from: d */
    public final boolean f10305d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2994c(List list, long j4, long j5, boolean z4) {
        super(list);
        AbstractC3284h.m5898e(list, "cubics");
        this.f10303b = j4;
        this.f10304c = j5;
        this.f10305d = z4;
    }

    public final String toString() {
        return "Corner: vertex=" + ((Object) C2598g.m5018b(this.f10303b)) + ", center=" + ((Object) C2598g.m5018b(this.f10304c)) + ", convex=" + this.f10305d;
    }
}
