package p035H;

import java.util.ArrayList;
import p156j3.AbstractC2349l;
import p190r.C2824B;
import p190r.InterfaceC2823A;
import p190r.InterfaceC2883s;

/* JADX INFO: renamed from: H.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0742q0 implements InterfaceC2883s {

    /* JADX INFO: renamed from: i */
    public ArrayList f3026i;

    public C0742q0(int i4) {
        switch (i4) {
            case 1:
                this.f3026i = new ArrayList();
                break;
            default:
                this.f3026i = new ArrayList();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1485a(int i4) {
        ArrayList arrayList = this.f3026i;
        if (arrayList.isEmpty() || !(((Number) arrayList.get(0)).intValue() == i4 || ((Number) arrayList.get(arrayList.size() - 1)).intValue() == i4)) {
            int size = arrayList.size();
            arrayList.add(Integer.valueOf(i4));
            while (size > 0) {
                int i5 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) arrayList.get(i5)).intValue();
                if (i4 <= iIntValue) {
                    break;
                }
                arrayList.set(size, Integer.valueOf(iIntValue));
                size = i5;
            }
            arrayList.set(size, Integer.valueOf(i4));
        }
    }

    /* JADX INFO: renamed from: b */
    public int m1486b() {
        int iIntValue;
        ArrayList arrayList = this.f3026i;
        if (arrayList.size() <= 0) {
            C0713d.m1401u("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) arrayList.get(0)).intValue();
        while (!arrayList.isEmpty() && ((Number) arrayList.get(0)).intValue() == iIntValue2) {
            arrayList.set(0, AbstractC2349l.m4552X(arrayList));
            arrayList.remove(arrayList.size() - 1);
            int size = arrayList.size();
            int size2 = arrayList.size() >>> 1;
            int i4 = 0;
            while (i4 < size2) {
                int iIntValue3 = ((Number) arrayList.get(i4)).intValue();
                int i5 = (i4 + 1) * 2;
                int i6 = i5 - 1;
                int iIntValue4 = ((Number) arrayList.get(i6)).intValue();
                if (i5 < size && (iIntValue = ((Number) arrayList.get(i5)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i4, Integer.valueOf(iIntValue));
                    arrayList.set(i5, Integer.valueOf(iIntValue3));
                    i4 = i5;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i4, Integer.valueOf(iIntValue4));
                    arrayList.set(i6, Integer.valueOf(iIntValue3));
                    i4 = i6;
                }
            }
        }
        return iIntValue2;
    }

    @Override // p190r.InterfaceC2883s
    public InterfaceC2823A get(int i4) {
        return (C2824B) this.f3026i.get(i4);
    }
}
