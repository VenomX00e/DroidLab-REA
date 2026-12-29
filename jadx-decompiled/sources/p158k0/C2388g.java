package p158k0;

import android.view.MotionEvent;
import java.util.List;
import p110Z2.C1522a;
import p159k1.C2412i;

/* JADX INFO: renamed from: k0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2388g {

    /* JADX INFO: renamed from: a */
    public final Object f8298a;

    /* JADX INFO: renamed from: b */
    public int f8299b;

    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    public C2388g(List list, C1522a c1522a) {
        this.f8298a = list;
        MotionEvent motionEvent = c1522a != null ? (MotionEvent) ((C1522a) c1522a.f5313k).f5313k : null;
        if (motionEvent != null) {
            motionEvent.getButtonState();
        }
        MotionEvent motionEvent2 = c1522a != null ? (MotionEvent) ((C1522a) c1522a.f5313k).f5313k : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = c1522a != null ? (MotionEvent) ((C1522a) c1522a.f5313k).f5313k : null;
        int i4 = 0;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i4 = 1;
            } else if (actionMasked == 1) {
                i4 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        i4 = 1;
                        break;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        i4 = 2;
                        break;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        i4 = 3;
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        i4 = 6;
                        break;
                    case 9:
                        i4 = 4;
                        break;
                    case 10:
                        i4 = 5;
                        break;
                }
            } else {
                i4 = 3;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i4 < size) {
                    C2394m c2394m = (C2394m) list.get(i4);
                    if (AbstractC2400s.m4720c(c2394m)) {
                        i4 = 2;
                    } else if (AbstractC2400s.m4718a(c2394m)) {
                        i4 = 1;
                    } else {
                        i4++;
                    }
                } else {
                    i4 = 3;
                }
            }
        }
        this.f8299b = i4;
    }
}
