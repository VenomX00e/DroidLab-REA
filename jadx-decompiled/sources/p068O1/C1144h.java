package p068O1;

import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1866C;
import com.google.android.gms.internal.play_billing.EnumC1954l;

/* JADX INFO: renamed from: O1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1144h {

    /* JADX INFO: renamed from: a */
    public int f4265a;

    /* JADX INFO: renamed from: b */
    public int f4266b;

    /* JADX INFO: renamed from: c */
    public String f4267c;

    /* JADX INFO: renamed from: a */
    public static C1143g m2086a() {
        C1143g c1143g = new C1143g();
        c1143g.f4264c = 0;
        c1143g.f4263b = "";
        return c1143g;
    }

    public final String toString() {
        int i4 = this.f4265a;
        int i5 = AbstractC1987w.f6721a;
        C1866C c1866c = EnumC1954l.f6669k;
        Integer numValueOf = Integer.valueOf(i4);
        return "Response Code: " + (!c1866c.containsKey(numValueOf) ? EnumC1954l.f6668j : (EnumC1954l) c1866c.get(numValueOf)).toString() + ", Debug Message: " + this.f4267c;
    }
}
