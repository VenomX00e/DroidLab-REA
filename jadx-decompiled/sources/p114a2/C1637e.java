package p114a2;

import android.content.Context;
import p095V1.InterfaceC1421b;
import p147h3.InterfaceC2156a;

/* JADX INFO: renamed from: a2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1637e implements InterfaceC1421b {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5493i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2156a f5494j;

    public /* synthetic */ C1637e(InterfaceC2156a interfaceC2156a, int i4) {
        this.f5493i = i4;
        this.f5494j = interfaceC2156a;
    }

    @Override // p147h3.InterfaceC2156a
    public final Object get() {
        switch (this.f5493i) {
            case 0:
                String packageName = ((Context) this.f5494j.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            default:
                return new C1643k(Integer.valueOf(C1643k.f5508l).intValue(), (Context) this.f5494j.get(), "com.google.android.datatransport.events");
        }
    }
}
