package p019D3;

import java.util.Iterator;
import p152i3.InterfaceC2236c;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: D3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0383d implements InterfaceC0385f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1901a;

    /* JADX INFO: renamed from: b */
    public final Object f1902b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2236c f1903c;

    public /* synthetic */ C0383d(Object obj, InterfaceC3204c interfaceC3204c, int i4) {
        this.f1901a = i4;
        this.f1902b = obj;
        this.f1903c = interfaceC3204c;
    }

    @Override // p019D3.InterfaceC0385f
    public final Iterator iterator() {
        switch (this.f1901a) {
            case 0:
                return new C0382c(this);
            case 1:
                return new C0384e(this);
            default:
                return new C0391l(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0383d(InterfaceC0385f interfaceC0385f, InterfaceC3204c interfaceC3204c) {
        this.f1901a = 2;
        this.f1902b = interfaceC0385f;
        this.f1903c = (AbstractC3285i) interfaceC3204c;
    }
}
