package p160k2;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import p155j2.FragmentC2337v;

/* JADX INFO: renamed from: k2.l */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC2427l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8417a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f8418b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8419c;

    public /* synthetic */ DialogInterfaceOnClickListenerC2427l(Intent intent, Object obj, int i4) {
        this.f8417a = i4;
        this.f8418b = intent;
        this.f8419c = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m4767a() {
        switch (this.f8417a) {
            case 0:
                Intent intent = this.f8418b;
                if (intent != null) {
                    ((GoogleApiActivity) this.f8419c).startActivityForResult(intent, 2);
                }
                break;
            default:
                Intent intent2 = this.f8418b;
                if (intent2 != null) {
                    ((FragmentC2337v) this.f8419c).startActivityForResult(intent2, 2);
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        try {
            try {
                m4767a();
            } catch (ActivityNotFoundException e2) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e2);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
