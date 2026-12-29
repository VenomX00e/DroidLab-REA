package p013C2;

import android.app.usage.UsageStats;
import android.view.accessibility.AccessibilityWindowInfo;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import p152i3.C2239f;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0110f implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f318a;

    public /* synthetic */ C0110f(int i4) {
        this.f318a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f318a) {
            case 0:
                return AbstractC2362y.m4633d(Long.valueOf(((UsageStats) obj2).getTotalTimeInForeground()), Long.valueOf(((UsageStats) obj).getTotalTimeInForeground()));
            case 1:
                Object obj3 = ((Map) obj2).get("connected");
                Boolean bool = Boolean.TRUE;
                return AbstractC2362y.m4633d(Boolean.valueOf(AbstractC3284h.m5894a(obj3, bool)), Boolean.valueOf(AbstractC3284h.m5894a(((Map) obj).get("connected"), bool)));
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Object obj4 = ((Map) obj).get("name");
                AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type kotlin.String");
                Locale locale = Locale.ROOT;
                String lowerCase = ((String) obj4).toLowerCase(locale);
                AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                Object obj5 = ((Map) obj2).get("name");
                AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                String lowerCase2 = ((String) obj5).toLowerCase(locale);
                AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                return AbstractC2362y.m4633d(lowerCase, lowerCase2);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                Object obj6 = ((Map) obj).get("name");
                AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.String");
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = ((String) obj6).toLowerCase(locale2);
                AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
                Object obj7 = ((Map) obj2).get("name");
                AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type kotlin.String");
                String lowerCase4 = ((String) obj7).toLowerCase(locale2);
                AbstractC3284h.m5897d(lowerCase4, "toLowerCase(...)");
                return AbstractC2362y.m4633d(lowerCase3, lowerCase4);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return AbstractC2362y.m4633d(Integer.valueOf(((String) ((C2239f) obj2).f7683i).length()), Integer.valueOf(((String) ((C2239f) obj).f7683i).length()));
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return AbstractC2362y.m4633d(Integer.valueOf(((AccessibilityWindowInfo) obj2).getLayer()), Integer.valueOf(((AccessibilityWindowInfo) obj).getLayer()));
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return AbstractC2362y.m4633d(Integer.valueOf(((AccessibilityWindowInfo) obj2).getLayer()), Integer.valueOf(((AccessibilityWindowInfo) obj).getLayer()));
            default:
                return AbstractC2362y.m4633d(Integer.valueOf(((AccessibilityWindowInfo) obj2).getLayer()), Integer.valueOf(((AccessibilityWindowInfo) obj).getLayer()));
        }
    }
}
