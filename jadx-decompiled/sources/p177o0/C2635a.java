package p177o0;

import p211v3.InterfaceC3206e;
import p216w3.AbstractC3282f;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: o0.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2635a extends AbstractC3282f implements InterfaceC3206e {

    /* JADX INFO: renamed from: q */
    public static final C2635a f9006q = new C2635a(2, AbstractC3457a.class, "min", "min(II)I", 1);

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
