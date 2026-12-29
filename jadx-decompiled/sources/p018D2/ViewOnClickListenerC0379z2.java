package p018D2;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.WindowManager;
import p159k1.C2412i;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: D2.z2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0379z2 implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1892i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f1893j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f1894k;

    public /* synthetic */ ViewOnClickListenerC0379z2(int i4, Context context, String str) {
        this.f1892i = i4;
        this.f1893j = context;
        this.f1894k = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f1892i;
        String str = this.f1894k;
        Context context = this.f1893j;
        switch (i4) {
            case 0:
                AbstractC0196J2.m485d(context, str);
                break;
            case 1:
                AbstractC0196J2.m485d(context, str);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                WindowManager windowManager = AbstractC0196J2.f617a;
                try {
                    try {
                        Intent intent = new Intent(AbstractC2686a.m5197l(context, "android.permission.CALL_PHONE") == 0 ? "android.intent.action.CALL" : "android.intent.action.DIAL", Uri.parse("tel:".concat(str)));
                        intent.addFlags(268435456);
                        context.startActivity(intent);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } catch (Exception unused) {
                    Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:".concat(str)));
                    intent2.addFlags(268435456);
                    context.startActivity(intent2);
                }
                AbstractC0196J2.m482a();
                break;
            default:
                WindowManager windowManager2 = AbstractC0196J2.f617a;
                try {
                    Intent intent3 = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:".concat(str)));
                    intent3.addFlags(268435456);
                    context.startActivity(intent3);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                AbstractC0196J2.m482a();
                break;
        }
    }
}
