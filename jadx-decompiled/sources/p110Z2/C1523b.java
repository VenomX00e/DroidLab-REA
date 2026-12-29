package p110Z2;

import android.util.Log;
import java.nio.ByteBuffer;
import p023E2.C0417j;
import p106Y2.C1497l;

/* JADX INFO: renamed from: Z2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1523b implements InterfaceC1527f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5314a;

    /* JADX INFO: renamed from: b */
    public final Object f5315b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5316c;

    public /* synthetic */ C1523b(Object obj, int i4, Object obj2) {
        this.f5314a = i4;
        this.f5316c = obj;
        this.f5315b = obj2;
    }

    @Override // p110Z2.InterfaceC1527f
    /* JADX INFO: renamed from: a */
    public final void mo2127a(ByteBuffer byteBuffer) {
        switch (this.f5314a) {
            case 0:
                C0417j c0417j = (C0417j) this.f5316c;
                try {
                    ((InterfaceC1525d) this.f5315b).mo157d(((InterfaceC1534m) c0417j.f2045k).mo2775b(byteBuffer));
                } catch (RuntimeException e2) {
                    Log.e("BasicMessageChannel#" + ((String) c0417j.f2044j), "Failed to handle message reply", e2);
                    return;
                }
                break;
            default:
                C1530i c1530i = (C1530i) this.f5316c;
                C1497l c1497l = (C1497l) this.f5315b;
                try {
                    if (byteBuffer == null) {
                        c1497l.m2708b();
                    } else {
                        try {
                            c1497l.m2709d(c1530i.f5321c.mo2780e(byteBuffer));
                        } catch (C1531j e4) {
                            c1497l.m2707a(e4.f5322i, e4.getMessage(), e4.f5323j);
                        }
                    }
                } catch (RuntimeException e5) {
                    Log.e("MethodChannel#" + c1530i.f5320b, "Failed to handle method call result", e5);
                    return;
                }
                break;
        }
    }
}
