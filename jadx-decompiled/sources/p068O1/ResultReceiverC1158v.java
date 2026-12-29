package p068O1;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.EnumC1953k1;
import p013C2.C0090P;
import p106Y2.AbstractC1489d;
import p133e3.C2054N;
import p133e3.C2057c;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: O1.v */
/* JADX INFO: loaded from: classes.dex */
public final class ResultReceiverC1158v extends ResultReceiver {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0090P f4321i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1139c f4322j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultReceiverC1158v(C1139c c1139c, Handler handler, C0090P c0090p) {
        super(handler);
        this.f4321i = c0090p;
        this.f4322j = c1139c;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i4, Bundle bundle) {
        C1143g c1143gM2086a = C1144h.m2086a();
        c1143gM2086a.f4262a = i4;
        C0090P c0090p = this.f4321i;
        if (i4 != 0) {
            C1139c c1139c = this.f4322j;
            if (bundle == null) {
                c1139c.m2073o(c0090p, AbstractC1131J.f4171h, 73, null);
                return;
            }
            c1143gM2086a.f4263b = AbstractC1987w.m4067f("BillingClient", bundle);
            int i5 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            int iM2654d = i5 != 0 ? AbstractC1489d.m2654d(i5) : 23;
            C1144h c1144hM2085a = c1143gM2086a.m2085a();
            String string = bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS");
            int i6 = AbstractC1129H.f4157a;
            c1139c.m2074p(AbstractC1129H.m2035b(iM2654d, 16, c1144hM2085a, string, EnumC1953k1.f6662j));
        }
        C2054N.m4296a(AbstractC2686a.m5202q(c1143gM2086a.m2085a()), (C2057c) c0090p.f262j);
    }
}
