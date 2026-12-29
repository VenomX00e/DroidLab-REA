package p013C2;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.ActionShortcutActivity;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.ambient.SnapTextRefineActivity;
import p005B.AbstractC0025a;
import p018D2.AbstractC0196J2;
import p018D2.AbstractC0363v2;
import p018D2.C0176E2;
import p018D2.C0246W1;
import p018D2.C0249X0;
import p018D2.C0291g0;
import p018D2.C0343q2;
import p018D2.C0353t0;
import p018D2.C0357u0;
import p018D2.ComponentCallbacks2C0314k3;
import p080R0.AbstractC1312d;
import p146h2.C2148g;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0120k implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f350i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f351j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f352k;

    public /* synthetic */ ViewOnClickListenerC0120k(Object obj, int i4, Object obj2) {
        this.f350i = i4;
        this.f351j = obj;
        this.f352k = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WebSettings settings;
        String string;
        int i4 = this.f350i;
        Intent intent = null;
        Object obj = this.f352k;
        Object obj2 = this.f351j;
        switch (i4) {
            case 0:
                ActionShortcutActivity actionShortcutActivity = (ActionShortcutActivity) obj2;
                C0122l c0122l = (C0122l) obj;
                int i5 = ActionShortcutActivity.f6733B;
                Intent intent2 = new Intent(actionShortcutActivity, (Class<?>) ActionShortcutActivity.class);
                intent2.setAction("com.lightsourcelabs.droidlab.EXECUTE_ACTION");
                intent2.putExtra("action_id", c0122l.f360a);
                String str = c0122l.f361b;
                intent2.putExtra("action_label", str);
                intent2.addFlags(335544320);
                Intent intent3 = new Intent();
                intent3.putExtra("android.intent.extra.shortcut.INTENT", intent2);
                intent3.putExtra("android.intent.extra.shortcut.NAME", str);
                intent3.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(actionShortcutActivity, R.mipmap.launcher_icon));
                actionShortcutActivity.setResult(-1, intent3);
                actionShortcutActivity.m4086i();
                break;
            case 1:
                TextView textView = (TextView) obj2;
                Object obj3 = C0291g0.f1161p;
                Context context = textView.getContext();
                AbstractC3284h.m5897d(context, "getContext(...)");
                C2148g.m4353g(context);
                Context context2 = textView.getContext();
                AbstractC3284h.m5897d(context2, "getContext(...)");
                ((C0291g0) obj).m666d(C2148g.m4338E(context2));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0353t0 c0353t0 = (C0353t0) obj;
                ((C0129p) ((C0357u0) obj2).f1788j).mo63f(c0353t0.f1772a, c0353t0.f1774c);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C0249X0 c0249x0 = (C0249X0) obj2;
                TextView textView2 = (TextView) obj;
                boolean z4 = c0249x0.f976j;
                c0249x0.f976j = !z4;
                textView2.setText(!z4 ? "Desktop" : "Mobile");
                WebView webView = c0249x0.f979m;
                if (webView != null && (settings = webView.getSettings()) != null) {
                    settings.setUserAgentString(c0249x0.f976j ? "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.2.0 Safari/537.36" : null);
                }
                WebView webView2 = c0249x0.f979m;
                if (webView2 != null) {
                    webView2.reload();
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((LinearLayout) obj2).setVisibility(8);
                WebView webView3 = ((C0249X0) obj).f979m;
                if (webView3 != null) {
                    webView3.reload();
                }
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                String str2 = (String) obj2;
                C0246W1 c0246w1 = (C0246W1) obj;
                if (!str2.equals("CLOSE_DRAWER")) {
                    GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                    if (gestureDetectionService != null) {
                        gestureDetectionService.m4095E("side_sense", str2, null);
                    } else {
                        C0112g.m254k(c0246w1.f948b, str2, null, 6);
                    }
                    c0246w1.m597b();
                } else {
                    c0246w1.m597b();
                }
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C0343q2 c0343q2 = (C0343q2) obj2;
                Context context3 = (Context) obj;
                c0343q2.m810b(false);
                try {
                    Intent launchIntentForPackage = context3.getPackageManager().getLaunchIntentForPackage(context3.getPackageName());
                    if (launchIntentForPackage != null) {
                        launchIntentForPackage.addFlags(872415232);
                        launchIntentForPackage.putExtra("open_feature", "smart_sidebar");
                        intent = launchIntentForPackage;
                    }
                    if (intent != null) {
                        context3.startActivity(intent);
                        c0343q2.m825x();
                    }
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Failed to launch main activity for editing: ", e2.getMessage(), "DroidLab.SmartSidebar");
                    return;
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                EditText editText = (EditText) obj2;
                SnapTextRefineActivity snapTextRefineActivity = (SnapTextRefineActivity) obj;
                int i6 = SnapTextRefineActivity.f6899B;
                int selectionStart = editText.getSelectionStart();
                int selectionEnd = editText.getSelectionEnd();
                if (selectionStart < 0 || selectionEnd < 0 || selectionStart == selectionEnd) {
                    string = editText.getText().toString();
                } else {
                    int iMin = Math.min(selectionStart, selectionEnd);
                    int iMax = Math.max(selectionStart, selectionEnd);
                    Editable text = editText.getText();
                    AbstractC3284h.m5897d(text, "getText(...)");
                    string = text.subSequence(iMin, iMax).toString();
                }
                if (string.length() <= 0) {
                    Toast.makeText(snapTextRefineActivity, "No text to copy", 0).show();
                } else {
                    Object systemService = snapTextRefineActivity.getSystemService("clipboard");
                    AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("SnapText", string));
                    Toast.makeText(snapTextRefineActivity, "Copied to clipboard", 0).show();
                    AbstractC0363v2.m852b();
                    snapTextRefineActivity.finish();
                }
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                new C0112g((Context) obj2).m300j(((C0176E2) obj).f500a, null, false);
                AbstractC0196J2.m482a();
                break;
            case 9:
                FrameLayout frameLayout = (FrameLayout) obj2;
                String str3 = (String) obj;
                Context context4 = frameLayout.getContext();
                AbstractC3284h.m5897d(context4, "getContext(...)");
                AbstractC1312d.m2360F(context4);
                try {
                    Intent intent4 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str3));
                    intent4.addFlags(268435456);
                    frameLayout.getContext().startActivity(intent4);
                } catch (Exception e4) {
                    AbstractC0025a.m60v("Failed to dial contact: ", e4.getMessage(), "DroidLab.Taskbar");
                    return;
                }
                break;
            default:
                ((ComponentCallbacks2C0314k3) obj2).m688l();
                ((InterfaceC3202a) obj).mo135a();
                break;
        }
    }
}
