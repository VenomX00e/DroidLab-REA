package p160k2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.lightsourcelabs.droidlab.R;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import p098W0.AbstractC1430c;
import p146h2.AbstractC2147f;
import p156j3.AbstractC2360w;
import p159k1.C2412i;
import p176o.C2590I;
import p183p2.C2687b;

/* JADX INFO: renamed from: k2.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2426k {

    /* JADX INFO: renamed from: a */
    public static final C2590I f8415a = new C2590I(0);

    /* JADX INFO: renamed from: b */
    public static Locale f8416b;

    /* JADX INFO: renamed from: a */
    public static String m4762a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = C2687b.m5212a(context).f4968a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4763b(Context context, int i4) {
        Resources resources = context.getResources();
        String strM4762a = m4762a(context);
        if (i4 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, strM4762a);
        }
        if (i4 == 2) {
            return AbstractC2360w.m4611j(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, strM4762a);
        }
        if (i4 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, strM4762a);
        }
        if (i4 == 5) {
            return m4765d(context, "common_google_play_services_invalid_account_text", strM4762a);
        }
        if (i4 == 7) {
            return m4765d(context, "common_google_play_services_network_error_text", strM4762a);
        }
        if (i4 == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, strM4762a);
        }
        if (i4 == 20) {
            return m4765d(context, "common_google_play_services_restricted_profile_text", strM4762a);
        }
        switch (i4) {
            case 16:
                return m4765d(context, "common_google_play_services_api_unavailable_text", strM4762a);
            case 17:
                return m4765d(context, "common_google_play_services_sign_in_failed_text", strM4762a);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, strM4762a);
            default:
                return resources.getString(R.string.common_google_play_services_unknown_issue, strM4762a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m4764c(Context context, int i4) {
        Resources resources = context.getResources();
        switch (i4) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return resources.getString(R.string.common_google_play_services_update_title);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
            case 18:
                return null;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m4766e(context, "common_google_play_services_invalid_account_title");
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m4766e(context, "common_google_play_services_network_error_title");
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i4);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m4766e(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m4766e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m4765d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM4766e = m4766e(context, str);
        if (strM4766e == null) {
            strM4766e = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strM4766e, str2);
    }

    /* JADX INFO: renamed from: e */
    public static String m4766e(Context context, String str) {
        Resources resourcesForApplication;
        C2590I c2590i = f8415a;
        synchronized (c2590i) {
            try {
                Locale locale = AbstractC1430c.m2537a(context.getResources().getConfiguration()).get(0);
                if (!locale.equals(f8416b)) {
                    c2590i.clear();
                    f8416b = locale;
                }
                String str2 = (String) c2590i.get(str);
                if (str2 != null) {
                    return str2;
                }
                AtomicBoolean atomicBoolean = AbstractC2147f.f7414a;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication != null) {
                    int identifier = resourcesForApplication.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        Log.w("GoogleApiAvailability", "Missing resource: ".concat(str));
                    } else {
                        String string = resourcesForApplication.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            f8415a.put(str, string);
                            return string;
                        }
                        Log.w("GoogleApiAvailability", "Got empty resource: ".concat(str));
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
