package p146h2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.lightsourcelabs.droidlab.R;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p089T1.C1386j;
import p156j3.AbstractC2360w;
import p160k2.AbstractC2433r;
import p183p2.C2687b;

/* JADX INFO: renamed from: h2.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2146e {

    /* JADX INFO: renamed from: a */
    public static final int f7413a;

    static {
        AtomicBoolean atomicBoolean = AbstractC2147f.f7414a;
        f7413a = 12451000;
    }

    /* JADX INFO: renamed from: a */
    public Intent m4332a(int i4, Context context, String str) {
        if (i4 != 1 && i4 != 2) {
            if (i4 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && AbstractC2360w.m4611j(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder("gcore_");
        sb.append(f7413a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                C1386j c1386jM5212a = C2687b.m5212a(context);
                sb.append(c1386jM5212a.f4968a.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0196  */
    /* JADX WARN: Code duplicated, block: B:103:0x019b  */
    /* JADX WARN: Code duplicated, block: B:105:0x019f  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:92:0x016c  */
    /* JADX WARN: Code duplicated, block: B:97:0x018f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0194  */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x019f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x018f, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public int m4333b(Context context, int i4) {
        boolean z4;
        PackageInfo packageInfo;
        int i5;
        int i6;
        ApplicationInfo applicationInfo;
        AtomicBoolean atomicBoolean = AbstractC2147f.f7414a;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        boolean z5 = true;
        if (!"com.google.android.gms".equals(context.getPackageName()) && !AbstractC2147f.f7415b.get()) {
            synchronized (AbstractC2433r.f8436a) {
                try {
                    if (!AbstractC2433r.f8437b) {
                        AbstractC2433r.f8437b = true;
                        try {
                            Bundle bundle = C2687b.m5212a(context).f4968a.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                            if (bundle != null) {
                                bundle.getString("com.google.app.id");
                                AbstractC2433r.f8438c = bundle.getInt("com.google.android.gms.version");
                            }
                        } catch (PackageManager.NameNotFoundException e2) {
                            Log.wtf("MetadataValueReader", "This should never happen.", e2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i7 = AbstractC2433r.f8438c;
            if (i7 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i7 != 12451000) {
                throw new GooglePlayServicesIncorrectManifestValueException("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected " + f7413a + " but found " + i7 + ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
            }
        }
        int i8 = 0;
        if (AbstractC2360w.m4611j(context)) {
            z4 = false;
        } else {
            if (AbstractC2360w.f8141c == null) {
                AbstractC2360w.f8141c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (AbstractC2360w.f8141c.booleanValue()) {
                z4 = false;
            } else {
                z4 = true;
            }
        }
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        int i9 = 9;
        if (z4) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
            synchronized (C2148g.class) {
                if (C2148g.f7417j == null) {
                    BinderC2151j binderC2151j = AbstractC2155n.f7427a;
                    synchronized (AbstractC2155n.class) {
                        if (AbstractC2155n.f7429c == null) {
                            AbstractC2155n.f7429c = context.getApplicationContext();
                        } else {
                            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                        }
                    }
                    C2148g c2148g = new C2148g(i8);
                    context.getApplicationContext();
                    C2148g.f7417j = c2148g;
                }
            }
            if (!C2148g.m4346M(packageInfo2)) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
            } else if (z4) {
                AbstractC2433r.m4773b(packageInfo);
                if (!C2148g.m4346M(packageInfo)) {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                } else if (z4 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                    i5 = packageInfo2.versionCode;
                    if (i5 == -1) {
                        i6 = -1;
                    } else {
                        i6 = i5 / 1000;
                    }
                    if (i6 < (i4 != -1 ? i4 / 1000 : -1)) {
                        Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i4 + " but found " + i5);
                        i9 = 2;
                    } else {
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            try {
                                applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                            } catch (PackageManager.NameNotFoundException e4) {
                                Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e4);
                                i9 = 1;
                            }
                        }
                        if (applicationInfo.enabled) {
                            i9 = 0;
                        } else {
                            i9 = 3;
                        }
                    }
                } else {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
                }
            } else if (z4) {
                i5 = packageInfo2.versionCode;
                if (i5 == -1) {
                    i6 = -1;
                } else {
                    i6 = i5 / 1000;
                }
                if (i6 < (i4 != -1 ? i4 / 1000 : -1)) {
                    Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i4 + " but found " + i5);
                    i9 = 2;
                } else {
                    applicationInfo = packageInfo2.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        i9 = 3;
                    } else {
                        i9 = 0;
                    }
                }
            } else {
                i5 = packageInfo2.versionCode;
                if (i5 == -1) {
                    i6 = -1;
                } else {
                    i6 = i5 / 1000;
                }
                if (i6 < (i4 != -1 ? i4 / 1000 : -1)) {
                    Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i4 + " but found " + i5);
                    i9 = 2;
                } else {
                    applicationInfo = packageInfo2.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        i9 = 3;
                    } else {
                        i9 = 0;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
        }
        if (i9 != 18) {
            if (i9 == 1) {
                try {
                    Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                    while (it.hasNext()) {
                        if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                        }
                    }
                    z5 = context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
                } catch (PackageManager.NameNotFoundException | Exception unused4) {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
        }
        if (z5) {
            return 18;
        }
        return i9;
    }
}
