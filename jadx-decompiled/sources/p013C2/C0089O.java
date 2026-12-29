package p013C2;

import com.lightsourcelabs.droidlab.MainActivity;
import java.util.Collections;
import p024E3.AbstractC0431a;
import p024E3.AbstractC0444n;
import p106Y2.C1497l;
import p141g2.C2130b;
import p141g2.C2131c;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.O */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0089O implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f259i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1497l f260j;

    public /* synthetic */ C0089O(C1497l c1497l, int i4) {
        this.f259i = i4;
        this.f260j = c1497l;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        int i4 = this.f259i;
        C2246m c2246m = C2246m.f7694a;
        C1497l c1497l = this.f260j;
        switch (i4) {
            case 0:
                MainActivity mainActivity = MainActivity.f6823T;
                c1497l.m2709d(Boolean.TRUE);
                break;
            default:
                MainActivity mainActivity2 = MainActivity.f6823T;
                C2130b c2130b = (C2130b) Collections.unmodifiableMap(((C2131c) obj).f7390k).get("com.lightsourcelabs.droidlab.trial_start_time");
                if (c2130b == null) {
                    c1497l.m2709d(0L);
                } else {
                    byte[] bArr = c2130b.f7386i;
                    AbstractC3284h.m5897d(bArr, "getBytes(...)");
                    Long lM1039g0 = AbstractC0444n.m1039g0(new String(bArr, AbstractC0431a.f2122a));
                    c1497l.m2709d(Long.valueOf(lM1039g0 != null ? lM1039g0.longValue() : 0L));
                }
                break;
        }
        return c2246m;
    }
}
