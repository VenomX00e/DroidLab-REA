package p047J2;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0136w;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p080R0.AbstractC1312d;
import p152i3.C2239f;
import p156j3.C2359v;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0932m implements SensorEventListener {

    /* JADX INFO: renamed from: w */
    public static volatile C0932m f3607w;

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f3608i;

    /* JADX INFO: renamed from: j */
    public final AudioManager f3609j;

    /* JADX INFO: renamed from: k */
    public final TelephonyManager f3610k;

    /* JADX INFO: renamed from: l */
    public float f3611l;

    /* JADX INFO: renamed from: m */
    public boolean f3612m;

    /* JADX INFO: renamed from: n */
    public boolean f3613n;

    /* JADX INFO: renamed from: o */
    public final Handler f3614o;

    /* JADX INFO: renamed from: p */
    public boolean f3615p;

    /* JADX INFO: renamed from: q */
    public RunnableC0095V f3616q;

    /* JADX INFO: renamed from: r */
    public C0929j f3617r;

    /* JADX INFO: renamed from: s */
    public C0931l f3618s;

    /* JADX INFO: renamed from: t */
    public C0928i f3619t;

    /* JADX INFO: renamed from: u */
    public C0930k f3620u;

    /* JADX INFO: renamed from: v */
    public final RunnableC0136w f3621v;

    public C0932m(GestureDetectionService gestureDetectionService) {
        this.f3608i = gestureDetectionService;
        Object systemService = gestureDetectionService.getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f3609j = (AudioManager) systemService;
        Object systemService2 = gestureDetectionService.getSystemService("phone");
        this.f3610k = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
        this.f3611l = -1.0f;
        this.f3614o = new Handler(Looper.getMainLooper());
        this.f3621v = new RunnableC0136w(4, this);
    }

    /* JADX INFO: renamed from: b */
    public static AccessibilityNodeInfo m1744b(AccessibilityNodeInfo accessibilityNodeInfo) {
        String lowerCase;
        String string;
        String string2;
        try {
            CharSequence text = accessibilityNodeInfo.getText();
            String lowerCase2 = "";
            if (text == null || (string2 = text.toString()) == null) {
                lowerCase = "";
            } else {
                lowerCase = string2.toLowerCase(Locale.ROOT);
                AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            }
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if (contentDescription != null && (string = contentDescription.toString()) != null) {
                lowerCase2 = string.toLowerCase(Locale.ROOT);
                AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
            }
            if (AbstractC0437g.m1009h0(lowerCase, "speaker", false) || AbstractC0437g.m1009h0(lowerCase2, "speaker", false) || AbstractC0437g.m1009h0(lowerCase, "loudspeaker", false) || AbstractC0437g.m1009h0(lowerCase2, "loudspeaker", false) || AbstractC0437g.m1009h0(lowerCase, "hands-free", false) || AbstractC0437g.m1009h0(lowerCase2, "hands-free", false) || AbstractC0437g.m1009h0(lowerCase, "handsfree", false) || AbstractC0437g.m1009h0(lowerCase2, "handsfree", false) || AbstractC0437g.m1009h0(lowerCase, "audio output", false) || AbstractC0437g.m1009h0(lowerCase2, "audio output", false) || AbstractC0437g.m1009h0(lowerCase, "sound output", false) || AbstractC0437g.m1009h0(lowerCase2, "sound output", false)) {
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                while (accessibilityNodeInfoObtain != null) {
                    if (accessibilityNodeInfoObtain.isClickable()) {
                        return accessibilityNodeInfoObtain;
                    }
                    AccessibilityNodeInfo parent = accessibilityNodeInfoObtain.getParent();
                    accessibilityNodeInfoObtain.recycle();
                    accessibilityNodeInfoObtain = parent;
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
                if (child != null) {
                    AccessibilityNodeInfo accessibilityNodeInfoM1744b = m1744b(child);
                    if (accessibilityNodeInfoM1744b != null) {
                        child.recycle();
                        return accessibilityNodeInfoM1744b;
                    }
                    child.recycle();
                }
            }
            return null;
        } catch (Exception e2) {
            AbstractC0025a.m60v("Error traversing node tree: ", e2.getMessage(), "DroidLab.SmartEar");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1745a() {
        boolean zM1747d = m1747d();
        boolean z4 = this.f3612m;
        Handler handler = this.f3614o;
        if (z4 || !zM1747d) {
            if (!z4 || zM1747d) {
                return;
            }
            this.f3612m = false;
            Log.d("DroidLab.SmartEar", "Call ended detected. Stopping proximity monitoring and releasing all audio routing immediately.");
            this.f3615p = false;
            RunnableC0095V runnableC0095V = this.f3616q;
            if (runnableC0095V != null) {
                handler.removeCallbacks(runnableC0095V);
            }
            this.f3616q = null;
            m1749f();
            return;
        }
        this.f3612m = true;
        Log.d("DroidLab.SmartEar", "Call started detected. Initiating Smart Ear proximity detection.");
        SharedPreferences sharedPreferences = this.f3608i.getSharedPreferences("droidlab_prefs", 0);
        if (!sharedPreferences.getBoolean("feature_config_smart_ear_trigger_at_start", false) || m1746c()) {
            this.f3615p = false;
            return;
        }
        this.f3615p = true;
        RunnableC0095V runnableC0095V2 = new RunnableC0095V(this, 23, sharedPreferences);
        this.f3616q = runnableC0095V2;
        handler.postDelayed(runnableC0095V2, 2000L);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020f A[Catch: Exception -> 0x0196, TryCatch #3 {Exception -> 0x0196, blocks: (B:50:0x0161, B:52:0x0170, B:54:0x017c, B:56:0x0182, B:58:0x018c, B:62:0x019a, B:64:0x01a0, B:66:0x01a6, B:68:0x01b0, B:91:0x01e2, B:94:0x01ec, B:96:0x01f2, B:98:0x01f8, B:101:0x020f, B:103:0x0215, B:105:0x021d, B:108:0x0225, B:110:0x022b, B:112:0x0231, B:115:0x0248), top: B:189:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x022b A[Catch: Exception -> 0x0196, TryCatch #3 {Exception -> 0x0196, blocks: (B:50:0x0161, B:52:0x0170, B:54:0x017c, B:56:0x0182, B:58:0x018c, B:62:0x019a, B:64:0x01a0, B:66:0x01a6, B:68:0x01b0, B:91:0x01e2, B:94:0x01ec, B:96:0x01f2, B:98:0x01f8, B:101:0x020f, B:103:0x0215, B:105:0x021d, B:108:0x0225, B:110:0x022b, B:112:0x0231, B:115:0x0248), top: B:189:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0231 A[Catch: Exception -> 0x0196, TryCatch #3 {Exception -> 0x0196, blocks: (B:50:0x0161, B:52:0x0170, B:54:0x017c, B:56:0x0182, B:58:0x018c, B:62:0x019a, B:64:0x01a0, B:66:0x01a6, B:68:0x01b0, B:91:0x01e2, B:94:0x01ec, B:96:0x01f2, B:98:0x01f8, B:101:0x020f, B:103:0x0215, B:105:0x021d, B:108:0x0225, B:110:0x022b, B:112:0x0231, B:115:0x0248), top: B:189:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0248 A[Catch: Exception -> 0x0196, TRY_LEAVE, TryCatch #3 {Exception -> 0x0196, blocks: (B:50:0x0161, B:52:0x0170, B:54:0x017c, B:56:0x0182, B:58:0x018c, B:62:0x019a, B:64:0x01a0, B:66:0x01a6, B:68:0x01b0, B:91:0x01e2, B:94:0x01ec, B:96:0x01f2, B:98:0x01f8, B:101:0x020f, B:103:0x0215, B:105:0x021d, B:108:0x0225, B:110:0x022b, B:112:0x0231, B:115:0x0248), top: B:189:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0266 A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0272 A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x027c A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x027f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0282 A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x028d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0290 A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x029a A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02a6 A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c1 A[Catch: Exception -> 0x026f, SecurityException -> 0x02d5, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02dc A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02e2 A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02e8 A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x02ee A[Catch: Exception -> 0x026f, TRY_LEAVE, TryCatch #0 {Exception -> 0x026f, blocks: (B:120:0x0260, B:122:0x0266, B:127:0x0272, B:129:0x027c, B:132:0x0282, B:134:0x0288, B:137:0x0290, B:138:0x0294, B:140:0x029a, B:142:0x02a6, B:144:0x02b0, B:147:0x02bb, B:149:0x02c1, B:151:0x02cb, B:154:0x02d6, B:156:0x02dc, B:158:0x02e2, B:160:0x02e8, B:162:0x02ee), top: B:183:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0319 A[Catch: Exception -> 0x0325, TryCatch #4 {Exception -> 0x0325, blocks: (B:168:0x030d, B:170:0x0319, B:172:0x031d), top: B:191:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:171:0x031c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0170 A[Catch: Exception -> 0x0196, TryCatch #3 {Exception -> 0x0196, blocks: (B:50:0x0161, B:52:0x0170, B:54:0x017c, B:56:0x0182, B:58:0x018c, B:62:0x019a, B:64:0x01a0, B:66:0x01a6, B:68:0x01b0, B:91:0x01e2, B:94:0x01ec, B:96:0x01f2, B:98:0x01f8, B:101:0x020f, B:103:0x0215, B:105:0x021d, B:108:0x0225, B:110:0x022b, B:112:0x0231, B:115:0x0248), top: B:189:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x017c A[Catch: Exception -> 0x0196, TryCatch #3 {Exception -> 0x0196, blocks: (B:50:0x0161, B:52:0x0170, B:54:0x017c, B:56:0x0182, B:58:0x018c, B:62:0x019a, B:64:0x01a0, B:66:0x01a6, B:68:0x01b0, B:91:0x01e2, B:94:0x01ec, B:96:0x01f2, B:98:0x01f8, B:101:0x020f, B:103:0x0215, B:105:0x021d, B:108:0x0225, B:110:0x022b, B:112:0x0231, B:115:0x0248), top: B:189:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a0 A[Catch: Exception -> 0x0196, TryCatch #3 {Exception -> 0x0196, blocks: (B:50:0x0161, B:52:0x0170, B:54:0x017c, B:56:0x0182, B:58:0x018c, B:62:0x019a, B:64:0x01a0, B:66:0x01a6, B:68:0x01b0, B:91:0x01e2, B:94:0x01ec, B:96:0x01f2, B:98:0x01f8, B:101:0x020f, B:103:0x0215, B:105:0x021d, B:108:0x0225, B:110:0x022b, B:112:0x0231, B:115:0x0248), top: B:189:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x01be  */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x0231, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:162:0x02ee, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [int] */
    /* JADX INFO: renamed from: c */
    public final boolean m1746c() {
        boolean z4;
        C2239f c2239f;
        Set set;
        Set set2;
        Object systemService;
        BluetoothManager bluetoothManager;
        Set<BluetoothDevice> bondedDevices;
        String address;
        String lowerCase;
        String lowerCase2;
        boolean zM5894a;
        Object objInvoke;
        Boolean bool;
        String name;
        String string;
        String string2;
        BluetoothAdapter adapter;
        AudioDeviceInfo[] devices;
        int length;
        ?? r11;
        int type;
        CharSequence productName;
        String lowerCase3;
        String lowerCase4;
        String address2;
        String string3;
        String string4;
        String string5;
        GestureDetectionService gestureDetectionService = this.f3608i;
        boolean z5 = false;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0);
        String string6 = sharedPreferences.getString("feature_config_smart_ear_blacklisted_devices", null);
        if (string6 == null && (string6 = sharedPreferences2.getString("flutter.feature_config_smart_ear_blacklisted_devices", null)) == null) {
            string6 = "";
        }
        if (AbstractC0437g.m1019r0(string6) || string6.equals("[]")) {
            z4 = false;
            C2359v c2359v = C2359v.f8138i;
            c2239f = new C2239f(c2359v, c2359v);
        } else {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            String string7 = AbstractC0437g.m1008E0(string6).toString();
            if (AbstractC0444n.m1036d0(string7, "[", false)) {
                try {
                    JSONArray jSONArray = new JSONArray(string7);
                    int length2 = jSONArray.length();
                    int i4 = 0;
                    while (i4 < length2) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("id", "");
                            AbstractC3284h.m5897d(strOptString, "optString(...)");
                            String string8 = AbstractC0437g.m1008E0(strOptString).toString();
                            z4 = z5;
                            try {
                                String strOptString2 = jSONObjectOptJSONObject.optString("name", "");
                                AbstractC3284h.m5897d(strOptString2, "optString(...)");
                                String string9 = AbstractC0437g.m1008E0(strOptString2).toString();
                                if (string8.length() > 0) {
                                    String lowerCase5 = string8.toLowerCase(Locale.ROOT);
                                    AbstractC3284h.m5897d(lowerCase5, "toLowerCase(...)");
                                    hashSet.add(lowerCase5);
                                }
                                if (string9.length() > 0) {
                                    String lowerCase6 = string9.toLowerCase(Locale.ROOT);
                                    AbstractC3284h.m5897d(lowerCase6, "toLowerCase(...)");
                                    hashSet2.add(lowerCase6);
                                }
                            } catch (Exception e2) {
                                e = e2;
                                AbstractC0025a.m53o("Error parsing smart_ear_blacklisted_devices JSON: ", e.getMessage(), "DroidLab.SmartEar");
                                c2239f = new C2239f(hashSet, hashSet2);
                                set = (Set) c2239f.f7683i;
                                set2 = (Set) c2239f.f7684j;
                                if (set.isEmpty()) {
                                    try {
                                        devices = this.f3609j.getDevices(2);
                                        AbstractC3284h.m5895b(devices);
                                        length = devices.length;
                                        for (r11 = z4; r11 < length; r11++) {
                                            AudioDeviceInfo audioDeviceInfo = devices[r11];
                                            type = audioDeviceInfo.getType();
                                            productName = audioDeviceInfo.getProductName();
                                            if (productName != null) {
                                                lowerCase3 = "";
                                            } else {
                                                lowerCase3 = "";
                                            }
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                lowerCase4 = "";
                                            } else {
                                                lowerCase4 = "";
                                            }
                                            if (type != 3) {
                                                if (set.contains("wired_headset")) {
                                                    return true;
                                                }
                                            } else if (set.contains("wired_headset")) {
                                                return true;
                                            }
                                        }
                                    } catch (Exception e4) {
                                        AbstractC0025a.m53o("Error checking AudioManager outputs for blacklist: ", e4.getMessage(), "DroidLab.SmartEar");
                                    }
                                    try {
                                        if (Build.VERSION.SDK_INT >= 31) {
                                            systemService = gestureDetectionService.getSystemService("bluetooth");
                                            if (systemService instanceof BluetoothManager) {
                                                bluetoothManager = (BluetoothManager) systemService;
                                            } else {
                                                bluetoothManager = null;
                                            }
                                            if (bluetoothManager != null) {
                                                bondedDevices = null;
                                            } else {
                                                bondedDevices = null;
                                            }
                                            if (bondedDevices != null) {
                                                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                                                    address = bluetoothDevice.getAddress();
                                                    if (address != null) {
                                                        lowerCase = "";
                                                    } else {
                                                        lowerCase = "";
                                                    }
                                                    try {
                                                        name = bluetoothDevice.getName();
                                                        if (name != null) {
                                                            lowerCase2 = "";
                                                        } else {
                                                            lowerCase2 = "";
                                                        }
                                                    } catch (SecurityException unused) {
                                                    }
                                                    if (lowerCase.length() <= 0) {
                                                        if (lowerCase2.length() > 0) {
                                                            if (!set2.contains(lowerCase2)) {
                                                                if (set.contains("name:" + lowerCase2)) {
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                                                                    if (objInvoke instanceof Boolean) {
                                                                        bool = (Boolean) objInvoke;
                                                                    } else {
                                                                        bool = null;
                                                                    }
                                                                    zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                                                } catch (Exception unused2) {
                                                                    zM5894a = z4;
                                                                }
                                                            } catch (Exception unused3) {
                                                            }
                                                            if (zM5894a) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (lowerCase2.length() > 0) {
                                                        if (!set2.contains(lowerCase2)) {
                                                            if (set.contains("name:" + lowerCase2)) {
                                                            }
                                                        }
                                                        objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                                                        if (objInvoke instanceof Boolean) {
                                                            bool = (Boolean) objInvoke;
                                                        } else {
                                                            bool = null;
                                                        }
                                                        zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                                        if (zM5894a) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            systemService = gestureDetectionService.getSystemService("bluetooth");
                                            if (systemService instanceof BluetoothManager) {
                                                bluetoothManager = (BluetoothManager) systemService;
                                            } else {
                                                bluetoothManager = null;
                                            }
                                            if (bluetoothManager != null) {
                                                bondedDevices = null;
                                            } else {
                                                bondedDevices = null;
                                            }
                                            if (bondedDevices != null) {
                                                while (r0.hasNext()) {
                                                    address = bluetoothDevice.getAddress();
                                                    if (address != null) {
                                                        lowerCase = "";
                                                    } else {
                                                        lowerCase = "";
                                                    }
                                                    name = bluetoothDevice.getName();
                                                    if (name != null) {
                                                        lowerCase2 = "";
                                                    } else {
                                                        lowerCase2 = "";
                                                    }
                                                    if (lowerCase.length() <= 0) {
                                                        if (lowerCase2.length() > 0) {
                                                            if (!set2.contains(lowerCase2)) {
                                                                if (set.contains("name:" + lowerCase2)) {
                                                                }
                                                            }
                                                            objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                                                            if (objInvoke instanceof Boolean) {
                                                                bool = (Boolean) objInvoke;
                                                            } else {
                                                                bool = null;
                                                            }
                                                            zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                                            if (zM5894a) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (lowerCase2.length() > 0) {
                                                        if (!set2.contains(lowerCase2)) {
                                                            if (set.contains("name:" + lowerCase2)) {
                                                            }
                                                        }
                                                        objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                                                        if (objInvoke instanceof Boolean) {
                                                            bool = (Boolean) objInvoke;
                                                        } else {
                                                            bool = null;
                                                        }
                                                        zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                                        if (zM5894a) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception e5) {
                                        AbstractC0025a.m53o("Error checking bonded Bluetooth devices for blacklist: ", e5.getMessage(), "DroidLab.SmartEar");
                                    }
                                } else {
                                    devices = this.f3609j.getDevices(2);
                                    AbstractC3284h.m5895b(devices);
                                    length = devices.length;
                                    while (r11 < length) {
                                        AudioDeviceInfo audioDeviceInfo2 = devices[r11];
                                        type = audioDeviceInfo2.getType();
                                        productName = audioDeviceInfo2.getProductName();
                                        if (productName != null) {
                                            lowerCase3 = "";
                                        } else {
                                            lowerCase3 = "";
                                        }
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            lowerCase4 = "";
                                        } else {
                                            lowerCase4 = "";
                                        }
                                        if (type != 3) {
                                            if (set.contains("wired_headset")) {
                                                return true;
                                            }
                                        } else if (set.contains("wired_headset")) {
                                            return true;
                                        }
                                    }
                                    if (Build.VERSION.SDK_INT >= 31) {
                                        systemService = gestureDetectionService.getSystemService("bluetooth");
                                        if (systemService instanceof BluetoothManager) {
                                            bluetoothManager = (BluetoothManager) systemService;
                                        } else {
                                            bluetoothManager = null;
                                        }
                                        if (bluetoothManager != null) {
                                            bondedDevices = null;
                                        } else {
                                            bondedDevices = null;
                                        }
                                        if (bondedDevices != null) {
                                            while (r0.hasNext()) {
                                                address = bluetoothDevice.getAddress();
                                                if (address != null) {
                                                    lowerCase = "";
                                                } else {
                                                    lowerCase = "";
                                                }
                                                name = bluetoothDevice.getName();
                                                if (name != null) {
                                                    lowerCase2 = "";
                                                } else {
                                                    lowerCase2 = "";
                                                }
                                                if (lowerCase.length() <= 0) {
                                                    if (lowerCase2.length() > 0) {
                                                        if (!set2.contains(lowerCase2)) {
                                                            if (set.contains("name:" + lowerCase2)) {
                                                            }
                                                        }
                                                        objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                                                        if (objInvoke instanceof Boolean) {
                                                            bool = (Boolean) objInvoke;
                                                        } else {
                                                            bool = null;
                                                        }
                                                        zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                                        if (zM5894a) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (lowerCase2.length() > 0) {
                                                    if (!set2.contains(lowerCase2)) {
                                                        if (set.contains("name:" + lowerCase2)) {
                                                        }
                                                    }
                                                    objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                                                    if (objInvoke instanceof Boolean) {
                                                        bool = (Boolean) objInvoke;
                                                    } else {
                                                        bool = null;
                                                    }
                                                    zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                                    if (zM5894a) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        systemService = gestureDetectionService.getSystemService("bluetooth");
                                        if (systemService instanceof BluetoothManager) {
                                            bluetoothManager = (BluetoothManager) systemService;
                                        } else {
                                            bluetoothManager = null;
                                        }
                                        if (bluetoothManager != null) {
                                            bondedDevices = null;
                                        } else {
                                            bondedDevices = null;
                                        }
                                        if (bondedDevices != null) {
                                            while (r0.hasNext()) {
                                                address = bluetoothDevice.getAddress();
                                                if (address != null) {
                                                    lowerCase = "";
                                                } else {
                                                    lowerCase = "";
                                                }
                                                name = bluetoothDevice.getName();
                                                if (name != null) {
                                                    lowerCase2 = "";
                                                } else {
                                                    lowerCase2 = "";
                                                }
                                                if (lowerCase.length() <= 0) {
                                                    if (lowerCase2.length() > 0) {
                                                        if (!set2.contains(lowerCase2)) {
                                                            if (set.contains("name:" + lowerCase2)) {
                                                            }
                                                        }
                                                        objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                                                        if (objInvoke instanceof Boolean) {
                                                            bool = (Boolean) objInvoke;
                                                        } else {
                                                            bool = null;
                                                        }
                                                        zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                                        if (zM5894a) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (lowerCase2.length() > 0) {
                                                    if (!set2.contains(lowerCase2)) {
                                                        if (set.contains("name:" + lowerCase2)) {
                                                        }
                                                    }
                                                    objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                                                    if (objInvoke instanceof Boolean) {
                                                        bool = (Boolean) objInvoke;
                                                    } else {
                                                        bool = null;
                                                    }
                                                    zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                                                    if (zM5894a) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return z4;
                            }
                        } else {
                            z4 = z5;
                            String strOptString3 = jSONArray.optString(i4, "");
                            AbstractC3284h.m5897d(strOptString3, "optString(...)");
                            String string10 = AbstractC0437g.m1008E0(strOptString3).toString();
                            if (string10.length() > 0) {
                                Locale locale = Locale.ROOT;
                                String lowerCase7 = string10.toLowerCase(locale);
                                AbstractC3284h.m5897d(lowerCase7, "toLowerCase(...)");
                                hashSet.add(lowerCase7);
                                String lowerCase8 = string10.toLowerCase(locale);
                                AbstractC3284h.m5897d(lowerCase8, "toLowerCase(...)");
                                hashSet2.add(lowerCase8);
                            }
                        }
                        i4++;
                        z5 = z4;
                    }
                    z4 = z5;
                } catch (Exception e6) {
                    e = e6;
                    z4 = z5;
                }
            } else {
                z4 = false;
                Iterator it = AbstractC0437g.m1026y0(string7, new String[]{","}, 6).iterator();
                while (it.hasNext()) {
                    String string11 = AbstractC0437g.m1008E0((String) it.next()).toString();
                    if (string11.length() > 0) {
                        Locale locale2 = Locale.ROOT;
                        String lowerCase9 = string11.toLowerCase(locale2);
                        AbstractC3284h.m5897d(lowerCase9, "toLowerCase(...)");
                        hashSet.add(lowerCase9);
                        String lowerCase10 = string11.toLowerCase(locale2);
                        AbstractC3284h.m5897d(lowerCase10, "toLowerCase(...)");
                        hashSet2.add(lowerCase10);
                    }
                }
            }
            c2239f = new C2239f(hashSet, hashSet2);
        }
        set = (Set) c2239f.f7683i;
        set2 = (Set) c2239f.f7684j;
        if (set.isEmpty() || !set2.isEmpty()) {
            devices = this.f3609j.getDevices(2);
            AbstractC3284h.m5895b(devices);
            length = devices.length;
            while (r11 < length) {
                AudioDeviceInfo audioDeviceInfo3 = devices[r11];
                type = audioDeviceInfo3.getType();
                productName = audioDeviceInfo3.getProductName();
                if (productName != null || (string4 = productName.toString()) == null || (string5 = AbstractC0437g.m1008E0(string4).toString()) == null) {
                    lowerCase3 = "";
                } else {
                    lowerCase3 = string5.toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
                }
                if (Build.VERSION.SDK_INT >= 28 || (address2 = audioDeviceInfo3.getAddress()) == null || (string3 = AbstractC0437g.m1008E0(address2).toString()) == null) {
                    lowerCase4 = "";
                } else {
                    lowerCase4 = string3.toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase4, "toLowerCase(...)");
                }
                if (type != 3 || type == 4) {
                    if (set.contains("wired_headset")) {
                        return true;
                    }
                } else if (type == 7 || type == 8) {
                    if (lowerCase4.length() <= 0 && !lowerCase4.equals("00:00:00:00:00:00") && set.contains(lowerCase4)) {
                        return true;
                    }
                    if (lowerCase3.length() <= 0) {
                        continue;
                    } else {
                        if (!set2.contains(lowerCase3)) {
                            return true;
                        }
                        if (set.contains("name:" + lowerCase3)) {
                            return true;
                        }
                    }
                } else if (type == 11 || type == 12 || type == 22) {
                    if (set.contains("usb_audio")) {
                        return true;
                    }
                    if (lowerCase3.length() <= 0) {
                        continue;
                    } else {
                        if (set2.contains(lowerCase3)) {
                            return true;
                        }
                        if (set.contains("name:" + lowerCase3)) {
                            return true;
                        }
                    }
                } else if (type == 23 || type == 26 || type == 27) {
                    if (lowerCase4.length() <= 0) {
                    }
                    if (lowerCase3.length() <= 0) {
                        continue;
                    } else {
                        if (!set2.contains(lowerCase3)) {
                            return true;
                        }
                        if (set.contains("name:" + lowerCase3)) {
                            return true;
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 31 || AbstractC2686a.m5197l(gestureDetectionService, "android.permission.BLUETOOTH_CONNECT") == 0) {
                systemService = gestureDetectionService.getSystemService("bluetooth");
                if (systemService instanceof BluetoothManager) {
                    bluetoothManager = (BluetoothManager) systemService;
                } else {
                    bluetoothManager = null;
                }
                if (bluetoothManager != null || (adapter = bluetoothManager.getAdapter()) == null) {
                    bondedDevices = null;
                } else {
                    bondedDevices = adapter.getBondedDevices();
                }
                if (bondedDevices != null) {
                    while (r0.hasNext()) {
                        address = bluetoothDevice.getAddress();
                        if (address != null || (string2 = AbstractC0437g.m1008E0(address).toString()) == null) {
                            lowerCase = "";
                        } else {
                            lowerCase = string2.toLowerCase(Locale.ROOT);
                            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                        }
                        name = bluetoothDevice.getName();
                        if (name != null || (string = AbstractC0437g.m1008E0(name).toString()) == null) {
                            lowerCase2 = "";
                        } else {
                            lowerCase2 = string.toLowerCase(Locale.ROOT);
                            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                        }
                        if (lowerCase.length() <= 0 && set.contains(lowerCase)) {
                            objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                            if (objInvoke instanceof Boolean) {
                                bool = (Boolean) objInvoke;
                            } else {
                                bool = null;
                            }
                            zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                            if (zM5894a) {
                                return true;
                            }
                        } else if (lowerCase2.length() > 0) {
                            if (!set2.contains(lowerCase2)) {
                                if (set.contains("name:" + lowerCase2)) {
                                }
                            }
                            objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                            if (objInvoke instanceof Boolean) {
                                bool = (Boolean) objInvoke;
                            } else {
                                bool = null;
                            }
                            zM5894a = AbstractC3284h.m5894a(bool, Boolean.TRUE);
                            if (zM5894a) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return z4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[Catch: Exception -> 0x0038, TryCatch #2 {Exception -> 0x0038, blocks: (B:11:0x001b, B:13:0x0021, B:15:0x002b, B:18:0x0031), top: B:41:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:15:0x002b A[Catch: Exception -> 0x0038, TryCatch #2 {Exception -> 0x0038, blocks: (B:11:0x001b, B:13:0x0021, B:15:0x002b, B:18:0x0031), top: B:41:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[Catch: Exception -> 0x005d, TryCatch #0 {Exception -> 0x005d, blocks: (B:27:0x0047, B:29:0x004d, B:31:0x0053, B:32:0x005a), top: B:38:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0053 A[Catch: Exception -> 0x005d, TryCatch #0 {Exception -> 0x005d, blocks: (B:27:0x0047, B:29:0x004d, B:31:0x0053, B:32:0x005a), top: B:38:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x005a A[Catch: Exception -> 0x005d, TRY_LEAVE, TryCatch #0 {Exception -> 0x005d, blocks: (B:27:0x0047, B:29:0x004d, B:31:0x0053, B:32:0x005a), top: B:38:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final boolean m1747d() {
        int mode;
        TapAccessibilityService tapAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfoM2366L;
        AccessibilityNodeInfo accessibilityNodeInfoM1744b;
        Object systemService;
        TelecomManager telecomManager;
        GestureDetectionService gestureDetectionService = this.f3608i;
        if (AbstractC2686a.m5197l(gestureDetectionService, "android.permission.READ_PHONE_STATE") == 0) {
            try {
                TelephonyManager telephonyManager = this.f3610k;
                int callState = telephonyManager != null ? telephonyManager.getCallState() : 0;
                if (callState != 1 && callState != 2) {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            systemService = gestureDetectionService.getSystemService("telecom");
                            if (systemService instanceof TelecomManager) {
                                telecomManager = (TelecomManager) systemService;
                            } else {
                                telecomManager = null;
                            }
                            if (telecomManager != null || !telecomManager.isInCall()) {
                                mode = this.f3609j.getMode();
                                if (mode != 2 && mode != 3) {
                                    tapAccessibilityService = TapAccessibilityService.f6868F;
                                    if (tapAccessibilityService != null) {
                                        try {
                                            accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
                                            if (accessibilityNodeInfoM2366L != null) {
                                                accessibilityNodeInfoM1744b = m1744b(accessibilityNodeInfoM2366L);
                                                if (accessibilityNodeInfoM1744b != null) {
                                                    accessibilityNodeInfoM1744b.recycle();
                                                    accessibilityNodeInfoM2366L.recycle();
                                                } else {
                                                    accessibilityNodeInfoM2366L.recycle();
                                                }
                                            }
                                        } catch (Exception unused) {
                                        }
                                    }
                                    return false;
                                }
                            }
                        } else {
                            mode = this.f3609j.getMode();
                            if (mode != 2) {
                                tapAccessibilityService = TapAccessibilityService.f6868F;
                                if (tapAccessibilityService != null) {
                                    accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
                                    if (accessibilityNodeInfoM2366L != null) {
                                        accessibilityNodeInfoM1744b = m1744b(accessibilityNodeInfoM2366L);
                                        if (accessibilityNodeInfoM1744b != null) {
                                            accessibilityNodeInfoM1744b.recycle();
                                            accessibilityNodeInfoM2366L.recycle();
                                        } else {
                                            accessibilityNodeInfoM2366L.recycle();
                                        }
                                    }
                                }
                                return false;
                            }
                        }
                    } catch (Exception unused2) {
                    }
                }
            } catch (Exception unused3) {
            }
        } else if (Build.VERSION.SDK_INT >= 29) {
            systemService = gestureDetectionService.getSystemService("telecom");
            if (systemService instanceof TelecomManager) {
                telecomManager = (TelecomManager) systemService;
            } else {
                telecomManager = null;
            }
            if (telecomManager != null) {
                mode = this.f3609j.getMode();
                if (mode != 2) {
                    tapAccessibilityService = TapAccessibilityService.f6868F;
                    if (tapAccessibilityService != null) {
                        accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
                        if (accessibilityNodeInfoM2366L != null) {
                            accessibilityNodeInfoM1744b = m1744b(accessibilityNodeInfoM2366L);
                            if (accessibilityNodeInfoM1744b != null) {
                                accessibilityNodeInfoM1744b.recycle();
                                accessibilityNodeInfoM2366L.recycle();
                            } else {
                                accessibilityNodeInfoM2366L.recycle();
                            }
                        }
                    }
                    return false;
                }
            } else {
                mode = this.f3609j.getMode();
                if (mode != 2) {
                    tapAccessibilityService = TapAccessibilityService.f6868F;
                    if (tapAccessibilityService != null) {
                        accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
                        if (accessibilityNodeInfoM2366L != null) {
                            accessibilityNodeInfoM1744b = m1744b(accessibilityNodeInfoM2366L);
                            if (accessibilityNodeInfoM1744b != null) {
                                accessibilityNodeInfoM1744b.recycle();
                                accessibilityNodeInfoM2366L.recycle();
                            } else {
                                accessibilityNodeInfoM2366L.recycle();
                            }
                        }
                    }
                    return false;
                }
            }
        } else {
            mode = this.f3609j.getMode();
            if (mode != 2) {
                tapAccessibilityService = TapAccessibilityService.f6868F;
                if (tapAccessibilityService != null) {
                    accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService);
                    if (accessibilityNodeInfoM2366L != null) {
                        accessibilityNodeInfoM1744b = m1744b(accessibilityNodeInfoM2366L);
                        if (accessibilityNodeInfoM1744b != null) {
                            accessibilityNodeInfoM1744b.recycle();
                            accessibilityNodeInfoM2366L.recycle();
                        } else {
                            accessibilityNodeInfoM2366L.recycle();
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1748e(AccessibilityNodeInfo accessibilityNodeInfo) {
        String lowerCase;
        String string;
        String string2;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String lowerCase2 = "";
        if (contentDescription == null || (string2 = contentDescription.toString()) == null) {
            lowerCase = "";
        } else {
            lowerCase = string2.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text != null && (string = text.toString()) != null) {
            lowerCase2 = string.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
        }
        return accessibilityNodeInfo.isSelected() || accessibilityNodeInfo.isChecked() || ((AbstractC0437g.m1009h0(lowerCase, "on", false) || AbstractC0437g.m1009h0(lowerCase2, "on", false)) && !AbstractC0437g.m1009h0(lowerCase, "off", false) && !AbstractC0437g.m1009h0(lowerCase2, "off", false)) || this.f3609j.isSpeakerphoneOn();
    }

    /* JADX INFO: renamed from: f */
    public final void m1749f() {
        Handler handler = this.f3614o;
        Log.d("DroidLab.SmartEar", "Releasing audio routing cleanly");
        try {
            int i4 = Build.VERSION.SDK_INT;
            AudioManager audioManager = this.f3609j;
            if (i4 >= 31) {
                audioManager.clearCommunicationDevice();
            }
            audioManager.setSpeakerphoneOn(false);
            if (this.f3613n && audioManager.getMode() == 3) {
                audioManager.setMode(0);
            }
            Log.d("DroidLab.SmartEar", "Audio routing cleanly released");
        } catch (Exception e2) {
            Log.e("DroidLab.SmartEar", "Failed to release audio routing: " + e2.getMessage());
        } finally {
            this.f3613n = false;
            this.f3611l = -1.0f;
            this.f3615p = false;
            RunnableC0095V runnableC0095V = this.f3616q;
            if (runnableC0095V != null) {
                handler.removeCallbacks(runnableC0095V);
            }
            this.f3616q = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1750g(boolean z4) {
        boolean zPerformAction;
        Object next;
        AccessibilityNodeInfo accessibilityNodeInfoM2366L;
        if (!m1747d()) {
            Log.w("DroidLab.SmartEar", "setSpeakerphone(" + z4 + ") rejected: Device is not in an active call. Releasing routing.");
            m1749f();
            return;
        }
        if (m1746c()) {
            Log.d("DroidLab.SmartEar", "setSpeakerphone(" + z4 + ") skipped: blacklisted audio device is connected.");
            if (this.f3613n) {
                m1749f();
                return;
            }
            return;
        }
        try {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            if (tapAccessibilityService == null || (accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService)) == null) {
                zPerformAction = false;
            } else {
                AccessibilityNodeInfo accessibilityNodeInfoM1744b = m1744b(accessibilityNodeInfoM2366L);
                if (accessibilityNodeInfoM1744b != null) {
                    boolean zM1748e = m1748e(accessibilityNodeInfoM1744b);
                    Log.d("DroidLab.SmartEar", "Found speaker button. Selected=" + accessibilityNodeInfoM1744b.isSelected() + ", Checked=" + accessibilityNodeInfoM1744b.isChecked() + ", Evaluated state: " + zM1748e + ", Target: " + z4);
                    if (zM1748e != z4) {
                        zPerformAction = accessibilityNodeInfoM1744b.performAction(16);
                        Log.d("DroidLab.SmartEar", "Clicked speaker button. Success: " + zPerformAction);
                    } else {
                        Log.d("DroidLab.SmartEar", "Speaker is already in target state: " + z4);
                        zPerformAction = true;
                    }
                    accessibilityNodeInfoM1744b.recycle();
                    accessibilityNodeInfoM2366L.recycle();
                } else {
                    List<AccessibilityWindowInfo> windows = tapAccessibilityService.getWindows();
                    if (windows != null) {
                        Iterator<AccessibilityWindowInfo> it = windows.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                AccessibilityNodeInfo root = it.next().getRoot();
                                if (root != null) {
                                    AccessibilityNodeInfo accessibilityNodeInfoM1744b2 = m1744b(root);
                                    if (accessibilityNodeInfoM1744b2 != null) {
                                        boolean zM1748e2 = m1748e(accessibilityNodeInfoM1744b2);
                                        Log.d("DroidLab.SmartEar", "Found speaker button in window. Evaluated state: " + zM1748e2 + ", Target: " + z4);
                                        if (zM1748e2 != z4) {
                                            zPerformAction = accessibilityNodeInfoM1744b2.performAction(16);
                                            Log.d("DroidLab.SmartEar", "Clicked speaker button in window. Success: " + zPerformAction);
                                        } else {
                                            zPerformAction = true;
                                        }
                                        accessibilityNodeInfoM1744b2.recycle();
                                        root.recycle();
                                        accessibilityNodeInfoM2366L.recycle();
                                    } else {
                                        root.recycle();
                                    }
                                }
                            }
                        }
                    }
                    accessibilityNodeInfoM2366L.recycle();
                    zPerformAction = false;
                }
            }
        } catch (Exception e2) {
            AbstractC0025a.m60v("Error toggling speakerphone via accessibility: ", e2.getMessage(), "DroidLab.SmartEar");
        }
        if (zPerformAction) {
            Log.d("DroidLab.SmartEar", "Successfully toggled speakerphone to " + z4 + " via Accessibility UI interaction");
            this.f3613n = false;
            return;
        }
        Log.d("DroidLab.SmartEar", "Accessibility toggle failed or speaker button not found. Falling back to AudioManager API.");
        AudioManager audioManager = this.f3609j;
        try {
            if (z4) {
                if (Build.VERSION.SDK_INT >= 31) {
                    List availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
                    AbstractC3284h.m5897d(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
                    Iterator it2 = availableCommunicationDevices.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!(((AudioDeviceInfo) next).getType() == 2));
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
                    if (audioDeviceInfo != null) {
                        Log.d("DroidLab.SmartEar", "setCommunicationDevice(SPEAKER): " + audioManager.setCommunicationDevice(audioDeviceInfo));
                    }
                }
                audioManager.setSpeakerphoneOn(true);
                this.f3613n = true;
            } else {
                if (Build.VERSION.SDK_INT >= 31) {
                    audioManager.clearCommunicationDevice();
                }
                audioManager.setSpeakerphoneOn(false);
                this.f3613n = false;
            }
            Log.d("DroidLab.SmartEar", "Speakerphone state requested: " + z4 + " (without mutating system audio mode)");
        } catch (Exception e4) {
            AbstractC0025a.m60v("Failed to toggle speakerphone state: ", e4.getMessage(), "DroidLab.SmartEar");
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [J2.i] */
    /* JADX INFO: renamed from: h */
    public final void m1751h(SensorManager sensorManager) {
        AbstractC3284h.m5898e(sensorManager, "sensorManager");
        f3607w = this;
        this.f3612m = false;
        this.f3611l = -1.0f;
        this.f3613n = false;
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        if (defaultSensor != null) {
            sensorManager.registerListener(this, defaultSensor, 3);
            Log.d("DroidLab.SmartEar", "SmartEarDetector registered proximity sensor");
        }
        AudioManager audioManager = this.f3609j;
        GestureDetectionService gestureDetectionService = this.f3608i;
        TelephonyManager telephonyManager = this.f3610k;
        if (telephonyManager != null && AbstractC2686a.m5197l(gestureDetectionService, "android.permission.READ_PHONE_STATE") == 0) {
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0929j c0929j = new C0929j(this);
                    telephonyManager.registerTelephonyCallback(AbstractC2686a.m5208w(gestureDetectionService), c0929j);
                    this.f3617r = c0929j;
                    Log.d("DroidLab.SmartEar", "Registered TelephonyCallback for call state monitoring");
                } else {
                    C0931l c0931l = new C0931l(this);
                    telephonyManager.listen(c0931l, 32);
                    this.f3618s = c0931l;
                    Log.d("DroidLab.SmartEar", "Registered PhoneStateListener for call state monitoring");
                }
            } catch (SecurityException e2) {
                AbstractC0025a.m53o("Failed to register telephony listener due to SecurityException: ", e2.getMessage(), "DroidLab.SmartEar");
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                ?? r4 = new AudioManager.OnModeChangedListener() { // from class: J2.i
                    @Override // android.media.AudioManager.OnModeChangedListener
                    public final void onModeChanged(int i4) {
                        C0932m c0932m = this.f3603a;
                        Log.d("DroidLab.SmartEar", "AudioManager onModeChanged: mode=" + i4);
                        c0932m.m1745a();
                    }
                };
                audioManager.addOnModeChangedListener(AbstractC2686a.m5208w(gestureDetectionService), r4);
                this.f3619t = r4;
                Log.d("DroidLab.SmartEar", "Registered AudioManager.OnModeChangedListener");
            } catch (Exception e4) {
                AbstractC0025a.m53o("Failed to register AudioManager.OnModeChangedListener: ", e4.getMessage(), "DroidLab.SmartEar");
            }
        }
        try {
            C0930k c0930k = new C0930k(this);
            audioManager.registerAudioDeviceCallback(c0930k, this.f3614o);
            this.f3620u = c0930k;
        } catch (Exception e5) {
            AbstractC0025a.m53o("Failed to register AudioDeviceCallback: ", e5.getMessage(), "DroidLab.SmartEar");
        }
        this.f3614o.removeCallbacks(this.f3621v);
        this.f3614o.post(this.f3621v);
        m1745a();
        Log.d("DroidLab.SmartEar", "SmartEarDetector started");
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null || sensorEvent.sensor.getType() != 8) {
            return;
        }
        boolean zM1747d = m1747d();
        if (!zM1747d) {
            if (this.f3612m) {
                this.f3612m = false;
                Log.d("DroidLab.SmartEar", "onSensorChanged: Call ended. Releasing audio routing.");
                m1749f();
            }
            this.f3611l = sensorEvent.values[0];
            return;
        }
        if (!this.f3612m && zM1747d) {
            this.f3612m = true;
        }
        if (m1746c()) {
            this.f3611l = sensorEvent.values[0];
            if (this.f3613n) {
                m1749f();
                return;
            }
            return;
        }
        float f = sensorEvent.values[0];
        float maximumRange = sensorEvent.sensor.getMaximumRange();
        float f4 = this.f3608i.getSharedPreferences("droidlab_prefs", 0).getFloat("feature_config_smart_ear_distance", 5.0f);
        boolean z4 = f < maximumRange && f < f4;
        float f5 = this.f3611l;
        Handler handler = this.f3614o;
        if (f5 != -1.0f) {
            boolean z5 = f5 < maximumRange && f5 < f4;
            if (!z5 && z4) {
                if (this.f3615p) {
                    Log.d("DroidLab.SmartEar", "Device placed near ear before initial delay expired. Cancelling delay.");
                    this.f3615p = false;
                    RunnableC0095V runnableC0095V = this.f3616q;
                    if (runnableC0095V != null) {
                        handler.removeCallbacks(runnableC0095V);
                    }
                }
                Log.d("DroidLab.SmartEar", "Device placed near ear during active call. Turning speakerphone OFF.");
                m1750g(false);
            } else if (z5 && !z4) {
                Log.d("DroidLab.SmartEar", "Device pulled away from ear during active call. Turning speakerphone ON.");
                m1750g(true);
            }
        } else if (z4 && this.f3615p) {
            Log.d("DroidLab.SmartEar", "Initial proximity event is NEAR ear. Cancelling call-start auto-speakerphone delay.");
            this.f3615p = false;
            RunnableC0095V runnableC0095V2 = this.f3616q;
            if (runnableC0095V2 != null) {
                handler.removeCallbacks(runnableC0095V2);
            }
        }
        this.f3611l = f;
    }
}
