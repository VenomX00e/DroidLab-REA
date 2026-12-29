package p106Y2;

import android.window.BackEvent;
import java.util.Arrays;
import java.util.HashMap;
import p078Q2.C1268b;
import p105Y1.C1485d;
import p110Z2.C1530i;
import p110Z2.C1533l;
import p110Z2.C1539r;

/* JADX INFO: renamed from: Y2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1486a {

    /* JADX INFO: renamed from: a */
    public final C1530i f5173a;

    public C1486a(C1268b c1268b, int i4) {
        switch (i4) {
            case 1:
                C1485d c1485d = new C1485d(4);
                C1530i c1530i = new C1530i(c1268b, "flutter/navigation", C1533l.f5325a);
                this.f5173a = c1530i;
                c1530i.m2772c(c1485d);
                break;
            default:
                C1485d c1485d2 = new C1485d(1);
                C1530i c1530i2 = new C1530i(c1268b, "flutter/backgesture", C1539r.f5329a);
                this.f5173a = c1530i2;
                c1530i2.m2772c(c1485d2);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m2649a(BackEvent backEvent) {
        HashMap map = new HashMap(3);
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        map.put("touchOffset", (Float.isNaN(touchX) || Float.isNaN(touchY)) ? null : Arrays.asList(Float.valueOf(touchX), Float.valueOf(touchY)));
        map.put("progress", Float.valueOf(backEvent.getProgress()));
        map.put("swipeEdge", Integer.valueOf(backEvent.getSwipeEdge()));
        return map;
    }
}
