package p024E3;

import java.util.ArrayList;
import java.util.List;
import p005B.AbstractC0025a;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.C2357t;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E3.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0438h extends AbstractC1312d {
    /* JADX INFO: renamed from: V */
    public static String m1028V(String str) {
        List listM4591t;
        AbstractC3284h.m5898e(str, "<this>");
        C0434d c0434d = new C0434d(str);
        if (c0434d.hasNext()) {
            Object next = c0434d.next();
            if (c0434d.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (c0434d.hasNext()) {
                    arrayList.add(c0434d.next());
                }
                listM4591t = arrayList;
            } else {
                listM4591t = AbstractC2350m.m4591t(next);
            }
        } else {
            listM4591t = C2357t.f8136i;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM4591t) {
            if (!AbstractC0437g.m1019r0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC2351n.m4598J(arrayList2));
        int size = arrayList2.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!AbstractC3457a.m6012G(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList3.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) AbstractC2349l.m4554Z(arrayList3);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listM4591t.size();
        int iM4588q = AbstractC2350m.m4588q(listM4591t);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listM4591t) {
            int i6 = i4 + 1;
            String strSubstring = null;
            if (i4 < 0) {
                AbstractC2350m.m4568F();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i4 != 0 && i4 != iM4588q) || !AbstractC0437g.m1019r0(str3)) {
                AbstractC3284h.m5898e(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(AbstractC0025a.m46h(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                AbstractC3284h.m5897d(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList4.add(strSubstring);
            }
            i4 = i6;
        }
        StringBuilder sb = new StringBuilder(length3);
        AbstractC2349l.m4550V(arrayList4, sb, "\n", "", "", "...", null);
        return sb.toString();
    }
}
