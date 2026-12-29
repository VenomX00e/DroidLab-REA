package p199t;

import android.content.Context;
import p035H.C0709b1;
import p035H.C0713d;
import p035H.InterfaceC0740p0;
import p107Z.C1506c;
import p152i3.C2246m;
import p158k0.C2394m;
import p159k1.C2412i;
import p191r0.AbstractC2915M;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: t.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3102e extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C3102e f10623k;

    /* JADX INFO: renamed from: l */
    public static final C3102e f10624l;

    /* JADX INFO: renamed from: m */
    public static final C3102e f10625m;

    /* JADX INFO: renamed from: n */
    public static final C3102e f10626n;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10627j;

    static {
        int i4 = 1;
        f10623k = new C3102e(i4, 0);
        f10624l = new C3102e(i4, 1);
        f10625m = new C3102e(i4, 2);
        f10626n = new C3102e(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3102e(int i4, int i5) {
        super(i4);
        this.f10627j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f10627j) {
            case 0:
                InterfaceC0740p0 interfaceC0740p0 = (InterfaceC0740p0) obj;
                C0709b1 c0709b1 = AbstractC2915M.f9990b;
                interfaceC0740p0.getClass();
                if (((Context) C0713d.m1370H(interfaceC0740p0, c0709b1)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC3106g.f10637b;
                }
                InterfaceC3100d.f10619a.getClass();
                return C3098c.f10616c;
            case 1:
                long j4 = ((C1506c) obj).f5254a;
                return C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return Boolean.valueOf(!(((C2394m) obj).f8315i == 2));
            default:
                ((Number) obj).floatValue();
                return C2246m.f7694a;
        }
    }
}
