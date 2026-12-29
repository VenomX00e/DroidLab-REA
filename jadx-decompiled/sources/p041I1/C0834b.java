package p041I1;

import p046J1.InterfaceC0919a;
import p159k1.C2412i;

/* JADX INFO: renamed from: I1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0834b implements InterfaceC0840h {

    /* JADX INFO: renamed from: k */
    public static final C0834b f3257k;

    /* JADX INFO: renamed from: l */
    public static final C0834b f3258l;

    /* JADX INFO: renamed from: m */
    public static final C0834b f3259m;

    /* JADX INFO: renamed from: n */
    public static final C0834b f3260n;

    /* JADX INFO: renamed from: o */
    public static final C0834b f3261o;

    /* JADX INFO: renamed from: p */
    public static final C0834b f3262p;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3263i;

    /* JADX INFO: renamed from: j */
    public final Object f3264j;

    static {
        int i4 = 0;
        f3257k = new C0834b(i4, "NONE");
        f3258l = new C0834b(i4, "FULL");
        int i5 = 1;
        f3259m = new C0834b(i5, "FLAT");
        f3260n = new C0834b(i5, "HALF_OPENED");
        int i6 = 2;
        f3261o = new C0834b(i6, "FOLD");
        f3262p = new C0834b(i6, "HINGE");
    }

    public /* synthetic */ C0834b(int i4, String str) {
        this.f3263i = i4;
        this.f3264j = str;
    }

    public String toString() {
        switch (this.f3263i) {
            case 0:
                return (String) this.f3264j;
            case 1:
                return (String) this.f3264j;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return (String) this.f3264j;
            default:
                return super.toString();
        }
    }

    public C0834b(InterfaceC0919a interfaceC0919a) {
        this.f3263i = 3;
        int i4 = C0846n.f3288b;
        this.f3264j = interfaceC0919a;
    }
}
