package p018D2;

import android.content.Context;
import java.util.List;
import p019D3.AbstractC0388i;
import p028F2.C0483I;
import p035H.C0713d;
import p035H.C0741q;
import p087T.InterfaceC1364l;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.B0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0162B0 implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f438i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f439j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f440k;

    public /* synthetic */ C0162B0(int i4, int i5, Object obj, Object obj2) {
        this.f438i = i5;
        this.f439j = obj;
        this.f440k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        boolean z4;
        C0210N0 c0210n0;
        switch (this.f438i) {
            case 0:
                C0214O0 c0214o0 = (C0214O0) this.f439j;
                Context context = (Context) this.f440k;
                ((Float) obj).getClass();
                float fFloatValue = ((Float) obj2).floatValue();
                if (c0214o0.f737d || (c0210n0 = c0214o0.f745l) == null) {
                    z4 = false;
                } else if (fFloatValue >= c0210n0.getHeight() - AbstractC0225R0.m530f(context, 48.0f)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 1:
                ((Integer) obj2).getClass();
                AbstractC3457a.m6036c((String) this.f439j, (String) this.f440k, (C0741q) obj, C0713d.m1379Q(7));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                AbstractC0388i.m931c((C0483I) this.f439j, (InterfaceC1364l) this.f440k, (C0741q) obj, C0713d.m1379Q(1));
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC0388i.m936h((List) this.f439j, (InterfaceC1364l) this.f440k, (C0741q) obj, C0713d.m1379Q(1));
                break;
        }
        return C2246m.f7694a;
    }

    public /* synthetic */ C0162B0(C0214O0 c0214o0, Context context) {
        this.f438i = 0;
        this.f439j = c0214o0;
        this.f440k = context;
    }
}
