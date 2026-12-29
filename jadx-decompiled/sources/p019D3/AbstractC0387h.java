package p019D3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p013C2.C0126n;
import p018D2.C0344r;
import p156j3.AbstractC2350m;
import p156j3.C2357t;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: D3.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0387h extends AbstractC0388i {
    /* JADX INFO: renamed from: b0 */
    public static Object m898b0(C0383d c0383d) {
        C0382c c0382c = new C0382c(c0383d);
        if (c0382c.hasNext()) {
            return c0382c.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public static InterfaceC0385f m899c0(Object obj, InterfaceC3204c interfaceC3204c) {
        return obj == null ? C0381b.f1896a : new C0383d(new C0126n(10, obj), interfaceC3204c, 1);
    }

    /* JADX INFO: renamed from: d0 */
    public static C0383d m900d0(InterfaceC0385f interfaceC0385f, InterfaceC3204c interfaceC3204c) {
        return new C0383d(new C0383d(interfaceC0385f, interfaceC3204c), new C0344r(4), 0);
    }

    /* JADX INFO: renamed from: e0 */
    public static List m901e0(InterfaceC0385f interfaceC0385f) {
        Iterator it = interfaceC0385f.iterator();
        if (!it.hasNext()) {
            return C2357t.f8136i;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC2350m.m4591t(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
