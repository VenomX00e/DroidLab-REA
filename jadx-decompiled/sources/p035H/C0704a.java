package p035H;

import android.os.Looper;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: H.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0704a extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: k */
    public static final C0704a f2919k;

    /* JADX INFO: renamed from: l */
    public static final C0704a f2920l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2921j;

    static {
        int i4 = 0;
        f2919k = new C0704a(i4, 0);
        f2920l = new C0704a(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0704a(int i4, int i5) {
        super(i4);
        this.f2921j = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f2921j) {
            case 0:
                return Looper.getMainLooper() != null ? C0663F.f2775i : C0670I0.f2795i;
            default:
                C0713d.m1402v("Unexpected call to default provider");
                throw null;
        }
    }
}
