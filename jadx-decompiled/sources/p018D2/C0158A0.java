package p018D2;

import android.content.Context;
import android.view.WindowManager;
import java.util.Map;
import p013C2.C0112g;
import p023E2.C0411d;
import p023E2.C0419l;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.A0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0158A0 implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f429i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f430j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f431k;

    public /* synthetic */ C0158A0(Context context, Object obj, int i4) {
        this.f429i = i4;
        this.f430j = context;
        this.f431k = obj;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        int i4 = this.f429i;
        C2246m c2246m = C2246m.f7694a;
        Object obj = this.f430j;
        Object obj2 = this.f431k;
        switch (i4) {
            case 0:
                C0214O0 c0214o0 = (C0214O0) obj2;
                Context context = (Context) obj;
                if (c0214o0.f737d) {
                    AbstractC0225R0.m541q(c0214o0, context);
                }
                break;
            case 1:
                C0249X0 c0249x0 = (C0249X0) obj2;
                Context context2 = (Context) obj;
                if (c0249x0.f970d) {
                    AbstractC0262a1.m623r(context2, c0249x0);
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Context context3 = (Context) obj;
                Map map = (Map) obj2;
                WindowManager windowManager = AbstractC0196J2.f617a;
                String str = (String) map.get("id");
                if (str == null) {
                    str = "";
                }
                String str2 = (String) map.get("lookupKey");
                AbstractC0196J2.m486e(context3, str, str2 != null ? str2 : "");
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC0196J2.m485d((Context) obj, (String) obj2);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                new C0112g((Context) obj).m300j(((C0176E2) obj2).f500a, null, false);
                AbstractC0196J2.m482a();
                break;
            default:
                C0419l c0419l = (C0419l) obj2;
                try {
                    c0419l.f2052d.removeViewImmediate((C0411d) obj);
                } catch (Throwable th) {
                    AbstractC3457a.m6062s(th);
                }
                c0419l.f2055g = null;
                break;
        }
        return c2246m;
    }

    public /* synthetic */ C0158A0(Object obj, int i4, Object obj2) {
        this.f429i = i4;
        this.f431k = obj;
        this.f430j = obj2;
    }
}
