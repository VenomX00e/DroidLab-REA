package p058M0;

import java.util.UUID;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: M0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1051b extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: k */
    public static final C1051b f3915k;

    /* JADX INFO: renamed from: l */
    public static final C1051b f3916l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3917j;

    static {
        int i4 = 0;
        f3915k = new C1051b(i4, 0);
        f3916l = new C1051b(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1051b(int i4, int i5) {
        super(i4);
        this.f3917j = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f3917j) {
            case 0:
                return "DEFAULT_TEST_TAG";
            default:
                return UUID.randomUUID();
        }
    }
}
