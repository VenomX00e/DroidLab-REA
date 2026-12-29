package p075Q;

import java.util.Map;
import p035H.InterfaceC0673K;
import p079R.C1301s;
import p185q.C2724o;

/* JADX INFO: renamed from: Q.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1250g implements InterfaceC0673K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4576a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4577b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4578c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f4579d;

    public C1250g(C1249f c1249f, C1252i c1252i, Object obj) {
        this.f4578c = c1249f;
        this.f4579d = c1252i;
        this.f4577b = obj;
    }

    @Override // p035H.InterfaceC0673K
    /* JADX INFO: renamed from: a */
    public final void mo1308a() {
        switch (this.f4576a) {
            case 0:
                C1249f c1249f = (C1249f) this.f4578c;
                C1252i c1252i = (C1252i) this.f4579d;
                Map map = c1252i.f4585a;
                Object obj = c1249f.f4573a;
                if (c1249f.f4574b) {
                    Map mapM2252c = c1249f.f4575c.m2252c();
                    if (mapM2252c.isEmpty()) {
                        map.remove(obj);
                    } else {
                        map.put(obj, mapM2252c);
                    }
                }
                c1252i.f4586b.remove(this.f4577b);
                break;
            default:
                C1301s c1301s = (C1301s) this.f4578c;
                Object obj2 = this.f4577b;
                c1301s.remove(obj2);
                ((C2724o) this.f4579d).f9264c.m4982g(obj2);
                break;
        }
    }

    public C1250g(C1301s c1301s, Object obj, C2724o c2724o) {
        this.f4578c = c1301s;
        this.f4577b = obj;
        this.f4579d = c2724o;
    }
}
