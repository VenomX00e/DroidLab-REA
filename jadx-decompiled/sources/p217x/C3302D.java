package p217x;

import java.util.Iterator;
import java.util.Map;
import p075Q.InterfaceC1246c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: x.D */
/* JADX INFO: loaded from: classes.dex */
public final class C3302D extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public static final C3302D f11177j = new C3302D(2);

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C3303E c3303e = (C3303E) obj2;
        InterfaceC1246c interfaceC1246c = (InterfaceC1246c) c3303e.f11179b.getValue();
        if (interfaceC1246c != null) {
            Iterator it = c3303e.f11180c.iterator();
            while (it.hasNext()) {
                interfaceC1246c.mo2248d(it.next());
            }
        }
        Map mapM2252c = c3303e.f11178a.m2252c();
        if (mapM2252c.isEmpty()) {
            return null;
        }
        return mapM2252c;
    }
}
