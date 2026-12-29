package p208v0;

import p152i3.C2246m;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: v0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3195j {

    /* JADX INFO: renamed from: a */
    public final int f10903a;

    /* JADX INFO: renamed from: b */
    public final C3190e f10904b;

    /* JADX INFO: renamed from: c */
    public float f10905c;

    public C3195j(int i4, C3190e c3190e) {
        this.f10903a = i4;
        this.f10904b = c3190e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m5811a(float f, AbstractC2666c abstractC2666c) {
        C3194i c3194i;
        C3195j c3195j;
        if (abstractC2666c instanceof C3194i) {
            c3194i = (C3194i) abstractC2666c;
            int i4 = c3194i.f10902o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3194i.f10902o = i4 - Integer.MIN_VALUE;
            } else {
                c3194i = new C3194i(this, abstractC2666c);
            }
        } else {
            c3194i = new C3194i(this, abstractC2666c);
        }
        Object objMo63f = c3194i.f10900m;
        int i5 = c3194i.f10902o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objMo63f);
            Float f4 = new Float(f);
            c3194i.f10899l = this;
            c3194i.f10902o = 1;
            objMo63f = this.f10904b.mo63f(f4, c3194i);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo63f == enumC2577a) {
                return enumC2577a;
            }
            c3195j = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3195j = c3194i.f10899l;
            AbstractC3457a.m6026U(objMo63f);
        }
        c3195j.f10905c += ((Number) objMo63f).floatValue();
        return C2246m.f7694a;
    }
}
