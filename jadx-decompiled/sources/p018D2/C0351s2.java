package p018D2;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.LinkedHashSet;
import java.util.Map;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0351s2 extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0355t2 f1768a;

    public C0351s2(C0355t2 c0355t2) {
        this.f1768a = c0355t2;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "event");
        int x4 = (int) motionEvent.getX();
        int y4 = (int) motionEvent.getY();
        int size = AbstractC0363v2.f1822c.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            }
            Map map = (Map) AbstractC0363v2.f1822c.get(i4);
            Object obj = map.get("left");
            Number number = obj instanceof Number ? (Number) obj : null;
            int iIntValue = number != null ? number.intValue() : 0;
            Object obj2 = map.get("top");
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            int iIntValue2 = number2 != null ? number2.intValue() : 0;
            Object obj3 = map.get("right");
            Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
            int iIntValue3 = number3 != null ? number3.intValue() : 0;
            Object obj4 = map.get("bottom");
            Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
            int iIntValue4 = number4 != null ? number4.intValue() : 0;
            if (iIntValue <= x4 && x4 <= iIntValue3 && iIntValue2 <= y4 && y4 <= iIntValue4) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 != -1) {
            AbstractC0363v2.f1823d.add(Integer.valueOf(i4));
            C0355t2 c0355t2 = this.f1768a;
            c0355t2.invalidate();
            String strM854d = AbstractC0363v2.m854d();
            if (strM854d.length() > 0) {
                Context context = c0355t2.getContext();
                AbstractC3284h.m5897d(context, "getContext(...)");
                AbstractC0363v2.m856f(context, strM854d);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "event");
        int x4 = (int) motionEvent.getX();
        int y4 = (int) motionEvent.getY();
        int size = AbstractC0363v2.f1822c.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            }
            Map map = (Map) AbstractC0363v2.f1822c.get(i4);
            Object obj = map.get("left");
            Number number = obj instanceof Number ? (Number) obj : null;
            int iIntValue = number != null ? number.intValue() : 0;
            Object obj2 = map.get("top");
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            int iIntValue2 = number2 != null ? number2.intValue() : 0;
            Object obj3 = map.get("right");
            Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
            int iIntValue3 = number3 != null ? number3.intValue() : 0;
            Object obj4 = map.get("bottom");
            Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
            int iIntValue4 = number4 != null ? number4.intValue() : 0;
            if (iIntValue <= x4 && x4 <= iIntValue3 && iIntValue2 <= y4 && y4 <= iIntValue4) {
                break;
            }
            i4++;
        }
        if (i4 == -1) {
            AbstractC0363v2.m852b();
            return true;
        }
        LinkedHashSet linkedHashSet = AbstractC0363v2.f1823d;
        if (linkedHashSet.contains(Integer.valueOf(i4))) {
            linkedHashSet.remove(Integer.valueOf(i4));
        } else {
            linkedHashSet.add(Integer.valueOf(i4));
        }
        this.f1768a.invalidate();
        return true;
    }
}
