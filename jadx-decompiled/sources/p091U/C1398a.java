package p091U;

import android.view.autofill.AutofillManager;
import p191r0.C2974r;

/* JADX INFO: renamed from: U.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1398a implements InterfaceC1399b {

    /* JADX INFO: renamed from: a */
    public final C2974r f5004a;

    /* JADX INFO: renamed from: b */
    public final C1403f f5005b;

    /* JADX INFO: renamed from: c */
    public final AutofillManager f5006c;

    public C1398a(C2974r c2974r, C1403f c1403f) {
        this.f5004a = c2974r;
        this.f5005b = c1403f;
        AutofillManager autofillManager = (AutofillManager) c2974r.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f5006c = autofillManager;
        c2974r.setImportantForAutofill(1);
    }
}
