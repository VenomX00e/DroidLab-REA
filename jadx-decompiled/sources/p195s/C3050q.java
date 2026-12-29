package p195s;

import p152i3.C2246m;
import p186q0.C2738C;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: s.q */
/* JADX INFO: loaded from: classes.dex */
public final class C3050q extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C3050q f10460k;

    /* JADX INFO: renamed from: l */
    public static final C3050q f10461l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10462j;

    static {
        int i4 = 1;
        f10460k = new C3050q(i4, 0);
        f10461l = new C3050q(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3050q(int i4, int i5) {
        super(i4);
        this.f10462j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f10462j) {
            case 0:
                ((C2738C) obj).m5275b();
                break;
            default:
                break;
        }
        return C2246m.f7694a;
    }
}
