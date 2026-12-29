package p172n;

import java.util.HashMap;

/* JADX INFO: renamed from: n.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2550a extends C2555f {

    /* JADX INFO: renamed from: m */
    public final HashMap f8784m = new HashMap();

    @Override // p172n.C2555f
    /* JADX INFO: renamed from: b */
    public final C2552c mo4958b(Object obj) {
        return (C2552c) this.f8784m.get(obj);
    }

    @Override // p172n.C2555f
    /* JADX INFO: renamed from: c */
    public final Object mo4959c(Object obj) {
        Object objMo4959c = super.mo4959c(obj);
        this.f8784m.remove(obj);
        return objMo4959c;
    }
}
