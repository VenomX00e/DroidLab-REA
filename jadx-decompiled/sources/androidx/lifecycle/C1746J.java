package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p075Q.C1255l;
import p117b.AbstractActivityC1798l;
import p117b.C1796j;
import p229z1.InterfaceC3492d;

/* JADX INFO: renamed from: androidx.lifecycle.J */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1746J implements InterfaceC3492d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6075a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6076b;

    public /* synthetic */ C1746J(int i4, Object obj) {
        this.f6075a = i4;
        this.f6076b = obj;
    }

    @Override // p229z1.InterfaceC3492d
    /* JADX INFO: renamed from: a */
    public final Bundle mo3572a() {
        switch (this.f6075a) {
            case 0:
                return C1747K.m3573a((C1747K) this.f6076b);
            case 1:
                AbstractActivityC1798l abstractActivityC1798l = (AbstractActivityC1798l) this.f6076b;
                Bundle bundle = new Bundle();
                C1796j c1796j = abstractActivityC1798l.f6288q;
                c1796j.getClass();
                LinkedHashMap linkedHashMap = c1796j.f6270b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c1796j.f6272d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(c1796j.f6275g));
                return bundle;
            default:
                Map mapM2252c = ((C1255l) this.f6076b).m2252c();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : ((LinkedHashMap) mapM2252c).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
        }
    }
}
