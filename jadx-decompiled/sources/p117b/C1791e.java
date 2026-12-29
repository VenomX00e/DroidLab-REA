package p117b;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p229z1.C3493e;

/* JADX INFO: renamed from: b.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1791e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractActivityC1798l f6260a;

    public /* synthetic */ C1791e(AbstractActivityC1798l abstractActivityC1798l) {
        this.f6260a = abstractActivityC1798l;
    }

    /* JADX INFO: renamed from: a */
    public final void m3671a(Context context) {
        AbstractC3284h.m5898e(context, "it");
        AbstractActivityC1798l abstractActivityC1798l = this.f6260a;
        Bundle bundleM6117a = ((C3493e) abstractActivityC1798l.f6283l.f5153c).m6117a("android:support:activity-result");
        if (bundleM6117a != null) {
            C1796j c1796j = abstractActivityC1798l.f6288q;
            LinkedHashMap linkedHashMap = c1796j.f6270b;
            LinkedHashMap linkedHashMap2 = c1796j.f6269a;
            Bundle bundle = c1796j.f6275g;
            ArrayList<Integer> integerArrayList = bundleM6117a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleM6117a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleM6117a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                c1796j.f6272d.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleM6117a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                String str = stringArrayList.get(i4);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        AbstractC3298v.m5909c(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i4);
                AbstractC3284h.m5897d(num2, "rcs[i]");
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i4);
                AbstractC3284h.m5897d(str2, "keys[i]");
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                c1796j.f6270b.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }
}
