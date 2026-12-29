package p200t0;

import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: renamed from: t0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3147b {
    /* JADX INFO: renamed from: a */
    public static AutofillId m5781a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j4) {
        return contentCaptureSession.newAutofillId(autofillId, j4);
    }

    /* JADX INFO: renamed from: b */
    public static ViewStructure m5782b(ContentCaptureSession contentCaptureSession, View view) {
        return contentCaptureSession.newViewStructure(view);
    }

    /* JADX INFO: renamed from: c */
    public static ViewStructure m5783c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j4) {
        return contentCaptureSession.newVirtualViewStructure(autofillId, j4);
    }

    /* JADX INFO: renamed from: d */
    public static void m5784d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
        contentCaptureSession.notifyViewAppeared(viewStructure);
    }

    /* JADX INFO: renamed from: e */
    public static void m5785e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
        contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
    }

    /* JADX INFO: renamed from: f */
    public static void m5786f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
        contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
    }
}
