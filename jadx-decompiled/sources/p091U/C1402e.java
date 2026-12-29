package p091U;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: renamed from: U.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1402e extends AutofillManager.AutofillCallback {

    /* JADX INFO: renamed from: a */
    public static final C1402e f5009a = new C1402e();

    /* JADX INFO: renamed from: a */
    public final void m2484a(C1398a c1398a) {
        c1398a.f5006c.registerCallback(this);
    }

    /* JADX INFO: renamed from: b */
    public final void m2485b(C1398a c1398a) {
        c1398a.f5006c.unregisterCallback(this);
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public final void onAutofillEvent(View view, int i4, int i5) {
        String str;
        super.onAutofillEvent(view, i4, i5);
        if (i5 == 1) {
            str = "Autofill popup was shown.";
        } else if (i5 != 2) {
            str = i5 != 3 ? "Unknown status event." : "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account";
        } else {
            str = "Autofill popup was hidden.";
        }
        Log.d("Autofill Status", str);
    }
}
