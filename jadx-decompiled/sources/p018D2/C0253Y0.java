package p018D2;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p152i3.C2241h;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.Y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0253Y0 extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0249X0 f1008a;

    public C0253Y0(C0249X0 c0249x0) {
        this.f1008a = c0249x0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Object objM6062s;
        String host;
        TextView textView;
        super.onPageFinished(webView, str);
        C0249X0 c0249x0 = this.f1008a;
        ProgressBar progressBar = c0249x0.f980n;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        if (str != null) {
            try {
                objM6062s = Uri.parse(str);
            } catch (Throwable th) {
                objM6062s = AbstractC3457a.m6062s(th);
            }
            if (objM6062s instanceof C2241h) {
                objM6062s = null;
            }
            Uri uri = (Uri) objM6062s;
            if (uri != null) {
                host = uri.getHost();
            } else {
                host = null;
            }
        } else {
            host = null;
        }
        if (host == null || AbstractC0437g.m1019r0(host)) {
            return;
        }
        TextView textView2 = c0249x0.f981o;
        if (!AbstractC3284h.m5894a(textView2 != null ? textView2.getText() : null, "FloatWeb") || (textView = c0249x0.f981o) == null) {
            return;
        }
        textView.setText(host);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        C0249X0 c0249x0 = this.f1008a;
        ProgressBar progressBar = c0249x0.f980n;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        LinearLayout linearLayout = c0249x0.f983q;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        C0249X0 c0249x0 = this.f1008a;
        ProgressBar progressBar = c0249x0.f980n;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        LinearLayout linearLayout = c0249x0.f983q;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String host;
        String url;
        if (sslError == null || (url = sslError.getUrl()) == null || (host = Uri.parse(url).getHost()) == null) {
            host = "";
        }
        if (AbstractC0444n.m1036d0(host, "192.168.", false) || AbstractC0444n.m1036d0(host, "10.", false) || AbstractC0444n.m1036d0(host, "172.", false) || host.equals("localhost")) {
            if (sslErrorHandler != null) {
                sslErrorHandler.proceed();
            }
        } else if (sslErrorHandler != null) {
            sslErrorHandler.cancel();
        }
    }
}
