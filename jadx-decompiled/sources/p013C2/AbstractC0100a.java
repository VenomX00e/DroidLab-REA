package p013C2;

import android.os.VibratorManager;
import android.view.autofill.AutofillId;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;

/* JADX INFO: renamed from: C2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0100a {
    /* JADX INFO: renamed from: C */
    public static /* bridge */ /* synthetic */ boolean m184C(Object obj) {
        return obj instanceof VibratorManager;
    }

    /* JADX INFO: renamed from: b */
    public static /* bridge */ /* synthetic */ VibratorManager m187b(Object obj) {
        return (VibratorManager) obj;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ ViewTranslationRequest.Builder m192g(AutofillId autofillId, long j4) {
        return new ViewTranslationRequest.Builder(autofillId, j4);
    }

    /* JADX INFO: renamed from: i */
    public static /* bridge */ /* synthetic */ ViewTranslationResponse m194i(Object obj) {
        return (ViewTranslationResponse) obj;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m198m() {
    }
}
