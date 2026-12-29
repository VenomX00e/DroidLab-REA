package p151i2;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: i2.d */
/* JADX INFO: loaded from: classes.dex */
public class C2226d extends Exception {

    /* JADX INFO: renamed from: i */
    public final Status f7668i;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2226d(Status status) {
        int i4 = status.f6468i;
        String str = status.f6469j;
        super(i4 + ": " + (str == null ? "" : str));
        this.f7668i = status;
    }
}
