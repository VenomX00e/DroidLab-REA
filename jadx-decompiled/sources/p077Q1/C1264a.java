package p077Q1;

import com.google.android.gms.internal.play_billing.C1989w1;

/* JADX INFO: renamed from: Q1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1264a {

    /* JADX INFO: renamed from: a */
    public final C1989w1 f4596a;

    public C1264a(C1989w1 c1989w1) {
        this.f4596a = c1989w1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1264a)) {
            return false;
        }
        C1264a c1264a = (C1264a) obj;
        c1264a.getClass();
        if (!this.f4596a.equals(c1264a.f4596a)) {
            return false;
        }
        Object obj2 = EnumC1266c.f4598i;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return EnumC1266c.f4598i.hashCode() ^ (((1000003 * 1000003) ^ this.f4596a.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f4596a + ", priority=" + EnumC1266c.f4598i + "}";
    }
}
