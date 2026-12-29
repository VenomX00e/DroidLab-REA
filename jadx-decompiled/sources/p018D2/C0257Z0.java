package p018D2;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.TextView;
import p024E3.AbstractC0437g;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.Z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0257Z0 extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0249X0 f1020a;

    public C0257Z0(C0249X0 c0249x0) {
        this.f1020a = c0249x0;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i4) {
        C0249X0 c0249x0 = this.f1020a;
        ProgressBar progressBar = c0249x0.f980n;
        if (progressBar != null) {
            progressBar.setProgress(i4);
        }
        if (i4 >= 100) {
            ProgressBar progressBar2 = c0249x0.f980n;
            if (progressBar2 != null) {
                progressBar2.setVisibility(8);
                return;
            }
            return;
        }
        ProgressBar progressBar3 = c0249x0.f980n;
        if (progressBar3 != null) {
            progressBar3.setVisibility(0);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        if (str == null || AbstractC0437g.m1019r0(str)) {
            return;
        }
        C0249X0 c0249x0 = this.f1020a;
        c0249x0.getClass();
        AbstractC3284h.m5898e(str, "<set-?>");
        c0249x0.f969c = str;
        TextView textView = c0249x0.f981o;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
