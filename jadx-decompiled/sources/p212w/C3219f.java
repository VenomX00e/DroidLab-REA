package p212w;

import p045J0.EnumC0914j;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: w.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3219f extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public static final C3219f f10937j = new C3219f(2);

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return Integer.valueOf(Math.round((1 + (((EnumC0914j) obj2) != EnumC0914j.f3546i ? (-1.0f) * (-1) : -1.0f)) * (((Number) obj).intValue() / 2.0f)));
    }
}
