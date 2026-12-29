package p075Q;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p008B2.C0039g;
import p010C.C0051g;
import p019D3.AbstractC0388i;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: Q.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1255l implements InterfaceC1254k {

    /* JADX INFO: renamed from: a */
    public final AbstractC3285i f4591a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f4592b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f4593c;

    /* JADX WARN: Multi-variable type inference failed */
    public C1255l(Map map, InterfaceC3204c interfaceC3204c) {
        this.f4591a = (AbstractC3285i) interfaceC3204c;
        this.f4592b = map != null ? AbstractC2360w.m4619r(map) : new LinkedHashMap();
        this.f4593c = new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v3.c, w3.i] */
    @Override // p075Q.InterfaceC1254k
    /* JADX INFO: renamed from: a */
    public final boolean mo2249a(Object obj) {
        return ((Boolean) this.f4591a.mo64h(obj)).booleanValue();
    }

    @Override // p075Q.InterfaceC1254k
    /* JADX INFO: renamed from: b */
    public final Object mo2250b(String str) {
        LinkedHashMap linkedHashMap = this.f4592b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: c */
    public final Map m2252c() {
        LinkedHashMap linkedHashMapM4619r = AbstractC2360w.m4619r(this.f4592b);
        for (Map.Entry entry : this.f4593c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objMo135a = ((InterfaceC3202a) list.get(0)).mo135a();
                if (objMo135a == null) {
                    continue;
                } else {
                    if (!mo2249a(objMo135a)) {
                        throw new IllegalStateException(AbstractC0388i.m952x(objMo135a).toString());
                    }
                    linkedHashMapM4619r.put(str, AbstractC2350m.m4576e(objMo135a));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i4 = 0; i4 < size; i4++) {
                    Object objMo135a2 = ((InterfaceC3202a) list.get(i4)).mo135a();
                    if (objMo135a2 != null && !mo2249a(objMo135a2)) {
                        throw new IllegalStateException(AbstractC0388i.m952x(objMo135a2).toString());
                    }
                    arrayList.add(objMo135a2);
                }
                linkedHashMapM4619r.put(str, arrayList);
            }
        }
        return linkedHashMapM4619r;
    }

    @Override // p075Q.InterfaceC1254k
    /* JADX INFO: renamed from: e */
    public final C0039g mo2251e(String str, C0051g c0051g) {
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (!AbstractC3457a.m6012G(str.charAt(i4))) {
                LinkedHashMap linkedHashMap = this.f4593c;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(c0051g);
                return new C0039g(this, str, c0051g, 11);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
