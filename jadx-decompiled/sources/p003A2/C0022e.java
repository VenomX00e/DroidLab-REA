package p003A2;

import java.util.Date;
import java.util.HashMap;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3455f;
import p225y2.InterfaceC3456g;
import p230z2.InterfaceC3496a;

/* JADX INFO: renamed from: A2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0022e implements InterfaceC3496a {

    /* JADX INFO: renamed from: f */
    public static final C0019b f46f;

    /* JADX INFO: renamed from: g */
    public static final C0019b f47g;

    /* JADX INFO: renamed from: a */
    public final HashMap f49a;

    /* JADX INFO: renamed from: b */
    public final HashMap f50b;

    /* JADX INFO: renamed from: c */
    public final C0018a f51c;

    /* JADX INFO: renamed from: d */
    public boolean f52d;

    /* JADX INFO: renamed from: e */
    public static final C0018a f45e = new C0018a(0);

    /* JADX INFO: renamed from: h */
    public static final C0021d f48h = new C0021d();

    /* JADX WARN: Type inference failed for: r0v1, types: [A2.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [A2.b] */
    static {
        final int i4 = 0;
        f46f = new InterfaceC3455f() { // from class: A2.b
            @Override // p225y2.InterfaceC3450a
            /* JADX INFO: renamed from: a */
            public final void mo11a(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        ((InterfaceC3456g) obj2).mo32c((String) obj);
                        break;
                    default:
                        ((InterfaceC3456g) obj2).mo33d(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i5 = 1;
        f47g = new InterfaceC3455f() { // from class: A2.b
            @Override // p225y2.InterfaceC3450a
            /* JADX INFO: renamed from: a */
            public final void mo11a(Object obj, Object obj2) {
                switch (i5) {
                    case 0:
                        ((InterfaceC3456g) obj2).mo32c((String) obj);
                        break;
                    default:
                        ((InterfaceC3456g) obj2).mo33d(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public C0022e() {
        HashMap map = new HashMap();
        this.f49a = map;
        HashMap map2 = new HashMap();
        this.f50b = map2;
        this.f51c = f45e;
        this.f52d = false;
        map2.put(String.class, f46f);
        map.remove(String.class);
        map2.put(Boolean.class, f47g);
        map.remove(Boolean.class);
        map2.put(Date.class, f48h);
        map.remove(Date.class);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC3496a m29a(Class cls, InterfaceC3453d interfaceC3453d) {
        this.f49a.put(cls, interfaceC3453d);
        this.f50b.remove(cls);
        return this;
    }
}
