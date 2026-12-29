package p075Q;

import java.util.Map;
import p011C0.C0058e;
import p035H.C0709b1;

/* JADX INFO: renamed from: Q.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1249f {

    /* JADX INFO: renamed from: a */
    public final Object f4573a;

    /* JADX INFO: renamed from: b */
    public boolean f4574b = true;

    /* JADX INFO: renamed from: c */
    public final C1255l f4575c;

    public C1249f(C1252i c1252i, Object obj) {
        this.f4573a = obj;
        Map map = (Map) c1252i.f4585a.get(obj);
        C0058e c0058e = new C0058e(6, c1252i);
        C0709b1 c0709b1 = AbstractC1256m.f4594a;
        this.f4575c = new C1255l(map, c0058e);
    }
}
