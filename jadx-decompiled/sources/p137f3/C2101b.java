package p137f3;

import java.nio.ByteBuffer;
import java.util.List;
import p110Z2.C1537p;
import p110Z2.C1538q;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: f3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2101b extends C1538q {

    /* JADX INFO: renamed from: e */
    public static final C2101b f7282e = new C2101b(0);

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f7283d;

    public /* synthetic */ C2101b(int i4) {
        this.f7283d = i4;
    }

    @Override // p110Z2.C1538q
    /* JADX INFO: renamed from: f */
    public Object mo2791f(byte b4, ByteBuffer byteBuffer) {
        switch (this.f7283d) {
            case 1:
                AbstractC3284h.m5898e(byteBuffer, "buffer");
                if (b4 == -127) {
                    Long l4 = (Long) m2790e(byteBuffer);
                    if (l4 == null) {
                        return null;
                    }
                    int iLongValue = (int) l4.longValue();
                    EnumC2097L.f7272j.getClass();
                    for (EnumC2097L enumC2097L : EnumC2097L.values()) {
                        if (enumC2097L.f7277i == iLongValue) {
                            return enumC2097L;
                        }
                    }
                    return null;
                }
                if (b4 == -126) {
                    Object objM2790e = m2790e(byteBuffer);
                    List list = objM2790e instanceof List ? (List) objM2790e : null;
                    if (list == null) {
                        return null;
                    }
                    String str = (String) list.get(0);
                    Object obj = list.get(1);
                    AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    return new C2106g(str, ((Boolean) obj).booleanValue());
                }
                if (b4 != -125) {
                    return super.mo2791f(b4, byteBuffer);
                }
                Object objM2790e2 = m2790e(byteBuffer);
                List list2 = objM2790e2 instanceof List ? (List) objM2790e2 : null;
                if (list2 == null) {
                    return null;
                }
                String str2 = (String) list2.get(0);
                Object obj2 = list2.get(1);
                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType");
                return new C2099N(str2, (EnumC2097L) obj2);
            default:
                return super.mo2791f(b4, byteBuffer);
        }
    }

    @Override // p110Z2.C1538q
    /* JADX INFO: renamed from: k */
    public void mo2792k(C1537p c1537p, Object obj) {
        switch (this.f7283d) {
            case 1:
                if (obj instanceof EnumC2097L) {
                    c1537p.write(129);
                    mo2792k(c1537p, Long.valueOf(((EnumC2097L) obj).f7277i));
                } else if (obj instanceof C2106g) {
                    c1537p.write(130);
                    mo2792k(c1537p, ((C2106g) obj).m4321a());
                } else if (!(obj instanceof C2099N)) {
                    super.mo2792k(c1537p, obj);
                } else {
                    c1537p.write(131);
                    C2099N c2099n = (C2099N) obj;
                    mo2792k(c1537p, AbstractC2350m.m4592u(c2099n.f7278a, c2099n.f7279b));
                }
                break;
            default:
                super.mo2792k(c1537p, obj);
                break;
        }
    }
}
