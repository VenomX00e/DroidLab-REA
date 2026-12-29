package p091U;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* JADX INFO: renamed from: U.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1401d {

    /* JADX INFO: renamed from: a */
    public static final C1401d f5008a = new C1401d();

    /* JADX INFO: renamed from: a */
    public final AutofillId m2475a(ViewStructure viewStructure) {
        return viewStructure.getAutofillId();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2476b(AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2477c(AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2478d(AutofillValue autofillValue) {
        return autofillValue.isText();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2479e(AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    /* JADX INFO: renamed from: f */
    public final void m2480f(ViewStructure viewStructure, String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    /* JADX INFO: renamed from: g */
    public final void m2481g(ViewStructure viewStructure, AutofillId autofillId, int i4) {
        viewStructure.setAutofillId(autofillId, i4);
    }

    /* JADX INFO: renamed from: h */
    public final void m2482h(ViewStructure viewStructure, int i4) {
        viewStructure.setAutofillType(i4);
    }

    /* JADX INFO: renamed from: i */
    public final CharSequence m2483i(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }
}
