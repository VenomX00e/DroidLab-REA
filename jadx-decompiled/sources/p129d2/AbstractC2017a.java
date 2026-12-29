package p129d2;

import android.util.SparseArray;
import java.util.HashMap;
import p077Q1.EnumC1266c;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: d2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2017a {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f7009a = new SparseArray();

    /* JADX INFO: renamed from: b */
    public static final HashMap f7010b;

    static {
        HashMap map = new HashMap();
        f7010b = map;
        map.put(EnumC1266c.f4598i, 0);
        map.put(EnumC1266c.f4599j, 1);
        map.put(EnumC1266c.f4600k, 2);
        for (EnumC1266c enumC1266c : map.keySet()) {
            f7009a.append(((Integer) f7010b.get(enumC1266c)).intValue(), enumC1266c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m4261a(EnumC1266c enumC1266c) {
        Integer num = (Integer) f7010b.get(enumC1266c);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC1266c);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1266c m4262b(int i4) {
        EnumC1266c enumC1266c = (EnumC1266c) f7009a.get(i4);
        if (enumC1266c != null) {
            return enumC1266c;
        }
        throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "Unknown Priority for value "));
    }
}
