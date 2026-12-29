package p028F2;

import java.util.Locale;
import p005B.AbstractC0025a;
import p011C0.AbstractC0070q;
import p011C0.C0065l;
import p019D3.AbstractC0388i;
import p020E.AbstractC0403l;
import p035H.C0741q;
import p080R0.AbstractC1312d;
import p152i3.C2246m;
import p185q.C2721l;
import p211v3.InterfaceC3208g;
import p216w3.AbstractC3284h;
import p222y.C3379x;

/* JADX INFO: renamed from: F2.D */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0473D implements InterfaceC3208g {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2222i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0497W f2223j;

    public /* synthetic */ C0473D(C0497W c0497w, int i4) {
        this.f2222i = i4;
        this.f2223j = c0497w;
    }

    @Override // p211v3.InterfaceC3208g
    /* JADX INFO: renamed from: j */
    public final Object mo1040j(Object obj, Object obj2, Object obj3, Object obj4) {
        String strConcat;
        switch (this.f2222i) {
            case 0:
                String str = (String) obj2;
                C0741q c0741q = (C0741q) obj3;
                AbstractC3284h.m5898e((C2721l) obj, "$this$AnimatedContent");
                AbstractC3284h.m5898e(str, "s");
                C0497W c0497w = this.f2223j;
                if (c0497w.f2325b) {
                    strConcat = "";
                } else {
                    String lowerCase = (c0497w.f2324a.get(9) == 0 ? "AM" : "PM").toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                    strConcat = " ".concat(lowerCase);
                }
                AbstractC0403l.m958a(AbstractC0025a.m47i(str, strConcat), null, AbstractC0475E.f2227b, AbstractC1312d.m2390v(140), null, C0065l.f179m, AbstractC0070q.f191b, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
                break;
            default:
                int iIntValue = ((Integer) obj4).intValue();
                AbstractC3284h.m5898e((C3379x) obj, "$this$HorizontalPager");
                AbstractC0388i.m930b(((Integer) obj2).intValue(), this.f2223j, (C0741q) obj3, (iIntValue >> 3) & 14);
                break;
        }
        return C2246m.f7694a;
    }
}
