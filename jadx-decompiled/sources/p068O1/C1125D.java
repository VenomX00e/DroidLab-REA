package p068O1;

import android.os.Parcel;
import com.google.android.gms.internal.play_billing.AbstractC1936f;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1880G1;
import com.google.android.gms.internal.play_billing.C1939g;
import com.google.android.gms.internal.play_billing.InterfaceC1945i;
import java.util.Arrays;
import p146h2.C2142a;
import p160k2.AbstractC2433r;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: O1.D */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1125D {

    /* JADX INFO: renamed from: a */
    public int f4148a;

    /* JADX INFO: renamed from: b */
    public Object f4149b;

    public /* synthetic */ C1125D(int i4, Object obj) {
        this.f4149b = obj;
        this.f4148a = i4;
    }

    /* JADX INFO: renamed from: a */
    public void m2015a(long j4) {
        if (m2016b(j4)) {
            return;
        }
        int i4 = this.f4148a;
        long[] jArr = (long[]) this.f4149b;
        if (i4 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i4 + 1, jArr.length * 2));
            AbstractC3284h.m5897d(jArrCopyOf, "copyOf(this, newSize)");
            this.f4149b = jArrCopyOf;
        }
        ((long[]) this.f4149b)[i4] = j4;
        if (i4 >= this.f4148a) {
            this.f4148a = i4 + 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m2016b(long j4) {
        int i4 = this.f4148a;
        for (int i5 = 0; i5 < i4; i5++) {
            if (((long[]) this.f4149b)[i5] == j4) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m2017c(int i4) {
        int i5 = this.f4148a;
        if (i4 < i5) {
            int i6 = i5 - 1;
            while (i4 < i6) {
                long[] jArr = (long[]) this.f4149b;
                int i7 = i4 + 1;
                jArr[i4] = jArr[i7];
                i4 = i7;
            }
            this.f4148a--;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m2018d(C1880G1 c1880g1) {
        String str;
        C1128G c1128g = (C1128G) this.f4149b;
        int i4 = this.f4148a;
        try {
            if (c1128g.f4154J == null) {
                throw null;
            }
            InterfaceC1945i interfaceC1945i = c1128g.f4154J;
            String packageName = c1128g.f4152H.getPackageName();
            if (i4 == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i4 == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i4 == 4) {
                str = "CONSUME_ASYNC";
            } else if (i4 != 5) {
                str = i4 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            BinderC1126E binderC1126E = new BinderC1126E(c1880g1);
            C1939g c1939g = (C1939g) interfaceC1945i;
            Parcel parcelM3956a = c1939g.m3956a();
            parcelM3956a.writeString(packageName);
            parcelM3956a.writeString(str);
            int i5 = AbstractC1936f.f6643a;
            parcelM3956a.writeStrongBinder(binderC1126E);
            c1939g.m3958c(parcelM3956a, 1);
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e2) {
            c1128g.m2024P(95, 28, AbstractC1131J.f4163E);
            AbstractC1987w.m4070i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
            c1880g1.m3832a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    public /* synthetic */ C1125D(int i4, Object[] objArr) {
        this.f4148a = i4;
        this.f4149b = objArr;
    }

    public C1125D(C2142a c2142a, int i4) {
        AbstractC2433r.m4773b(c2142a);
        this.f4149b = c2142a;
        this.f4148a = i4;
    }

    public C1125D(int i4) {
        if (i4 > 0) {
            this.f4149b = new Object[i4];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }
}
