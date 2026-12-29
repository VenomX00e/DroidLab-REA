package p018D2;

import android.service.notification.StatusBarNotification;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p216w3.AbstractC3284h;
import p223y0.C3386b;
import p224y1.C3431h;

/* JADX INFO: renamed from: D2.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0281e0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1123a;

    public /* synthetic */ C0281e0(int i4) {
        this.f1123a = i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0024, code lost:
    
        if (r0 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0026, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return 1;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        String lowerCase;
        switch (this.f1123a) {
            case 0:
                return AbstractC2362y.m4633d(Boolean.valueOf(((C0286f0) obj2).f1151d), Boolean.valueOf(((C0286f0) obj).f1151d));
            case 1:
                String str = (String) ((Map.Entry) obj).getValue();
                Locale locale = Locale.ROOT;
                String lowerCase2 = str.toLowerCase(locale);
                AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                String lowerCase3 = ((String) ((Map.Entry) obj2).getValue()).toLowerCase(locale);
                AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
                return AbstractC2362y.m4633d(lowerCase2, lowerCase3);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                String str2 = (String) ((Map) obj).get("name");
                String lowerCase4 = "";
                if (str2 != null) {
                    lowerCase = str2.toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = "";
                }
                String str3 = (String) ((Map) obj2).get("name");
                if (str3 != null) {
                    lowerCase4 = str3.toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase4, "toLowerCase(...)");
                }
                return AbstractC2362y.m4633d(lowerCase, lowerCase4);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return AbstractC2362y.m4633d(Long.valueOf(((StatusBarNotification) obj2).getPostTime()), Long.valueOf(((StatusBarNotification) obj).getPostTime()));
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return AbstractC2362y.m4633d(Integer.valueOf(((C3386b) obj).f11455b), Integer.valueOf(((C3386b) obj2).f11455b));
            default:
                C3431h c3431h = (C3431h) obj;
                C3431h c3431h2 = (C3431h) obj2;
                RecyclerView recyclerView = c3431h.f11696d;
                if ((recyclerView == null) == (c3431h2.f11696d == null)) {
                    boolean z4 = c3431h.f11693a;
                    if (z4 == c3431h2.f11693a) {
                        int i4 = c3431h2.f11694b - c3431h.f11694b;
                        if (i4 != 0) {
                            return i4;
                        }
                        int i5 = c3431h.f11695c - c3431h2.f11695c;
                        if (i5 != 0) {
                            return i5;
                        }
                        return 0;
                    }
                }
                break;
        }
    }
}
