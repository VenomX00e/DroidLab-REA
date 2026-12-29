package p146h2;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import android.widget.RemoteViews;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import com.lightsourcelabs.droidlab.widget.HomescreenWidgetConfigureActivity;
import com.lightsourcelabs.droidlab.widget.HomescreenWidgetProvider;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p006B0.C0030b;
import p011C0.C0065l;
import p011C0.C0067n;
import p011C0.C0072s;
import p011C0.InterfaceC0069p;
import p013C2.C0105c0;
import p013C2.C0126n;
import p018D2.C0203L1;
import p018D2.C0231S2;
import p018D2.C0244W;
import p018D2.C0281e0;
import p018D2.C0286f0;
import p018D2.C0291g0;
import p018D2.C0339p3;
import p018D2.C0346r1;
import p018D2.C0376z;
import p018D2.RunnableC0276d0;
import p019D3.AbstractC0388i;
import p023E2.C0417j;
import p024E3.AbstractC0431a;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p033G2.C0646o;
import p056L2.AbstractC1033f;
import p056L2.EnumC1028a;
import p069O2.RunnableC1181r;
import p078Q2.C1268b;
import p078Q2.C1273g;
import p089T1.ExecutorC1392p;
import p095V1.InterfaceC1421b;
import p110Z2.C1540s;
import p110Z2.InterfaceC1526e;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2360w;
import p156j3.C2357t;
import p159k1.C2412i;
import p161k3.C2443b;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: h2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2148g implements InterfaceC0069p, InterfaceC1526e, InterfaceC1421b {

    /* JADX INFO: renamed from: j */
    public static C2148g f7417j;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f7418i;

    public /* synthetic */ C2148g(int i4) {
        this.f7418i = i4;
    }

    /* JADX INFO: renamed from: A */
    public static SecretKey m4334A() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey("droidlab_clipboard_history_v1", null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("droidlab_clipboard_history_v1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        AbstractC3284h.m5897d(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    /* JADX INFO: renamed from: B */
    public static String[] m4335B(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c2 = File.separatorChar;
        sb.append(c2);
        sb.append("([^\\");
        sb.append(c2);
        sb.append("]*)");
        sb.append(c2);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : m4343J(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m4336C(Context context) {
        long j4;
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        if (sharedPreferences.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences.getBoolean("droidlab_is_premium", false)) {
            return false;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("droidlab_prefs", 0);
        boolean z4 = sharedPreferences2.getBoolean("is_trial_expired", false);
        long j5 = sharedPreferences2.getLong("trial_start_time", 0L);
        try {
            j4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception unused) {
            j4 = 0;
        }
        if (j5 <= 0) {
            j5 = j4;
        }
        return z4 || (j5 > 0 && System.currentTimeMillis() > j5 + 604800000);
    }

    /* JADX INFO: renamed from: D */
    public static boolean m4337D(Context context, List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0286f0 c0286f0 = (C0286f0) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c0286f0.f1148a);
            jSONObject.put("text", c0286f0.f1149b);
            jSONObject.put("copiedAt", c0286f0.f1150c);
            jSONObject.put("isPinned", c0286f0.f1151d);
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        AbstractC3284h.m5897d(string, "toString(...)");
        String strM4361q = m4361q(string);
        if (strM4361q == null) {
            return false;
        }
        return context.getSharedPreferences("clipboard_history", 0).edit().putString("entries_v1", strM4361q).commit();
    }

    /* JADX INFO: renamed from: E */
    public static List m4338E(Context context) {
        List listM4339F;
        synchronized (C0291g0.f1161p) {
            try {
                Object obj = C0291g0.f1161p;
                List listM4341H = m4341H(context);
                listM4339F = m4339F(listM4341H);
                if (listM4339F.size() != listM4341H.size() || !listM4339F.equals(listM4341H)) {
                    m4337D(context, listM4339F);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM4339F;
    }

    /* JADX INFO: renamed from: F */
    public static List m4339F(List list) {
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C0286f0 c0286f0 = (C0286f0) obj;
            if (c0286f0.f1151d || c0286f0.f1150c >= jCurrentTimeMillis) {
                arrayList.add(obj);
            }
        }
        return AbstractC2349l.m4557c0(arrayList, new C0105c0(new C0281e0(0), 1));
    }

    /* JADX INFO: renamed from: G */
    public static List m4340G(Context context) {
        ClipData primaryClip;
        ClipData primaryClip2;
        ClipData primaryClip3;
        String string;
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        Object systemService2 = tapAccessibilityService != null ? tapAccessibilityService.getSystemService("clipboard") : null;
        ClipboardManager clipboardManager2 = systemService2 instanceof ClipboardManager ? (ClipboardManager) systemService2 : null;
        if (clipboardManager != null) {
            try {
                primaryClip = clipboardManager.getPrimaryClip();
            } catch (Exception unused) {
                primaryClip = null;
            }
        } else {
            primaryClip = null;
        }
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            if (clipboardManager2 != null) {
                try {
                    primaryClip2 = clipboardManager2.getPrimaryClip();
                } catch (Exception unused2) {
                    primaryClip2 = null;
                }
            } else {
                primaryClip2 = null;
            }
            if ((primaryClip2 != null && primaryClip2.getItemCount() > 0) || clipboardManager == null) {
                clipboardManager = clipboardManager2;
            }
        }
        if (clipboardManager != null) {
            try {
                primaryClip3 = clipboardManager.getPrimaryClip();
            } catch (Exception unused3) {
                primaryClip3 = null;
            }
            if (primaryClip3 != null) {
                C2443b c2443b = new C2443b(10);
                int itemCount = primaryClip3.getItemCount();
                for (int i4 = 0; i4 < itemCount; i4++) {
                    ClipData.Item itemAt = primaryClip3.getItemAt(i4);
                    try {
                        CharSequence text = itemAt.getText();
                        if (text == null || (string = text.toString()) == null) {
                            CharSequence charSequenceCoerceToText = itemAt.coerceToText(context);
                            string = charSequenceCoerceToText != null ? charSequenceCoerceToText.toString() : null;
                        }
                    } catch (Exception unused4) {
                    }
                    if (string != null && string.length() != 0) {
                        c2443b.add(string);
                    }
                }
                return AbstractC2350m.m4577f(c2443b);
            }
        }
        return C2357t.f8136i;
    }

    /* JADX INFO: renamed from: H */
    public static List m4341H(Context context) {
        String string = context.getSharedPreferences("clipboard_history", 0).getString("entries_v1", "[]");
        String strM4359o = m4359o(string != null ? string : "[]");
        if (strM4359o != null) {
            try {
                JSONArray jSONArray = new JSONArray(strM4359o);
                C2443b c2443b = new C2443b(10);
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("id");
                        String strOptString2 = jSONObjectOptJSONObject.optString("text");
                        long jOptLong = jSONObjectOptJSONObject.optLong("copiedAt");
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("isPinned", false);
                        AbstractC3284h.m5895b(strOptString);
                        if (!AbstractC0437g.m1019r0(strOptString)) {
                            AbstractC3284h.m5895b(strOptString2);
                            if (strOptString2.length() > 0 && jOptLong > 0) {
                                c2443b.add(new C0286f0(strOptString, strOptString2, jOptLong, zOptBoolean));
                            }
                        }
                    }
                }
                return AbstractC2350m.m4577f(c2443b);
            } catch (Exception unused) {
            }
        }
        return C2357t.f8136i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX INFO: renamed from: I */
    public static void m4342I(Context context, AppWidgetManager appWidgetManager, int i4) throws JSONException {
        JSONObject jSONObject;
        EnumC1028a enumC1028aValueOf;
        RemoteViews remoteViews;
        int i5;
        C2239f c2239f;
        C2239f c2239f2;
        C2239f c2239f3;
        C2239f c2239f4;
        C2239f c2239f5;
        RemoteViews remoteViews2;
        String string = context.getSharedPreferences("homescreen_widgets", 0).getString("w" + i4, null);
        if (string == null || string.length() == 0) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
            String string2 = sharedPreferences.getString("flutter.droidlab_homescreen_widgets_data", null);
            if (string2 == null) {
                string2 = sharedPreferences.getString("droidlab_homescreen_widgets_data", null);
            }
            if (string2 == null || string2.length() == 0) {
                string = "";
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject(string2);
                    if (jSONObject2.has(String.valueOf(i4))) {
                        string = jSONObject2.getJSONObject(String.valueOf(i4)).toString();
                        AbstractC3284h.m5897d(string, "toString(...)");
                    } else {
                        string = "";
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        if (string.length() == 0) {
            remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.widget_homescreen_root);
            remoteViews2.removeAllViews(R.id.grid);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("shape", "SQUIRCLE");
            jSONObject3.put("bgStyle", "ACCENT");
            jSONObject3.put("accentColor", "#1B1E24");
            jSONObject3.put("bgAlpha", 0.92d);
            ConcurrentHashMap concurrentHashMap = AbstractC1033f.f3881a;
            String string3 = jSONObject3.toString();
            AbstractC3284h.m5897d(string3, "toString(...)");
            remoteViews2.setImageViewBitmap(R.id.bg, AbstractC1033f.m1896b(context, 300, 300, string3));
            remoteViews2.setTextViewText(R.id.label, "Tap to configure");
            remoteViews2.setViewVisibility(R.id.label, 0);
            Intent intent = new Intent(context, (Class<?>) HomescreenWidgetConfigureActivity.class);
            intent.putExtra("appWidgetId", i4);
            intent.setData(Uri.parse("droidlab://homescreen_widget/config/" + i4));
            remoteViews2.setOnClickPendingIntent(R.id.folder, PendingIntent.getActivity(context, i4, intent, 201326592));
        } else {
            RemoteViews remoteViews3 = new RemoteViews(context.getPackageName(), R.layout.widget_homescreen_root);
            try {
                jSONObject = new JSONObject(string);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i4);
            float f = context.getResources().getDisplayMetrics().density;
            int i6 = appWidgetOptions.getInt("appWidgetMinWidth");
            int i7 = appWidgetOptions.getInt("appWidgetMaxHeight");
            if (i6 <= 0) {
                i6 = 160;
            }
            if (i7 <= 0) {
                i7 = 160;
            }
            int iM6059p = AbstractC3457a.m6059p((int) (i6 * f), 64, 800);
            int iM6059p2 = AbstractC3457a.m6059p((int) (i7 * f), 64, 800);
            remoteViews3.setViewVisibility(R.id.label, 8);
            remoteViews3.setImageViewBitmap(R.id.bg, AbstractC1033f.m1896b(context, iM6059p, iM6059p2, string));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            String strOptString = jSONObject.optString("mode", "GRID");
            AbstractC3284h.m5897d(strOptString, "optString(...)");
            Locale locale = Locale.ROOT;
            String upperCase = strOptString.toUpperCase(locale);
            AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
            String str = "";
            String strOptString2 = jSONObject.optString("layoutType", "regularGrid");
            JSONArray jSONArray = jSONArrayOptJSONArray;
            int iM6059p3 = AbstractC3457a.m6059p(jSONObject.optInt("rows", 2), 1, 3);
            int iM6059p4 = AbstractC3457a.m6059p(jSONObject.optInt("cols", 2), 1, 3);
            if (AbstractC3284h.m5894a(strOptString2, "radial")) {
                str = "RADIAL_LAYOUT";
            } else if (iM6059p3 == 3 && iM6059p4 == 3) {
                str = "3X3_GRID";
            }
            int i8 = 1;
            String str2 = str;
            int i9 = iM6059p4;
            jSONObject.optBoolean("mono", false);
            String strOptString3 = jSONObject.optString("bgStyle", "DYNAMIC");
            AbstractC3284h.m5897d(strOptString3, "optString(...)");
            String upperCase2 = strOptString3.toUpperCase(locale);
            AbstractC3284h.m5897d(upperCase2, "toUpperCase(...)");
            try {
                enumC1028aValueOf = EnumC1028a.valueOf(upperCase2);
            } catch (Exception unused2) {
                enumC1028aValueOf = EnumC1028a.f3865i;
            }
            AbstractC1033f.m1900f(context, enumC1028aValueOf, -13682102, (float) jSONObject.optDouble("bgAlpha", 0.92d));
            Intent intent2 = new Intent(context, (Class<?>) HomescreenWidgetConfigureActivity.class);
            intent2.putExtra("appWidgetId", i4);
            intent2.setData(Uri.parse("droidlab://homescreen_widget/config/" + i4));
            PendingIntent activity = PendingIntent.getActivity(context, i4, intent2, 201326592);
            if (upperCase.equals("COVER")) {
                remoteViews = remoteViews3;
                remoteViews.setViewVisibility(R.id.grid, 8);
                if (jSONArray.length() > 0) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
                    if (jSONObjectOptJSONObject != null) {
                        remoteViews.setOnClickPendingIntent(R.id.folder, m4358m(context, i4, 0, jSONObjectOptJSONObject, str2));
                    }
                } else {
                    remoteViews.setOnClickPendingIntent(R.id.folder, activity);
                }
            } else {
                remoteViews = remoteViews3;
                remoteViews.setOnClickPendingIntent(R.id.folder, activity);
                remoteViews.setViewVisibility(R.id.grid, 0);
                Integer[] numArr = {Integer.valueOf(R.id.row_0), Integer.valueOf(R.id.row_1), Integer.valueOf(R.id.row_2)};
                Integer[][] numArr2 = {new Integer[]{Integer.valueOf(R.id.cell_0_0), Integer.valueOf(R.id.cell_0_1), Integer.valueOf(R.id.cell_0_2)}, new Integer[]{Integer.valueOf(R.id.cell_1_0), Integer.valueOf(R.id.cell_1_1), Integer.valueOf(R.id.cell_1_2)}, new Integer[]{Integer.valueOf(R.id.cell_2_0), Integer.valueOf(R.id.cell_2_1), Integer.valueOf(R.id.cell_2_2)}};
                int i10 = 0;
                while (true) {
                    if (i10 >= 3) {
                        break;
                    }
                    remoteViews.setViewVisibility(numArr[i10].intValue(), 8);
                    int i11 = 0;
                    for (int i12 = 3; i11 < i12; i12 = 3) {
                        remoteViews.setViewVisibility(numArr2[i10][i11].intValue(), 8);
                        i11++;
                    }
                    i10++;
                }
                if (AbstractC3284h.m5894a(strOptString2, "radial")) {
                    int iMin = Math.min(jSONArray.length(), 6);
                    for (int i13 = 0; i13 < 3; i13++) {
                        remoteViews.setViewVisibility(numArr[i13].intValue(), 0);
                    }
                    int i14 = 0;
                    int i15 = 0;
                    while (i15 < iMin) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i15);
                        if (jSONObjectOptJSONObject2 == null) {
                            i5 = i8;
                        } else {
                            Integer numValueOf = Integer.valueOf(i14);
                            Integer numValueOf2 = Integer.valueOf(i8);
                            switch (iMin) {
                                case 1:
                                    i5 = i8;
                                    c2239f = new C2239f(numValueOf, numValueOf2);
                                    c2239f2 = c2239f;
                                    break;
                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                    i5 = i8;
                                    if (i15 == 0) {
                                        c2239f = new C2239f(numValueOf, numValueOf2);
                                        c2239f2 = c2239f;
                                    } else {
                                        c2239f2 = new C2239f(2, numValueOf2);
                                    }
                                    break;
                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                    if (i15 != 0) {
                                        i5 = 1;
                                        c2239f2 = i15 != 1 ? new C2239f(2, numValueOf) : new C2239f(2, 2);
                                    } else {
                                        i5 = 1;
                                        c2239f = new C2239f(numValueOf, numValueOf2);
                                        c2239f2 = c2239f;
                                    }
                                    break;
                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                    if (i15 != 0) {
                                        if (i15 == 1) {
                                            c2239f2 = new C2239f(numValueOf2, 2);
                                        } else if (i15 != 2) {
                                            c2239f3 = new C2239f(numValueOf2, numValueOf);
                                        } else {
                                            c2239f2 = new C2239f(2, numValueOf2);
                                        }
                                        i5 = 1;
                                    } else {
                                        c2239f3 = new C2239f(numValueOf, numValueOf2);
                                    }
                                    c2239f2 = c2239f3;
                                    i5 = 1;
                                    break;
                                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                                    if (i15 != 0) {
                                        if (i15 == 1) {
                                            c2239f4 = new C2239f(numValueOf, 2);
                                        } else if (i15 != 2) {
                                            c2239f4 = i15 != 3 ? new C2239f(numValueOf, numValueOf) : new C2239f(2, numValueOf);
                                        } else {
                                            c2239f2 = new C2239f(2, 2);
                                        }
                                        c2239f2 = c2239f4;
                                    } else {
                                        c2239f2 = new C2239f(numValueOf, numValueOf2);
                                    }
                                    i5 = 1;
                                    break;
                                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                                    if (i15 != 0) {
                                        if (i15 == i8) {
                                            c2239f5 = new C2239f(numValueOf, 2);
                                        } else if (i15 == 2) {
                                            c2239f2 = new C2239f(2, 2);
                                        } else if (i15 != 3) {
                                            c2239f5 = i15 != 4 ? new C2239f(numValueOf, numValueOf) : new C2239f(2, numValueOf);
                                        } else {
                                            c2239f2 = new C2239f(2, numValueOf2);
                                        }
                                        c2239f2 = c2239f5;
                                    } else {
                                        c2239f2 = new C2239f(numValueOf, numValueOf2);
                                    }
                                    i5 = 1;
                                    break;
                                default:
                                    c2239f2 = new C2239f(numValueOf2, numValueOf2);
                                    i5 = i8;
                                    break;
                            }
                            int iIntValue = numArr2[((Number) c2239f2.f7683i).intValue()][((Number) c2239f2.f7684j).intValue()].intValue();
                            remoteViews.setViewVisibility(iIntValue, 0);
                            remoteViews.setOnClickPendingIntent(iIntValue, m4358m(context, i4, i15, jSONObjectOptJSONObject2, str2));
                        }
                        i15++;
                        i8 = i5;
                        i14 = 0;
                    }
                } else {
                    int i16 = 0;
                    int i17 = 0;
                    while (i16 < iM6059p3) {
                        remoteViews.setViewVisibility(numArr[i16].intValue(), 0);
                        int i18 = i17;
                        int i19 = i9;
                        for (int i20 = 0; i20 < i19; i20++) {
                            int iIntValue2 = numArr2[i16][i20].intValue();
                            remoteViews.setViewVisibility(iIntValue2, 0);
                            JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i18);
                            if (jSONObjectOptJSONObject3 != null) {
                                remoteViews.setOnClickPendingIntent(iIntValue2, m4358m(context, i4, i18, jSONObjectOptJSONObject3, str2));
                            } else {
                                remoteViews.setOnClickPendingIntent(iIntValue2, activity);
                            }
                            i18++;
                        }
                        i16++;
                        i17 = i18;
                        i9 = i19;
                    }
                }
            }
            remoteViews2 = remoteViews;
        }
        appWidgetManager.updateAppWidget(i4, remoteViews2);
    }

    /* JADX INFO: renamed from: J */
    public static String[] m4343J(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m4344K(Context context, String str) {
        boolean zM4337D;
        AbstractC3284h.m5898e(context, "context");
        synchronized (C0291g0.f1161p) {
            try {
                Object obj = C0291g0.f1161p;
                List<C0286f0> listM4341H = m4341H(context);
                ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM4341H));
                for (C0286f0 c0286f0 : listM4341H) {
                    if (c0286f0.f1148a.equals(str)) {
                        boolean z4 = !c0286f0.f1151d;
                        String str2 = c0286f0.f1148a;
                        String str3 = c0286f0.f1149b;
                        long j4 = c0286f0.f1150c;
                        AbstractC3284h.m5898e(str3, "text");
                        c0286f0 = new C0286f0(str2, str3, j4, z4);
                    }
                    arrayList.add(c0286f0);
                }
                Object obj2 = C0291g0.f1161p;
                zM4337D = m4337D(context, m4339F(arrayList));
            } catch (Throwable th) {
                throw th;
            }
        }
        MainActivity mainActivity = MainActivity.f6823T;
        AbstractC0388i.m912K();
        return zM4337D;
    }

    /* JADX INFO: renamed from: L */
    public static final AbstractBinderC2152k m4345L(PackageInfo packageInfo, AbstractBinderC2152k... abstractBinderC2152kArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            BinderC2153l binderC2153l = new BinderC2153l(packageInfo.signatures[0].toByteArray());
            for (int i4 = 0; i4 < abstractBinderC2152kArr.length; i4++) {
                if (abstractBinderC2152kArr[i4].equals(binderC2153l)) {
                    return abstractBinderC2152kArr[i4];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[RETURN] */
    /* JADX INFO: renamed from: M */
    public static final boolean m4346M(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z4;
        AbstractBinderC2152k abstractBinderC2152kM4345L;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z4 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                packageInfo2 = packageInfo;
            } else {
                packageInfo2 = packageInfo;
            }
            if (packageInfo != null && packageInfo2.signatures != null) {
                if (z4) {
                    abstractBinderC2152kM4345L = m4345L(packageInfo2, AbstractC2154m.f7426a);
                } else {
                    abstractBinderC2152kM4345L = m4345L(packageInfo2, AbstractC2154m.f7426a[0]);
                }
                if (abstractBinderC2152kM4345L != null) {
                    return true;
                }
            }
            return false;
        }
        packageInfo2 = null;
        z4 = true;
        if (packageInfo != null) {
            if (z4) {
                abstractBinderC2152kM4345L = m4345L(packageInfo2, AbstractC2154m.f7426a);
            } else {
                abstractBinderC2152kM4345L = m4345L(packageInfo2, AbstractC2154m.f7426a[0]);
            }
            if (abstractBinderC2152kM4345L != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static final void m4347a(Context context, String str) {
        ExecutorService executorService = HomescreenWidgetProvider.f6906a;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(872415232);
            launchIntentForPackage.putExtra("trial_expired_trigger", true);
            launchIntentForPackage.putExtra("blocked_feature", "homescreen_widgets");
            launchIntentForPackage.putExtra("blocked_action", str);
        } else {
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("droidlab_prefs", 0).edit();
            editorEdit.putBoolean("show_trial_expired_dialog", true);
            editorEdit.putString("blocked_feature", "homescreen_widgets");
            editorEdit.putString("blocked_action", str);
            editorEdit.apply();
            if (!MainActivity.f6824U) {
                context.startActivity(launchIntentForPackage);
                return;
            }
            MainActivity mainActivity = MainActivity.f6823T;
            if (mainActivity != null) {
                mainActivity.m4130u("homescreen_widgets", str);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final float m4348b(float f, float[] fArr, float[] fArr2) {
        float f4;
        float f5;
        float f6;
        float f7;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i4 = -(iBinarySearch + 1);
        int i5 = i4 - 1;
        if (i5 >= fArr.length - 1) {
            float f8 = fArr[fArr.length - 1];
            float f9 = fArr2[fArr.length - 1];
            if (f8 == 0.0f) {
                return 0.0f;
            }
            return (f9 / f8) * f;
        }
        if (i5 == -1) {
            float f10 = fArr[0];
            f6 = fArr2[0];
            f7 = f10;
            f5 = 0.0f;
            f4 = 0.0f;
        } else {
            float f11 = fArr[i5];
            float f12 = fArr[i4];
            f4 = fArr2[i5];
            f5 = f11;
            f6 = fArr2[i4];
            f7 = f12;
        }
        return (((f6 - f4) * Math.max(0.0f, Math.min(1.0f, f5 == f7 ? 0.0f : (fAbs - f5) / (f7 - f5)))) + f4) * fSignum;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4349c(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        return sharedPreferences.getBoolean("service_active", false) && sharedPreferences.getBoolean("feature_clipboard", false) && !m4336C(context);
    }

    /* JADX INFO: renamed from: d */
    public static void m4350d(ContextWrapper contextWrapper) {
        AbstractC3284h.m5898e(contextWrapper, "context");
        if (System.currentTimeMillis() >= C0291g0.f1169x && m4349c(contextWrapper)) {
            List listM4340G = m4340G(contextWrapper);
            if (listM4340G.isEmpty()) {
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                String strM4166g = tapAccessibilityService != null ? tapAccessibilityService.m4166g() : null;
                if (strM4166g != null && !AbstractC0437g.m1019r0(strM4166g)) {
                    listM4340G = AbstractC2350m.m4591t(strM4166g);
                }
            }
            if (listM4340G.isEmpty()) {
                return;
            }
            m4352f(contextWrapper, listM4340G, false, System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m4351e(Context context, C0126n c0126n, int i4) {
        boolean zBooleanValue;
        Object obj = C0291g0.f1161p;
        C0126n c0126n2 = (i4 & 4) != 0 ? null : c0126n;
        if (System.currentTimeMillis() >= C0291g0.f1169x && m4349c(context)) {
            C3295s c3295s = new C3295s();
            List listM4340G = m4340G(context);
            c3295s.f11164i = listM4340G;
            if (listM4340G.isEmpty()) {
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                String strM4166g = tapAccessibilityService != null ? tapAccessibilityService.m4166g() : null;
                if (strM4166g != null && !AbstractC0437g.m1019r0(strM4166g)) {
                    c3295s.f11164i = AbstractC2350m.m4591t(strM4166g);
                }
            }
            if (!((List) c3295s.f11164i).isEmpty()) {
                C0291g0.f1162q.execute(new RunnableC1181r(context.getApplicationContext(), c3295s, System.currentTimeMillis(), c0126n2, 2));
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
            Object obj2 = context.getSharedPreferences("FlutterSharedPreferences", 0).getAll().get("flutter.feature_config_clipboard_action_glow");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Object obj3 = sharedPreferences.getAll().get("feature_config_clipboard_action_glow");
                Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                zBooleanValue = bool2 != null ? bool2.booleanValue() : true;
            }
            if (zBooleanValue) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - C0291g0.f1164s > 1200) {
                    C0291g0.f1164s = jCurrentTimeMillis;
                    try {
                        C0376z.f1869r.m4367v(context).m882n("CLIPBOARD_COPY", null);
                    } catch (Exception e2) {
                        AbstractC0025a.m53o("ActionPulseHud trigger error: ", e2.getMessage(), "ClipboardHistoryManager");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4352f(Context context, List list, boolean z4, long j4) {
        String str;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        if (!sharedPreferences.getBoolean("service_active", false) || !sharedPreferences.getBoolean("feature_clipboard", false) || m4336C(context)) {
            return false;
        }
        synchronized (C0291g0.f1161p) {
            String strM4551W = AbstractC2349l.m4551W(list, "\u0000", null, null, null, 62);
            boolean zBooleanValue = true;
            if (list.size() == 1 && AbstractC3284h.m5894a(AbstractC2349l.m4547S(list), C0291g0.f1165t) && j4 <= C0291g0.f1166u) {
                C0291g0.f1165t = null;
                C0291g0.f1166u = 0L;
                return true;
            }
            if (!z4) {
                Object obj = C0291g0.f1161p;
                if (C0291g0.f1168w) {
                    str = C0291g0.f1167v;
                } else {
                    String string = context.getSharedPreferences("clipboard_history", 0).getString("last_observed_v1", null);
                    C0291g0.f1167v = string != null ? m4359o(string) : null;
                    C0291g0.f1168w = true;
                    str = C0291g0.f1167v;
                }
                if (AbstractC3284h.m5894a(strM4551W, str)) {
                    return false;
                }
            }
            if (AbstractC3284h.m5894a(strM4551W, C0291g0.f1163r) && j4 - C0291g0.f1164s < 1200) {
                return true;
            }
            C0291g0.f1163r = strM4551W;
            C0291g0.f1164s = j4;
            Object obj2 = C0291g0.f1161p;
            ArrayList arrayListM4561g0 = AbstractC2349l.m4561g0(m4338E(context));
            int i4 = 0;
            for (Object obj3 : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    AbstractC2350m.m4568F();
                    throw null;
                }
                String string2 = UUID.randomUUID().toString();
                AbstractC3284h.m5897d(string2, "toString(...)");
                arrayListM4561g0.add(0, new C0286f0(string2, (String) obj3, j4 + ((long) i4), false));
                i4 = i5;
            }
            Object obj4 = C0291g0.f1161p;
            boolean zM4337D = m4337D(context, m4339F(arrayListM4561g0));
            if (zM4337D) {
                C0291g0.f1167v = strM4551W;
                C0291g0.f1168w = true;
                String strM4361q = m4361q(strM4551W);
                if (strM4361q != null) {
                    context.getSharedPreferences("clipboard_history", 0).edit().putString("last_observed_v1", strM4361q).apply();
                }
            }
            if (zM4337D) {
                MainActivity mainActivity = MainActivity.f6823T;
                AbstractC0388i.m912K();
                Object obj5 = context.getSharedPreferences("FlutterSharedPreferences", 0).getAll().get("flutter.feature_config_clipboard_action_glow");
                Boolean bool = obj5 instanceof Boolean ? (Boolean) obj5 : null;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    Object obj6 = sharedPreferences.getAll().get("feature_config_clipboard_action_glow");
                    Boolean bool2 = obj6 instanceof Boolean ? (Boolean) obj6 : null;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    }
                }
                if (zBooleanValue) {
                    try {
                        C0376z.f1869r.m4367v(context).m882n("CLIPBOARD_COPY", (String) AbstractC2349l.m4548T(list));
                        return zM4337D;
                    } catch (Exception e2) {
                        AbstractC0025a.m53o("ActionPulseHud trigger error: ", e2.getMessage(), "ClipboardHistoryManager");
                    }
                }
            }
            return zM4337D;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m4353g(Context context) {
        boolean zM4337D;
        AbstractC3284h.m5898e(context, "context");
        synchronized (C0291g0.f1161p) {
            try {
                Object obj = C0291g0.f1161p;
                List listM4341H = m4341H(context);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listM4341H) {
                    if (((C0286f0) obj2).f1151d) {
                        arrayList.add(obj2);
                    }
                }
                Object obj3 = C0291g0.f1161p;
                zM4337D = m4337D(context, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        MainActivity mainActivity = MainActivity.f6823T;
        AbstractC0388i.m912K();
        return zM4337D;
    }

    /* JADX INFO: renamed from: i */
    public static void m4354i(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m4355j(Context context, String str) {
        boolean zBooleanValue;
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(str, "text");
        synchronized (C0291g0.f1161p) {
            C0291g0.f1165t = str;
            C0291g0.f1166u = System.currentTimeMillis() + 1000;
            C0291g0.f1167v = str;
            zBooleanValue = true;
            C0291g0.f1168w = true;
        }
        C0291g0.f1162q.execute(new RunnableC0276d0(0, context, str));
        Object systemService = context.getSystemService("clipboard");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(context.getString(R.string.clipboard_title), str));
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        Object obj = context.getSharedPreferences("FlutterSharedPreferences", 0).getAll().get("flutter.feature_config_clipboard_action_glow");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Object obj2 = sharedPreferences.getAll().get("feature_config_clipboard_action_glow");
            Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            }
        }
        if (zBooleanValue && sharedPreferences.getBoolean("service_active", false) && sharedPreferences.getBoolean("feature_clipboard", false)) {
            try {
                C0376z.f1869r.m4367v(context).m882n("CLIPBOARD_COPY", str);
            } catch (Exception e2) {
                AbstractC0025a.m53o("ActionPulseHud trigger error: ", e2.getMessage(), "ClipboardHistoryManager");
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static Typeface m4356k(String str, C0065l c0065l, int i4) {
        if (i4 == 0 && AbstractC3284h.m5894a(c0065l, C0065l.f179m) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c0065l.f185i, i4 == 1);
    }

    /* JADX INFO: renamed from: l */
    public static Typeface m4357l(String str, C0065l c0065l, int i4) {
        if (i4 == 0 && AbstractC3284h.m5894a(c0065l, C0065l.f179m) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iM5205t = AbstractC2686a.m5205t(c0065l, i4);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iM5205t) : Typeface.create(str, iM5205t);
    }

    /* JADX INFO: renamed from: m */
    public static PendingIntent m4358m(Context context, int i4, int i5, JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString("type", "action");
        String strOptString2 = jSONObject.optString("value", "");
        String strOptString3 = jSONObject.optString("extra", "");
        Intent intent = new Intent(context, (Class<?>) HomescreenWidgetProvider.class);
        intent.setAction("com.lightsourcelabs.droidlab.HOMESCREEN_WIDGET_ITEM_CLICK");
        intent.putExtra("extra_item_type", strOptString);
        intent.putExtra("extra_item_value", strOptString2);
        intent.putExtra("extra_item_extra", strOptString3);
        intent.putExtra("extra_premium_layout", str);
        intent.putExtra("extra_widget_id", i4);
        intent.setData(Uri.parse("droidlab://homescreen_widget/" + i4 + "/item/" + i5));
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (i4 * 1000) + i5, intent, 201326592);
        AbstractC3284h.m5897d(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    /* JADX INFO: renamed from: o */
    public static String m4359o(String str) {
        if (!AbstractC0444n.m1036d0(str, "v1:", false)) {
            return str;
        }
        try {
            List listM1027z0 = AbstractC0437g.m1027z0(str, new char[]{':'}, 2);
            if (listM1027z0.size() != 3) {
                return null;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, m4334A(), new GCMParameterSpec(128, Base64.decode((String) listM1027z0.get(1), 2)));
            byte[] bArrDoFinal = cipher.doFinal(Base64.decode((String) listM1027z0.get(2), 2));
            AbstractC3284h.m5897d(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, AbstractC0431a.f2122a);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m4360p(Context context, String str) {
        boolean zM4337D;
        AbstractC3284h.m5898e(context, "context");
        synchronized (C0291g0.f1161p) {
            try {
                Object obj = C0291g0.f1161p;
                List listM4341H = m4341H(context);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listM4341H) {
                    if (!((C0286f0) obj2).f1148a.equals(str)) {
                        arrayList.add(obj2);
                    }
                }
                Object obj3 = C0291g0.f1161p;
                zM4337D = m4337D(context, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        MainActivity mainActivity = MainActivity.f6823T;
        AbstractC0388i.m912K();
        return zM4337D;
    }

    /* JADX INFO: renamed from: q */
    public static String m4361q(String str) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, m4334A());
            String strEncodeToString = Base64.encodeToString(cipher.getIV(), 2);
            byte[] bytes = str.getBytes(AbstractC0431a.f2122a);
            AbstractC3284h.m5897d(bytes, "getBytes(...)");
            return "v1:" + strEncodeToString + ":" + Base64.encodeToString(cipher.doFinal(bytes), 2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static C0072s m4362r(Context context, String[] strArr, String str, C0417j c0417j) {
        String[] strArrM4343J = m4343J(context);
        int length = strArrM4343J.length;
        int i4 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i4 >= length) {
                return null;
            }
            String str2 = strArrM4343J[i4];
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                if (i5 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i5 = i6;
                }
            }
            if (zipFile != null) {
                int i7 = 0;
                while (true) {
                    int i8 = i7 + 1;
                    if (i7 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c2 = File.separatorChar;
                            sb.append(c2);
                            sb.append(str3);
                            sb.append(c2);
                            sb.append(str);
                            String string = sb.toString();
                            c0417j.m980l("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                C0072s c0072s = new C0072s(18, false);
                                c0072s.f200j = zipFile;
                                c0072s.f201k = entry;
                                return c0072s;
                            }
                        }
                        i7 = i8;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static ArrayList m4363u(Context context) {
        AbstractC3284h.m5898e(context, "context");
        List<C0286f0> listM4338E = m4338E(context);
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM4338E));
        for (C0286f0 c0286f0 : listM4338E) {
            arrayList.add(AbstractC2360w.m4614m(new C2239f("id", c0286f0.f1148a), new C2239f("text", c0286f0.f1149b), new C2239f("copiedAt", Long.valueOf(c0286f0.f1150c)), new C2239f("isPinned", Boolean.valueOf(c0286f0.f1151d))));
        }
        return arrayList;
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        return new ExecutorC1392p(Executors.newSingleThreadExecutor());
    }

    @Override // p110Z2.InterfaceC1526e
    /* JADX INFO: renamed from: h */
    public void mo110h(ByteBuffer byteBuffer, C1273g c1273g) {
        C1540s.f5331b.getClass();
        C1540s.m2793c(byteBuffer);
    }

    /* JADX INFO: renamed from: n */
    public Typeface m4364n(C0067n c0067n, C0065l c0065l, int i4) {
        switch (this.f7418i) {
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return m4356k(c0067n.f187d, c0065l, i4);
            default:
                String strConcat = c0067n.f187d;
                int i5 = c0065l.f185i / 100;
                if (i5 >= 0 && i5 < 2) {
                    strConcat = strConcat.concat("-thin");
                } else if (2 <= i5 && i5 < 4) {
                    strConcat = strConcat.concat("-light");
                } else if (i5 != 4) {
                    if (i5 == 5) {
                        strConcat = strConcat.concat("-medium");
                    } else if ((6 > i5 || i5 >= 8) && 8 <= i5 && i5 < 11) {
                        strConcat = strConcat.concat("-black");
                    }
                }
                Typeface typeface = null;
                if (strConcat.length() != 0) {
                    Typeface typefaceM4357l = m4357l(strConcat, c0065l, i4);
                    if (!AbstractC3284h.m5894a(typefaceM4357l, Typeface.create(Typeface.DEFAULT, AbstractC2686a.m5205t(c0065l, i4))) && !AbstractC3284h.m5894a(typefaceM4357l, m4357l(null, c0065l, i4))) {
                        typeface = typefaceM4357l;
                    }
                }
                return typeface == null ? m4357l(c0067n.f187d, c0065l, i4) : typeface;
        }
    }

    /* JADX INFO: renamed from: s */
    public C0203L1 m4365s(ContextWrapper contextWrapper) {
        C0203L1 c0203l1;
        AbstractC3284h.m5898e(contextWrapper, "context");
        C0203L1 c0203l2 = C0203L1.f645k;
        if (c0203l2 != null) {
            return c0203l2;
        }
        synchronized (this) {
            c0203l1 = C0203L1.f645k;
            if (c0203l1 == null) {
                Context applicationContext = contextWrapper.getApplicationContext();
                AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                c0203l1 = new C0203L1(applicationContext);
                C0203L1.f645k = c0203l1;
            }
        }
        return c0203l1;
    }

    /* JADX INFO: renamed from: t */
    public C0231S2 m4366t(Context context) {
        C0231S2 c0231s2;
        AbstractC3284h.m5898e(context, "context");
        C0231S2 c0231s3 = C0231S2.f854s;
        if (c0231s3 != null) {
            return c0231s3;
        }
        synchronized (this) {
            c0231s2 = C0231S2.f854s;
            if (c0231s2 == null) {
                Context applicationContext = context.getApplicationContext();
                AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                c0231s2 = new C0231S2(applicationContext);
                C0231S2.f854s = c0231s2;
            }
        }
        return c0231s2;
    }

    /* JADX INFO: renamed from: v */
    public C0376z m4367v(Context context) {
        C0376z c0376z;
        AbstractC3284h.m5898e(context, "context");
        C0376z c0376z2 = C0376z.f1870s;
        if (c0376z2 != null) {
            return c0376z2;
        }
        synchronized (this) {
            c0376z = C0376z.f1870s;
            if (c0376z == null) {
                Context applicationContext = context.getApplicationContext();
                AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                c0376z = new C0376z(applicationContext);
                C0376z.f1870s = c0376z;
            }
        }
        return c0376z;
    }

    /* JADX INFO: renamed from: w */
    public C0244W m4368w(Context context) {
        C0244W c0244w;
        AbstractC3284h.m5898e(context, "context");
        C0244W c0244w2 = C0244W.f926j;
        if (c0244w2 != null) {
            return c0244w2;
        }
        synchronized (this) {
            c0244w = C0244W.f926j;
            if (c0244w == null) {
                Context applicationContext = context.getApplicationContext();
                AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                c0244w = new C0244W(applicationContext);
                C0244W.f926j = c0244w;
            }
        }
        return c0244w;
    }

    /* JADX INFO: renamed from: x */
    public C0346r1 m4369x(Context context) {
        C0346r1 c0346r1;
        AbstractC3284h.m5898e(context, "context");
        C0346r1 c0346r2 = C0346r1.f1743e;
        if (c0346r2 != null) {
            return c0346r2;
        }
        synchronized (this) {
            c0346r1 = C0346r1.f1743e;
            if (c0346r1 == null) {
                Context applicationContext = context.getApplicationContext();
                AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                c0346r1 = new C0346r1(applicationContext);
                C0346r1.f1743e = c0346r1;
            }
        }
        return c0346r1;
    }

    /* JADX INFO: renamed from: y */
    public C0339p3 m4370y(ContextWrapper contextWrapper) {
        C0339p3 c0339p3;
        AbstractC3284h.m5898e(contextWrapper, "context");
        C0339p3 c0339p4 = C0339p3.f1593e0;
        if (c0339p4 != null) {
            return c0339p4;
        }
        synchronized (this) {
            c0339p3 = C0339p3.f1593e0;
            if (c0339p3 == null) {
                Context applicationContext = contextWrapper.getApplicationContext();
                AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                c0339p3 = new C0339p3(applicationContext);
                C0339p3.f1593e0 = c0339p3;
            }
        }
        return c0339p3;
    }

    /* JADX INFO: renamed from: z */
    public C0646o m4371z(Context context) {
        C0646o c0646o;
        AbstractC3284h.m5898e(context, "context");
        C0646o c0646o2 = C0646o.f2689n;
        if (c0646o2 != null) {
            return c0646o2;
        }
        synchronized (this) {
            c0646o = C0646o.f2689n;
            if (c0646o == null) {
                Context applicationContext = context.getApplicationContext();
                AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                c0646o = new C0646o(applicationContext);
                C0646o.f2689n = c0646o;
            }
        }
        return c0646o;
    }

    public C2148g(C1268b c1268b) {
        this.f7418i = 24;
    }

    public C2148g() {
        this.f7418i = 2;
        new C0030b();
    }
}
