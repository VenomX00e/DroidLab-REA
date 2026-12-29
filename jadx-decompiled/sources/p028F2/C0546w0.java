package p028F2;

import android.content.Context;
import p018D2.AbstractC0262a1;
import p018D2.C0245W0;
import p018D2.C0249X0;
import p035H.C0713d;
import p035H.C0741q;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3206e;
import p212w.InterfaceC3229p;

/* JADX INFO: renamed from: F2.w0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0546w0 implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2489i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2490j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2491k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f2492l;

    public /* synthetic */ C0546w0(int i4, int i5, Object obj, Object obj2) {
        this.f2489i = i5;
        this.f2490j = obj;
        this.f2491k = obj2;
        this.f2492l = i4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        boolean z4;
        switch (this.f2489i) {
            case 0:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1061g((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1055a((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1062h((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1068n((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1067m((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1064j((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1056b((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1063i((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1060f((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            case 9:
                ((Integer) obj2).intValue();
                AbstractC0476E0.m1066l((InterfaceC3229p) this.f2490j, (C0497W) this.f2491k, (C0741q) obj, C0713d.m1379Q(this.f2492l | 1));
                break;
            default:
                C0249X0 c0249x0 = (C0249X0) this.f2490j;
                Context context = (Context) this.f2491k;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (!c0249x0.f970d) {
                    C0245W0 c0245w0 = c0249x0.f978l;
                    if (c0245w0 != null) {
                        int iM612g = AbstractC0262a1.m612g(context, 48.0f);
                        int iM612g2 = AbstractC0262a1.m612g(context, 36.0f);
                        int width = c0245w0.getWidth() - AbstractC0262a1.m612g(context, 50.0f);
                        int i4 = this.f2492l;
                        z4 = (fFloatValue < ((float) (width - i4)) || fFloatValue2 < ((float) ((c0245w0.getHeight() - iM612g2) - i4))) && (fFloatValue2 <= ((float) (iM612g + i4)) || fFloatValue2 >= ((float) ((c0245w0.getHeight() - iM612g2) - i4)));
                    }
                }
                return Boolean.valueOf(z4);
        }
        return C2246m.f7694a;
    }
}
