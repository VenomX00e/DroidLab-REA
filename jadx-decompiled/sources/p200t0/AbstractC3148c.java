package p200t0;

import android.view.ViewStructure;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;

/* JADX INFO: renamed from: t0.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3148c {
    /* JADX INFO: renamed from: a */
    public static void m5787a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
        contentCaptureSession.notifyViewsAppeared(list);
    }
}
