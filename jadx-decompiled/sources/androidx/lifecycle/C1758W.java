package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: androidx.lifecycle.W */
/* JADX INFO: loaded from: classes.dex */
public final class C1758W {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f6105a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m3590a() {
        LinkedHashMap linkedHashMap = this.f6105a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1755T) it.next()).m3587a();
        }
        linkedHashMap.clear();
    }
}
