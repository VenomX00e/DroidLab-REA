package p169m1;

import java.util.ArrayList;
import p023E2.C0428u;
import p052K2.C0980f;
import p106Y2.AbstractC1489d;
import p158k0.C2396o;

/* JADX INFO: renamed from: m1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2534c {

    /* JADX INFO: renamed from: c */
    public final C2396o f8756c;

    /* JADX INFO: renamed from: a */
    public float f8754a = 0.0f;

    /* JADX INFO: renamed from: b */
    public float f8755b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: d */
    public boolean f8757d = false;

    /* JADX INFO: renamed from: e */
    public long f8758e = 0;

    /* JADX INFO: renamed from: g */
    public final ArrayList f8760g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final ArrayList f8761h = new ArrayList();

    /* JADX INFO: renamed from: f */
    public float f8759f = 1.0f;

    /* JADX INFO: renamed from: i */
    public C2535d f8762i = null;

    /* JADX INFO: renamed from: j */
    public float f8763j = Float.MAX_VALUE;

    public C2534c(C0980f c0980f) {
        this.f8756c = new C2396o(7, c0980f);
    }

    /* JADX INFO: renamed from: a */
    public final void m4954a() {
        int i4 = 0;
        this.f8757d = false;
        ThreadLocal threadLocal = C2533b.f8748f;
        if (threadLocal.get() == null) {
            threadLocal.set(new C2533b());
        }
        C2533b c2533b = (C2533b) threadLocal.get();
        c2533b.f8749a.remove(this);
        ArrayList arrayList = c2533b.f8750b;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
            c2533b.f8753e = true;
        }
        this.f8758e = 0L;
        while (true) {
            ArrayList arrayList2 = this.f8760g;
            if (i4 >= arrayList2.size()) {
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    if (arrayList2.get(size) == null) {
                        arrayList2.remove(size);
                    }
                }
                return;
            }
            if (arrayList2.get(i4) != null) {
                throw AbstractC1489d.m2664n(i4, arrayList2);
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4955b(float f) {
        ArrayList arrayList;
        ((C0980f) this.f8756c.f8324j).f3761b = f;
        int i4 = 0;
        while (true) {
            arrayList = this.f8761h;
            if (i4 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i4) != null) {
                ((C0428u) arrayList.get(i4)).f2113a.f2114a.mo64h(Float.valueOf(this.f8755b));
            }
            i4++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }
}
