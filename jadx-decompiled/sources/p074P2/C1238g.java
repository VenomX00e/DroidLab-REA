package p074P2;

import android.content.Context;
import io.flutter.plugin.platform.C2277i;
import java.util.ArrayList;
import java.util.List;
import p008B2.C0039g;
import p069O2.AbstractActivityC1166c;
import p078Q2.C1267a;
import p090T2.C1397d;

/* JADX INFO: renamed from: P2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1238g {

    /* JADX INFO: renamed from: a */
    public final ArrayList f4548a = new ArrayList();

    public C1238g(AbstractActivityC1166c abstractActivityC1166c, String[] strArr) {
        C1397d c1397d = (C1397d) C0039g.m82H().f98j;
        if (c1397d.f4997a) {
            return;
        }
        c1397d.m2470c(abstractActivityC1166c.getApplicationContext());
        c1397d.m2469a(abstractActivityC1166c.getApplicationContext(), strArr);
    }

    /* JADX INFO: renamed from: a */
    public final C1234c m2243a(C1237f c1237f) {
        C1234c c1234c;
        Context context = c1237f.f4542a;
        C1267a c1267a = c1237f.f4543b;
        String str = c1237f.f4544c;
        List<String> list = c1237f.f4545d;
        C2277i c2277i = new C2277i();
        boolean z4 = c1237f.f4546e;
        boolean z5 = c1237f.f4547f;
        if (c1267a == null) {
            C1397d c1397d = (C1397d) C0039g.m82H().f98j;
            if (!c1397d.f4997a) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            c1267a = new C1267a((String) c1397d.f5000d.f4992c, "main");
        }
        C1267a c1267a2 = c1267a;
        ArrayList arrayList = this.f4548a;
        if (arrayList.size() == 0) {
            c1234c = new C1234c(context, null, c2277i, z4, z5);
            if (str != null) {
                c1234c.f4518i.f5173a.m2770a("setInitialRoute", str, null);
            }
            c1234c.f4512c.m2260d(c1267a2, list);
        } else {
            C1234c c1234c2 = (C1234c) arrayList.get(0);
            if (!c1234c2.f4510a.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            c1234c = new C1234c(context, c1234c2.f4510a.spawn(c1267a2.f4604c, c1267a2.f4603b, str, list, C1234c.f4508y), c2277i, z4, z5);
        }
        arrayList.add(c1234c);
        c1234c.f4531v.add(new C1236e(this, c1234c));
        return c1234c;
    }
}
