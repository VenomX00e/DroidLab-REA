package p018D2;

import p159k1.C2412i;

/* JADX INFO: renamed from: D2.y1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0374y1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1865i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0171D1 f1866j;

    public /* synthetic */ RunnableC0374y1(C0171D1 c0171d1, int i4) {
        this.f1865i = i4;
        this.f1866j = c0171d1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1865i) {
            case 0:
                this.f1866j.m453c();
                break;
            case 1:
                this.f1866j.m453c();
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                this.f1866j.m453c();
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                this.f1866j.m453c();
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                this.f1866j.m453c();
                break;
            default:
                this.f1866j.m453c();
                break;
        }
    }
}
