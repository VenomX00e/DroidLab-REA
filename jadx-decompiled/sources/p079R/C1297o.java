package p079R;

import p152i3.C2246m;
import p159k1.C2412i;
import p190r.AbstractC2873m0;
import p190r.C2868k;
import p190r.C2871l0;
import p190r.C2874n;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: R.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1297o extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4702j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC3285i f4703k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1297o(InterfaceC3204c interfaceC3204c, int i4) {
        super(1);
        this.f4702j = i4;
        switch (i4) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                this.f4703k = (AbstractC3285i) interfaceC3204c;
                super(1);
                break;
            default:
                this.f4703k = (AbstractC3285i) interfaceC3204c;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [v3.c, w3.i] */
    /* JADX WARN: Type inference failed for: r0v3, types: [v3.e, w3.i] */
    /* JADX WARN: Type inference failed for: r4v12, types: [v3.c, w3.i] */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f4702j) {
            case 0:
                AbstractC1290h abstractC1290h = (AbstractC1290h) this.f4703k.mo64h((C1295m) obj);
                synchronized (AbstractC1298p.f4705b) {
                    AbstractC1298p.f4706c = AbstractC1298p.f4706c.m2301g(abstractC1290h.mo2268d());
                }
                return abstractC1290h;
            case 1:
                C2868k c2868k = (C2868k) obj;
                ?? r4 = this.f4703k;
                Object value = c2868k.f9821e.getValue();
                C2871l0 c2871l0 = AbstractC2873m0.f9837a;
                r4.mo63f(value, Float.valueOf(((C2874n) c2868k.f9822f).f9846a));
                return C2246m.f7694a;
            default:
                return this.f4703k.mo64h(Long.valueOf(((Number) obj).longValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1297o(InterfaceC3206e interfaceC3206e) {
        super(1);
        this.f4702j = 1;
        C2871l0 c2871l0 = AbstractC2873m0.f9837a;
        this.f4703k = (AbstractC3285i) interfaceC3206e;
    }
}
