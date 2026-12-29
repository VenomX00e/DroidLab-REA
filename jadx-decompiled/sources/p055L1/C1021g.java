package p055L1;

import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p027F1.C0458a;
import p027F1.C0459b;
import p027F1.C0464g;
import p041I1.C0834b;
import p041I1.C0835c;
import p041I1.C0843k;
import p156j3.C2357t;
import p195s.AbstractC3030Y;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1021g {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f3846b = 0;

    /* JADX INFO: renamed from: a */
    public final int f3847a;

    public C1021g() {
        AbstractC3030Y.m5730a(3, "verificationMode");
        this.f3847a = 3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1882a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (AbstractC3284h.m5894a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return AbstractC3284h.m5894a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1883b(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (m1882a((SidecarDisplayFeature) list.get(i4), (SidecarDisplayFeature) list2.get(i4))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final C0843k m1884c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new C0843k(C2357t.f8136i);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        AbstractC1016b.m1877d(sidecarDeviceState2, AbstractC1016b.m1875b(sidecarDeviceState));
        return new C0843k(m1885d(AbstractC1016b.m1876c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m1885d(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0835c c0835cM1886e = m1886e((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (c0835cM1886e != null) {
                arrayList.add(c0835cM1886e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final C0835c m1886e(SidecarDisplayFeature sidecarDisplayFeature, SidecarDeviceState sidecarDeviceState) {
        C0834b c0834b;
        C0834b c0834b2 = C0834b.f3259m;
        AbstractC3284h.m5898e(sidecarDisplayFeature, "feature");
        int i4 = this.f3847a;
        AbstractC3030Y.m5730a(i4, "verificationMode");
        SidecarDisplayFeature sidecarDisplayFeature2 = (SidecarDisplayFeature) new C0464g(sidecarDisplayFeature, i4, C0458a.f2172a).mo1052R("Type must be either TYPE_FOLD or TYPE_HINGE", C1017c.f3842j).mo1052R("Feature bounds must not be 0", C1018d.f3843j).mo1052R("TYPE_FOLD must have 0 area", C1019e.f3844j).mo1052R("Feature be pinned to either left or top", C1020f.f3845j).mo1053u();
        if (sidecarDisplayFeature2 == null) {
            return null;
        }
        int type = sidecarDisplayFeature2.getType();
        if (type == 1) {
            c0834b = C0834b.f3261o;
        } else {
            if (type != 2) {
                return null;
            }
            c0834b = C0834b.f3262p;
        }
        int iM1875b = AbstractC1016b.m1875b(sidecarDeviceState);
        if (iM1875b == 0 || iM1875b == 1) {
            return null;
        }
        if (iM1875b == 2) {
            c0834b2 = C0834b.f3260n;
        } else if (iM1875b != 3 && iM1875b == 4) {
            return null;
        }
        Rect rect = sidecarDisplayFeature.getRect();
        AbstractC3284h.m5897d(rect, "feature.rect");
        return new C0835c(new C0459b(rect), c0834b, c0834b2);
    }
}
