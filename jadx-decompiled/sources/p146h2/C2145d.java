package p146h2;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;
import p005B.AbstractC0025a;
import p072P0.C1209e;
import p072P0.C1210f;
import p072P0.C1215k;
import p106Y2.AbstractC1489d;
import p155j2.FragmentC2337v;
import p156j3.AbstractC2360w;
import p160k2.AbstractC2426k;
import p160k2.AbstractC2433r;
import p160k2.DialogInterfaceOnClickListenerC2427l;

/* JADX INFO: renamed from: h2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2145d extends AbstractC2146e {

    /* JADX INFO: renamed from: b */
    public static final Object f7411b = new Object();

    /* JADX INFO: renamed from: c */
    public static final C2145d f7412c = new C2145d();

    /* JADX INFO: renamed from: d */
    public static AlertDialog m4327d(Activity activity, int i4, DialogInterfaceOnClickListenerC2427l dialogInterfaceOnClickListenerC2427l, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i4 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(AbstractC2426k.m4763b(activity, i4));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i4 == 1) {
            string = resources.getString(com.lightsourcelabs.droidlab.R.string.common_google_play_services_install_button);
        } else if (i4 != 2) {
            string = i4 != 3 ? resources.getString(R.string.ok) : resources.getString(com.lightsourcelabs.droidlab.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.lightsourcelabs.droidlab.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, dialogInterfaceOnClickListenerC2427l);
        }
        String strM4764c = AbstractC2426k.m4764c(activity, i4);
        if (strM4764c != null) {
            builder.setTitle(strM4764c);
        }
        Log.w("GoogleApiAvailability", AbstractC1489d.m2665o(i4, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX INFO: renamed from: e */
    public static void m4328e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC2143b dialogFragmentC2143b = new DialogFragmentC2143b();
        AbstractC2433r.m4774c(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC2143b.f7405i = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC2143b.f7406j = onCancelListener;
        }
        dialogFragmentC2143b.show(fragmentManager, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m4329c(GoogleApiActivity googleApiActivity, int i4, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogM4327d = m4327d(googleApiActivity, i4, new DialogInterfaceOnClickListenerC2427l(super.m4332a(i4, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogM4327d == null) {
            return;
        }
        m4328e(googleApiActivity, alertDialogM4327d, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX INFO: renamed from: f */
    public final void m4330f(Context context, int i4, PendingIntent pendingIntent) {
        int i5;
        Log.w("GoogleApiAvailability", AbstractC0025a.m46h(i4, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i4 == 18) {
            new HandlerC2150i(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i4 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM4766e = i4 == 6 ? AbstractC2426k.m4766e(context, "common_google_play_services_resolution_required_title") : AbstractC2426k.m4764c(context, i4);
        if (strM4766e == null) {
            strM4766e = context.getResources().getString(com.lightsourcelabs.droidlab.R.string.common_google_play_services_notification_ticker);
        }
        String strM4765d = (i4 == 6 || i4 == 19) ? AbstractC2426k.m4765d(context, "common_google_play_services_resolution_required_text", AbstractC2426k.m4762a(context)) : AbstractC2426k.m4763b(context, i4);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        AbstractC2433r.m4773b(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C1215k c1215k = new C1215k(context, null);
        c1215k.f4485k = true;
        c1215k.m2175c(16, true);
        c1215k.f4479e = C1215k.m2173b(strM4766e);
        C1210f c1210f = new C1210f();
        c1210f.f4470b = C1215k.m2173b(strM4765d);
        c1215k.m2176d(c1210f);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC2360w.f8139a == null) {
            AbstractC2360w.f8139a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (AbstractC2360w.f8139a.booleanValue()) {
            c1215k.f4493s.icon = context.getApplicationInfo().icon;
            c1215k.f4482h = 2;
            if (AbstractC2360w.m4611j(context)) {
                c1215k.f4476b.add(new C1209e(resources.getString(com.lightsourcelabs.droidlab.R.string.common_open_on_phone), pendingIntent));
            } else {
                c1215k.f4481g = pendingIntent;
            }
        } else {
            c1215k.f4493s.icon = R.drawable.stat_sys_warning;
            c1215k.f4493s.tickerText = C1215k.m2173b(resources.getString(com.lightsourcelabs.droidlab.R.string.common_google_play_services_notification_ticker));
            c1215k.f4493s.when = System.currentTimeMillis();
            c1215k.f4481g = pendingIntent;
            c1215k.f4480f = C1215k.m2173b(strM4765d);
        }
        synchronized (f7411b) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.lightsourcelabs.droidlab.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        c1215k.f4489o = "com.google.android.gms.availability";
        Notification notificationM2174a = c1215k.m2174a();
        if (i4 == 1 || i4 == 2 || i4 == 3) {
            AbstractC2147f.f7414a.set(false);
            i5 = 10436;
        } else {
            i5 = 39789;
        }
        notificationManager.notify(i5, notificationM2174a);
    }

    /* JADX INFO: renamed from: g */
    public final void m4331g(Activity activity, FragmentC2337v fragmentC2337v, int i4, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogM4327d = m4327d(activity, i4, new DialogInterfaceOnClickListenerC2427l(super.m4332a(i4, activity, "d"), fragmentC2337v, 1), onCancelListener);
        if (alertDialogM4327d == null) {
            return;
        }
        m4328e(activity, alertDialogM4327d, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
