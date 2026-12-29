package p068O1;

import java.util.ArrayList;
import p011C0.C0072s;
import p013C2.C0090P;
import p053K3.C1000t;
import p102X0.AbstractC1455d;
import p102X0.C1454c;
import p108Z0.InterfaceC1510a;
import p109Z1.C1518h;
import p133e3.C2054N;
import p133e3.C2057c;
import p159k1.C2412i;
import p176o.C2590I;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: O1.B */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1123B implements InterfaceC1510a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4143b;

    public /* synthetic */ C1123B(int i4, Object obj) {
        this.f4142a = i4;
        this.f4143b = obj;
    }

    @Override // p108Z0.InterfaceC1510a
    public final void accept(Object obj) {
        switch (this.f4142a) {
            case 0:
                C0072s c0072s = new C0072s(new ArrayList(), 12, new ArrayList());
                ((C1518h) this.f4143b).m2744b((C1144h) obj, c0072s);
                return;
            case 1:
                C2054N.m4296a(AbstractC2686a.m5202q((C1144h) obj), (C2057c) ((C0090P) this.f4143b).f262j);
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((C0090P) this.f4143b).m175e((C1144h) obj);
                return;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C1454c c1454c = (C1454c) obj;
                if (c1454c == null) {
                    c1454c = new C1454c(-3);
                }
                ((C0072s) this.f4143b).m161o(c1454c);
                return;
            default:
                C1454c c1454c2 = (C1454c) obj;
                synchronized (AbstractC1455d.f5104c) {
                    try {
                        C2590I c2590i = AbstractC1455d.f5105d;
                        ArrayList arrayList = (ArrayList) c2590i.get((String) this.f4143b);
                        if (arrayList == null) {
                            return;
                        }
                        c2590i.remove((String) this.f4143b);
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ((InterfaceC1510a) arrayList.get(i4)).accept(c1454c2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }

    public /* synthetic */ C1123B(C0090P c0090p, C1000t c1000t) {
        this.f4142a = 1;
        this.f4143b = c0090p;
    }
}
