package p223y0;

import java.util.ArrayList;
import p018D2.C0321m0;
import p156j3.AbstractC2350m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: y0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3393i extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11475j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0321m0 f11476k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3393i(C0321m0 c0321m0, int i4) {
        super(0);
        this.f11475j = i4;
        this.f11476k = c0321m0;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        Object obj;
        Object obj2;
        switch (this.f11475j) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f11476k.f1424n;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fM6098b = ((C3395k) obj3).f11484a.f2150q.m6098b();
                    int iM4588q = AbstractC2350m.m4588q(arrayList);
                    int i4 = 1;
                    if (1 <= iM4588q) {
                        while (true) {
                            Object obj4 = arrayList.get(i4);
                            float fM6098b2 = ((C3395k) obj4).f11484a.f2150q.m6098b();
                            if (Float.compare(fM6098b, fM6098b2) < 0) {
                                obj3 = obj4;
                                fM6098b = fM6098b2;
                            }
                            if (i4 != iM4588q) {
                                i4++;
                            }
                        }
                    }
                    obj = obj3;
                }
                C3395k c3395k = (C3395k) obj;
                return Float.valueOf(c3395k != null ? c3395k.f11484a.f2150q.m6098b() : 0.0f);
            default:
                ArrayList arrayList2 = (ArrayList) this.f11476k.f1424n;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fM1041c = ((C3395k) obj5).f11484a.m1041c();
                    int iM4588q2 = AbstractC2350m.m4588q(arrayList2);
                    int i5 = 1;
                    if (1 <= iM4588q2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i5);
                            float fM1041c2 = ((C3395k) obj6).f11484a.m1041c();
                            if (Float.compare(fM1041c, fM1041c2) < 0) {
                                obj5 = obj6;
                                fM1041c = fM1041c2;
                            }
                            if (i5 != iM4588q2) {
                                i5++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                C3395k c3395k2 = (C3395k) obj2;
                return Float.valueOf(c3395k2 != null ? c3395k2.f11484a.m1041c() : 0.0f);
        }
    }
}
