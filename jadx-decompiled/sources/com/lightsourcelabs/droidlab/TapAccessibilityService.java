package com.lightsourcelabs.droidlab;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.animation.ValueAnimator;
import android.app.Notification;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.speech.tts.TextToSpeech;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.RandomAccess;
import java.util.Set;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p011C0.C0072s;
import p013C2.AbstractC0100a;
import p013C2.C0110f;
import p013C2.C0112g;
import p013C2.C0126n;
import p013C2.C0127n0;
import p013C2.ClipboardManagerOnPrimaryClipChangedListenerC0117i0;
import p013C2.EnumC0121k0;
import p013C2.EnumC0123l0;
import p013C2.RunnableC0083I;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0104c;
import p013C2.RunnableC0119j0;
import p013C2.RunnableC0136w;
import p018D2.C0171D1;
import p018D2.C0228S;
import p018D2.C0230S1;
import p018D2.C0231S2;
import p018D2.C0244W;
import p018D2.C0246W1;
import p018D2.C0279d3;
import p018D2.C0291g0;
import p018D2.C0339p3;
import p018D2.C0340q;
import p018D2.C0343q2;
import p018D2.ComponentCallbacks2C0314k3;
import p018D2.RunnableC0212N2;
import p018D2.RunnableC0294g3;
import p019D3.AbstractC0388i;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p024E3.C0436f;
import p047J2.C0932m;
import p080R0.AbstractC1312d;
import p146h2.C2148g;
import p152i3.C2239f;
import p152i3.C2243j;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2354q;
import p156j3.C2357t;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p190r.AbstractC2864i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.C3292p;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: loaded from: classes.dex */
public final class TapAccessibilityService extends AccessibilityService implements TextToSpeech.OnInitListener {

    /* JADX INFO: renamed from: F */
    public static TapAccessibilityService f6868F;

    /* JADX INFO: renamed from: G */
    public static volatile EnumC0121k0 f6869G = EnumC0121k0.f353i;

    /* JADX INFO: renamed from: H */
    public static volatile long f6870H;

    /* JADX INFO: renamed from: A */
    public boolean f6871A;

    /* JADX INFO: renamed from: B */
    public boolean f6872B;

    /* JADX INFO: renamed from: C */
    public long f6873C;

    /* JADX INFO: renamed from: D */
    public long f6874D;

    /* JADX INFO: renamed from: i */
    public TextToSpeech f6876i;

    /* JADX INFO: renamed from: j */
    public boolean f6877j;

    /* JADX INFO: renamed from: l */
    public RunnableC0136w f6879l;

    /* JADX INFO: renamed from: n */
    public String f6881n;

    /* JADX INFO: renamed from: o */
    public String f6882o;

    /* JADX INFO: renamed from: r */
    public String f6885r;

    /* JADX INFO: renamed from: s */
    public long f6886s;

    /* JADX INFO: renamed from: t */
    public String f6887t;

    /* JADX INFO: renamed from: u */
    public long f6888u;

    /* JADX INFO: renamed from: v */
    public String f6889v;

    /* JADX INFO: renamed from: w */
    public long f6890w;

    /* JADX INFO: renamed from: z */
    public ClipboardManagerOnPrimaryClipChangedListenerC0117i0 f6893z;

    /* JADX INFO: renamed from: k */
    public final Handler f6878k = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m */
    public final C0127n0 f6880m = new C0127n0();

    /* JADX INFO: renamed from: p */
    public final LinkedHashMap f6883p = new LinkedHashMap();

    /* JADX INFO: renamed from: q */
    public final RunnableC0083I f6884q = new RunnableC0083I(this);

    /* JADX INFO: renamed from: x */
    public final C2243j f6891x = AbstractC2686a.m5179I(new C0126n(1, this));

    /* JADX INFO: renamed from: y */
    public final List f6892y = AbstractC2348k.m4531m0(new String[]{"copied", "copiado", "copié", "kopiert", "copiata", "copiato", "скопировано", "kopyalandı", "disalin", "已复制", "已複製", "コピーしました", "कॉपी किया गया"});

    /* JADX INFO: renamed from: E */
    public final Handler f6875E = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: A */
    public static boolean m4135A(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String string2;
        CharSequence className = accessibilityNodeInfo.getClassName();
        String lowerCase = "";
        if (className == null || (string = className.toString()) == null) {
            string = "";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text != null && (string2 = text.toString()) != null) {
            lowerCase = string2.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        }
        if (AbstractC0437g.m1009h0(string, "Button", false) && (lowerCase.equals("cancel") || lowerCase.equals("abbrechen") || lowerCase.equals("annuler") || lowerCase.equals("cancelar"))) {
            return true;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                boolean zM4135A = m4135A(child);
                child.recycle();
                if (zM4135A) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m4136C(String str) {
        if (AbstractC3284h.m5894a(str, "com.android.systemui") || AbstractC3284h.m5894a(str, "android")) {
            return true;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        return AbstractC0437g.m1009h0(lowerCase, "inputmethod", false) || AbstractC0437g.m1009h0(lowerCase, "keyboard", false) || AbstractC0437g.m1009h0(lowerCase, ".ime", false) || AbstractC0437g.m1009h0(lowerCase, "latin", false);
    }

    /* JADX INFO: renamed from: D */
    public static boolean m4137D(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        return lowerCase.equals("android") || AbstractC0437g.m1009h0(lowerCase, "inputmethod", false) || AbstractC0437g.m1009h0(lowerCase, "keyboard", false) || AbstractC0437g.m1009h0(lowerCase, "systemui", false) || AbstractC0437g.m1009h0(lowerCase, "sidebar", false);
    }

    /* JADX INFO: renamed from: J */
    public static void m4138J(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList) {
        String string;
        CharSequence text = accessibilityNodeInfo.getText();
        String str = null;
        String string2 = text != null ? text.toString() : null;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String string3 = contentDescription != null ? contentDescription.toString() : null;
        if (string2 != null && string2.length() != 0) {
            str = string2;
        } else if (string3 != null && string3.length() != 0) {
            str = string3;
        }
        if (str != null && !AbstractC0437g.m1019r0(str)) {
            Rect rect = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect);
            if (rect.width() > 0 && rect.height() > 0) {
                HashMap map = new HashMap();
                map.put("text", str);
                map.put("left", Integer.valueOf(rect.left));
                map.put("top", Integer.valueOf(rect.top));
                map.put("right", Integer.valueOf(rect.right));
                map.put("bottom", Integer.valueOf(rect.bottom));
                CharSequence packageName = accessibilityNodeInfo.getPackageName();
                if (packageName == null || (string = packageName.toString()) == null) {
                    string = "";
                }
                map.put("package", string);
                arrayList.add(map);
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                m4138J(child, arrayList);
                child.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m4139c() {
        final C0340q c0340q;
        TapAccessibilityService tapAccessibilityService;
        final boolean zM6011F = AbstractC3457a.m6011F();
        int i4 = -1;
        if (zM6011F && (tapAccessibilityService = f6868F) != null) {
            try {
                List<AccessibilityWindowInfo> windows = tapAccessibilityService.getWindows();
                if (windows != null) {
                    Rect rect = new Rect();
                    for (AccessibilityWindowInfo accessibilityWindowInfo : windows) {
                        if (accessibilityWindowInfo.getType() == 2) {
                            accessibilityWindowInfo.getBoundsInScreen(rect);
                            i4 = rect.top;
                            break;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        final int i5 = i4;
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        boolean z4 = false;
        Log.d("TapAccessibilityService", "checkAndUpdateKeyboardState: open=" + zM6011F + ", top=" + i5 + ", orbManager=" + ((gestureDetectionService != null ? gestureDetectionService.f6743C : null) != null));
        C0246W1 c0246w1 = C0246W1.f946l;
        if (c0246w1 != null && c0246w1.f947a.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_side_sense_hide_sides_on_keyboard", true)) {
            c0246w1.m604m();
        }
        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = ComponentCallbacks2C0314k3.f1355U;
        if (componentCallbacks2C0314k3 != null) {
            Handler handler = componentCallbacks2C0314k3.f1369N;
            if (componentCallbacks2C0314k3.f1391x != zM6011F) {
                componentCallbacks2C0314k3.f1391x = zM6011F;
                SharedPreferences sharedPreferences = componentCallbacks2C0314k3.f1376i.getSharedPreferences("droidlab_prefs", 0);
                boolean z5 = sharedPreferences.getBoolean("service_active", false);
                boolean z6 = sharedPreferences.getBoolean("feature_config_touchpad_visualize", false);
                boolean z7 = sharedPreferences.getBoolean("feature_config_touchpad_floating_button", false);
                if (z5 && (z6 || componentCallbacks2C0314k3.f1373R || z7)) {
                    boolean z8 = sharedPreferences.getBoolean("feature_config_touchpad_hide_on_keyboard", true);
                    componentCallbacks2C0314k3.f1390w = z8;
                    if (z8) {
                        RunnableC0294g3 runnableC0294g3 = componentCallbacks2C0314k3.f1375T;
                        if (runnableC0294g3 != null) {
                            handler.removeCallbacks(runnableC0294g3);
                        }
                        if (zM6011F) {
                            RunnableC0294g3 runnableC0294g4 = new RunnableC0294g3(componentCallbacks2C0314k3, 3);
                            componentCallbacks2C0314k3.f1375T = runnableC0294g4;
                            handler.postDelayed(runnableC0294g4, 120L);
                        } else if (z6 || (componentCallbacks2C0314k3.f1373R && !componentCallbacks2C0314k3.f1371P)) {
                            componentCallbacks2C0314k3.m684g(false);
                        } else if (z7 || componentCallbacks2C0314k3.f1371P) {
                            componentCallbacks2C0314k3.m683f();
                        }
                    }
                }
            }
        }
        C0279d3 c0279d3 = C0279d3.f1096w;
        if (c0279d3 != null) {
            c0279d3.m641L(zM6011F);
        }
        GestureDetectionService gestureDetectionService2 = GestureDetectionService.f6738R0;
        if (gestureDetectionService2 == null || (c0340q = gestureDetectionService2.f6743C) == null) {
            return;
        }
        final boolean z9 = c0340q.f1653d.getBoolean("feature_config_action_orb_avoid_keyboard", false);
        if (zM6011F && z9) {
            z4 = true;
        }
        final boolean z10 = z4;
        c0340q.m796h(new InterfaceC3202a() { // from class: D2.d
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                C0340q c0340q2 = c0340q;
                c0340q2.getClass();
                SharedPreferences sharedPreferences2 = c0340q2.f1653d;
                boolean z11 = c0340q2.f1658i;
                int i6 = c0340q2.f1659j;
                StringBuilder sb = new StringBuilder("updateKeyboardState: open=");
                sb.append(zM6011F);
                sb.append(", top=");
                int i7 = i5;
                sb.append(i7);
                sb.append(", avoid=");
                sb.append(z9);
                sb.append(", effectiveOpen=");
                boolean z12 = z10;
                sb.append(z12);
                sb.append(", currentKeyboardOpen=");
                sb.append(z11);
                sb.append(", currentKeyboardTop=");
                sb.append(i6);
                Log.d("DroidLab.ActionOrb", sb.toString());
                if (c0340q2.f1658i != z12 || c0340q2.f1659j != i7) {
                    c0340q2.f1658i = z12;
                    c0340q2.f1659j = i7;
                    C0335p c0335p = c0340q2.f1655f;
                    WindowManager.LayoutParams layoutParams = c0340q2.f1656g;
                    Log.d("DroidLab.ActionOrb", "updateKeyboardState details: viewExists=" + (c0335p != null) + ", isAttached=" + (c0335p != null ? Boolean.valueOf(c0335p.isAttachedToWindow()) : null) + ", paramsExists=" + (layoutParams != null));
                    if (c0335p != null && layoutParams != null && c0335p.isAttachedToWindow() && !c0335p.m724p()) {
                        C2239f c2239fM797i = c0340q2.m797i();
                        Object obj = c2239fM797i.f7684j;
                        int i8 = c0335p.f1535l;
                        sharedPreferences2.getFloat("action_orb_position_x", 1.0f);
                        float f = sharedPreferences2.getFloat("action_orb_position_y", 0.42f);
                        Math.max(0, ((Number) c2239fM797i.f7683i).intValue() - i8);
                        C2239f c2239fM790b = c0340q2.m790b();
                        int iIntValue = ((Number) c2239fM790b.f7683i).intValue();
                        int iIntValue2 = ((Number) c2239fM790b.f7684j).intValue();
                        Number number = (Number) obj;
                        int iMax = Math.max(iIntValue, (number.intValue() - c0340q2.m789a(number.intValue(), iIntValue2)) - i8);
                        int iM6058o = (int) ((AbstractC3457a.m6058o(f, 0.0f, 1.0f) * (Math.max(iIntValue, (number.intValue() - iIntValue2) - i8) - iIntValue)) + iIntValue);
                        int iMin = Math.min(iM6058o, iMax);
                        int i9 = layoutParams.y;
                        Log.d("DroidLab.ActionOrb", "updateKeyboardState transition: startY=" + i9 + ", targetY=" + iMin + ", normalY=" + iM6058o + ", maxY=" + iMax);
                        if (i9 != iMin) {
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i9, iMin);
                            valueAnimatorOfInt.setDuration(200L);
                            valueAnimatorOfInt.addUpdateListener(new C0280e(c0340q2, c0335p, layoutParams));
                            valueAnimatorOfInt.start();
                        }
                    }
                }
                return C2246m.f7694a;
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static String m4140l(AccessibilityNodeInfo accessibilityNodeInfo, int i4) {
        AccessibilityNodeInfo child;
        String string;
        if (accessibilityNodeInfo == null || i4 > 8) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        CharSequence text = accessibilityNodeInfo.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : AbstractC0437g.m1008E0(string).toString();
        if (string2 != null && string2.length() != 0) {
            sb.append(string2);
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            try {
                child = accessibilityNodeInfo.getChild(i5);
            } catch (Exception unused) {
                child = null;
            }
            String strM4140l = m4140l(child, i4 + 1);
            if (child != null) {
                try {
                    child.recycle();
                } catch (Exception unused2) {
                }
            }
            if (strM4140l != null && !AbstractC0437g.m1019r0(strM4140l)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM4140l);
            }
        }
        String string3 = sb.toString();
        AbstractC3284h.m5897d(string3, "toString(...)");
        String string4 = AbstractC0437g.m1008E0(string3).toString();
        if (string4.length() > 0) {
            return string4;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static String m4141m(AccessibilityEvent accessibilityEvent) {
        AccessibilityNodeInfo source;
        String string;
        for (CharSequence charSequence : accessibilityEvent.getText()) {
            if (charSequence != null && (string = charSequence.toString()) != null && !AbstractC0437g.m1019r0(string)) {
                int fromIndex = accessibilityEvent.getFromIndex();
                int toIndex = accessibilityEvent.getToIndex();
                if (fromIndex >= 0 && toIndex >= 0 && fromIndex != toIndex) {
                    int iMin = Math.min(fromIndex, toIndex);
                    int iMax = Math.max(fromIndex, toIndex);
                    if (iMin < string.length()) {
                        String strSubstring = string.substring(iMin, Math.min(iMax, string.length()));
                        AbstractC3284h.m5897d(strSubstring, "substring(...)");
                        String string2 = AbstractC0437g.m1008E0(strSubstring).toString();
                        if (string2.length() > 0) {
                            return string2;
                        }
                    }
                }
                String string3 = AbstractC0437g.m1008E0(string).toString();
                if (string3.length() > 0) {
                    return string3;
                }
            }
        }
        try {
            source = accessibilityEvent.getSource();
        } catch (Throwable unused) {
            source = null;
        }
        if (source != null) {
            try {
                int textSelectionStart = source.getTextSelectionStart();
                int textSelectionEnd = source.getTextSelectionEnd();
                CharSequence text = source.getText();
                String string4 = text != null ? text.toString() : null;
                if (string4 != null && textSelectionStart >= 0 && textSelectionEnd >= 0 && textSelectionStart != textSelectionEnd) {
                    int iMin2 = Math.min(textSelectionStart, textSelectionEnd);
                    int iMax2 = Math.max(textSelectionStart, textSelectionEnd);
                    if (iMin2 < string4.length()) {
                        String strSubstring2 = string4.substring(iMin2, Math.min(iMax2, string4.length()));
                        AbstractC3284h.m5897d(strSubstring2, "substring(...)");
                        String string5 = AbstractC0437g.m1008E0(strSubstring2).toString();
                        if (string5.length() > 0) {
                            return string5;
                        }
                    }
                }
                if (string4 != null && !AbstractC0437g.m1019r0(string4) && (source.isSelected() || source.isAccessibilityFocused())) {
                    return AbstractC0437g.m1008E0(string4).toString();
                }
            } finally {
                try {
                    source.recycle();
                } catch (Exception unused2) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static void m4142n(AccessibilityNodeInfo accessibilityNodeInfo, StringBuilder sb) {
        CharSequence text = accessibilityNodeInfo.getText();
        String string = text != null ? text.toString() : null;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String string2 = contentDescription != null ? contentDescription.toString() : null;
        if (string != null && string.length() != 0) {
            sb.append(string);
            sb.append(". ");
        } else if (string2 != null && string2.length() != 0) {
            sb.append(string2);
            sb.append(". ");
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                m4142n(child, sb);
                child.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static AccessibilityNodeInfo m4143o(AccessibilityNodeInfo accessibilityNodeInfo, String str, boolean z4) {
        String string;
        String string2;
        String string3;
        String string4;
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (string4 = text.toString()) == null) {
            string = null;
        } else {
            String lowerCase = string4.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            string = AbstractC0437g.m1008E0(lowerCase).toString();
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null || (string3 = contentDescription.toString()) == null) {
            string2 = null;
        } else {
            String lowerCase2 = string3.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
            string2 = AbstractC0437g.m1008E0(lowerCase2).toString();
        }
        int i4 = 0;
        if (!z4 ? !((string == null || !AbstractC0437g.m1009h0(string, str, false)) && (string2 == null || !AbstractC0437g.m1009h0(string2, str, false))) : AbstractC3284h.m5894a(string, str) || AbstractC3284h.m5894a(string2, str)) {
            int childCount = accessibilityNodeInfo.getChildCount();
            while (i4 < childCount) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
                if (child != null) {
                    AccessibilityNodeInfo accessibilityNodeInfoM4143o = m4143o(child, str, z4);
                    child.recycle();
                    if (accessibilityNodeInfoM4143o != null) {
                        return accessibilityNodeInfoM4143o;
                    }
                }
                i4++;
            }
            return null;
        }
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        while (parent != null && i4 < 3) {
            AccessibilityNodeInfo accessibilityNodeInfoM4151w = m4151w(parent);
            if (accessibilityNodeInfoM4151w != null) {
                parent.recycle();
                return accessibilityNodeInfoM4151w;
            }
            AccessibilityNodeInfo parent2 = parent.getParent();
            parent.recycle();
            i4++;
            parent = parent2;
        }
        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
    }

    /* JADX INFO: renamed from: p */
    public static String m4144p(AccessibilityNodeInfo accessibilityNodeInfo) {
        String lowerCase;
        String string;
        String string2;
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
        String string3 = AbstractC0437g.m1008E0(lowerCase + " " + lowerCase2).toString();
        if (string3.length() > 0) {
            String lowerCase3 = string3.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
            C0072s c0072sM1003a = C0436f.m1003a(new C0436f("\\b\\d?\\d:\\d\\d\\b"), lowerCase3);
            if (c0072sM1003a != null) {
                String strGroup = ((Matcher) c0072sM1003a.f200j).group();
                AbstractC3284h.m5897d(strGroup, "group(...)");
                List listM1026y0 = AbstractC0437g.m1026y0(strGroup, new String[]{":"}, 6);
                if (listM1026y0.size() == 2) {
                    Integer numM1038f0 = AbstractC0444n.m1038f0((String) listM1026y0.get(0));
                    int iIntValue = numM1038f0 != null ? numM1038f0.intValue() : -1;
                    Integer numM1038f1 = AbstractC0444n.m1038f0((String) listM1026y0.get(1));
                    int iIntValue2 = numM1038f1 != null ? numM1038f1.intValue() : -1;
                    if (iIntValue == 0 && iIntValue2 >= 0 && iIntValue2 < 11) {
                        return string3;
                    }
                }
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                try {
                    String strM4144p = m4144p(child);
                    if (strM4144p != null) {
                        return strM4144p;
                    }
                    child.recycle();
                } finally {
                    child.recycle();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static AccessibilityNodeInfo m4145q(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String lowerCase;
        String string2;
        String string3;
        CharSequence className = accessibilityNodeInfo.getClassName();
        String lowerCase2 = "";
        if (className == null || (string = className.toString()) == null) {
            string = "";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (string3 = text.toString()) == null) {
            lowerCase = "";
        } else {
            lowerCase = string3.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (string2 = contentDescription.toString()) != null) {
            lowerCase2 = string2.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
        }
        if ((AbstractC0437g.m1009h0(string, "Button", false) || AbstractC0437g.m1009h0(string, "TextView", false)) && ((accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isCheckable()) && (AbstractC0437g.m1009h0(lowerCase, "turn off", false) || lowerCase.equals("ok") || AbstractC0437g.m1009h0(lowerCase, "off", false) || AbstractC0437g.m1009h0(lowerCase, "disable", false) || lowerCase.equals("switch") || lowerCase.equals("confirm") || lowerCase.equals("yes") || AbstractC0437g.m1009h0(lowerCase2, "turn off", false) || lowerCase2.equals("ok") || AbstractC0437g.m1009h0(lowerCase2, "off", false) || AbstractC0437g.m1009h0(lowerCase2, "disable", false)))) {
            return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                AccessibilityNodeInfo accessibilityNodeInfoM4145q = m4145q(child);
                child.recycle();
                if (accessibilityNodeInfoM4145q != null) {
                    return accessibilityNodeInfoM4145q;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX INFO: renamed from: r */
    public static AccessibilityNodeInfo m4146r(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String string2;
        String string3;
        String string4;
        CharSequence className = accessibilityNodeInfo.getClassName();
        String str = "";
        if (className == null || (string = className.toString()) == null) {
            string = "";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (string4 = text.toString()) == null) {
            string2 = "";
        } else {
            String lowerCase = string4.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            string2 = AbstractC0437g.m1008E0(lowerCase).toString();
            if (string2 == null) {
                string2 = "";
            }
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (string3 = contentDescription.toString()) != null) {
            String lowerCase2 = string3.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
            String string5 = AbstractC0437g.m1008E0(lowerCase2).toString();
            if (string5 != null) {
                str = string5;
            }
        }
        String string6 = AbstractC0437g.m1008E0(string2 + " " + str).toString();
        if (accessibilityNodeInfo.isCheckable() || AbstractC0437g.m1009h0(string, "Switch", true) || AbstractC0437g.m1009h0(string, "Toggle", true) || AbstractC0437g.m1009h0(string, "CheckBox", true)) {
            Log.d("DroidLab.ToggleLocation", "Found explicit switch widget: class=" + string + ", text=" + string2);
            return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        }
        if (AbstractC3284h.m5894a(string6, "use location") || AbstractC0444n.m1036d0(string6, "use location", false) || AbstractC0437g.m1009h0(string6, "location access", false) || AbstractC0437g.m1009h0(string6, "location services", false)) {
            Log.d("DroidLab.ToggleLocation", "Found Location label node: '" + string6 + "'. Searching for associated switch in parent card...");
            AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
            int i4 = 0;
            while (parent != null && i4 < 4) {
                AccessibilityNodeInfo accessibilityNodeInfoM4151w = m4151w(parent);
                if (accessibilityNodeInfoM4151w != null) {
                    Log.d("DroidLab.ToggleLocation", "Found switch inside parent card depth " + i4 + ": class=" + ((Object) accessibilityNodeInfoM4151w.getClassName()));
                    parent.recycle();
                    return accessibilityNodeInfoM4151w;
                }
                AccessibilityNodeInfo accessibilityNodeInfoM4150v = m4150v(parent);
                if (accessibilityNodeInfoM4150v != null) {
                    Log.d("DroidLab.ToggleLocation", "Found sibling toggle depth " + i4 + ": class=" + ((Object) accessibilityNodeInfoM4150v.getClassName()));
                    parent.recycle();
                    return accessibilityNodeInfoM4150v;
                }
                if (parent.isClickable()) {
                    Log.d("DroidLab.ToggleLocation", "Found clickable parent card depth " + i4 + ": class=" + ((Object) parent.getClassName()));
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(parent);
                    parent.recycle();
                    return accessibilityNodeInfoObtain;
                }
                AccessibilityNodeInfo parent2 = parent.getParent();
                parent.recycle();
                i4++;
                parent = parent2;
            }
            if (accessibilityNodeInfo.isClickable()) {
                return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i5);
            if (child != null) {
                AccessibilityNodeInfo accessibilityNodeInfoM4146r = m4146r(child);
                child.recycle();
                if (accessibilityNodeInfoM4146r != null) {
                    return accessibilityNodeInfoM4146r;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final void m4147s(float f, float f4, C3292p c3292p, C3295s c3295s, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo child;
        if (accessibilityNodeInfo.isVisibleToUser() && (accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isCheckable())) {
            Rect rect = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect);
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            float fHypot = (float) Math.hypot(fExactCenterX - f, fExactCenterY - f4);
            if (fHypot < c3292p.f11161i) {
                c3292p.f11161i = fHypot;
                c3295s.f11164i = new PointF(fExactCenterX, fExactCenterY);
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            try {
                child = accessibilityNodeInfo.getChild(i4);
            } catch (Throwable unused) {
                child = null;
            }
            if (child != null) {
                m4147s(f, f4, c3292p, c3295s, child);
                try {
                    child.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static AccessibilityNodeInfo m4148t(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo.isScrollable()) {
            return accessibilityNodeInfo;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                AccessibilityNodeInfo accessibilityNodeInfoM4148t = m4148t(child);
                if (accessibilityNodeInfoM4148t != null) {
                    accessibilityNodeInfo.recycle();
                    return accessibilityNodeInfoM4148t;
                }
                child.recycle();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static String m4149u(AccessibilityNodeInfo accessibilityNodeInfo, int i4) {
        String strM4140l;
        AccessibilityNodeInfo child;
        if (accessibilityNodeInfo != null && i4 <= 10) {
            int textSelectionStart = accessibilityNodeInfo.getTextSelectionStart();
            int textSelectionEnd = accessibilityNodeInfo.getTextSelectionEnd();
            CharSequence text = accessibilityNodeInfo.getText();
            String string = text != null ? text.toString() : null;
            if (string != null && textSelectionStart >= 0 && textSelectionEnd >= 0 && textSelectionStart != textSelectionEnd) {
                int iMin = Math.min(textSelectionStart, textSelectionEnd);
                int iMax = Math.max(textSelectionStart, textSelectionEnd);
                if (iMin < string.length()) {
                    String strSubstring = string.substring(iMin, Math.min(iMax, string.length()));
                    AbstractC3284h.m5897d(strSubstring, "substring(...)");
                    String string2 = AbstractC0437g.m1008E0(strSubstring).toString();
                    if (string2.length() > 0) {
                        return string2;
                    }
                }
            }
            if ((accessibilityNodeInfo.isSelected() || accessibilityNodeInfo.isAccessibilityFocused()) && (strM4140l = m4140l(accessibilityNodeInfo, 0)) != null && !AbstractC0437g.m1019r0(strM4140l)) {
                return strM4140l;
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                try {
                    child = accessibilityNodeInfo.getChild(i5);
                } catch (Exception unused) {
                    child = null;
                }
                String strM4149u = m4149u(child, i4 + 1);
                if (child != null) {
                    try {
                        child.recycle();
                    } catch (Exception unused2) {
                    }
                }
                if (strM4149u != null && !AbstractC0437g.m1019r0(strM4149u)) {
                    return strM4149u;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static AccessibilityNodeInfo m4150v(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        if (parent == null) {
            return null;
        }
        try {
            int childCount = parent.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                AccessibilityNodeInfo child = parent.getChild(i4);
                if (child != null) {
                    if (!child.equals(accessibilityNodeInfo)) {
                        CharSequence className = child.getClassName();
                        if (className == null || (string = className.toString()) == null) {
                            string = "";
                        }
                        if (!child.isCheckable() && !child.isClickable() && !AbstractC0437g.m1009h0(string, "Switch", true) && !AbstractC0437g.m1009h0(string, "Toggle", true) && !AbstractC0437g.m1009h0(string, "Sliding", true) && !AbstractC0437g.m1009h0(string, "Button", true)) {
                            child.recycle();
                        }
                        return child;
                    }
                    child.recycle();
                }
            }
            return null;
        } finally {
            parent.recycle();
        }
    }

    /* JADX INFO: renamed from: w */
    public static AccessibilityNodeInfo m4151w(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        CharSequence className = accessibilityNodeInfo.getClassName();
        if (className == null || (string = className.toString()) == null) {
            string = "";
        }
        if (accessibilityNodeInfo.isCheckable() || AbstractC0437g.m1009h0(string, "Switch", true) || AbstractC0437g.m1009h0(string, "Toggle", true) || AbstractC0437g.m1009h0(string, "Sliding", true) || AbstractC0437g.m1009h0(string, "CheckBox", true)) {
            return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                AccessibilityNodeInfo accessibilityNodeInfoM4151w = m4151w(child);
                child.recycle();
                if (accessibilityNodeInfoM4151w != null) {
                    return accessibilityNodeInfoM4151w;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    /* JADX INFO: renamed from: x */
    public static AccessibilityNodeInfo m4152x(AccessibilityNodeInfo accessibilityNodeInfo, List list) {
        String string;
        String string2;
        String string3;
        CharSequence text = accessibilityNodeInfo.getText();
        String str = "";
        if (text == null || (string3 = text.toString()) == null) {
            string = "";
        } else {
            String lowerCase = string3.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            string = AbstractC0437g.m1008E0(lowerCase).toString();
            if (string == null) {
                string = "";
            }
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (string2 = contentDescription.toString()) != null) {
            String lowerCase2 = string2.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
            String string4 = AbstractC0437g.m1008E0(lowerCase2).toString();
            if (string4 != null) {
                str = string4;
            }
        }
        int i4 = 0;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (string.equals(str2) || str.equals(str2) || (AbstractC0437g.m1009h0(string, str2, false) && string.length() < 15)) {
                    if (accessibilityNodeInfo.isCheckable() || accessibilityNodeInfo.isClickable()) {
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                    }
                    AccessibilityNodeInfo accessibilityNodeInfoM4150v = m4150v(accessibilityNodeInfo);
                    if (accessibilityNodeInfoM4150v != null) {
                        return accessibilityNodeInfoM4150v;
                    }
                    AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
                    while (parent != null && i4 < 4) {
                        AccessibilityNodeInfo accessibilityNodeInfoM4151w = m4151w(parent);
                        if (accessibilityNodeInfoM4151w != null) {
                            parent.recycle();
                            return accessibilityNodeInfoM4151w;
                        }
                        if (parent.isClickable()) {
                            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(parent);
                            parent.recycle();
                            return accessibilityNodeInfoObtain;
                        }
                        AccessibilityNodeInfo parent2 = parent.getParent();
                        parent.recycle();
                        i4++;
                        parent = parent2;
                    }
                    return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                }
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        while (i4 < childCount) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                AccessibilityNodeInfo accessibilityNodeInfoM4152x = m4152x(child, list);
                child.recycle();
                if (accessibilityNodeInfoM4152x != null) {
                    return accessibilityNodeInfoM4152x;
                }
            }
            i4++;
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m4153B() {
        return getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m4154E(String str) {
        if (str != null && !AbstractC0437g.m1019r0(str)) {
            String string = AbstractC0437g.m1008E0(str).toString();
            Locale locale = Locale.ROOT;
            AbstractC3284h.m5897d(locale, "ROOT");
            String lowerCase = string.toLowerCase(locale);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            Set<String> set = (Set) this.f6891x.getValue();
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str2 : set) {
                    if (lowerCase.equals(str2) || AbstractC0437g.m1009h0(lowerCase, str2, false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public final void m4155F(float f, float f4, float f5, long j4) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f6 = displayMetrics.widthPixels;
        float f7 = displayMetrics.heightPixels;
        float f8 = f6 - 40.0f;
        if (f8 < 100.0f) {
            f8 = 100.0f;
        }
        float fM6058o = AbstractC3457a.m6058o(f, 40.0f, f8);
        float f9 = f7 - 80.0f;
        if (f9 < 200.0f) {
            f9 = 200.0f;
        }
        float fM6058o2 = AbstractC3457a.m6058o(f4, 80.0f, f9);
        float f10 = 0.4f * f7;
        if (f10 < 150.0f) {
            f10 = 150.0f;
        }
        float fM6058o3 = AbstractC3457a.m6058o(f5 * 2.2f, -f10, f10);
        if (Math.abs(fM6058o3) < 10.0f) {
            return;
        }
        float fM6058o4 = AbstractC3457a.m6058o(fM6058o3 + fM6058o2, 40.0f, f7 - 40.0f);
        Path path = new Path();
        path.moveTo(fM6058o, fM6058o2);
        path.lineTo(fM6058o, fM6058o4);
        dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, AbstractC3457a.m6060q(j4, 60L, 350L))).build(), null, null);
    }

    /* JADX INFO: renamed from: G */
    public final boolean m4156G(float f, float f4, float f5, float f6, long j4) {
        Path path = new Path();
        path.moveTo(f, f4);
        path.lineTo(f5, f6);
        return dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, j4)).build(), null, null);
    }

    /* JADX INFO: renamed from: H */
    public final void m4157H(String str) {
        final String string;
        String string2 = AbstractC0437g.m1008E0(str).toString();
        if (string2.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!string2.equals(this.f6889v) || jCurrentTimeMillis - this.f6890w >= 1200) {
            this.f6889v = string2;
            this.f6890w = jCurrentTimeMillis;
            Object obj = C0291g0.f1161p;
            if (C2148g.m4349c(this) && (string = str.toString()) != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string == null) {
                    return;
                }
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                final Context applicationContext = getApplicationContext();
                C0291g0.f1162q.execute(new Runnable() { // from class: D2.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Object obj2 = C0291g0.f1161p;
                        Context context = applicationContext;
                        AbstractC3284h.m5895b(context);
                        C2148g.m4352f(context, AbstractC2350m.m4591t(string), true, jCurrentTimeMillis2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m4158I(String str) {
        AbstractC3284h.m5898e(str, "text");
        if (this.f6877j) {
            try {
                TextToSpeech textToSpeech = this.f6876i;
                if (textToSpeech != null) {
                    textToSpeech.speak(str, 0, null, "droidlab_tts");
                }
            } catch (Throwable th) {
                AbstractC0025a.m60v("Failed to speak: ", th.getMessage(), "TapAccessibilityService");
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m4159K() {
        String string;
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = getSharedPreferences("FlutterSharedPreferences", 0);
        String str = "Default Pulse";
        if (!sharedPreferences.contains("feature_config_call_answered_vibration_type") ? (string = sharedPreferences2.getString("flutter.feature_config_call_answered_vibration_type", "Default Pulse")) != null : (string = sharedPreferences.getString("feature_config_call_answered_vibration_type", "Default Pulse")) != null) {
            str = string;
        }
        Log.d("DroidLab.CallAnswered", "Triggering vibration with pattern: ".concat(str));
        MainActivity mainActivity = MainActivity.f6823T;
        AbstractC0388i.m915N(this, str);
        boolean z4 = sharedPreferences.contains("feature_config_call_answered_toast") ? sharedPreferences.getBoolean("feature_config_call_answered_toast", true) : sharedPreferences2.getBoolean("flutter.feature_config_call_answered_toast", true);
        Log.d("DroidLab.CallAnswered", "Toast enabled: " + z4);
        if (z4) {
            this.f6878k.post(new RunnableC0119j0(this, 1));
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m4160L(long j4, double d3) {
        Vibrator defaultVibrator;
        try {
            int iM6059p = AbstractC3457a.m6059p((int) (((double) getSharedPreferences("droidlab_prefs", 0).getFloat("feature_config_taptic_feel_intensity", 50.0f)) * 2.55d * d3), 1, 255);
            if (Build.VERSION.SDK_INT >= 31) {
                Object systemService = getSystemService("vibrator_manager");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                defaultVibrator = AbstractC0100a.m187b(systemService).getDefaultVibrator();
            } else {
                Object systemService2 = getSystemService("vibrator");
                AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                defaultVibrator = (Vibrator) systemService2;
            }
            AbstractC3284h.m5895b(defaultVibrator);
            if (defaultVibrator.hasVibrator()) {
                defaultVibrator.vibrate(VibrationEffect.createOneShot(j4, iM6059p));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0177  */
    /* JADX WARN: Code duplicated, block: B:107:0x0182 A[Catch: all -> 0x0175, TRY_ENTER, TryCatch #9 {all -> 0x0175, blocks: (B:97:0x016a, B:99:0x0170, B:103:0x0178, B:107:0x0182, B:109:0x0188, B:111:0x018e, B:114:0x0195, B:117:0x01a3, B:118:0x01a7, B:120:0x01ad, B:122:0x01b9), top: B:280:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0188 A[Catch: all -> 0x0175, TryCatch #9 {all -> 0x0175, blocks: (B:97:0x016a, B:99:0x0170, B:103:0x0178, B:107:0x0182, B:109:0x0188, B:111:0x018e, B:114:0x0195, B:117:0x01a3, B:118:0x01a7, B:120:0x01ad, B:122:0x01b9), top: B:280:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:110:0x018d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0194  */
    /* JADX WARN: Code duplicated, block: B:114:0x0195 A[Catch: all -> 0x0175, TryCatch #9 {all -> 0x0175, blocks: (B:97:0x016a, B:99:0x0170, B:103:0x0178, B:107:0x0182, B:109:0x0188, B:111:0x018e, B:114:0x0195, B:117:0x01a3, B:118:0x01a7, B:120:0x01ad, B:122:0x01b9), top: B:280:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a3 A[Catch: all -> 0x0175, TryCatch #9 {all -> 0x0175, blocks: (B:97:0x016a, B:99:0x0170, B:103:0x0178, B:107:0x0182, B:109:0x0188, B:111:0x018e, B:114:0x0195, B:117:0x01a3, B:118:0x01a7, B:120:0x01ad, B:122:0x01b9), top: B:280:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01ad A[Catch: all -> 0x0175, TryCatch #9 {all -> 0x0175, blocks: (B:97:0x016a, B:99:0x0170, B:103:0x0178, B:107:0x0182, B:109:0x0188, B:111:0x018e, B:114:0x0195, B:117:0x01a3, B:118:0x01a7, B:120:0x01ad, B:122:0x01b9), top: B:280:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:162:0x0268 A[PHI: r0
      0x0268: PHI (r0v36 java.lang.String) = (r0v28 java.lang.String), (r0v25 java.lang.String) binds: [B:171:0x0286, B:160:0x0265] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:198:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:203:0x02df  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:270:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x02e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca A[EDGE_INSN: B:44:0x00ca->B:45:0x00cb BREAK  A[LOOP:1: B:32:0x009d->B:301:0x009d]] */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0153  */
    /* JADX WARN: Code duplicated, block: B:89:0x0158  */
    /* JADX WARN: Code duplicated, block: B:99:0x0170 A[Catch: all -> 0x0175, TryCatch #9 {all -> 0x0175, blocks: (B:97:0x016a, B:99:0x0170, B:103:0x0178, B:107:0x0182, B:109:0x0188, B:111:0x018e, B:114:0x0195, B:117:0x01a3, B:118:0x01a7, B:120:0x01ad, B:122:0x01b9), top: B:280:0x016a }] */
    /* JADX INFO: renamed from: a */
    public final void m4161a(AccessibilityEvent accessibilityEvent) {
        boolean z4;
        AccessibilityNodeInfo accessibilityNodeInfoM2366L;
        AccessibilityNodeInfo source;
        String string;
        AccessibilityNodeInfo source2;
        String lowerCase;
        CharSequence contentDescription;
        String string2;
        AccessibilityNodeInfo source3;
        CharSequence text;
        String string3;
        CharSequence contentDescription2;
        String string4;
        List<AccessibilityNodeInfo.AccessibilityAction> actionList;
        Iterator<T> it;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        String lowerCase2;
        String string5;
        int eventType = accessibilityEvent.getEventType();
        String strM4149u = null;
        if (accessibilityEvent.isPassword()) {
            this.f6885r = null;
            this.f6886s = 0L;
            this.f6887t = null;
            this.f6888u = 0L;
            return;
        }
        boolean z5 = true;
        boolean z6 = eventType == 8192;
        boolean z7 = eventType == 2;
        if (eventType != 64) {
            z4 = false;
            break;
        }
        List<CharSequence> text2 = accessibilityEvent.getText();
        AbstractC3284h.m5897d(text2, "getText(...)");
        ArrayList arrayListM4545Q = AbstractC2349l.m4545Q(text2);
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(arrayListM4545Q));
        int size = arrayListM4545Q.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListM4545Q.get(i4);
            i4++;
            String string6 = ((CharSequence) obj).toString();
            Locale locale = Locale.ROOT;
            AbstractC3284h.m5897d(locale, "ROOT");
            String lowerCase3 = string6.toLowerCase(locale);
            AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
            arrayList.add(lowerCase3);
        }
        CharSequence contentDescription3 = accessibilityEvent.getContentDescription();
        if (contentDescription3 == null || (string5 = contentDescription3.toString()) == null) {
            lowerCase2 = null;
        } else {
            Locale locale2 = Locale.ROOT;
            AbstractC3284h.m5897d(locale2, "ROOT");
            lowerCase2 = string5.toLowerCase(locale2);
            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
        }
        ArrayList arrayListM4556b0 = AbstractC2349l.m4556b0(arrayList, lowerCase2 != null ? AbstractC2350m.m4591t(lowerCase2) : C2357t.f8136i);
        if (!arrayListM4556b0.isEmpty()) {
            int size2 = arrayListM4556b0.size();
            int i5 = 0;
            loop1: while (true) {
                if (i5 >= size2) {
                    z4 = false;
                    break;
                }
                Object obj2 = arrayListM4556b0.get(i5);
                i5++;
                String str = (String) obj2;
                List list = this.f6892y;
                if (list == null || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC0437g.m1009h0(str, (String) it2.next(), false)) {
                            z4 = true;
                            break loop1;
                        }
                    }
                }
            }
        } else {
            z4 = false;
            break;
        }
        boolean z8 = accessibilityEvent.getAction() == 16384 || accessibilityEvent.getAction() == 65536;
        if (eventType != 1) {
            z5 = false;
        } else if (accessibilityEvent.getAction() != 16384 && accessibilityEvent.getAction() != 65536) {
            try {
                source2 = accessibilityEvent.getSource();
            } catch (Throwable unused) {
                source2 = null;
            }
            if (source2 != null) {
                try {
                    String viewIdResourceName = source2.getViewIdResourceName();
                    if (viewIdResourceName != null) {
                        Locale locale3 = Locale.ROOT;
                        AbstractC3284h.m5897d(locale3, "ROOT");
                        lowerCase = viewIdResourceName.toLowerCase(locale3);
                        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                } catch (Exception unused2) {
                }
            } else {
                lowerCase = null;
            }
            if (lowerCase == null || (!AbstractC0437g.m1009h0(lowerCase, "copy", false) && !AbstractC0437g.m1009h0(lowerCase, "cut", false))) {
                List<CharSequence> text3 = accessibilityEvent.getText();
                AbstractC3284h.m5897d(text3, "getText(...)");
                if (text3.isEmpty()) {
                    contentDescription = accessibilityEvent.getContentDescription();
                    if (contentDescription != null) {
                        string2 = contentDescription.toString();
                    } else {
                        string2 = null;
                    }
                    if (!m4154E(string2)) {
                        try {
                            source3 = accessibilityEvent.getSource();
                        } catch (Throwable unused3) {
                            source3 = null;
                        }
                        if (source3 != null) {
                            try {
                                text = source3.getText();
                                if (text != null) {
                                    string3 = text.toString();
                                } else {
                                    string3 = null;
                                }
                                if (!m4154E(string3)) {
                                    contentDescription2 = source3.getContentDescription();
                                    if (contentDescription2 != null) {
                                        string4 = contentDescription2.toString();
                                    } else {
                                        string4 = null;
                                    }
                                    if (m4154E(string4)) {
                                        actionList = source3.getActionList();
                                        AbstractC3284h.m5895b(actionList);
                                        if (actionList.isEmpty()) {
                                            it = actionList.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    accessibilityAction = (AccessibilityNodeInfo.AccessibilityAction) it.next();
                                                    if (accessibilityAction.getId() != 16384 && accessibilityAction.getId() != 65536) {
                                                    }
                                                }
                                            }
                                        }
                                        try {
                                            source3.recycle();
                                        } catch (Exception unused4) {
                                        }
                                        z5 = false;
                                    }
                                }
                                try {
                                    source3.recycle();
                                } catch (Exception unused5) {
                                }
                            } catch (Throwable th) {
                                try {
                                    source3.recycle();
                                } catch (Exception unused6) {
                                }
                                throw th;
                            }
                        } else {
                            z5 = false;
                        }
                    }
                } else {
                    Iterator<T> it3 = text3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            CharSequence charSequence = (CharSequence) it3.next();
                            if (m4154E(charSequence != null ? charSequence.toString() : null)) {
                            }
                        } else {
                            contentDescription = accessibilityEvent.getContentDescription();
                            if (contentDescription != null) {
                                string2 = contentDescription.toString();
                            } else {
                                string2 = null;
                            }
                            if (!m4154E(string2)) {
                                source3 = accessibilityEvent.getSource();
                                if (source3 != null) {
                                    text = source3.getText();
                                    if (text != null) {
                                        string3 = text.toString();
                                    } else {
                                        string3 = null;
                                    }
                                    if (!m4154E(string3)) {
                                        contentDescription2 = source3.getContentDescription();
                                        if (contentDescription2 != null) {
                                            string4 = contentDescription2.toString();
                                        } else {
                                            string4 = null;
                                        }
                                        if (m4154E(string4)) {
                                            actionList = source3.getActionList();
                                            AbstractC3284h.m5895b(actionList);
                                            if (actionList.isEmpty()) {
                                                it = actionList.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        accessibilityAction = (AccessibilityNodeInfo.AccessibilityAction) it.next();
                                                        if (accessibilityAction.getId() != 16384) {
                                                        }
                                                    }
                                                }
                                            }
                                            source3.recycle();
                                            z5 = false;
                                        }
                                    }
                                    source3.recycle();
                                } else {
                                    z5 = false;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (z6 || z7 || z4 || z8 || z5) {
            if (z6) {
                String strM4141m = m4141m(accessibilityEvent);
                if (strM4141m == null || AbstractC0437g.m1019r0(strM4141m)) {
                    return;
                }
                this.f6885r = strM4141m;
                this.f6886s = System.currentTimeMillis();
                CharSequence packageName = accessibilityEvent.getPackageName();
                if (packageName != null) {
                    packageName.toString();
                    return;
                }
                return;
            }
            if (z7) {
                List<CharSequence> text4 = accessibilityEvent.getText();
                AbstractC3284h.m5897d(text4, "getText(...)");
                ArrayList arrayListM4545Q2 = AbstractC2349l.m4545Q(text4);
                ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(arrayListM4545Q2));
                int size3 = arrayListM4545Q2.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayListM4545Q2.get(i6);
                    i6++;
                    arrayList2.add(AbstractC0437g.m1008E0(((CharSequence) obj3).toString()).toString());
                }
                ArrayList arrayList3 = new ArrayList();
                int size4 = arrayList2.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj4 = arrayList2.get(i7);
                    i7++;
                    if (((String) obj4).length() > 0) {
                        arrayList3.add(obj4);
                    }
                }
                String strM4551W = AbstractC2349l.m4551W(arrayList3, "\n", null, null, null, 62);
                if (strM4551W.length() <= 0) {
                    strM4551W = null;
                }
                if (strM4551W == null || AbstractC0437g.m1019r0(strM4551W)) {
                    CharSequence contentDescription4 = accessibilityEvent.getContentDescription();
                    strM4551W = (contentDescription4 == null || (string = contentDescription4.toString()) == null) ? null : AbstractC0437g.m1008E0(string).toString();
                    if (strM4551W == null || AbstractC0437g.m1019r0(strM4551W)) {
                        try {
                            source = accessibilityEvent.getSource();
                        } catch (Throwable unused7) {
                            source = null;
                        }
                        if (source != null) {
                            try {
                                strM4149u = m4140l(source, 0);
                                try {
                                    source.recycle();
                                } catch (Exception unused8) {
                                }
                            } catch (Throwable th2) {
                                try {
                                    source.recycle();
                                } catch (Exception unused9) {
                                }
                                throw th2;
                            }
                        }
                    } else {
                        strM4149u = strM4551W;
                    }
                } else {
                    strM4149u = strM4551W;
                }
                if (strM4149u == null || AbstractC0437g.m1019r0(strM4149u)) {
                    return;
                }
                this.f6887t = strM4149u;
                this.f6888u = System.currentTimeMillis();
                CharSequence packageName2 = accessibilityEvent.getPackageName();
                if (packageName2 != null) {
                    packageName2.toString();
                    return;
                }
                return;
            }
            if (!z4) {
                if (z8 || z5) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strM4141m2 = m4141m(accessibilityEvent);
                    if (strM4141m2 == null) {
                        strM4141m2 = this.f6885r;
                        if (strM4141m2 == null || jCurrentTimeMillis - this.f6886s > 30000) {
                            strM4141m2 = null;
                        }
                        if (strM4141m2 == null) {
                            strM4141m2 = this.f6887t;
                            if (strM4141m2 == null || jCurrentTimeMillis - this.f6888u > 30000) {
                                strM4141m2 = null;
                            }
                            if (strM4141m2 == null) {
                                AccessibilityNodeInfo accessibilityNodeInfoM2366L2 = AbstractC1312d.m2366L(this);
                                if (accessibilityNodeInfoM2366L2 == null) {
                                    strM4141m2 = null;
                                } else {
                                    try {
                                        strM4141m2 = m4149u(accessibilityNodeInfoM2366L2, 0);
                                        try {
                                            accessibilityNodeInfoM2366L2.recycle();
                                        } catch (Exception unused10) {
                                        }
                                    } catch (Throwable th3) {
                                        try {
                                            accessibilityNodeInfoM2366L2.recycle();
                                        } catch (Exception unused11) {
                                        }
                                        throw th3;
                                    }
                                }
                            }
                        }
                    }
                    if (strM4141m2 == null || AbstractC0437g.m1019r0(strM4141m2)) {
                        return;
                    }
                    m4157H(strM4141m2);
                    this.f6885r = null;
                    this.f6886s = 0L;
                    this.f6887t = null;
                    this.f6888u = 0L;
                    return;
                }
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str2 = this.f6885r;
            if (str2 == null) {
                str2 = this.f6887t;
                if (str2 != null || jCurrentTimeMillis2 - this.f6888u > 30000) {
                    str2 = null;
                }
                if (str2 == null) {
                    accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(this);
                    if (accessibilityNodeInfoM2366L != null) {
                        try {
                            strM4149u = m4149u(accessibilityNodeInfoM2366L, 0);
                            try {
                                accessibilityNodeInfoM2366L.recycle();
                            } catch (Exception unused12) {
                            }
                        } catch (Throwable th4) {
                            try {
                                accessibilityNodeInfoM2366L.recycle();
                            } catch (Exception unused13) {
                            }
                            throw th4;
                        }
                    }
                    str2 = strM4149u;
                }
            } else {
                if (jCurrentTimeMillis2 - this.f6886s > 30000) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = this.f6887t;
                    if (str2 != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(this);
                        if (accessibilityNodeInfoM2366L != null) {
                            strM4149u = m4149u(accessibilityNodeInfoM2366L, 0);
                            accessibilityNodeInfoM2366L.recycle();
                        }
                        str2 = strM4149u;
                    }
                }
            }
            if (str2 == null || AbstractC0437g.m1019r0(str2)) {
                return;
            }
            m4157H(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4162b(AccessibilityNodeInfo accessibilityNodeInfo, String str, int i4, int i5, int i6) {
        String str2;
        int i7;
        Iterable iterable;
        Iterable iterableM4591t;
        if (m4153B() && str.length() != 0 && SystemClock.uptimeMillis() >= this.f6874D) {
            SharedPreferences sharedPreferences = getSharedPreferences("FlutterSharedPreferences", 0);
            if (sharedPreferences.getBoolean("flutter.feature_quicksnippet_expander", false)) {
                String string = sharedPreferences.getString("flutter.feature_config_quicksnippet_snippets", "[{\"trigger\":\";shrug\",\"replacement\":\"¯\\\\_(ツ)_/¯\"},{\"trigger\":\";email\",\"replacement\":\"user@example.com\"},{\"trigger\":\";tel\",\"replacement\":\"123-456-7890\"}]");
                String str3 = string == null ? "" : string;
                if (str3.length() == 0) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                String string2 = AbstractC0437g.m1008E0(str3).toString();
                if (AbstractC0444n.m1036d0(string2, "[", false)) {
                    try {
                        JSONArray jSONArray = new JSONArray(string2);
                        int length = jSONArray.length();
                        for (int i8 = 0; i8 < length; i8++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i8);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("trigger", jSONObjectOptJSONObject.optString("t", ""));
                                String strOptString2 = jSONObjectOptJSONObject.optString("replacement", jSONObjectOptJSONObject.optString("r", ""));
                                AbstractC3284h.m5895b(strOptString);
                                if (strOptString.length() > 0) {
                                    AbstractC3284h.m5895b(strOptString2);
                                    if (strOptString2.length() > 0) {
                                        arrayList.add(new C2239f(strOptString, strOptString2));
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    } catch (Exception e2) {
                        Log.e("TapAccessibilityService", "Error parsing quicksnippets JSON", e2);
                    }
                }
                if (arrayList.isEmpty() && !AbstractC0444n.m1036d0(string2, "[", false)) {
                    Iterator it = AbstractC0437g.m1026y0(str3, new String[]{","}, 6).iterator();
                    while (it.hasNext()) {
                        List listM1026y0 = AbstractC0437g.m1026y0((String) it.next(), new String[]{"="}, 6);
                        if (listM1026y0.size() >= 2) {
                            String string3 = AbstractC0437g.m1008E0((String) listM1026y0.get(0)).toString();
                            int size = listM1026y0.size() - 1;
                            if (size <= 0) {
                                iterableM4591t = C2357t.f8136i;
                            } else {
                                if (size == 1) {
                                    iterableM4591t = AbstractC2350m.m4591t(AbstractC2349l.m4552X(listM1026y0));
                                } else {
                                    ArrayList arrayList2 = new ArrayList(size);
                                    if (listM1026y0 instanceof RandomAccess) {
                                        int size2 = listM1026y0.size();
                                        for (int i9 = 1; i9 < size2; i9++) {
                                            arrayList2.add(listM1026y0.get(i9));
                                        }
                                    } else {
                                        ListIterator listIterator = listM1026y0.listIterator(1);
                                        while (listIterator.hasNext()) {
                                            arrayList2.add(listIterator.next());
                                        }
                                    }
                                    iterable = arrayList2;
                                }
                                String strM4551W = AbstractC2349l.m4551W(iterable, "=", null, null, null, 62);
                                if (string3.length() <= 0 && strM4551W.length() > 0) {
                                    arrayList.add(new C2239f(string3, strM4551W));
                                }
                            }
                            iterable = iterableM4591t;
                            String strM4551W2 = AbstractC2349l.m4551W(iterable, "=", null, null, null, 62);
                            if (string3.length() <= 0) {
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (arrayList.size() > 1) {
                    AbstractC2354q.m4599K(arrayList, new C0110f(4));
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (1 <= i4 && i4 <= str.length()) {
                    linkedHashSet.add(Integer.valueOf(i4));
                }
                if (i5 >= 0 && i6 > 0 && 1 <= (i7 = i5 + i6) && i7 <= str.length()) {
                    linkedHashSet.add(Integer.valueOf(i7));
                }
                linkedHashSet.add(Integer.valueOf(str.length()));
                Iterator it2 = linkedHashSet.iterator();
                AbstractC3284h.m5897d(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next = it2.next();
                    AbstractC3284h.m5897d(next, "next(...)");
                    int iIntValue = ((Number) next).intValue();
                    int size3 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        i10++;
                        C2239f c2239f = (C2239f) arrayList.get(i10);
                        String str4 = (String) c2239f.f7683i;
                        String str5 = (String) c2239f.f7684j;
                        if (iIntValue >= str4.length() && AbstractC0444n.m1032Z(iIntValue - str4.length(), 0, str4.length(), str, str4, false)) {
                            int length2 = iIntValue - str4.length();
                            this.f6874D = SystemClock.uptimeMillis() + 350;
                            Object systemService = getSystemService("clipboard");
                            ClipData primaryClip = null;
                            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                            if (clipboardManager == null) {
                                str2 = "ACTION_ARGUMENT_SELECTION_END_INT";
                            } else {
                                try {
                                    primaryClip = clipboardManager.getPrimaryClip();
                                } catch (Exception unused) {
                                }
                                try {
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", length2);
                                    bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", iIntValue);
                                    if (accessibilityNodeInfo.performAction(131072, bundle)) {
                                        Object obj = C0291g0.f1161p;
                                        C0291g0.f1169x = System.currentTimeMillis() + 900;
                                        ClipData clipDataNewPlainText = ClipData.newPlainText("DroidLab Snippet", str5);
                                        int i11 = Build.VERSION.SDK_INT;
                                        if (i11 >= 33) {
                                            ClipDescription description = clipDataNewPlainText.getDescription();
                                            PersistableBundle persistableBundle = new PersistableBundle();
                                            str2 = "ACTION_ARGUMENT_SELECTION_END_INT";
                                            try {
                                                persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
                                                description.setExtras(persistableBundle);
                                            } catch (Exception e4) {
                                                e = e4;
                                                AbstractC0025a.m53o("Targeted snippet paste failed, falling back: ", e.getMessage(), "TapAccessibilityService");
                                            }
                                        } else {
                                            str2 = "ACTION_ARGUMENT_SELECTION_END_INT";
                                        }
                                        clipboardManager.setPrimaryClip(clipDataNewPlainText);
                                        if (accessibilityNodeInfo.performAction(32768)) {
                                            this.f6875E.postDelayed(new RunnableC0095V(primaryClip, 2, clipboardManager), 250L);
                                            return;
                                        }
                                        try {
                                            C0291g0.f1169x = System.currentTimeMillis() + 500;
                                            if (primaryClip != null) {
                                                clipboardManager.setPrimaryClip(primaryClip);
                                            } else if (i11 >= 28) {
                                                clipboardManager.clearPrimaryClip();
                                            }
                                        } catch (Exception unused2) {
                                        }
                                    } else {
                                        str2 = "ACTION_ARGUMENT_SELECTION_END_INT";
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    str2 = "ACTION_ARGUMENT_SELECTION_END_INT";
                                }
                            }
                            String strSubstring = str.substring(0, length2);
                            AbstractC3284h.m5897d(strSubstring, "substring(...)");
                            String strSubstring2 = str.substring(iIntValue);
                            AbstractC3284h.m5897d(strSubstring2, "substring(...)");
                            String strM59u = AbstractC0025a.m59u(strSubstring, str5, strSubstring2);
                            int length3 = str5.length() + length2;
                            Bundle bundle2 = new Bundle();
                            bundle2.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", strM59u);
                            accessibilityNodeInfo.performAction(2097152, bundle2);
                            Bundle bundle3 = new Bundle();
                            bundle3.putInt("ACTION_ARGUMENT_SELECTION_START_INT", length3);
                            bundle3.putInt(str2, length3);
                            accessibilityNodeInfo.performAction(131072, bundle3);
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0247  */
    /* JADX INFO: renamed from: d */
    public final void m4163d(AccessibilityEvent accessibilityEvent) {
        boolean z4;
        int callState;
        String lowerCase;
        String str;
        List<AccessibilityWindowInfo> windows;
        String str2;
        String strM4144p;
        AccessibilityNodeInfo accessibilityNodeInfoM2366L;
        String lowerCase2;
        String string;
        AccessibilityNodeInfo root;
        String string2;
        String lowerCase3;
        String lowerCase4;
        String lowerCase5;
        String lowerCase6;
        CharSequence charSequence;
        String string3;
        CharSequence charSequence2;
        String string4;
        CharSequence charSequence3;
        String string5;
        CharSequence charSequence4;
        String string6;
        String string7;
        try {
            if (m4153B()) {
                SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
                z4 = (sharedPreferences.getBoolean("feature_call_answered_alert", false) || sharedPreferences.getBoolean("feature_enabled_call_answered_alert", false)) ? true : getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_call_answered_alert", false);
            } else {
                z4 = false;
            }
            if (!z4) {
                if (!this.f6872B && !this.f6871A) {
                    return;
                }
                Log.d("DroidLab.CallAnswered", "Feature is disabled in settings. Resetting state.");
                this.f6872B = false;
                this.f6871A = false;
                return;
            }
            Object systemService = getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager != null) {
                try {
                    callState = telephonyManager.getCallState();
                } catch (SecurityException unused) {
                    callState = 0;
                }
            } else {
                callState = 0;
            }
            Object systemService2 = getSystemService("audio");
            AudioManager audioManager = systemService2 instanceof AudioManager ? (AudioManager) systemService2 : null;
            int mode = audioManager != null ? audioManager.getMode() : 0;
            boolean z5 = mode == 2 || mode == 3;
            CharSequence packageName = accessibilityEvent.getPackageName();
            if (packageName == null || (string7 = packageName.toString()) == null) {
                lowerCase = "";
            } else {
                lowerCase = string7.toLowerCase(Locale.ROOT);
                AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            }
            String str3 = "contacts";
            boolean z6 = z5;
            boolean z7 = AbstractC0437g.m1009h0(lowerCase, "dialer", false) || AbstractC0437g.m1009h0(lowerCase, "incall", false) || AbstractC0437g.m1009h0(lowerCase, "telecom", false) || AbstractC0437g.m1009h0(lowerCase, "phone", false) || AbstractC0437g.m1009h0(lowerCase, "call", false) || AbstractC0437g.m1009h0(lowerCase, "contacts", false);
            if (callState != 2 && !z6) {
                if (this.f6871A || this.f6872B) {
                    Log.d("DroidLab.CallAnswered", "Call state is IDLE/Inactive. Resetting call state.");
                    this.f6871A = false;
                    this.f6872B = false;
                    GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                    if (gestureDetectionService != null) {
                        gestureDetectionService.m4117x();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.f6871A) {
                Log.d("DroidLab.CallAnswered", "Telephony or audio state changed to active (Call active/dialing).");
                this.f6871A = true;
                GestureDetectionService gestureDetectionService2 = GestureDetectionService.f6738R0;
                if (gestureDetectionService2 != null) {
                    gestureDetectionService2.m4117x();
                }
            }
            if (!this.f6871A || this.f6872B) {
                return;
            }
            if (accessibilityEvent.getEventType() == 64 && z7) {
                Parcelable parcelableData = accessibilityEvent.getParcelableData();
                if (parcelableData instanceof Notification) {
                    Bundle bundle = ((Notification) parcelableData).extras;
                    if (bundle == null || (charSequence4 = bundle.getCharSequence("android.title")) == null || (string6 = charSequence4.toString()) == null) {
                        lowerCase3 = "";
                    } else {
                        lowerCase3 = string6.toLowerCase(Locale.ROOT);
                        AbstractC3284h.m5897d(lowerCase3, "toLowerCase(...)");
                    }
                    if (bundle == null || (charSequence3 = bundle.getCharSequence("android.text")) == null || (string5 = charSequence3.toString()) == null) {
                        str = "";
                        lowerCase4 = str;
                    } else {
                        str = "";
                        lowerCase4 = string5.toLowerCase(Locale.ROOT);
                        AbstractC3284h.m5897d(lowerCase4, "toLowerCase(...)");
                    }
                    if (bundle == null || (charSequence2 = bundle.getCharSequence("android.subText")) == null || (string4 = charSequence2.toString()) == null) {
                        lowerCase5 = str;
                    } else {
                        lowerCase5 = string4.toLowerCase(Locale.ROOT);
                        AbstractC3284h.m5897d(lowerCase5, "toLowerCase(...)");
                    }
                    if (bundle == null || (charSequence = bundle.getCharSequence("android.bigText")) == null || (string3 = charSequence.toString()) == null) {
                        lowerCase6 = str;
                    } else {
                        lowerCase6 = string3.toLowerCase(Locale.ROOT);
                        AbstractC3284h.m5897d(lowerCase6, "toLowerCase(...)");
                    }
                    String string8 = AbstractC0437g.m1008E0(lowerCase3 + " " + lowerCase4 + " " + lowerCase5 + " " + lowerCase6).toString();
                    if (string8.length() > 0) {
                        String lowerCase7 = string8.toLowerCase(Locale.ROOT);
                        AbstractC3284h.m5897d(lowerCase7, "toLowerCase(...)");
                        C0072s c0072sM1003a = C0436f.m1003a(new C0436f("\\b\\d?\\d:\\d\\d\\b"), lowerCase7);
                        if (c0072sM1003a != null) {
                            String strGroup = ((Matcher) c0072sM1003a.f200j).group();
                            AbstractC3284h.m5897d(strGroup, "group(...)");
                            List listM1026y0 = AbstractC0437g.m1026y0(strGroup, new String[]{":"}, 6);
                            if (listM1026y0.size() == 2) {
                                Integer numM1038f0 = AbstractC0444n.m1038f0((String) listM1026y0.get(0));
                                int iIntValue = numM1038f0 != null ? numM1038f0.intValue() : -1;
                                Integer numM1038f1 = AbstractC0444n.m1038f0((String) listM1026y0.get(1));
                                int iIntValue2 = numM1038f1 != null ? numM1038f1.intValue() : -1;
                                if (iIntValue == 0 && iIntValue2 >= 0 && iIntValue2 < 11) {
                                    Log.d("DroidLab.CallAnswered", "MATCHED Call Connected via Notification! Found text: '" + string8 + "'. Triggering alert.");
                                    this.f6872B = true;
                                    m4159K();
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    str3 = "contacts";
                    str = "";
                }
            } else {
                str3 = "contacts";
                str = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f6873C >= 1000) {
                this.f6873C = jCurrentTimeMillis;
                try {
                    windows = getWindows();
                } catch (Exception unused2) {
                    windows = null;
                }
                if (windows != null && !windows.isEmpty()) {
                    Iterator<AccessibilityWindowInfo> it = windows.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str2 = str3;
                            strM4144p = null;
                            break;
                        }
                        AccessibilityWindowInfo next = it.next();
                        String str4 = (String) this.f6883p.get(Integer.valueOf(next.getId()));
                        if (str4 == null) {
                            str4 = str;
                        }
                        String lowerCase8 = str4.toLowerCase(Locale.ROOT);
                        AbstractC3284h.m5897d(lowerCase8, "toLowerCase(...)");
                        try {
                            if (lowerCase8.length() <= 0 || AbstractC0437g.m1009h0(lowerCase8, "dialer", false) || AbstractC0437g.m1009h0(lowerCase8, "incall", false) || AbstractC0437g.m1009h0(lowerCase8, "telecom", false) || AbstractC0437g.m1009h0(lowerCase8, "phone", false) || AbstractC0437g.m1009h0(lowerCase8, "call", false)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                                if (AbstractC0437g.m1009h0(lowerCase8, str2, false) || AbstractC0437g.m1009h0(lowerCase8, "systemui", false)) {
                                }
                                str3 = str2;
                            }
                            root = next.getRoot();
                        } catch (Exception unused3) {
                            root = null;
                        }
                        if (root == null) {
                            continue;
                        } else {
                            CharSequence packageName2 = root.getPackageName();
                            if (packageName2 != null && (string2 = packageName2.toString()) != null) {
                                lowerCase8 = string2.toLowerCase(Locale.ROOT);
                                AbstractC3284h.m5897d(lowerCase8, "toLowerCase(...)");
                            }
                            boolean z8 = false;
                            if (!AbstractC0437g.m1009h0(lowerCase8, "dialer", false) && !AbstractC0437g.m1009h0(lowerCase8, "incall", false) && !AbstractC0437g.m1009h0(lowerCase8, "telecom", false) && !AbstractC0437g.m1009h0(lowerCase8, "phone", false) && !AbstractC0437g.m1009h0(lowerCase8, "call", false) && !AbstractC0437g.m1009h0(lowerCase8, str2, false)) {
                                if (AbstractC0437g.m1009h0(lowerCase8, "systemui", false)) {
                                    z8 = false;
                                } else {
                                    root.recycle();
                                }
                            }
                            try {
                                AbstractC0437g.m1009h0(lowerCase8, "systemui", z8);
                                strM4144p = m4144p(root);
                                if (strM4144p != null) {
                                    root.recycle();
                                    break;
                                }
                                root.recycle();
                            } catch (Throwable th) {
                                root.recycle();
                                throw th;
                            }
                        }
                        str3 = str2;
                    }
                } else {
                    str2 = str3;
                    strM4144p = null;
                    break;
                }
                if (strM4144p == null && (accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(this)) != null) {
                    CharSequence packageName3 = accessibilityNodeInfoM2366L.getPackageName();
                    if (packageName3 == null || (string = packageName3.toString()) == null) {
                        lowerCase2 = str;
                    } else {
                        lowerCase2 = string.toLowerCase(Locale.ROOT);
                        AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                    }
                    boolean z9 = false;
                    if (AbstractC0437g.m1009h0(lowerCase2, "dialer", false) || AbstractC0437g.m1009h0(lowerCase2, "incall", false) || AbstractC0437g.m1009h0(lowerCase2, "telecom", false) || AbstractC0437g.m1009h0(lowerCase2, "phone", false) || AbstractC0437g.m1009h0(lowerCase2, "call", false) || AbstractC0437g.m1009h0(lowerCase2, str2, false)) {
                        try {
                            AbstractC0437g.m1009h0(lowerCase2, "systemui", z9);
                            strM4144p = m4144p(accessibilityNodeInfoM2366L);
                            accessibilityNodeInfoM2366L.recycle();
                        } catch (Throwable th2) {
                            accessibilityNodeInfoM2366L.recycle();
                            throw th2;
                        }
                    } else if (AbstractC0437g.m1009h0(lowerCase2, "systemui", false)) {
                        z9 = false;
                        AbstractC0437g.m1009h0(lowerCase2, "systemui", z9);
                        strM4144p = m4144p(accessibilityNodeInfoM2366L);
                        accessibilityNodeInfoM2366L.recycle();
                    } else {
                        accessibilityNodeInfoM2366L.recycle();
                    }
                }
                if (strM4144p == null) {
                    Log.d("DroidLab.CallAnswered", "No connected indicator found in any interactive windows.");
                    return;
                }
                Log.d("DroidLab.CallAnswered", "MATCHED Call Connected Indicator! Found text: '" + strM4144p + "'. Triggering alert.");
                this.f6872B = true;
                m4159K();
            }
        } catch (Exception e2) {
            Log.e("DroidLab.CallAnswered", "Error in checkCallAnsweredState", e2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final EnumC0123l0 m4164e() {
        AccessibilityNodeInfo rootInActiveWindow;
        try {
            rootInActiveWindow = getRootInActiveWindow();
        } catch (Throwable unused) {
            rootInActiveWindow = null;
        }
        EnumC0123l0 enumC0123l0 = EnumC0123l0.f367m;
        if (rootInActiveWindow == null) {
            return enumC0123l0;
        }
        AccessibilityNodeInfo accessibilityNodeInfoM4148t = m4148t(rootInActiveWindow);
        if (accessibilityNodeInfoM4148t == null) {
            rootInActiveWindow.recycle();
            return enumC0123l0;
        }
        boolean z4 = false;
        boolean z5 = false;
        for (AccessibilityNodeInfo.AccessibilityAction accessibilityAction : accessibilityNodeInfoM4148t.getActionList()) {
            if (accessibilityAction.getId() == AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD.getId()) {
                z4 = true;
            }
            if (accessibilityAction.getId() == AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD.getId()) {
                z5 = true;
            }
        }
        accessibilityNodeInfoM4148t.recycle();
        if (!z4 && z5) {
            return EnumC0123l0.f364j;
        }
        if (z5 || !z4) {
            return (z4 || z5) ? EnumC0123l0.f365k : EnumC0123l0.f366l;
        }
        return EnumC0123l0.f363i;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4165f(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        CharSequence className = accessibilityNodeInfo.getClassName();
        if (className == null || (string = className.toString()) == null) {
            string = "";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        Log.d("DroidLab.ToggleLocation", "clickNodeOrTap target: class=" + string + ", text=" + ((Object) text) + ", bounds=" + rect + ", isClickable=" + accessibilityNodeInfo.isClickable() + ", isCheckable=" + accessibilityNodeInfo.isCheckable());
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        while (accessibilityNodeInfoObtain != null) {
            if (accessibilityNodeInfoObtain.isClickable() || accessibilityNodeInfoObtain.isCheckable()) {
                boolean zPerformAction = accessibilityNodeInfoObtain.performAction(16);
                Log.d("DroidLab.ToggleLocation", "performAction(ACTION_CLICK) on " + ((Object) accessibilityNodeInfoObtain.getClassName()) + " returned: " + zPerformAction);
                if (zPerformAction) {
                    accessibilityNodeInfoObtain.recycle();
                    return true;
                }
            }
            AccessibilityNodeInfo parent = accessibilityNodeInfoObtain.getParent();
            accessibilityNodeInfoObtain.recycle();
            accessibilityNodeInfoObtain = parent;
        }
        if (rect.width() <= 0 || rect.height() <= 0) {
            return false;
        }
        float fCenterX = (accessibilityNodeInfo.isCheckable() || AbstractC0437g.m1009h0(string, "Switch", true) || AbstractC0437g.m1009h0(string, "Toggle", true)) ? rect.centerX() : (rect.width() * 0.88f) + rect.left;
        float fCenterY = rect.centerY();
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Dispatching tap gesture at (", fCenterX, ", ", fCenterY, ") for class=");
        sbM5505c.append(string);
        Log.d("DroidLab.ToggleLocation", sbM5505c.toString());
        Path path = new Path();
        path.moveTo(fCenterX, fCenterY);
        dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 50L)).build(), null, null);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final String m4166g() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.f6885r;
        if (str == null || jCurrentTimeMillis - this.f6886s > 30000) {
            str = null;
        }
        String str2 = this.f6887t;
        if (str2 == null || jCurrentTimeMillis - this.f6888u > 30000) {
            str2 = null;
        }
        if (str == null) {
            str = str2;
        }
        if (str != null) {
            this.f6885r = null;
            this.f6886s = 0L;
            this.f6887t = null;
            this.f6888u = 0L;
        }
        return str;
    }

    /* JADX INFO: renamed from: h */
    public final void m4167h(long j4) {
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0119j0(this, 0), j4);
    }

    /* JADX INFO: renamed from: i */
    public final void m4168i() {
        try {
            AccessibilityServiceInfo serviceInfo = getServiceInfo();
            if (serviceInfo == null) {
                serviceInfo = new AccessibilityServiceInfo();
            }
            int i4 = serviceInfo.flags;
            if ((i4 & 32) != 0) {
                return;
            }
            serviceInfo.flags = i4 | 32;
            setServiceInfo(serviceInfo);
            Log.d("TapAccessibilityService", "FLAG_REQUEST_FILTER_KEY_EVENTS dynamically set on serviceInfo");
        } catch (Exception e2) {
            AbstractC0025a.m60v("Failed to ensure key filtering flag on serviceInfo: ", e2.getMessage(), "TapAccessibilityService");
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4169j(String str) {
        boolean zM4106m;
        if (str == null && (str = m4171y()) == null && (str = this.f6881n) == null) {
            return;
        }
        C0244W c0244wM4368w = C0244W.f925i.m4368w(this);
        if (!m4153B()) {
            c0244wM4368w.m590e();
            return;
        }
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null) {
            zM4106m = gestureDetectionService.m4106m(str);
        } else {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            zM4106m = AbstractC0437g.m1009h0(lowerCase, "camera", false);
        }
        if (getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_camera_toolkit", false) && zM4106m) {
            c0244wM4368w.m591f();
        } else {
            c0244wM4368w.m590e();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4170k(String str) {
        C0230S1 c0230s1 = C0230S1.f822D;
        if (!m4153B()) {
            if (c0230s1 != null) {
                c0230s1.m552e(false);
                return;
            }
            return;
        }
        if (str == null && (str = m4171y()) == null) {
            str = this.f6881n;
        }
        if (c0230s1 != null) {
            boolean z4 = str != null && c0230s1.f840o.contains(str);
            if (z4 != c0230s1.f848w) {
                c0230s1.f848w = z4;
                Log.d("ScrollAssistManager", "Foreground app: " + str + ", Whitelisted: " + z4);
            }
            c0230s1.m552e(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0210 A[Catch: all -> 0x001b, TryCatch #8 {all -> 0x001b, blocks: (B:5:0x000c, B:7:0x0016, B:13:0x0022, B:15:0x0028, B:16:0x0035, B:20:0x003f, B:48:0x00b6, B:74:0x011a, B:77:0x0123, B:79:0x0129, B:81:0x012f, B:83:0x013c, B:85:0x0144, B:87:0x014c, B:89:0x0154, B:91:0x015c, B:93:0x0164, B:102:0x017b, B:105:0x019a, B:131:0x021a, B:133:0x0220, B:135:0x0226, B:137:0x022c, B:142:0x023b, B:144:0x0245, B:147:0x024f, B:150:0x025f, B:152:0x0263, B:154:0x0269, B:156:0x026f, B:158:0x029d, B:160:0x02aa, B:162:0x02ae, B:163:0x02b1, B:165:0x02b5, B:167:0x02b9, B:169:0x02bf, B:171:0x02cb, B:172:0x02cd, B:173:0x02d0, B:175:0x02d4, B:177:0x02d8, B:185:0x02f3, B:180:0x02df, B:182:0x02eb, B:184:0x02f1, B:186:0x02f6, B:188:0x02fa, B:190:0x02fe, B:198:0x0319, B:193:0x0305, B:195:0x0311, B:197:0x0317, B:199:0x031c, B:201:0x0320, B:203:0x0324, B:229:0x0369, B:277:0x040f, B:296:0x0456, B:106:0x01a7, B:108:0x01ad, B:110:0x01b3, B:112:0x01b9, B:116:0x01c2, B:118:0x01cc, B:122:0x01d4, B:125:0x01dc, B:126:0x01ec, B:129:0x0204, B:130:0x0210, B:68:0x00fe, B:70:0x0104, B:72:0x010a, B:73:0x010d, B:51:0x00bd, B:58:0x00d3, B:60:0x00db, B:61:0x00e6, B:63:0x00ee, B:28:0x004e, B:30:0x0052, B:32:0x0056, B:34:0x005c, B:36:0x0062, B:40:0x0072, B:43:0x007e, B:47:0x008d, B:22:0x0043, B:282:0x0418, B:284:0x041e, B:286:0x0437, B:292:0x0442, B:215:0x033d, B:217:0x0343, B:219:0x0349, B:225:0x0354, B:234:0x0373, B:236:0x0379, B:239:0x038a, B:240:0x038e, B:242:0x0394, B:244:0x03a2, B:249:0x03ae, B:251:0x03b4, B:254:0x03bc, B:265:0x03dd, B:267:0x03eb, B:268:0x03f0, B:270:0x03f6, B:273:0x03fd, B:258:0x03c5, B:260:0x03cb), top: B:320:0x000c, inners: #0, #3, #9 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[Catch: all -> 0x001b, TryCatch #8 {all -> 0x001b, blocks: (B:5:0x000c, B:7:0x0016, B:13:0x0022, B:15:0x0028, B:16:0x0035, B:20:0x003f, B:48:0x00b6, B:74:0x011a, B:77:0x0123, B:79:0x0129, B:81:0x012f, B:83:0x013c, B:85:0x0144, B:87:0x014c, B:89:0x0154, B:91:0x015c, B:93:0x0164, B:102:0x017b, B:105:0x019a, B:131:0x021a, B:133:0x0220, B:135:0x0226, B:137:0x022c, B:142:0x023b, B:144:0x0245, B:147:0x024f, B:150:0x025f, B:152:0x0263, B:154:0x0269, B:156:0x026f, B:158:0x029d, B:160:0x02aa, B:162:0x02ae, B:163:0x02b1, B:165:0x02b5, B:167:0x02b9, B:169:0x02bf, B:171:0x02cb, B:172:0x02cd, B:173:0x02d0, B:175:0x02d4, B:177:0x02d8, B:185:0x02f3, B:180:0x02df, B:182:0x02eb, B:184:0x02f1, B:186:0x02f6, B:188:0x02fa, B:190:0x02fe, B:198:0x0319, B:193:0x0305, B:195:0x0311, B:197:0x0317, B:199:0x031c, B:201:0x0320, B:203:0x0324, B:229:0x0369, B:277:0x040f, B:296:0x0456, B:106:0x01a7, B:108:0x01ad, B:110:0x01b3, B:112:0x01b9, B:116:0x01c2, B:118:0x01cc, B:122:0x01d4, B:125:0x01dc, B:126:0x01ec, B:129:0x0204, B:130:0x0210, B:68:0x00fe, B:70:0x0104, B:72:0x010a, B:73:0x010d, B:51:0x00bd, B:58:0x00d3, B:60:0x00db, B:61:0x00e6, B:63:0x00ee, B:28:0x004e, B:30:0x0052, B:32:0x0056, B:34:0x005c, B:36:0x0062, B:40:0x0072, B:43:0x007e, B:47:0x008d, B:22:0x0043, B:282:0x0418, B:284:0x041e, B:286:0x0437, B:292:0x0442, B:215:0x033d, B:217:0x0343, B:219:0x0349, B:225:0x0354, B:234:0x0373, B:236:0x0379, B:239:0x038a, B:240:0x038e, B:242:0x0394, B:244:0x03a2, B:249:0x03ae, B:251:0x03b4, B:254:0x03bc, B:265:0x03dd, B:267:0x03eb, B:268:0x03f0, B:270:0x03f6, B:273:0x03fd, B:258:0x03c5, B:260:0x03cb), top: B:320:0x000c, inners: #0, #3, #9 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x03b4 A[Catch: all -> 0x03ac, TryCatch #9 {all -> 0x03ac, blocks: (B:234:0x0373, B:236:0x0379, B:239:0x038a, B:240:0x038e, B:242:0x0394, B:244:0x03a2, B:249:0x03ae, B:251:0x03b4, B:254:0x03bc, B:265:0x03dd, B:267:0x03eb, B:268:0x03f0, B:270:0x03f6, B:273:0x03fd, B:258:0x03c5, B:260:0x03cb), top: B:321:0x0373, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:258:0x03c5 A[Catch: all -> 0x03ac, TryCatch #9 {all -> 0x03ac, blocks: (B:234:0x0373, B:236:0x0379, B:239:0x038a, B:240:0x038e, B:242:0x0394, B:244:0x03a2, B:249:0x03ae, B:251:0x03b4, B:254:0x03bc, B:265:0x03dd, B:267:0x03eb, B:268:0x03f0, B:270:0x03f6, B:273:0x03fd, B:258:0x03c5, B:260:0x03cb), top: B:321:0x0373, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x03cb A[Catch: all -> 0x03ac, TryCatch #9 {all -> 0x03ac, blocks: (B:234:0x0373, B:236:0x0379, B:239:0x038a, B:240:0x038e, B:242:0x0394, B:244:0x03a2, B:249:0x03ae, B:251:0x03b4, B:254:0x03bc, B:265:0x03dd, B:267:0x03eb, B:268:0x03f0, B:270:0x03f6, B:273:0x03fd, B:258:0x03c5, B:260:0x03cb), top: B:321:0x0373, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:267:0x03eb A[Catch: all -> 0x03ac, TryCatch #9 {all -> 0x03ac, blocks: (B:234:0x0373, B:236:0x0379, B:239:0x038a, B:240:0x038e, B:242:0x0394, B:244:0x03a2, B:249:0x03ae, B:251:0x03b4, B:254:0x03bc, B:265:0x03dd, B:267:0x03eb, B:268:0x03f0, B:270:0x03f6, B:273:0x03fd, B:258:0x03c5, B:260:0x03cb), top: B:321:0x0373, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x03fd A[Catch: all -> 0x03ac, TRY_LEAVE, TryCatch #9 {all -> 0x03ac, blocks: (B:234:0x0373, B:236:0x0379, B:239:0x038a, B:240:0x038e, B:242:0x0394, B:244:0x03a2, B:249:0x03ae, B:251:0x03b4, B:254:0x03bc, B:265:0x03dd, B:267:0x03eb, B:268:0x03f0, B:270:0x03f6, B:273:0x03fd, B:258:0x03c5, B:260:0x03cb), top: B:321:0x0373, outer: #8 }] */
    @Override // android.accessibilityservice.AccessibilityService
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0230S1 c0230s1;
        String string;
        AccessibilityNodeInfo source;
        String string2;
        AccessibilityNodeInfo source2;
        CharSequence text;
        String string3;
        List<CharSequence> text2;
        String str;
        String strM4551W;
        int textSelectionStart;
        int textSelectionEnd;
        AccessibilityNodeInfo source3;
        String string4;
        C0279d3 c0279d3;
        C0343q2 c0343q2;
        C0340q c0340q;
        C0171D1 c0171d1;
        String str2;
        String string5;
        String lowerCase;
        String string6;
        if (accessibilityEvent == null) {
            return;
        }
        try {
            m4161a(accessibilityEvent);
            CharSequence packageName = accessibilityEvent.getPackageName();
            String string7 = packageName != null ? packageName.toString() : null;
            if (string7 != null && accessibilityEvent.getWindowId() != -1) {
                this.f6883p.put(Integer.valueOf(accessibilityEvent.getWindowId()), string7);
            }
            int eventType = accessibilityEvent.getEventType();
            boolean z4 = true;
            if (eventType != 1 && eventType != 2) {
                switch (eventType) {
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    case 16:
                    case 128:
                    case 256:
                    case 512:
                    case 1024:
                    case 4096:
                    case 8192:
                    case 262144:
                    case 524288:
                    case 1048576:
                    case 2097152:
                        System.currentTimeMillis();
                        break;
                }
            } else {
                System.currentTimeMillis();
            }
            if ((eventType == 1 || eventType == 1048576) && (c0230s1 = C0230S1.f822D) != null && c0230s1.f845t) {
                CharSequence packageName2 = accessibilityEvent.getPackageName();
                String string8 = packageName2 != null ? packageName2.toString() : null;
                boolean z5 = System.currentTimeMillis() - c0230s1.f842q < 300;
                if (!AbstractC3284h.m5894a(string8, getPackageName()) && !z5) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - c0230s1.f841p;
                    if (eventType == 1 || jCurrentTimeMillis > 130) {
                        Log.d("TapAccessibilityService", "User tap/touch detected during autoscroll (type: " + eventType + ", timeDiff: " + jCurrentTimeMillis + ", pkg: " + string8 + "). Stopping autoscroll.");
                        c0230s1.m555i();
                    }
                }
            }
            if (m4153B()) {
                SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
                if (sharedPreferences.getBoolean("feature_taptic_feel", false)) {
                    if (eventType != 1) {
                        if (eventType == 4096 && sharedPreferences.getBoolean("feature_config_taptic_feel_scroll_enabled", true)) {
                            m4160L(5L, 0.7d);
                        }
                    } else if (sharedPreferences.getBoolean("feature_config_taptic_feel_clicks_enabled", true)) {
                        m4160L(10L, 1.0d);
                    }
                }
            }
            if ((eventType == 32 || eventType == 2048) && f6869G != EnumC0121k0.f353i) {
                Handler handler = this.f6878k;
                RunnableC0136w runnableC0136w = this.f6879l;
                if (runnableC0136w != null) {
                    handler.removeCallbacks(runnableC0136w);
                }
                RunnableC0136w runnableC0136w2 = new RunnableC0136w(1, this);
                this.f6879l = runnableC0136w2;
                handler.postDelayed(runnableC0136w2, 250L);
            }
            m4163d(accessibilityEvent);
            C0932m c0932m = C0932m.f3607w;
            String str3 = "";
            if (c0932m != null) {
                CharSequence packageName3 = accessibilityEvent.getPackageName();
                if (packageName3 == null || (string6 = packageName3.toString()) == null) {
                    lowerCase = "";
                } else {
                    lowerCase = string6.toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                }
                if (AbstractC0437g.m1009h0(lowerCase, "dialer", false) || AbstractC0437g.m1009h0(lowerCase, "incall", false) || AbstractC0437g.m1009h0(lowerCase, "telecom", false) || AbstractC0437g.m1009h0(lowerCase, "phone", false) || AbstractC0437g.m1009h0(lowerCase, "call", false)) {
                    c0932m.m1745a();
                }
            }
            if (eventType == 1 || eventType == 8) {
                Handler handler2 = this.f6878k;
                RunnableC0083I runnableC0083I = this.f6884q;
                handler2.removeCallbacks(runnableC0083I);
                handler2.postDelayed(runnableC0083I, 150L);
            } else if (eventType == 32) {
                CharSequence packageName4 = accessibilityEvent.getPackageName();
                String string9 = packageName4 != null ? packageName4.toString() : null;
                CharSequence className = accessibilityEvent.getClassName();
                if (className == null || (string5 = className.toString()) == null) {
                    string5 = "";
                }
                if (string9 != null) {
                    if (!string9.equals(getPackageName()) || AbstractC0437g.m1009h0(string5, "MainActivity", false)) {
                        z4 = false;
                    }
                    boolean zM4137D = m4137D(string9);
                    if (!z4 && !zM4137D) {
                        m4169j(string9);
                        m4170k(string9);
                        new C0112g(this).m294f("app_foreground", string9);
                    }
                }
                m4139c();
                Handler handler3 = this.f6878k;
                RunnableC0083I runnableC0083I2 = this.f6884q;
                handler3.removeCallbacks(runnableC0083I2);
                handler3.postDelayed(runnableC0083I2, 150L);
                C0231S2 c0231s2M4366t = C0231S2.f852q.m4366t(this);
                C0228S c0228s = c0231s2M4366t.f858d;
                if (c0228s != null) {
                    c0231s2M4366t.f856b.post(new RunnableC0212N2(c0228s, 0));
                }
            } else if (eventType == 2048) {
                Handler handler4 = this.f6878k;
                RunnableC0083I runnableC0083I3 = this.f6884q;
                handler4.removeCallbacks(runnableC0083I3);
                handler4.postDelayed(runnableC0083I3, 150L);
            } else if (eventType == 4194304) {
                m4169j(null);
                m4170k(null);
                m4139c();
                Handler handler5 = this.f6878k;
                RunnableC0083I runnableC0083I4 = this.f6884q;
                handler5.removeCallbacks(runnableC0083I4);
                handler5.postDelayed(runnableC0083I4, 150L);
                C0231S2 c0231s2M4366t2 = C0231S2.f852q.m4366t(this);
                C0228S c0228s2 = c0231s2M4366t2.f858d;
                if (c0228s2 != null) {
                    c0231s2M4366t2.f856b.post(new RunnableC0212N2(c0228s2, 0));
                }
            }
            CharSequence packageName5 = accessibilityEvent.getPackageName();
            String string10 = packageName5 != null ? packageName5.toString() : null;
            CharSequence className2 = accessibilityEvent.getClassName();
            if (className2 == null || (string = className2.toString()) == null) {
                string = "";
            }
            if (string10 != null && (!string10.equals(getPackageName()) || AbstractC0437g.m1009h0(string, "MainActivity", false))) {
                boolean zM4136C = m4136C(string10);
                if (!string10.equals(getPackageName()) && !zM4136C && (str2 = this.f6881n) != null && !str2.equals(string10) && !m4136C(str2)) {
                    this.f6882o = str2;
                    C0127n0 c0127n0 = this.f6880m;
                    c0127n0.f374a.clear();
                    c0127n0.f375b = -1;
                    c0127n0.f377d = 0L;
                    c0127n0.f378e = false;
                    c0127n0.f379f = null;
                    Log.d("DroidLab.TextUndoManager", "History cleared");
                    Log.d("DroidLab.TapAccessibilityService", "Cleared undo history and updated previous package: " + str2 + " -> " + string10);
                }
                if (!zM4136C) {
                    boolean zM5894a = AbstractC3284h.m5894a(this.f6881n, string10);
                    this.f6881n = string10;
                    AbstractC2686a.m5182N(this, string10);
                    if (!zM5894a) {
                        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                        if (gestureDetectionService != null) {
                            gestureDetectionService.m4117x();
                        }
                        GestureDetectionService gestureDetectionService2 = GestureDetectionService.f6738R0;
                        if (gestureDetectionService2 != null && (c0171d1 = gestureDetectionService2.f6817x) != null) {
                            if (!AbstractC2686a.m5176F(string10) && !string10.equals(c0171d1.f469a.getPackageName())) {
                                c0171d1.f488t = string10;
                            }
                            c0171d1.m456h();
                        }
                        GestureDetectionService gestureDetectionService3 = GestureDetectionService.f6738R0;
                        if (gestureDetectionService3 != null && (c0340q = gestureDetectionService3.f6743C) != null) {
                            if (string10.length() != 0 && !string10.equals(c0340q.f1650a.getPackageName()) && !AbstractC2686a.m5176F(string10)) {
                                c0340q.f1663n = string10;
                            }
                            c0340q.m795g();
                        }
                        GestureDetectionService gestureDetectionService4 = GestureDetectionService.f6738R0;
                        if (gestureDetectionService4 != null && (c0343q2 = gestureDetectionService4.f6821z) != null) {
                            if (string10.length() != 0 && !string10.equals(c0343q2.f1667a.getPackageName()) && !AbstractC2686a.m5176F(string10)) {
                                c0343q2.f1688v = string10;
                            }
                            c0343q2.m821t();
                        }
                        GestureDetectionService gestureDetectionService5 = GestureDetectionService.f6738R0;
                        if (gestureDetectionService5 != null && (c0279d3 = gestureDetectionService5.f6749F) != null) {
                            c0279d3.m634E(string10);
                        }
                    }
                }
            }
            try {
                if (eventType == 8) {
                    try {
                        source = accessibilityEvent.getSource();
                    } catch (Throwable unused) {
                        source = null;
                    }
                    if (source == null) {
                        return;
                    }
                    try {
                        if (source.isEditable()) {
                            C0127n0 c0127n1 = this.f6880m;
                            c0127n1.f374a.clear();
                            c0127n1.f375b = -1;
                            c0127n1.f377d = 0L;
                            c0127n1.f378e = false;
                            c0127n1.f379f = null;
                            Log.d("DroidLab.TextUndoManager", "History cleared");
                            CharSequence text3 = source.getText();
                            if (text3 != null && (string2 = text3.toString()) != null) {
                                str3 = string2;
                            }
                            this.f6880m.m363b(source.getTextSelectionStart(), source.getTextSelectionEnd(), str3);
                        }
                        source.recycle();
                    } catch (Throwable th) {
                        try {
                            source.recycle();
                        } catch (Throwable unused2) {
                        }
                        throw th;
                    }
                } else if (eventType == 16) {
                    try {
                        source2 = accessibilityEvent.getSource();
                    } catch (Throwable unused3) {
                        source2 = null;
                    }
                    if (source2 == null) {
                        return;
                    }
                    try {
                        if (source2.isEditable()) {
                            text = source2.getText();
                            if (text != null) {
                                string3 = text.toString();
                            } else {
                                string3 = null;
                            }
                            if (string3 != null) {
                                text2 = accessibilityEvent.getText();
                                if (text2 != null) {
                                    str = "";
                                } else {
                                    str = "";
                                }
                            } else {
                                text2 = accessibilityEvent.getText();
                                if (text2 != null) {
                                    str = "";
                                } else {
                                    str = "";
                                }
                            }
                            textSelectionStart = source2.getTextSelectionStart();
                            textSelectionEnd = source2.getTextSelectionEnd();
                            if (source2.isEditable()) {
                                this.f6880m.m363b(textSelectionStart, textSelectionEnd, str);
                            }
                            if (accessibilityEvent.getAddedCount() == 0) {
                                m4162b(source2, str, textSelectionEnd, accessibilityEvent.getFromIndex(), accessibilityEvent.getAddedCount());
                            } else {
                                m4162b(source2, str, textSelectionEnd, accessibilityEvent.getFromIndex(), accessibilityEvent.getAddedCount());
                            }
                        } else {
                            List<AccessibilityNodeInfo.AccessibilityAction> actionList = source2.getActionList();
                            AbstractC3284h.m5897d(actionList, "getActionList(...)");
                            if (!actionList.isEmpty()) {
                                Iterator<T> it = actionList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = (AccessibilityNodeInfo.AccessibilityAction) it.next();
                                        if (accessibilityAction.getId() != 2097152 && accessibilityAction.getId() != 32768) {
                                        }
                                        text = source2.getText();
                                        if (text != null) {
                                            string3 = text.toString();
                                        } else {
                                            string3 = null;
                                        }
                                        if (string3 != null || string3.length() == 0) {
                                            text2 = accessibilityEvent.getText();
                                            if (text2 != null || (strM4551W = AbstractC2349l.m4551W(text2, "", null, null, null, 62)) == null) {
                                                str = "";
                                            } else {
                                                str = strM4551W;
                                            }
                                        } else {
                                            str = string3;
                                        }
                                        textSelectionStart = source2.getTextSelectionStart();
                                        textSelectionEnd = source2.getTextSelectionEnd();
                                        if (source2.isEditable()) {
                                            this.f6880m.m363b(textSelectionStart, textSelectionEnd, str);
                                        }
                                        if (accessibilityEvent.getAddedCount() == 0 || accessibilityEvent.getRemovedCount() <= 0) {
                                            m4162b(source2, str, textSelectionEnd, accessibilityEvent.getFromIndex(), accessibilityEvent.getAddedCount());
                                        }
                                    }
                                }
                            }
                        }
                        source2.recycle();
                    } catch (Throwable th2) {
                        try {
                            source2.recycle();
                        } catch (Throwable unused4) {
                        }
                        throw th2;
                    }
                } else {
                    if (eventType != 8192) {
                        return;
                    }
                    try {
                        source3 = accessibilityEvent.getSource();
                    } catch (Throwable unused5) {
                        source3 = null;
                    }
                    if (source3 == null) {
                        return;
                    }
                    try {
                        if (source3.isEditable()) {
                            CharSequence text4 = source3.getText();
                            if (text4 != null && (string4 = text4.toString()) != null) {
                                str3 = string4;
                            }
                            this.f6880m.m362a(source3.getTextSelectionStart(), source3.getTextSelectionEnd(), str3);
                        }
                        source3.recycle();
                    } catch (Throwable th3) {
                        try {
                            source3.recycle();
                        } catch (Throwable unused6) {
                        }
                        throw th3;
                    }
                }
            } catch (Throwable unused7) {
            }
        } catch (Throwable th4) {
            AbstractC0025a.m53o("Safe caught exception in onAccessibilityEvent: ", th4.getMessage(), "DroidLab.TapAccessibilityService");
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC3284h.m5898e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Log.d("DroidLab.TapAccessibilityService", "onConfigurationChanged: orientation=" + configuration.orientation);
        m4169j(this.f6881n);
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null) {
            gestureDetectionService.m4117x();
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            this.f6876i = new TextToSpeech(getApplicationContext(), this);
        } catch (Throwable th) {
            AbstractC0025a.m60v("Failed to init TextToSpeech: ", th.getMessage(), "TapAccessibilityService");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        TextToSpeech textToSpeech = this.f6876i;
        this.f6876i = null;
        this.f6877j = false;
        if (textToSpeech != null) {
            new Thread(new RunnableC0104c(4, textToSpeech), "TapA11y-TTS-Shutdown").start();
        }
        super.onDestroy();
        f6868F = null;
        try {
            GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
            if (gestureDetectionService != null) {
                gestureDetectionService.m4117x();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i4) {
        if (i4 == 0) {
            try {
                TextToSpeech textToSpeech = this.f6876i;
                if (textToSpeech != null) {
                    textToSpeech.setLanguage(Locale.getDefault());
                }
                this.f6877j = true;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
        try {
            TextToSpeech textToSpeech = this.f6876i;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:103:0x0140  */
    /* JADX WARN: Code duplicated, block: B:105:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x014f  */
    /* JADX WARN: Code duplicated, block: B:111:0x015c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0160  */
    /* JADX WARN: Code duplicated, block: B:114:0x0164  */
    /* JADX WARN: Code duplicated, block: B:118:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0174  */
    /* JADX WARN: Code duplicated, block: B:123:0x017e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:129:0x0198  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:138:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:145:0x0206  */
    /* JADX WARN: Code duplicated, block: B:147:0x020c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0217  */
    /* JADX WARN: Code duplicated, block: B:153:0x021d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0226  */
    /* JADX WARN: Code duplicated, block: B:158:0x022a  */
    /* JADX WARN: Code duplicated, block: B:159:0x022e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0232  */
    /* JADX WARN: Code duplicated, block: B:162:0x023a  */
    /* JADX WARN: Code duplicated, block: B:164:0x023e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0246  */
    /* JADX WARN: Code duplicated, block: B:167:0x0254 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x0265  */
    /* JADX WARN: Code duplicated, block: B:171:0x026d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0275  */
    /* JADX WARN: Code duplicated, block: B:176:0x0278  */
    /* JADX WARN: Code duplicated, block: B:177:0x027e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0286  */
    /* JADX WARN: Code duplicated, block: B:183:0x0290  */
    /* JADX WARN: Code duplicated, block: B:185:0x0298  */
    /* JADX WARN: Code duplicated, block: B:186:0x02a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:188:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:189:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:191:0x02be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:193:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:194:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:197:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:200:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:202:0x0302  */
    /* JADX WARN: Code duplicated, block: B:203:0x0306  */
    /* JADX WARN: Code duplicated, block: B:205:0x030a  */
    /* JADX WARN: Code duplicated, block: B:206:0x0314  */
    /* JADX WARN: Code duplicated, block: B:208:0x031a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0322  */
    /* JADX WARN: Code duplicated, block: B:211:0x0330 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x0341  */
    /* JADX WARN: Code duplicated, block: B:215:0x0349  */
    /* JADX WARN: Code duplicated, block: B:218:0x0351  */
    /* JADX WARN: Code duplicated, block: B:220:0x0354  */
    /* JADX WARN: Code duplicated, block: B:221:0x035a  */
    /* JADX WARN: Code duplicated, block: B:224:0x0362  */
    /* JADX WARN: Code duplicated, block: B:227:0x036c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0374  */
    /* JADX WARN: Code duplicated, block: B:230:0x037f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x0381  */
    /* JADX WARN: Code duplicated, block: B:232:0x038c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0397  */
    /* JADX WARN: Code duplicated, block: B:235:0x039a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x039c  */
    /* JADX WARN: Code duplicated, block: B:237:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:238:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:245:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:85:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    /* JADX WARN: Code duplicated, block: B:92:0x011b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0128  */
    /* JADX WARN: Code duplicated, block: B:96:0x012c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0130  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c6, code lost:
    
        r9 = false;
     */
    @Override // android.accessibilityservice.AccessibilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKeyEvent(KeyEvent keyEvent) {
        boolean z4;
        AudioManager audioManager;
        PowerManager powerManager;
        boolean zIsInteractive;
        int keyCode;
        boolean z5;
        long jUptimeMillis;
        Runnable runnable;
        final boolean zM780d;
        boolean zM780d2;
        long j4;
        boolean z6;
        Runnable runnable2;
        int i4;
        Runnable runnable3;
        final boolean zM780d3;
        boolean zM780d4;
        long j5;
        boolean z7;
        Runnable runnable4;
        int i5;
        Runnable runnable5;
        Runnable runnable6;
        Runnable runnable7;
        Runnable runnable8;
        Runnable runnable9;
        Runnable runnable10;
        GestureDetectionService gestureDetectionService;
        C0291g0 c0291g0;
        if (keyEvent != null) {
            boolean z8 = false;
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (gestureDetectionService = GestureDetectionService.f6738R0) != null && (c0291g0 = gestureDetectionService.f6745D) != null && c0291g0.f1178i != null) {
                c0291g0.m664b(false);
                return true;
            }
            final C0339p3 c0339p3M4370y = C0339p3.f1592d0.m4370y(this);
            Handler handler = c0339p3M4370y.f1622b;
            Context context = c0339p3M4370y.f1620a;
            if (context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false) && c0339p3M4370y.f1628f) {
                if (c0339p3M4370y.f1615V && AbstractC2686a.m5197l(context, "android.permission.READ_PHONE_STATE") == 0) {
                    Object systemService = context.getSystemService("phone");
                    TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
                    if ((telephonyManager != null ? telephonyManager.getCallState() : 0) == 0) {
                        if (c0339p3M4370y.f1616W) {
                            audioManager = c0339p3M4370y.f1626d;
                            if (audioManager == null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (!z4) {
                                powerManager = c0339p3M4370y.f1627e;
                                if (powerManager != null) {
                                    zIsInteractive = powerManager.isInteractive();
                                } else {
                                    zIsInteractive = true;
                                }
                                if (zIsInteractive) {
                                    if (!C0339p3.m780d(c0339p3M4370y.f1598E)) {
                                        z5 = true;
                                    } else if (keyCode == 24) {
                                        z5 = true;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z5) {
                                        jUptimeMillis = SystemClock.uptimeMillis();
                                        if (keyEvent.getAction() == 0) {
                                            if (keyEvent.getRepeatCount() > 0) {
                                                if (keyCode != 24) {
                                                    if (keyCode == 25) {
                                                        if (!C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                                            c0339p3M4370y.f1613T = true;
                                                            runnable9 = c0339p3M4370y.f1618Y;
                                                            if (runnable9 != null) {
                                                                handler.removeCallbacks(runnable9);
                                                            }
                                                            c0339p3M4370y.f1618Y = null;
                                                            runnable10 = c0339p3M4370y.f1621a0;
                                                            if (runnable10 != null) {
                                                                handler.removeCallbacks(runnable10);
                                                            }
                                                            c0339p3M4370y.f1621a0 = null;
                                                            c0339p3M4370y.f1609P = 0;
                                                            c0339p3M4370y.f1607N = 0L;
                                                            if (c0339p3M4370y.f1623b0 == null) {
                                                                c0339p3M4370y.m785g(25);
                                                            }
                                                        } else if (c0339p3M4370y.f1611R) {
                                                            c0339p3M4370y.m781a(25);
                                                        }
                                                    }
                                                } else if (!C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                                    c0339p3M4370y.f1612S = true;
                                                    runnable7 = c0339p3M4370y.f1617X;
                                                    if (runnable7 != null) {
                                                        handler.removeCallbacks(runnable7);
                                                    }
                                                    c0339p3M4370y.f1617X = null;
                                                    runnable8 = c0339p3M4370y.f1619Z;
                                                    if (runnable8 != null) {
                                                        handler.removeCallbacks(runnable8);
                                                    }
                                                    c0339p3M4370y.f1619Z = null;
                                                    c0339p3M4370y.f1608O = 0;
                                                    c0339p3M4370y.f1606M = 0L;
                                                    if (c0339p3M4370y.f1623b0 == null) {
                                                        c0339p3M4370y.m785g(24);
                                                    }
                                                } else if (c0339p3M4370y.f1610Q) {
                                                    c0339p3M4370y.m781a(24);
                                                }
                                            } else if (keyCode != 24) {
                                                c0339p3M4370y.f1604K = true;
                                                c0339p3M4370y.f1610Q = false;
                                                c0339p3M4370y.f1612S = false;
                                                runnable5 = c0339p3M4370y.f1617X;
                                                if (runnable5 != null) {
                                                    handler.removeCallbacks(runnable5);
                                                }
                                                c0339p3M4370y.f1617X = null;
                                                if (!c0339p3M4370y.f1605L) {
                                                    if (C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                                        final int i6 = 0;
                                                        Runnable runnable11 = new Runnable() { // from class: D2.m3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i6) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                            c0339p3.f1610Q = true;
                                                                            Runnable runnable12 = c0339p3.f1617X;
                                                                            if (runnable12 != null) {
                                                                                c0339p3.f1622b.removeCallbacks(runnable12);
                                                                            }
                                                                            c0339p3.f1617X = null;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                            c0339p4.f1612S = true;
                                                                            Runnable runnable13 = c0339p4.f1617X;
                                                                            if (runnable13 != null) {
                                                                                c0339p4.f1622b.removeCallbacks(runnable13);
                                                                            }
                                                                            c0339p4.f1617X = null;
                                                                            c0339p4.f1608O = 0;
                                                                            c0339p4.f1606M = 0L;
                                                                            c0339p4.m785g(24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                            c0339p5.f1611R = true;
                                                                            Runnable runnable14 = c0339p5.f1618Y;
                                                                            if (runnable14 != null) {
                                                                                c0339p5.f1622b.removeCallbacks(runnable14);
                                                                            }
                                                                            c0339p5.f1618Y = null;
                                                                            c0339p5.f1609P = 0;
                                                                            c0339p5.f1607N = 0L;
                                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                            c0339p6.f1613T = true;
                                                                            Runnable runnable15 = c0339p6.f1618Y;
                                                                            if (runnable15 != null) {
                                                                                c0339p6.f1622b.removeCallbacks(runnable15);
                                                                            }
                                                                            c0339p6.f1618Y = null;
                                                                            c0339p6.f1609P = 0;
                                                                            c0339p6.f1607N = 0L;
                                                                            c0339p6.m785g(25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                                        c0339p7.f1608O = 0;
                                                                        c0339p7.f1606M = 0L;
                                                                        c0339p7.f1617X = null;
                                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                                        c0339p8.f1609P = 0;
                                                                        c0339p8.f1607N = 0L;
                                                                        c0339p8.f1618Y = null;
                                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1619Z = runnable11;
                                                        handler.postDelayed(runnable11, c0339p3M4370y.f1601H);
                                                    } else {
                                                        final int i7 = 1;
                                                        Runnable runnable12 = new Runnable() { // from class: D2.m3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i7) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                            c0339p3.f1610Q = true;
                                                                            Runnable runnable13 = c0339p3.f1617X;
                                                                            if (runnable13 != null) {
                                                                                c0339p3.f1622b.removeCallbacks(runnable13);
                                                                            }
                                                                            c0339p3.f1617X = null;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                            c0339p4.f1612S = true;
                                                                            Runnable runnable14 = c0339p4.f1617X;
                                                                            if (runnable14 != null) {
                                                                                c0339p4.f1622b.removeCallbacks(runnable14);
                                                                            }
                                                                            c0339p4.f1617X = null;
                                                                            c0339p4.f1608O = 0;
                                                                            c0339p4.f1606M = 0L;
                                                                            c0339p4.m785g(24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                            c0339p5.f1611R = true;
                                                                            Runnable runnable15 = c0339p5.f1618Y;
                                                                            if (runnable15 != null) {
                                                                                c0339p5.f1622b.removeCallbacks(runnable15);
                                                                            }
                                                                            c0339p5.f1618Y = null;
                                                                            c0339p5.f1609P = 0;
                                                                            c0339p5.f1607N = 0L;
                                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                            c0339p6.f1613T = true;
                                                                            Runnable runnable16 = c0339p6.f1618Y;
                                                                            if (runnable16 != null) {
                                                                                c0339p6.f1622b.removeCallbacks(runnable16);
                                                                            }
                                                                            c0339p6.f1618Y = null;
                                                                            c0339p6.f1609P = 0;
                                                                            c0339p6.f1607N = 0L;
                                                                            c0339p6.m785g(25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                                        c0339p7.f1608O = 0;
                                                                        c0339p7.f1606M = 0L;
                                                                        c0339p7.f1617X = null;
                                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                                        c0339p8.f1609P = 0;
                                                                        c0339p8.f1607N = 0L;
                                                                        c0339p8.f1618Y = null;
                                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1619Z = runnable12;
                                                        handler.postDelayed(runnable12, c0339p3M4370y.f1601H);
                                                    }
                                                } else if (C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                                    final int i8 = 0;
                                                    Runnable runnable13 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i8) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable14 = c0339p3.f1617X;
                                                                        if (runnable14 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable14);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable15 = c0339p4.f1617X;
                                                                        if (runnable15 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable15);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable16 = c0339p5.f1618Y;
                                                                        if (runnable16 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable16);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable17 = c0339p6.f1618Y;
                                                                        if (runnable17 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable17);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1619Z = runnable13;
                                                    handler.postDelayed(runnable13, c0339p3M4370y.f1601H);
                                                } else {
                                                    final int i9 = 1;
                                                    Runnable runnable14 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i9) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable15 = c0339p3.f1617X;
                                                                        if (runnable15 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable15);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable16 = c0339p4.f1617X;
                                                                        if (runnable16 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable16);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable17 = c0339p5.f1618Y;
                                                                        if (runnable17 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable17);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable18 = c0339p6.f1618Y;
                                                                        if (runnable18 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable18);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1619Z = runnable14;
                                                    handler.postDelayed(runnable14, c0339p3M4370y.f1601H);
                                                }
                                            } else if (keyCode == 25) {
                                                c0339p3M4370y.f1605L = true;
                                                c0339p3M4370y.f1611R = false;
                                                c0339p3M4370y.f1613T = false;
                                                runnable6 = c0339p3M4370y.f1618Y;
                                                if (runnable6 != null) {
                                                    handler.removeCallbacks(runnable6);
                                                }
                                                c0339p3M4370y.f1618Y = null;
                                                if (!c0339p3M4370y.f1604K) {
                                                    if (C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                                        final int i10 = 2;
                                                        Runnable runnable15 = new Runnable() { // from class: D2.m3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i10) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                            c0339p3.f1610Q = true;
                                                                            Runnable runnable16 = c0339p3.f1617X;
                                                                            if (runnable16 != null) {
                                                                                c0339p3.f1622b.removeCallbacks(runnable16);
                                                                            }
                                                                            c0339p3.f1617X = null;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                            c0339p4.f1612S = true;
                                                                            Runnable runnable17 = c0339p4.f1617X;
                                                                            if (runnable17 != null) {
                                                                                c0339p4.f1622b.removeCallbacks(runnable17);
                                                                            }
                                                                            c0339p4.f1617X = null;
                                                                            c0339p4.f1608O = 0;
                                                                            c0339p4.f1606M = 0L;
                                                                            c0339p4.m785g(24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                            c0339p5.f1611R = true;
                                                                            Runnable runnable18 = c0339p5.f1618Y;
                                                                            if (runnable18 != null) {
                                                                                c0339p5.f1622b.removeCallbacks(runnable18);
                                                                            }
                                                                            c0339p5.f1618Y = null;
                                                                            c0339p5.f1609P = 0;
                                                                            c0339p5.f1607N = 0L;
                                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                            c0339p6.f1613T = true;
                                                                            Runnable runnable19 = c0339p6.f1618Y;
                                                                            if (runnable19 != null) {
                                                                                c0339p6.f1622b.removeCallbacks(runnable19);
                                                                            }
                                                                            c0339p6.f1618Y = null;
                                                                            c0339p6.f1609P = 0;
                                                                            c0339p6.f1607N = 0L;
                                                                            c0339p6.m785g(25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                                        c0339p7.f1608O = 0;
                                                                        c0339p7.f1606M = 0L;
                                                                        c0339p7.f1617X = null;
                                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                                        c0339p8.f1609P = 0;
                                                                        c0339p8.f1607N = 0L;
                                                                        c0339p8.f1618Y = null;
                                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1621a0 = runnable15;
                                                        handler.postDelayed(runnable15, c0339p3M4370y.f1601H);
                                                    } else {
                                                        final int i11 = 3;
                                                        Runnable runnable16 = new Runnable() { // from class: D2.m3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i11) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                            c0339p3.f1610Q = true;
                                                                            Runnable runnable17 = c0339p3.f1617X;
                                                                            if (runnable17 != null) {
                                                                                c0339p3.f1622b.removeCallbacks(runnable17);
                                                                            }
                                                                            c0339p3.f1617X = null;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                            c0339p4.f1612S = true;
                                                                            Runnable runnable18 = c0339p4.f1617X;
                                                                            if (runnable18 != null) {
                                                                                c0339p4.f1622b.removeCallbacks(runnable18);
                                                                            }
                                                                            c0339p4.f1617X = null;
                                                                            c0339p4.f1608O = 0;
                                                                            c0339p4.f1606M = 0L;
                                                                            c0339p4.m785g(24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                            c0339p5.f1611R = true;
                                                                            Runnable runnable19 = c0339p5.f1618Y;
                                                                            if (runnable19 != null) {
                                                                                c0339p5.f1622b.removeCallbacks(runnable19);
                                                                            }
                                                                            c0339p5.f1618Y = null;
                                                                            c0339p5.f1609P = 0;
                                                                            c0339p5.f1607N = 0L;
                                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                            c0339p6.f1613T = true;
                                                                            Runnable runnable110 = c0339p6.f1618Y;
                                                                            if (runnable110 != null) {
                                                                                c0339p6.f1622b.removeCallbacks(runnable110);
                                                                            }
                                                                            c0339p6.f1618Y = null;
                                                                            c0339p6.f1609P = 0;
                                                                            c0339p6.f1607N = 0L;
                                                                            c0339p6.m785g(25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                                        c0339p7.f1608O = 0;
                                                                        c0339p7.f1606M = 0L;
                                                                        c0339p7.f1617X = null;
                                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                                        c0339p8.f1609P = 0;
                                                                        c0339p8.f1607N = 0L;
                                                                        c0339p8.f1618Y = null;
                                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1621a0 = runnable16;
                                                        handler.postDelayed(runnable16, c0339p3M4370y.f1601H);
                                                    }
                                                } else if (C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                                    final int i12 = 2;
                                                    Runnable runnable17 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i12) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable18 = c0339p3.f1617X;
                                                                        if (runnable18 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable18);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable19 = c0339p4.f1617X;
                                                                        if (runnable19 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable19);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable110 = c0339p5.f1618Y;
                                                                        if (runnable110 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable110);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable111 = c0339p6.f1618Y;
                                                                        if (runnable111 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable111);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1621a0 = runnable17;
                                                    handler.postDelayed(runnable17, c0339p3M4370y.f1601H);
                                                } else {
                                                    final int i13 = 3;
                                                    Runnable runnable18 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i13) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable19 = c0339p3.f1617X;
                                                                        if (runnable19 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable19);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable110 = c0339p4.f1617X;
                                                                        if (runnable110 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable110);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable111 = c0339p5.f1618Y;
                                                                        if (runnable111 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable111);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable112 = c0339p6.f1618Y;
                                                                        if (runnable112 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable112);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1621a0 = runnable18;
                                                    handler.postDelayed(runnable18, c0339p3M4370y.f1601H);
                                                }
                                            }
                                            z8 = true;
                                        } else if (keyEvent.getAction() == 1) {
                                            c0339p3M4370y.m786h();
                                            if (keyCode != 24) {
                                                c0339p3M4370y.f1604K = false;
                                                runnable = c0339p3M4370y.f1619Z;
                                                if (runnable != null) {
                                                    handler.removeCallbacks(runnable);
                                                }
                                                c0339p3M4370y.f1619Z = null;
                                                if (c0339p3M4370y.f1614U) {
                                                    if (!c0339p3M4370y.f1605L) {
                                                        c0339p3M4370y.f1614U = false;
                                                    }
                                                } else if (c0339p3M4370y.f1612S) {
                                                    c0339p3M4370y.f1612S = false;
                                                    c0339p3M4370y.f1608O = 0;
                                                    c0339p3M4370y.f1606M = 0L;
                                                } else if (c0339p3M4370y.f1610Q) {
                                                    c0339p3M4370y.f1610Q = false;
                                                    c0339p3M4370y.f1608O = 0;
                                                    c0339p3M4370y.f1606M = 0L;
                                                } else {
                                                    zM780d = C0339p3.m780d(c0339p3M4370y.f1632j);
                                                    zM780d2 = C0339p3.m780d(c0339p3M4370y.f1635m);
                                                    if (zM780d) {
                                                        j4 = jUptimeMillis - c0339p3M4370y.f1606M;
                                                        if (1 <= j4) {
                                                            z6 = false;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        if (z6) {
                                                            c0339p3M4370y.f1608O++;
                                                        } else {
                                                            c0339p3M4370y.f1608O = 1;
                                                        }
                                                        c0339p3M4370y.f1606M = jUptimeMillis;
                                                        runnable2 = c0339p3M4370y.f1617X;
                                                        if (runnable2 != null) {
                                                            handler.removeCallbacks(runnable2);
                                                        }
                                                        c0339p3M4370y.f1617X = null;
                                                        i4 = c0339p3M4370y.f1608O;
                                                        if (i4 >= 3) {
                                                            c0339p3M4370y.f1608O = 0;
                                                            c0339p3M4370y.f1606M = 0L;
                                                            if (zM780d2) {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1635m, c0339p3M4370y.f1636n, c0339p3M4370y.f1637o, 24);
                                                            } else if (zM780d) {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                            } else {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1629g, c0339p3M4370y.f1630h, c0339p3M4370y.f1631i, 24);
                                                            }
                                                        } else if (i4 != 2) {
                                                            final int i14 = 4;
                                                            Runnable runnable19 = new Runnable() { // from class: D2.m3
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    switch (i14) {
                                                                        case 0:
                                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                                c0339p3.f1610Q = true;
                                                                                Runnable runnable110 = c0339p3.f1617X;
                                                                                if (runnable110 != null) {
                                                                                    c0339p3.f1622b.removeCallbacks(runnable110);
                                                                                }
                                                                                c0339p3.f1617X = null;
                                                                                c0339p3.f1608O = 0;
                                                                                c0339p3.f1606M = 0L;
                                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 1:
                                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                                c0339p4.f1612S = true;
                                                                                Runnable runnable111 = c0339p4.f1617X;
                                                                                if (runnable111 != null) {
                                                                                    c0339p4.f1622b.removeCallbacks(runnable111);
                                                                                }
                                                                                c0339p4.f1617X = null;
                                                                                c0339p4.f1608O = 0;
                                                                                c0339p4.f1606M = 0L;
                                                                                c0339p4.m785g(24);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                                c0339p5.f1611R = true;
                                                                                Runnable runnable112 = c0339p5.f1618Y;
                                                                                if (runnable112 != null) {
                                                                                    c0339p5.f1622b.removeCallbacks(runnable112);
                                                                                }
                                                                                c0339p5.f1618Y = null;
                                                                                c0339p5.f1609P = 0;
                                                                                c0339p5.f1607N = 0L;
                                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                                c0339p6.f1613T = true;
                                                                                Runnable runnable113 = c0339p6.f1618Y;
                                                                                if (runnable113 != null) {
                                                                                    c0339p6.f1622b.removeCallbacks(runnable113);
                                                                                }
                                                                                c0339p6.f1618Y = null;
                                                                                c0339p6.f1609P = 0;
                                                                                c0339p6.f1607N = 0L;
                                                                                c0339p6.m785g(25);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                                            c0339p7.f1608O = 0;
                                                                            c0339p7.f1606M = 0L;
                                                                            c0339p7.f1617X = null;
                                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                            break;
                                                                        default:
                                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                                            c0339p8.f1609P = 0;
                                                                            c0339p8.f1607N = 0L;
                                                                            c0339p8.f1618Y = null;
                                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                            c0339p3M4370y.f1617X = runnable19;
                                                            handler.postDelayed(runnable19, c0339p3M4370y.f1602I);
                                                        } else if (zM780d2) {
                                                            final int i15 = 0;
                                                            Runnable runnable20 = new Runnable() { // from class: D2.n3
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    switch (i15) {
                                                                        case 0:
                                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.f1617X = null;
                                                                            if (!zM780d) {
                                                                                c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                            } else {
                                                                                c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                            }
                                                                            break;
                                                                        default:
                                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                                            c0339p4.f1609P = 0;
                                                                            c0339p4.f1607N = 0L;
                                                                            c0339p4.f1618Y = null;
                                                                            if (!zM780d) {
                                                                                c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                            } else {
                                                                                c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                            c0339p3M4370y.f1617X = runnable20;
                                                            handler.postDelayed(runnable20, c0339p3M4370y.f1602I);
                                                        } else {
                                                            c0339p3M4370y.f1608O = 0;
                                                            c0339p3M4370y.f1606M = 0L;
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                        }
                                                    } else {
                                                        j4 = jUptimeMillis - c0339p3M4370y.f1606M;
                                                        if (1 <= j4) {
                                                            z6 = false;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        if (z6) {
                                                            c0339p3M4370y.f1608O++;
                                                        } else {
                                                            c0339p3M4370y.f1608O = 1;
                                                        }
                                                        c0339p3M4370y.f1606M = jUptimeMillis;
                                                        runnable2 = c0339p3M4370y.f1617X;
                                                        if (runnable2 != null) {
                                                            handler.removeCallbacks(runnable2);
                                                        }
                                                        c0339p3M4370y.f1617X = null;
                                                        i4 = c0339p3M4370y.f1608O;
                                                        if (i4 >= 3) {
                                                            c0339p3M4370y.f1608O = 0;
                                                            c0339p3M4370y.f1606M = 0L;
                                                            if (zM780d2) {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1635m, c0339p3M4370y.f1636n, c0339p3M4370y.f1637o, 24);
                                                            } else if (zM780d) {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                            } else {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1629g, c0339p3M4370y.f1630h, c0339p3M4370y.f1631i, 24);
                                                            }
                                                        } else if (i4 != 2) {
                                                            final int i16 = 4;
                                                            Runnable runnable110 = new Runnable() { // from class: D2.m3
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    switch (i16) {
                                                                        case 0:
                                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                                c0339p3.f1610Q = true;
                                                                                Runnable runnable111 = c0339p3.f1617X;
                                                                                if (runnable111 != null) {
                                                                                    c0339p3.f1622b.removeCallbacks(runnable111);
                                                                                }
                                                                                c0339p3.f1617X = null;
                                                                                c0339p3.f1608O = 0;
                                                                                c0339p3.f1606M = 0L;
                                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 1:
                                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                                c0339p4.f1612S = true;
                                                                                Runnable runnable112 = c0339p4.f1617X;
                                                                                if (runnable112 != null) {
                                                                                    c0339p4.f1622b.removeCallbacks(runnable112);
                                                                                }
                                                                                c0339p4.f1617X = null;
                                                                                c0339p4.f1608O = 0;
                                                                                c0339p4.f1606M = 0L;
                                                                                c0339p4.m785g(24);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                                c0339p5.f1611R = true;
                                                                                Runnable runnable113 = c0339p5.f1618Y;
                                                                                if (runnable113 != null) {
                                                                                    c0339p5.f1622b.removeCallbacks(runnable113);
                                                                                }
                                                                                c0339p5.f1618Y = null;
                                                                                c0339p5.f1609P = 0;
                                                                                c0339p5.f1607N = 0L;
                                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                                c0339p6.f1613T = true;
                                                                                Runnable runnable114 = c0339p6.f1618Y;
                                                                                if (runnable114 != null) {
                                                                                    c0339p6.f1622b.removeCallbacks(runnable114);
                                                                                }
                                                                                c0339p6.f1618Y = null;
                                                                                c0339p6.f1609P = 0;
                                                                                c0339p6.f1607N = 0L;
                                                                                c0339p6.m785g(25);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                                            c0339p7.f1608O = 0;
                                                                            c0339p7.f1606M = 0L;
                                                                            c0339p7.f1617X = null;
                                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                            break;
                                                                        default:
                                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                                            c0339p8.f1609P = 0;
                                                                            c0339p8.f1607N = 0L;
                                                                            c0339p8.f1618Y = null;
                                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                            c0339p3M4370y.f1617X = runnable110;
                                                            handler.postDelayed(runnable110, c0339p3M4370y.f1602I);
                                                        } else if (zM780d2) {
                                                            c0339p3M4370y.f1608O = 0;
                                                            c0339p3M4370y.f1606M = 0L;
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                        } else {
                                                            final int i17 = 0;
                                                            Runnable runnable21 = new Runnable() { // from class: D2.n3
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    switch (i17) {
                                                                        case 0:
                                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.f1617X = null;
                                                                            if (!zM780d) {
                                                                                c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                            } else {
                                                                                c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                            }
                                                                            break;
                                                                        default:
                                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                                            c0339p4.f1609P = 0;
                                                                            c0339p4.f1607N = 0L;
                                                                            c0339p4.f1618Y = null;
                                                                            if (!zM780d) {
                                                                                c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                            } else {
                                                                                c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                            c0339p3M4370y.f1617X = runnable21;
                                                            handler.postDelayed(runnable21, c0339p3M4370y.f1602I);
                                                        }
                                                    }
                                                }
                                            } else if (keyCode == 25) {
                                                c0339p3M4370y.f1605L = false;
                                                runnable3 = c0339p3M4370y.f1621a0;
                                                if (runnable3 != null) {
                                                    handler.removeCallbacks(runnable3);
                                                }
                                                c0339p3M4370y.f1621a0 = null;
                                                if (c0339p3M4370y.f1614U) {
                                                    if (!c0339p3M4370y.f1604K) {
                                                        c0339p3M4370y.f1614U = false;
                                                    }
                                                } else if (c0339p3M4370y.f1613T) {
                                                    c0339p3M4370y.f1613T = false;
                                                    c0339p3M4370y.f1609P = 0;
                                                    c0339p3M4370y.f1607N = 0L;
                                                } else if (c0339p3M4370y.f1611R) {
                                                    c0339p3M4370y.f1611R = false;
                                                    c0339p3M4370y.f1609P = 0;
                                                    c0339p3M4370y.f1607N = 0L;
                                                } else {
                                                    zM780d3 = C0339p3.m780d(c0339p3M4370y.f1644v);
                                                    zM780d4 = C0339p3.m780d(c0339p3M4370y.f1647y);
                                                    if (zM780d3) {
                                                        j5 = jUptimeMillis - c0339p3M4370y.f1607N;
                                                        if (1 <= j5) {
                                                            z7 = false;
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        if (z7) {
                                                            c0339p3M4370y.f1609P++;
                                                        } else {
                                                            c0339p3M4370y.f1609P = 1;
                                                        }
                                                        c0339p3M4370y.f1607N = jUptimeMillis;
                                                        runnable4 = c0339p3M4370y.f1618Y;
                                                        if (runnable4 != null) {
                                                            handler.removeCallbacks(runnable4);
                                                        }
                                                        c0339p3M4370y.f1618Y = null;
                                                        i5 = c0339p3M4370y.f1609P;
                                                        if (i5 >= 3) {
                                                            c0339p3M4370y.f1609P = 0;
                                                            c0339p3M4370y.f1607N = 0L;
                                                            if (zM780d4) {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1647y, c0339p3M4370y.f1648z, c0339p3M4370y.f1594A, 25);
                                                            } else if (zM780d3) {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                            } else {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1641s, c0339p3M4370y.f1642t, c0339p3M4370y.f1643u, 25);
                                                            }
                                                        } else if (i5 != 2) {
                                                            final int i18 = 5;
                                                            Runnable runnable22 = new Runnable() { // from class: D2.m3
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    switch (i18) {
                                                                        case 0:
                                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                                c0339p3.f1610Q = true;
                                                                                Runnable runnable111 = c0339p3.f1617X;
                                                                                if (runnable111 != null) {
                                                                                    c0339p3.f1622b.removeCallbacks(runnable111);
                                                                                }
                                                                                c0339p3.f1617X = null;
                                                                                c0339p3.f1608O = 0;
                                                                                c0339p3.f1606M = 0L;
                                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 1:
                                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                                c0339p4.f1612S = true;
                                                                                Runnable runnable112 = c0339p4.f1617X;
                                                                                if (runnable112 != null) {
                                                                                    c0339p4.f1622b.removeCallbacks(runnable112);
                                                                                }
                                                                                c0339p4.f1617X = null;
                                                                                c0339p4.f1608O = 0;
                                                                                c0339p4.f1606M = 0L;
                                                                                c0339p4.m785g(24);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                                c0339p5.f1611R = true;
                                                                                Runnable runnable113 = c0339p5.f1618Y;
                                                                                if (runnable113 != null) {
                                                                                    c0339p5.f1622b.removeCallbacks(runnable113);
                                                                                }
                                                                                c0339p5.f1618Y = null;
                                                                                c0339p5.f1609P = 0;
                                                                                c0339p5.f1607N = 0L;
                                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                                c0339p6.f1613T = true;
                                                                                Runnable runnable114 = c0339p6.f1618Y;
                                                                                if (runnable114 != null) {
                                                                                    c0339p6.f1622b.removeCallbacks(runnable114);
                                                                                }
                                                                                c0339p6.f1618Y = null;
                                                                                c0339p6.f1609P = 0;
                                                                                c0339p6.f1607N = 0L;
                                                                                c0339p6.m785g(25);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                                            c0339p7.f1608O = 0;
                                                                            c0339p7.f1606M = 0L;
                                                                            c0339p7.f1617X = null;
                                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                            break;
                                                                        default:
                                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                                            c0339p8.f1609P = 0;
                                                                            c0339p8.f1607N = 0L;
                                                                            c0339p8.f1618Y = null;
                                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                            c0339p3M4370y.f1618Y = runnable22;
                                                            handler.postDelayed(runnable22, c0339p3M4370y.f1602I);
                                                        } else if (zM780d4) {
                                                            final int i19 = 1;
                                                            Runnable runnable23 = new Runnable() { // from class: D2.n3
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    switch (i19) {
                                                                        case 0:
                                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.f1617X = null;
                                                                            if (!zM780d3) {
                                                                                c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                            } else {
                                                                                c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                            }
                                                                            break;
                                                                        default:
                                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                                            c0339p4.f1609P = 0;
                                                                            c0339p4.f1607N = 0L;
                                                                            c0339p4.f1618Y = null;
                                                                            if (!zM780d3) {
                                                                                c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                            } else {
                                                                                c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                            c0339p3M4370y.f1618Y = runnable23;
                                                            handler.postDelayed(runnable23, c0339p3M4370y.f1602I);
                                                        } else {
                                                            c0339p3M4370y.f1609P = 0;
                                                            c0339p3M4370y.f1607N = 0L;
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                        }
                                                    } else {
                                                        j5 = jUptimeMillis - c0339p3M4370y.f1607N;
                                                        if (1 <= j5) {
                                                            z7 = false;
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        if (z7) {
                                                            c0339p3M4370y.f1609P++;
                                                        } else {
                                                            c0339p3M4370y.f1609P = 1;
                                                        }
                                                        c0339p3M4370y.f1607N = jUptimeMillis;
                                                        runnable4 = c0339p3M4370y.f1618Y;
                                                        if (runnable4 != null) {
                                                            handler.removeCallbacks(runnable4);
                                                        }
                                                        c0339p3M4370y.f1618Y = null;
                                                        i5 = c0339p3M4370y.f1609P;
                                                        if (i5 >= 3) {
                                                            c0339p3M4370y.f1609P = 0;
                                                            c0339p3M4370y.f1607N = 0L;
                                                            if (zM780d4) {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1647y, c0339p3M4370y.f1648z, c0339p3M4370y.f1594A, 25);
                                                            } else if (zM780d3) {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                            } else {
                                                                c0339p3M4370y.m787i(c0339p3M4370y.f1641s, c0339p3M4370y.f1642t, c0339p3M4370y.f1643u, 25);
                                                            }
                                                        } else if (i5 != 2) {
                                                            final int i110 = 5;
                                                            Runnable runnable24 = new Runnable() { // from class: D2.m3
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    switch (i110) {
                                                                        case 0:
                                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                                c0339p3.f1610Q = true;
                                                                                Runnable runnable111 = c0339p3.f1617X;
                                                                                if (runnable111 != null) {
                                                                                    c0339p3.f1622b.removeCallbacks(runnable111);
                                                                                }
                                                                                c0339p3.f1617X = null;
                                                                                c0339p3.f1608O = 0;
                                                                                c0339p3.f1606M = 0L;
                                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 1:
                                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                                c0339p4.f1612S = true;
                                                                                Runnable runnable112 = c0339p4.f1617X;
                                                                                if (runnable112 != null) {
                                                                                    c0339p4.f1622b.removeCallbacks(runnable112);
                                                                                }
                                                                                c0339p4.f1617X = null;
                                                                                c0339p4.f1608O = 0;
                                                                                c0339p4.f1606M = 0L;
                                                                                c0339p4.m785g(24);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                                c0339p5.f1611R = true;
                                                                                Runnable runnable113 = c0339p5.f1618Y;
                                                                                if (runnable113 != null) {
                                                                                    c0339p5.f1622b.removeCallbacks(runnable113);
                                                                                }
                                                                                c0339p5.f1618Y = null;
                                                                                c0339p5.f1609P = 0;
                                                                                c0339p5.f1607N = 0L;
                                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                                c0339p6.f1613T = true;
                                                                                Runnable runnable114 = c0339p6.f1618Y;
                                                                                if (runnable114 != null) {
                                                                                    c0339p6.f1622b.removeCallbacks(runnable114);
                                                                                }
                                                                                c0339p6.f1618Y = null;
                                                                                c0339p6.f1609P = 0;
                                                                                c0339p6.f1607N = 0L;
                                                                                c0339p6.m785g(25);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                                            c0339p7.f1608O = 0;
                                                                            c0339p7.f1606M = 0L;
                                                                            c0339p7.f1617X = null;
                                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                            break;
                                                                        default:
                                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                                            c0339p8.f1609P = 0;
                                                                            c0339p8.f1607N = 0L;
                                                                            c0339p8.f1618Y = null;
                                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                            c0339p3M4370y.f1618Y = runnable24;
                                                            handler.postDelayed(runnable24, c0339p3M4370y.f1602I);
                                                        } else if (zM780d4) {
                                                            c0339p3M4370y.f1609P = 0;
                                                            c0339p3M4370y.f1607N = 0L;
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                        } else {
                                                            final int i111 = 1;
                                                            Runnable runnable25 = new Runnable() { // from class: D2.n3
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    switch (i111) {
                                                                        case 0:
                                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.f1617X = null;
                                                                            if (!zM780d3) {
                                                                                c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                            } else {
                                                                                c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                            }
                                                                            break;
                                                                        default:
                                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                                            c0339p4.f1609P = 0;
                                                                            c0339p4.f1607N = 0L;
                                                                            c0339p4.f1618Y = null;
                                                                            if (!zM780d3) {
                                                                                c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                            } else {
                                                                                c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                            c0339p3M4370y.f1618Y = runnable25;
                                                            handler.postDelayed(runnable25, c0339p3M4370y.f1602I);
                                                        }
                                                    }
                                                }
                                            }
                                            z8 = true;
                                        }
                                    }
                                }
                            }
                        } else {
                            powerManager = c0339p3M4370y.f1627e;
                            if (powerManager != null) {
                                zIsInteractive = powerManager.isInteractive();
                            } else {
                                zIsInteractive = true;
                            }
                            if (zIsInteractive) {
                                if (!C0339p3.m780d(c0339p3M4370y.f1598E)) {
                                    z5 = true;
                                } else if (keyCode == 24) {
                                    z5 = true;
                                } else {
                                    z5 = true;
                                }
                                if (z5) {
                                    jUptimeMillis = SystemClock.uptimeMillis();
                                    if (keyEvent.getAction() == 0) {
                                        if (keyEvent.getRepeatCount() > 0) {
                                            if (keyCode != 24) {
                                                if (keyCode == 25) {
                                                    if (!C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                                        c0339p3M4370y.f1613T = true;
                                                        runnable9 = c0339p3M4370y.f1618Y;
                                                        if (runnable9 != null) {
                                                            handler.removeCallbacks(runnable9);
                                                        }
                                                        c0339p3M4370y.f1618Y = null;
                                                        runnable10 = c0339p3M4370y.f1621a0;
                                                        if (runnable10 != null) {
                                                            handler.removeCallbacks(runnable10);
                                                        }
                                                        c0339p3M4370y.f1621a0 = null;
                                                        c0339p3M4370y.f1609P = 0;
                                                        c0339p3M4370y.f1607N = 0L;
                                                        if (c0339p3M4370y.f1623b0 == null) {
                                                            c0339p3M4370y.m785g(25);
                                                        }
                                                    } else if (c0339p3M4370y.f1611R) {
                                                        c0339p3M4370y.m781a(25);
                                                    }
                                                }
                                            } else if (!C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                                c0339p3M4370y.f1612S = true;
                                                runnable7 = c0339p3M4370y.f1617X;
                                                if (runnable7 != null) {
                                                    handler.removeCallbacks(runnable7);
                                                }
                                                c0339p3M4370y.f1617X = null;
                                                runnable8 = c0339p3M4370y.f1619Z;
                                                if (runnable8 != null) {
                                                    handler.removeCallbacks(runnable8);
                                                }
                                                c0339p3M4370y.f1619Z = null;
                                                c0339p3M4370y.f1608O = 0;
                                                c0339p3M4370y.f1606M = 0L;
                                                if (c0339p3M4370y.f1623b0 == null) {
                                                    c0339p3M4370y.m785g(24);
                                                }
                                            } else if (c0339p3M4370y.f1610Q) {
                                                c0339p3M4370y.m781a(24);
                                            }
                                        } else if (keyCode != 24) {
                                            c0339p3M4370y.f1604K = true;
                                            c0339p3M4370y.f1610Q = false;
                                            c0339p3M4370y.f1612S = false;
                                            runnable5 = c0339p3M4370y.f1617X;
                                            if (runnable5 != null) {
                                                handler.removeCallbacks(runnable5);
                                            }
                                            c0339p3M4370y.f1617X = null;
                                            if (!c0339p3M4370y.f1605L) {
                                                if (C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                                    final int i20 = 0;
                                                    Runnable runnable111 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i20) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable112 = c0339p3.f1617X;
                                                                        if (runnable112 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable112);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable113 = c0339p4.f1617X;
                                                                        if (runnable113 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable113);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable114 = c0339p5.f1618Y;
                                                                        if (runnable114 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable114);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable115 = c0339p6.f1618Y;
                                                                        if (runnable115 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable115);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1619Z = runnable111;
                                                    handler.postDelayed(runnable111, c0339p3M4370y.f1601H);
                                                } else {
                                                    final int i21 = 1;
                                                    Runnable runnable112 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i21) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable113 = c0339p3.f1617X;
                                                                        if (runnable113 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable113);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable114 = c0339p4.f1617X;
                                                                        if (runnable114 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable114);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable115 = c0339p5.f1618Y;
                                                                        if (runnable115 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable115);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable116 = c0339p6.f1618Y;
                                                                        if (runnable116 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable116);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1619Z = runnable112;
                                                    handler.postDelayed(runnable112, c0339p3M4370y.f1601H);
                                                }
                                            } else if (C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                                final int i22 = 0;
                                                Runnable runnable113 = new Runnable() { // from class: D2.m3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i22) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                    c0339p3.f1610Q = true;
                                                                    Runnable runnable114 = c0339p3.f1617X;
                                                                    if (runnable114 != null) {
                                                                        c0339p3.f1622b.removeCallbacks(runnable114);
                                                                    }
                                                                    c0339p3.f1617X = null;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                    c0339p4.f1612S = true;
                                                                    Runnable runnable115 = c0339p4.f1617X;
                                                                    if (runnable115 != null) {
                                                                        c0339p4.f1622b.removeCallbacks(runnable115);
                                                                    }
                                                                    c0339p4.f1617X = null;
                                                                    c0339p4.f1608O = 0;
                                                                    c0339p4.f1606M = 0L;
                                                                    c0339p4.m785g(24);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                C0339p3 c0339p5 = c0339p3M4370y;
                                                                if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                    c0339p5.f1611R = true;
                                                                    Runnable runnable116 = c0339p5.f1618Y;
                                                                    if (runnable116 != null) {
                                                                        c0339p5.f1622b.removeCallbacks(runnable116);
                                                                    }
                                                                    c0339p5.f1618Y = null;
                                                                    c0339p5.f1609P = 0;
                                                                    c0339p5.f1607N = 0L;
                                                                    c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                C0339p3 c0339p6 = c0339p3M4370y;
                                                                if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                    c0339p6.f1613T = true;
                                                                    Runnable runnable117 = c0339p6.f1618Y;
                                                                    if (runnable117 != null) {
                                                                        c0339p6.f1622b.removeCallbacks(runnable117);
                                                                    }
                                                                    c0339p6.f1618Y = null;
                                                                    c0339p6.f1609P = 0;
                                                                    c0339p6.f1607N = 0L;
                                                                    c0339p6.m785g(25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                C0339p3 c0339p7 = c0339p3M4370y;
                                                                c0339p7.f1608O = 0;
                                                                c0339p7.f1606M = 0L;
                                                                c0339p7.f1617X = null;
                                                                c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                break;
                                                            default:
                                                                C0339p3 c0339p8 = c0339p3M4370y;
                                                                c0339p8.f1609P = 0;
                                                                c0339p8.f1607N = 0L;
                                                                c0339p8.f1618Y = null;
                                                                c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1619Z = runnable113;
                                                handler.postDelayed(runnable113, c0339p3M4370y.f1601H);
                                            } else {
                                                final int i23 = 1;
                                                Runnable runnable114 = new Runnable() { // from class: D2.m3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i23) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                    c0339p3.f1610Q = true;
                                                                    Runnable runnable115 = c0339p3.f1617X;
                                                                    if (runnable115 != null) {
                                                                        c0339p3.f1622b.removeCallbacks(runnable115);
                                                                    }
                                                                    c0339p3.f1617X = null;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                    c0339p4.f1612S = true;
                                                                    Runnable runnable116 = c0339p4.f1617X;
                                                                    if (runnable116 != null) {
                                                                        c0339p4.f1622b.removeCallbacks(runnable116);
                                                                    }
                                                                    c0339p4.f1617X = null;
                                                                    c0339p4.f1608O = 0;
                                                                    c0339p4.f1606M = 0L;
                                                                    c0339p4.m785g(24);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                C0339p3 c0339p5 = c0339p3M4370y;
                                                                if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                    c0339p5.f1611R = true;
                                                                    Runnable runnable117 = c0339p5.f1618Y;
                                                                    if (runnable117 != null) {
                                                                        c0339p5.f1622b.removeCallbacks(runnable117);
                                                                    }
                                                                    c0339p5.f1618Y = null;
                                                                    c0339p5.f1609P = 0;
                                                                    c0339p5.f1607N = 0L;
                                                                    c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                C0339p3 c0339p6 = c0339p3M4370y;
                                                                if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                    c0339p6.f1613T = true;
                                                                    Runnable runnable118 = c0339p6.f1618Y;
                                                                    if (runnable118 != null) {
                                                                        c0339p6.f1622b.removeCallbacks(runnable118);
                                                                    }
                                                                    c0339p6.f1618Y = null;
                                                                    c0339p6.f1609P = 0;
                                                                    c0339p6.f1607N = 0L;
                                                                    c0339p6.m785g(25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                C0339p3 c0339p7 = c0339p3M4370y;
                                                                c0339p7.f1608O = 0;
                                                                c0339p7.f1606M = 0L;
                                                                c0339p7.f1617X = null;
                                                                c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                break;
                                                            default:
                                                                C0339p3 c0339p8 = c0339p3M4370y;
                                                                c0339p8.f1609P = 0;
                                                                c0339p8.f1607N = 0L;
                                                                c0339p8.f1618Y = null;
                                                                c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1619Z = runnable114;
                                                handler.postDelayed(runnable114, c0339p3M4370y.f1601H);
                                            }
                                        } else if (keyCode == 25) {
                                            c0339p3M4370y.f1605L = true;
                                            c0339p3M4370y.f1611R = false;
                                            c0339p3M4370y.f1613T = false;
                                            runnable6 = c0339p3M4370y.f1618Y;
                                            if (runnable6 != null) {
                                                handler.removeCallbacks(runnable6);
                                            }
                                            c0339p3M4370y.f1618Y = null;
                                            if (!c0339p3M4370y.f1604K) {
                                                if (C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                                    final int i112 = 2;
                                                    Runnable runnable115 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i112) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable116 = c0339p3.f1617X;
                                                                        if (runnable116 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable116);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable117 = c0339p4.f1617X;
                                                                        if (runnable117 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable117);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable118 = c0339p5.f1618Y;
                                                                        if (runnable118 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable118);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable119 = c0339p6.f1618Y;
                                                                        if (runnable119 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable119);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1621a0 = runnable115;
                                                    handler.postDelayed(runnable115, c0339p3M4370y.f1601H);
                                                } else {
                                                    final int i113 = 3;
                                                    Runnable runnable116 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i113) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable117 = c0339p3.f1617X;
                                                                        if (runnable117 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable117);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable118 = c0339p4.f1617X;
                                                                        if (runnable118 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable118);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable119 = c0339p5.f1618Y;
                                                                        if (runnable119 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable119);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable1110 = c0339p6.f1618Y;
                                                                        if (runnable1110 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable1110);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1621a0 = runnable116;
                                                    handler.postDelayed(runnable116, c0339p3M4370y.f1601H);
                                                }
                                            } else if (C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                                final int i114 = 2;
                                                Runnable runnable117 = new Runnable() { // from class: D2.m3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i114) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                    c0339p3.f1610Q = true;
                                                                    Runnable runnable118 = c0339p3.f1617X;
                                                                    if (runnable118 != null) {
                                                                        c0339p3.f1622b.removeCallbacks(runnable118);
                                                                    }
                                                                    c0339p3.f1617X = null;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                    c0339p4.f1612S = true;
                                                                    Runnable runnable119 = c0339p4.f1617X;
                                                                    if (runnable119 != null) {
                                                                        c0339p4.f1622b.removeCallbacks(runnable119);
                                                                    }
                                                                    c0339p4.f1617X = null;
                                                                    c0339p4.f1608O = 0;
                                                                    c0339p4.f1606M = 0L;
                                                                    c0339p4.m785g(24);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                C0339p3 c0339p5 = c0339p3M4370y;
                                                                if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                    c0339p5.f1611R = true;
                                                                    Runnable runnable1110 = c0339p5.f1618Y;
                                                                    if (runnable1110 != null) {
                                                                        c0339p5.f1622b.removeCallbacks(runnable1110);
                                                                    }
                                                                    c0339p5.f1618Y = null;
                                                                    c0339p5.f1609P = 0;
                                                                    c0339p5.f1607N = 0L;
                                                                    c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                C0339p3 c0339p6 = c0339p3M4370y;
                                                                if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                    c0339p6.f1613T = true;
                                                                    Runnable runnable1111 = c0339p6.f1618Y;
                                                                    if (runnable1111 != null) {
                                                                        c0339p6.f1622b.removeCallbacks(runnable1111);
                                                                    }
                                                                    c0339p6.f1618Y = null;
                                                                    c0339p6.f1609P = 0;
                                                                    c0339p6.f1607N = 0L;
                                                                    c0339p6.m785g(25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                C0339p3 c0339p7 = c0339p3M4370y;
                                                                c0339p7.f1608O = 0;
                                                                c0339p7.f1606M = 0L;
                                                                c0339p7.f1617X = null;
                                                                c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                break;
                                                            default:
                                                                C0339p3 c0339p8 = c0339p3M4370y;
                                                                c0339p8.f1609P = 0;
                                                                c0339p8.f1607N = 0L;
                                                                c0339p8.f1618Y = null;
                                                                c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1621a0 = runnable117;
                                                handler.postDelayed(runnable117, c0339p3M4370y.f1601H);
                                            } else {
                                                final int i115 = 3;
                                                Runnable runnable118 = new Runnable() { // from class: D2.m3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i115) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                    c0339p3.f1610Q = true;
                                                                    Runnable runnable119 = c0339p3.f1617X;
                                                                    if (runnable119 != null) {
                                                                        c0339p3.f1622b.removeCallbacks(runnable119);
                                                                    }
                                                                    c0339p3.f1617X = null;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                    c0339p4.f1612S = true;
                                                                    Runnable runnable1110 = c0339p4.f1617X;
                                                                    if (runnable1110 != null) {
                                                                        c0339p4.f1622b.removeCallbacks(runnable1110);
                                                                    }
                                                                    c0339p4.f1617X = null;
                                                                    c0339p4.f1608O = 0;
                                                                    c0339p4.f1606M = 0L;
                                                                    c0339p4.m785g(24);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                C0339p3 c0339p5 = c0339p3M4370y;
                                                                if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                    c0339p5.f1611R = true;
                                                                    Runnable runnable1111 = c0339p5.f1618Y;
                                                                    if (runnable1111 != null) {
                                                                        c0339p5.f1622b.removeCallbacks(runnable1111);
                                                                    }
                                                                    c0339p5.f1618Y = null;
                                                                    c0339p5.f1609P = 0;
                                                                    c0339p5.f1607N = 0L;
                                                                    c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                C0339p3 c0339p6 = c0339p3M4370y;
                                                                if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                    c0339p6.f1613T = true;
                                                                    Runnable runnable1112 = c0339p6.f1618Y;
                                                                    if (runnable1112 != null) {
                                                                        c0339p6.f1622b.removeCallbacks(runnable1112);
                                                                    }
                                                                    c0339p6.f1618Y = null;
                                                                    c0339p6.f1609P = 0;
                                                                    c0339p6.f1607N = 0L;
                                                                    c0339p6.m785g(25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                C0339p3 c0339p7 = c0339p3M4370y;
                                                                c0339p7.f1608O = 0;
                                                                c0339p7.f1606M = 0L;
                                                                c0339p7.f1617X = null;
                                                                c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                break;
                                                            default:
                                                                C0339p3 c0339p8 = c0339p3M4370y;
                                                                c0339p8.f1609P = 0;
                                                                c0339p8.f1607N = 0L;
                                                                c0339p8.f1618Y = null;
                                                                c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1621a0 = runnable118;
                                                handler.postDelayed(runnable118, c0339p3M4370y.f1601H);
                                            }
                                        }
                                        z8 = true;
                                    } else if (keyEvent.getAction() == 1) {
                                        c0339p3M4370y.m786h();
                                        if (keyCode != 24) {
                                            c0339p3M4370y.f1604K = false;
                                            runnable = c0339p3M4370y.f1619Z;
                                            if (runnable != null) {
                                                handler.removeCallbacks(runnable);
                                            }
                                            c0339p3M4370y.f1619Z = null;
                                            if (c0339p3M4370y.f1614U) {
                                                if (!c0339p3M4370y.f1605L) {
                                                    c0339p3M4370y.f1614U = false;
                                                }
                                            } else if (c0339p3M4370y.f1612S) {
                                                c0339p3M4370y.f1612S = false;
                                                c0339p3M4370y.f1608O = 0;
                                                c0339p3M4370y.f1606M = 0L;
                                            } else if (c0339p3M4370y.f1610Q) {
                                                c0339p3M4370y.f1610Q = false;
                                                c0339p3M4370y.f1608O = 0;
                                                c0339p3M4370y.f1606M = 0L;
                                            } else {
                                                zM780d = C0339p3.m780d(c0339p3M4370y.f1632j);
                                                zM780d2 = C0339p3.m780d(c0339p3M4370y.f1635m);
                                                if (zM780d) {
                                                    j4 = jUptimeMillis - c0339p3M4370y.f1606M;
                                                    if (1 <= j4) {
                                                        z6 = false;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    if (z6) {
                                                        c0339p3M4370y.f1608O++;
                                                    } else {
                                                        c0339p3M4370y.f1608O = 1;
                                                    }
                                                    c0339p3M4370y.f1606M = jUptimeMillis;
                                                    runnable2 = c0339p3M4370y.f1617X;
                                                    if (runnable2 != null) {
                                                        handler.removeCallbacks(runnable2);
                                                    }
                                                    c0339p3M4370y.f1617X = null;
                                                    i4 = c0339p3M4370y.f1608O;
                                                    if (i4 >= 3) {
                                                        c0339p3M4370y.f1608O = 0;
                                                        c0339p3M4370y.f1606M = 0L;
                                                        if (zM780d2) {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1635m, c0339p3M4370y.f1636n, c0339p3M4370y.f1637o, 24);
                                                        } else if (zM780d) {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                        } else {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1629g, c0339p3M4370y.f1630h, c0339p3M4370y.f1631i, 24);
                                                        }
                                                    } else if (i4 != 2) {
                                                        final int i116 = 4;
                                                        Runnable runnable119 = new Runnable() { // from class: D2.m3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i116) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                            c0339p3.f1610Q = true;
                                                                            Runnable runnable1110 = c0339p3.f1617X;
                                                                            if (runnable1110 != null) {
                                                                                c0339p3.f1622b.removeCallbacks(runnable1110);
                                                                            }
                                                                            c0339p3.f1617X = null;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                            c0339p4.f1612S = true;
                                                                            Runnable runnable1111 = c0339p4.f1617X;
                                                                            if (runnable1111 != null) {
                                                                                c0339p4.f1622b.removeCallbacks(runnable1111);
                                                                            }
                                                                            c0339p4.f1617X = null;
                                                                            c0339p4.f1608O = 0;
                                                                            c0339p4.f1606M = 0L;
                                                                            c0339p4.m785g(24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                            c0339p5.f1611R = true;
                                                                            Runnable runnable1112 = c0339p5.f1618Y;
                                                                            if (runnable1112 != null) {
                                                                                c0339p5.f1622b.removeCallbacks(runnable1112);
                                                                            }
                                                                            c0339p5.f1618Y = null;
                                                                            c0339p5.f1609P = 0;
                                                                            c0339p5.f1607N = 0L;
                                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                            c0339p6.f1613T = true;
                                                                            Runnable runnable1113 = c0339p6.f1618Y;
                                                                            if (runnable1113 != null) {
                                                                                c0339p6.f1622b.removeCallbacks(runnable1113);
                                                                            }
                                                                            c0339p6.f1618Y = null;
                                                                            c0339p6.f1609P = 0;
                                                                            c0339p6.f1607N = 0L;
                                                                            c0339p6.m785g(25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                                        c0339p7.f1608O = 0;
                                                                        c0339p7.f1606M = 0L;
                                                                        c0339p7.f1617X = null;
                                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                                        c0339p8.f1609P = 0;
                                                                        c0339p8.f1607N = 0L;
                                                                        c0339p8.f1618Y = null;
                                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1617X = runnable119;
                                                        handler.postDelayed(runnable119, c0339p3M4370y.f1602I);
                                                    } else if (zM780d2) {
                                                        c0339p3M4370y.f1608O = 0;
                                                        c0339p3M4370y.f1606M = 0L;
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                    } else {
                                                        final int i117 = 0;
                                                        Runnable runnable26 = new Runnable() { // from class: D2.n3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i117) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.f1617X = null;
                                                                        if (!zM780d) {
                                                                            c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                        } else {
                                                                            c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                        }
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        c0339p4.f1609P = 0;
                                                                        c0339p4.f1607N = 0L;
                                                                        c0339p4.f1618Y = null;
                                                                        if (!zM780d) {
                                                                            c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                        } else {
                                                                            c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1617X = runnable26;
                                                        handler.postDelayed(runnable26, c0339p3M4370y.f1602I);
                                                    }
                                                } else {
                                                    j4 = jUptimeMillis - c0339p3M4370y.f1606M;
                                                    if (1 <= j4) {
                                                        z6 = false;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    if (z6) {
                                                        c0339p3M4370y.f1608O++;
                                                    } else {
                                                        c0339p3M4370y.f1608O = 1;
                                                    }
                                                    c0339p3M4370y.f1606M = jUptimeMillis;
                                                    runnable2 = c0339p3M4370y.f1617X;
                                                    if (runnable2 != null) {
                                                        handler.removeCallbacks(runnable2);
                                                    }
                                                    c0339p3M4370y.f1617X = null;
                                                    i4 = c0339p3M4370y.f1608O;
                                                    if (i4 >= 3) {
                                                        c0339p3M4370y.f1608O = 0;
                                                        c0339p3M4370y.f1606M = 0L;
                                                        if (zM780d2) {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1635m, c0339p3M4370y.f1636n, c0339p3M4370y.f1637o, 24);
                                                        } else if (zM780d) {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                        } else {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1629g, c0339p3M4370y.f1630h, c0339p3M4370y.f1631i, 24);
                                                        }
                                                    } else if (i4 != 2) {
                                                        final int i118 = 4;
                                                        Runnable runnable1110 = new Runnable() { // from class: D2.m3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i118) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                            c0339p3.f1610Q = true;
                                                                            Runnable runnable1111 = c0339p3.f1617X;
                                                                            if (runnable1111 != null) {
                                                                                c0339p3.f1622b.removeCallbacks(runnable1111);
                                                                            }
                                                                            c0339p3.f1617X = null;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                            c0339p4.f1612S = true;
                                                                            Runnable runnable1112 = c0339p4.f1617X;
                                                                            if (runnable1112 != null) {
                                                                                c0339p4.f1622b.removeCallbacks(runnable1112);
                                                                            }
                                                                            c0339p4.f1617X = null;
                                                                            c0339p4.f1608O = 0;
                                                                            c0339p4.f1606M = 0L;
                                                                            c0339p4.m785g(24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                            c0339p5.f1611R = true;
                                                                            Runnable runnable1113 = c0339p5.f1618Y;
                                                                            if (runnable1113 != null) {
                                                                                c0339p5.f1622b.removeCallbacks(runnable1113);
                                                                            }
                                                                            c0339p5.f1618Y = null;
                                                                            c0339p5.f1609P = 0;
                                                                            c0339p5.f1607N = 0L;
                                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                            c0339p6.f1613T = true;
                                                                            Runnable runnable1114 = c0339p6.f1618Y;
                                                                            if (runnable1114 != null) {
                                                                                c0339p6.f1622b.removeCallbacks(runnable1114);
                                                                            }
                                                                            c0339p6.f1618Y = null;
                                                                            c0339p6.f1609P = 0;
                                                                            c0339p6.f1607N = 0L;
                                                                            c0339p6.m785g(25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                                        c0339p7.f1608O = 0;
                                                                        c0339p7.f1606M = 0L;
                                                                        c0339p7.f1617X = null;
                                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                                        c0339p8.f1609P = 0;
                                                                        c0339p8.f1607N = 0L;
                                                                        c0339p8.f1618Y = null;
                                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1617X = runnable1110;
                                                        handler.postDelayed(runnable1110, c0339p3M4370y.f1602I);
                                                    } else if (zM780d2) {
                                                        c0339p3M4370y.f1608O = 0;
                                                        c0339p3M4370y.f1606M = 0L;
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                    } else {
                                                        final int i119 = 0;
                                                        Runnable runnable27 = new Runnable() { // from class: D2.n3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i119) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.f1617X = null;
                                                                        if (!zM780d) {
                                                                            c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                        } else {
                                                                            c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                        }
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        c0339p4.f1609P = 0;
                                                                        c0339p4.f1607N = 0L;
                                                                        c0339p4.f1618Y = null;
                                                                        if (!zM780d) {
                                                                            c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                        } else {
                                                                            c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1617X = runnable27;
                                                        handler.postDelayed(runnable27, c0339p3M4370y.f1602I);
                                                    }
                                                }
                                            }
                                        } else if (keyCode == 25) {
                                            c0339p3M4370y.f1605L = false;
                                            runnable3 = c0339p3M4370y.f1621a0;
                                            if (runnable3 != null) {
                                                handler.removeCallbacks(runnable3);
                                            }
                                            c0339p3M4370y.f1621a0 = null;
                                            if (c0339p3M4370y.f1614U) {
                                                if (!c0339p3M4370y.f1604K) {
                                                    c0339p3M4370y.f1614U = false;
                                                }
                                            } else if (c0339p3M4370y.f1613T) {
                                                c0339p3M4370y.f1613T = false;
                                                c0339p3M4370y.f1609P = 0;
                                                c0339p3M4370y.f1607N = 0L;
                                            } else if (c0339p3M4370y.f1611R) {
                                                c0339p3M4370y.f1611R = false;
                                                c0339p3M4370y.f1609P = 0;
                                                c0339p3M4370y.f1607N = 0L;
                                            } else {
                                                zM780d3 = C0339p3.m780d(c0339p3M4370y.f1644v);
                                                zM780d4 = C0339p3.m780d(c0339p3M4370y.f1647y);
                                                if (zM780d3) {
                                                    j5 = jUptimeMillis - c0339p3M4370y.f1607N;
                                                    if (1 <= j5) {
                                                        z7 = false;
                                                    } else {
                                                        z7 = false;
                                                    }
                                                    if (z7) {
                                                        c0339p3M4370y.f1609P++;
                                                    } else {
                                                        c0339p3M4370y.f1609P = 1;
                                                    }
                                                    c0339p3M4370y.f1607N = jUptimeMillis;
                                                    runnable4 = c0339p3M4370y.f1618Y;
                                                    if (runnable4 != null) {
                                                        handler.removeCallbacks(runnable4);
                                                    }
                                                    c0339p3M4370y.f1618Y = null;
                                                    i5 = c0339p3M4370y.f1609P;
                                                    if (i5 >= 3) {
                                                        c0339p3M4370y.f1609P = 0;
                                                        c0339p3M4370y.f1607N = 0L;
                                                        if (zM780d4) {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1647y, c0339p3M4370y.f1648z, c0339p3M4370y.f1594A, 25);
                                                        } else if (zM780d3) {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                        } else {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1641s, c0339p3M4370y.f1642t, c0339p3M4370y.f1643u, 25);
                                                        }
                                                    } else if (i5 != 2) {
                                                        final int i1110 = 5;
                                                        Runnable runnable28 = new Runnable() { // from class: D2.m3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i1110) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                            c0339p3.f1610Q = true;
                                                                            Runnable runnable1111 = c0339p3.f1617X;
                                                                            if (runnable1111 != null) {
                                                                                c0339p3.f1622b.removeCallbacks(runnable1111);
                                                                            }
                                                                            c0339p3.f1617X = null;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                            c0339p4.f1612S = true;
                                                                            Runnable runnable1112 = c0339p4.f1617X;
                                                                            if (runnable1112 != null) {
                                                                                c0339p4.f1622b.removeCallbacks(runnable1112);
                                                                            }
                                                                            c0339p4.f1617X = null;
                                                                            c0339p4.f1608O = 0;
                                                                            c0339p4.f1606M = 0L;
                                                                            c0339p4.m785g(24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                            c0339p5.f1611R = true;
                                                                            Runnable runnable1113 = c0339p5.f1618Y;
                                                                            if (runnable1113 != null) {
                                                                                c0339p5.f1622b.removeCallbacks(runnable1113);
                                                                            }
                                                                            c0339p5.f1618Y = null;
                                                                            c0339p5.f1609P = 0;
                                                                            c0339p5.f1607N = 0L;
                                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                            c0339p6.f1613T = true;
                                                                            Runnable runnable1114 = c0339p6.f1618Y;
                                                                            if (runnable1114 != null) {
                                                                                c0339p6.f1622b.removeCallbacks(runnable1114);
                                                                            }
                                                                            c0339p6.f1618Y = null;
                                                                            c0339p6.f1609P = 0;
                                                                            c0339p6.f1607N = 0L;
                                                                            c0339p6.m785g(25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                                        c0339p7.f1608O = 0;
                                                                        c0339p7.f1606M = 0L;
                                                                        c0339p7.f1617X = null;
                                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                                        c0339p8.f1609P = 0;
                                                                        c0339p8.f1607N = 0L;
                                                                        c0339p8.f1618Y = null;
                                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1618Y = runnable28;
                                                        handler.postDelayed(runnable28, c0339p3M4370y.f1602I);
                                                    } else if (zM780d4) {
                                                        c0339p3M4370y.f1609P = 0;
                                                        c0339p3M4370y.f1607N = 0L;
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                    } else {
                                                        final int i1111 = 1;
                                                        Runnable runnable29 = new Runnable() { // from class: D2.n3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i1111) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.f1617X = null;
                                                                        if (!zM780d3) {
                                                                            c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                        } else {
                                                                            c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                        }
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        c0339p4.f1609P = 0;
                                                                        c0339p4.f1607N = 0L;
                                                                        c0339p4.f1618Y = null;
                                                                        if (!zM780d3) {
                                                                            c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                        } else {
                                                                            c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1618Y = runnable29;
                                                        handler.postDelayed(runnable29, c0339p3M4370y.f1602I);
                                                    }
                                                } else {
                                                    j5 = jUptimeMillis - c0339p3M4370y.f1607N;
                                                    if (1 <= j5) {
                                                        z7 = false;
                                                    } else {
                                                        z7 = false;
                                                    }
                                                    if (z7) {
                                                        c0339p3M4370y.f1609P++;
                                                    } else {
                                                        c0339p3M4370y.f1609P = 1;
                                                    }
                                                    c0339p3M4370y.f1607N = jUptimeMillis;
                                                    runnable4 = c0339p3M4370y.f1618Y;
                                                    if (runnable4 != null) {
                                                        handler.removeCallbacks(runnable4);
                                                    }
                                                    c0339p3M4370y.f1618Y = null;
                                                    i5 = c0339p3M4370y.f1609P;
                                                    if (i5 >= 3) {
                                                        c0339p3M4370y.f1609P = 0;
                                                        c0339p3M4370y.f1607N = 0L;
                                                        if (zM780d4) {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1647y, c0339p3M4370y.f1648z, c0339p3M4370y.f1594A, 25);
                                                        } else if (zM780d3) {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                        } else {
                                                            c0339p3M4370y.m787i(c0339p3M4370y.f1641s, c0339p3M4370y.f1642t, c0339p3M4370y.f1643u, 25);
                                                        }
                                                    } else if (i5 != 2) {
                                                        final int i1112 = 5;
                                                        Runnable runnable210 = new Runnable() { // from class: D2.m3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i1112) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                            c0339p3.f1610Q = true;
                                                                            Runnable runnable1111 = c0339p3.f1617X;
                                                                            if (runnable1111 != null) {
                                                                                c0339p3.f1622b.removeCallbacks(runnable1111);
                                                                            }
                                                                            c0339p3.f1617X = null;
                                                                            c0339p3.f1608O = 0;
                                                                            c0339p3.f1606M = 0L;
                                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                            c0339p4.f1612S = true;
                                                                            Runnable runnable1112 = c0339p4.f1617X;
                                                                            if (runnable1112 != null) {
                                                                                c0339p4.f1622b.removeCallbacks(runnable1112);
                                                                            }
                                                                            c0339p4.f1617X = null;
                                                                            c0339p4.f1608O = 0;
                                                                            c0339p4.f1606M = 0L;
                                                                            c0339p4.m785g(24);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                            c0339p5.f1611R = true;
                                                                            Runnable runnable1113 = c0339p5.f1618Y;
                                                                            if (runnable1113 != null) {
                                                                                c0339p5.f1622b.removeCallbacks(runnable1113);
                                                                            }
                                                                            c0339p5.f1618Y = null;
                                                                            c0339p5.f1609P = 0;
                                                                            c0339p5.f1607N = 0L;
                                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                            c0339p6.f1613T = true;
                                                                            Runnable runnable1114 = c0339p6.f1618Y;
                                                                            if (runnable1114 != null) {
                                                                                c0339p6.f1622b.removeCallbacks(runnable1114);
                                                                            }
                                                                            c0339p6.f1618Y = null;
                                                                            c0339p6.f1609P = 0;
                                                                            c0339p6.f1607N = 0L;
                                                                            c0339p6.m785g(25);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                                        c0339p7.f1608O = 0;
                                                                        c0339p7.f1606M = 0L;
                                                                        c0339p7.f1617X = null;
                                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                                        c0339p8.f1609P = 0;
                                                                        c0339p8.f1607N = 0L;
                                                                        c0339p8.f1618Y = null;
                                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1618Y = runnable210;
                                                        handler.postDelayed(runnable210, c0339p3M4370y.f1602I);
                                                    } else if (zM780d4) {
                                                        c0339p3M4370y.f1609P = 0;
                                                        c0339p3M4370y.f1607N = 0L;
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                    } else {
                                                        final int i1113 = 1;
                                                        Runnable runnable211 = new Runnable() { // from class: D2.n3
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                switch (i1113) {
                                                                    case 0:
                                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.f1617X = null;
                                                                        if (!zM780d3) {
                                                                            c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                        } else {
                                                                            c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                        }
                                                                        break;
                                                                    default:
                                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                                        c0339p4.f1609P = 0;
                                                                        c0339p4.f1607N = 0L;
                                                                        c0339p4.f1618Y = null;
                                                                        if (!zM780d3) {
                                                                            c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                        } else {
                                                                            c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        c0339p3M4370y.f1618Y = runnable211;
                                                        handler.postDelayed(runnable211, c0339p3M4370y.f1602I);
                                                    }
                                                }
                                            }
                                        }
                                        z8 = true;
                                    }
                                }
                            }
                        }
                    }
                } else if (c0339p3M4370y.f1616W) {
                    try {
                        audioManager = c0339p3M4370y.f1626d;
                        if (audioManager == null && audioManager.isMusicActive()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } catch (Exception unused) {
                    }
                    if (!z4) {
                        powerManager = c0339p3M4370y.f1627e;
                        if (powerManager != null) {
                            zIsInteractive = powerManager.isInteractive();
                        } else {
                            zIsInteractive = true;
                        }
                        if (zIsInteractive && ((keyCode = keyEvent.getKeyCode()) == 24 || keyCode == 25)) {
                            if (!C0339p3.m780d(c0339p3M4370y.f1598E)) {
                                z5 = true;
                            } else if (keyCode == 24) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (z5) {
                                jUptimeMillis = SystemClock.uptimeMillis();
                                if (keyEvent.getAction() == 0) {
                                    if (keyEvent.getRepeatCount() > 0) {
                                        if (keyCode != 24) {
                                            if (keyCode == 25) {
                                                if (!C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                                    c0339p3M4370y.f1613T = true;
                                                    runnable9 = c0339p3M4370y.f1618Y;
                                                    if (runnable9 != null) {
                                                        handler.removeCallbacks(runnable9);
                                                    }
                                                    c0339p3M4370y.f1618Y = null;
                                                    runnable10 = c0339p3M4370y.f1621a0;
                                                    if (runnable10 != null) {
                                                        handler.removeCallbacks(runnable10);
                                                    }
                                                    c0339p3M4370y.f1621a0 = null;
                                                    c0339p3M4370y.f1609P = 0;
                                                    c0339p3M4370y.f1607N = 0L;
                                                    if (c0339p3M4370y.f1623b0 == null) {
                                                        c0339p3M4370y.m785g(25);
                                                    }
                                                } else if (c0339p3M4370y.f1611R && c0339p3M4370y.f1597D) {
                                                    c0339p3M4370y.m781a(25);
                                                }
                                            }
                                        } else if (!C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                            c0339p3M4370y.f1612S = true;
                                            runnable7 = c0339p3M4370y.f1617X;
                                            if (runnable7 != null) {
                                                handler.removeCallbacks(runnable7);
                                            }
                                            c0339p3M4370y.f1617X = null;
                                            runnable8 = c0339p3M4370y.f1619Z;
                                            if (runnable8 != null) {
                                                handler.removeCallbacks(runnable8);
                                            }
                                            c0339p3M4370y.f1619Z = null;
                                            c0339p3M4370y.f1608O = 0;
                                            c0339p3M4370y.f1606M = 0L;
                                            if (c0339p3M4370y.f1623b0 == null) {
                                                c0339p3M4370y.m785g(24);
                                            }
                                        } else if (c0339p3M4370y.f1610Q && c0339p3M4370y.f1640r) {
                                            c0339p3M4370y.m781a(24);
                                        }
                                    } else if (keyCode != 24) {
                                        c0339p3M4370y.f1604K = true;
                                        c0339p3M4370y.f1610Q = false;
                                        c0339p3M4370y.f1612S = false;
                                        runnable5 = c0339p3M4370y.f1617X;
                                        if (runnable5 != null) {
                                            handler.removeCallbacks(runnable5);
                                        }
                                        c0339p3M4370y.f1617X = null;
                                        if (!c0339p3M4370y.f1605L && C0339p3.m780d(c0339p3M4370y.f1598E)) {
                                            c0339p3M4370y.m782b();
                                            c0339p3M4370y.f1614U = true;
                                            c0339p3M4370y.m788j();
                                        } else if (C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                            final int i24 = 0;
                                            Runnable runnable1111 = new Runnable() { // from class: D2.m3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i24) {
                                                        case 0:
                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                c0339p3.f1610Q = true;
                                                                Runnable runnable1112 = c0339p3.f1617X;
                                                                if (runnable1112 != null) {
                                                                    c0339p3.f1622b.removeCallbacks(runnable1112);
                                                                }
                                                                c0339p3.f1617X = null;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                c0339p4.f1612S = true;
                                                                Runnable runnable1113 = c0339p4.f1617X;
                                                                if (runnable1113 != null) {
                                                                    c0339p4.f1622b.removeCallbacks(runnable1113);
                                                                }
                                                                c0339p4.f1617X = null;
                                                                c0339p4.f1608O = 0;
                                                                c0339p4.f1606M = 0L;
                                                                c0339p4.m785g(24);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                c0339p5.f1611R = true;
                                                                Runnable runnable1114 = c0339p5.f1618Y;
                                                                if (runnable1114 != null) {
                                                                    c0339p5.f1622b.removeCallbacks(runnable1114);
                                                                }
                                                                c0339p5.f1618Y = null;
                                                                c0339p5.f1609P = 0;
                                                                c0339p5.f1607N = 0L;
                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                c0339p6.f1613T = true;
                                                                Runnable runnable1115 = c0339p6.f1618Y;
                                                                if (runnable1115 != null) {
                                                                    c0339p6.f1622b.removeCallbacks(runnable1115);
                                                                }
                                                                c0339p6.f1618Y = null;
                                                                c0339p6.f1609P = 0;
                                                                c0339p6.f1607N = 0L;
                                                                c0339p6.m785g(25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                            c0339p7.f1608O = 0;
                                                            c0339p7.f1606M = 0L;
                                                            c0339p7.f1617X = null;
                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                            break;
                                                        default:
                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                            c0339p8.f1609P = 0;
                                                            c0339p8.f1607N = 0L;
                                                            c0339p8.f1618Y = null;
                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                            break;
                                                    }
                                                }
                                            };
                                            c0339p3M4370y.f1619Z = runnable1111;
                                            handler.postDelayed(runnable1111, c0339p3M4370y.f1601H);
                                        } else {
                                            final int i25 = 1;
                                            Runnable runnable1112 = new Runnable() { // from class: D2.m3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i25) {
                                                        case 0:
                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                c0339p3.f1610Q = true;
                                                                Runnable runnable1113 = c0339p3.f1617X;
                                                                if (runnable1113 != null) {
                                                                    c0339p3.f1622b.removeCallbacks(runnable1113);
                                                                }
                                                                c0339p3.f1617X = null;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                c0339p4.f1612S = true;
                                                                Runnable runnable1114 = c0339p4.f1617X;
                                                                if (runnable1114 != null) {
                                                                    c0339p4.f1622b.removeCallbacks(runnable1114);
                                                                }
                                                                c0339p4.f1617X = null;
                                                                c0339p4.f1608O = 0;
                                                                c0339p4.f1606M = 0L;
                                                                c0339p4.m785g(24);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                c0339p5.f1611R = true;
                                                                Runnable runnable1115 = c0339p5.f1618Y;
                                                                if (runnable1115 != null) {
                                                                    c0339p5.f1622b.removeCallbacks(runnable1115);
                                                                }
                                                                c0339p5.f1618Y = null;
                                                                c0339p5.f1609P = 0;
                                                                c0339p5.f1607N = 0L;
                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                c0339p6.f1613T = true;
                                                                Runnable runnable1116 = c0339p6.f1618Y;
                                                                if (runnable1116 != null) {
                                                                    c0339p6.f1622b.removeCallbacks(runnable1116);
                                                                }
                                                                c0339p6.f1618Y = null;
                                                                c0339p6.f1609P = 0;
                                                                c0339p6.f1607N = 0L;
                                                                c0339p6.m785g(25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                            c0339p7.f1608O = 0;
                                                            c0339p7.f1606M = 0L;
                                                            c0339p7.f1617X = null;
                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                            break;
                                                        default:
                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                            c0339p8.f1609P = 0;
                                                            c0339p8.f1607N = 0L;
                                                            c0339p8.f1618Y = null;
                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                            break;
                                                    }
                                                }
                                            };
                                            c0339p3M4370y.f1619Z = runnable1112;
                                            handler.postDelayed(runnable1112, c0339p3M4370y.f1601H);
                                        }
                                    } else if (keyCode == 25) {
                                        c0339p3M4370y.f1605L = true;
                                        c0339p3M4370y.f1611R = false;
                                        c0339p3M4370y.f1613T = false;
                                        runnable6 = c0339p3M4370y.f1618Y;
                                        if (runnable6 != null) {
                                            handler.removeCallbacks(runnable6);
                                        }
                                        c0339p3M4370y.f1618Y = null;
                                        if (!c0339p3M4370y.f1604K && C0339p3.m780d(c0339p3M4370y.f1598E)) {
                                            c0339p3M4370y.m782b();
                                            c0339p3M4370y.f1614U = true;
                                            c0339p3M4370y.m788j();
                                        } else if (C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                            final int i1114 = 2;
                                            Runnable runnable1113 = new Runnable() { // from class: D2.m3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i1114) {
                                                        case 0:
                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                c0339p3.f1610Q = true;
                                                                Runnable runnable1114 = c0339p3.f1617X;
                                                                if (runnable1114 != null) {
                                                                    c0339p3.f1622b.removeCallbacks(runnable1114);
                                                                }
                                                                c0339p3.f1617X = null;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                c0339p4.f1612S = true;
                                                                Runnable runnable1115 = c0339p4.f1617X;
                                                                if (runnable1115 != null) {
                                                                    c0339p4.f1622b.removeCallbacks(runnable1115);
                                                                }
                                                                c0339p4.f1617X = null;
                                                                c0339p4.f1608O = 0;
                                                                c0339p4.f1606M = 0L;
                                                                c0339p4.m785g(24);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                c0339p5.f1611R = true;
                                                                Runnable runnable1116 = c0339p5.f1618Y;
                                                                if (runnable1116 != null) {
                                                                    c0339p5.f1622b.removeCallbacks(runnable1116);
                                                                }
                                                                c0339p5.f1618Y = null;
                                                                c0339p5.f1609P = 0;
                                                                c0339p5.f1607N = 0L;
                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                c0339p6.f1613T = true;
                                                                Runnable runnable1117 = c0339p6.f1618Y;
                                                                if (runnable1117 != null) {
                                                                    c0339p6.f1622b.removeCallbacks(runnable1117);
                                                                }
                                                                c0339p6.f1618Y = null;
                                                                c0339p6.f1609P = 0;
                                                                c0339p6.f1607N = 0L;
                                                                c0339p6.m785g(25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                            c0339p7.f1608O = 0;
                                                            c0339p7.f1606M = 0L;
                                                            c0339p7.f1617X = null;
                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                            break;
                                                        default:
                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                            c0339p8.f1609P = 0;
                                                            c0339p8.f1607N = 0L;
                                                            c0339p8.f1618Y = null;
                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                            break;
                                                    }
                                                }
                                            };
                                            c0339p3M4370y.f1621a0 = runnable1113;
                                            handler.postDelayed(runnable1113, c0339p3M4370y.f1601H);
                                        } else {
                                            final int i1115 = 3;
                                            Runnable runnable1114 = new Runnable() { // from class: D2.m3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i1115) {
                                                        case 0:
                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                c0339p3.f1610Q = true;
                                                                Runnable runnable1115 = c0339p3.f1617X;
                                                                if (runnable1115 != null) {
                                                                    c0339p3.f1622b.removeCallbacks(runnable1115);
                                                                }
                                                                c0339p3.f1617X = null;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                c0339p4.f1612S = true;
                                                                Runnable runnable1116 = c0339p4.f1617X;
                                                                if (runnable1116 != null) {
                                                                    c0339p4.f1622b.removeCallbacks(runnable1116);
                                                                }
                                                                c0339p4.f1617X = null;
                                                                c0339p4.f1608O = 0;
                                                                c0339p4.f1606M = 0L;
                                                                c0339p4.m785g(24);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                c0339p5.f1611R = true;
                                                                Runnable runnable1117 = c0339p5.f1618Y;
                                                                if (runnable1117 != null) {
                                                                    c0339p5.f1622b.removeCallbacks(runnable1117);
                                                                }
                                                                c0339p5.f1618Y = null;
                                                                c0339p5.f1609P = 0;
                                                                c0339p5.f1607N = 0L;
                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                c0339p6.f1613T = true;
                                                                Runnable runnable1118 = c0339p6.f1618Y;
                                                                if (runnable1118 != null) {
                                                                    c0339p6.f1622b.removeCallbacks(runnable1118);
                                                                }
                                                                c0339p6.f1618Y = null;
                                                                c0339p6.f1609P = 0;
                                                                c0339p6.f1607N = 0L;
                                                                c0339p6.m785g(25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                            c0339p7.f1608O = 0;
                                                            c0339p7.f1606M = 0L;
                                                            c0339p7.f1617X = null;
                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                            break;
                                                        default:
                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                            c0339p8.f1609P = 0;
                                                            c0339p8.f1607N = 0L;
                                                            c0339p8.f1618Y = null;
                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                            break;
                                                    }
                                                }
                                            };
                                            c0339p3M4370y.f1621a0 = runnable1114;
                                            handler.postDelayed(runnable1114, c0339p3M4370y.f1601H);
                                        }
                                    }
                                    z8 = true;
                                } else if (keyEvent.getAction() == 1) {
                                    c0339p3M4370y.m786h();
                                    if (keyCode != 24) {
                                        c0339p3M4370y.f1604K = false;
                                        runnable = c0339p3M4370y.f1619Z;
                                        if (runnable != null) {
                                            handler.removeCallbacks(runnable);
                                        }
                                        c0339p3M4370y.f1619Z = null;
                                        if (c0339p3M4370y.f1614U) {
                                            if (!c0339p3M4370y.f1605L) {
                                                c0339p3M4370y.f1614U = false;
                                            }
                                        } else if (c0339p3M4370y.f1612S) {
                                            c0339p3M4370y.f1612S = false;
                                            c0339p3M4370y.f1608O = 0;
                                            c0339p3M4370y.f1606M = 0L;
                                        } else if (c0339p3M4370y.f1610Q) {
                                            c0339p3M4370y.f1610Q = false;
                                            c0339p3M4370y.f1608O = 0;
                                            c0339p3M4370y.f1606M = 0L;
                                        } else {
                                            zM780d = C0339p3.m780d(c0339p3M4370y.f1632j);
                                            zM780d2 = C0339p3.m780d(c0339p3M4370y.f1635m);
                                            if (zM780d || zM780d2) {
                                                j4 = jUptimeMillis - c0339p3M4370y.f1606M;
                                                if (1 <= j4 || j4 > c0339p3M4370y.f1602I) {
                                                    z6 = false;
                                                } else {
                                                    z6 = true;
                                                }
                                                if (z6) {
                                                    c0339p3M4370y.f1608O++;
                                                } else {
                                                    c0339p3M4370y.f1608O = 1;
                                                }
                                                c0339p3M4370y.f1606M = jUptimeMillis;
                                                runnable2 = c0339p3M4370y.f1617X;
                                                if (runnable2 != null) {
                                                    handler.removeCallbacks(runnable2);
                                                }
                                                c0339p3M4370y.f1617X = null;
                                                i4 = c0339p3M4370y.f1608O;
                                                if (i4 >= 3) {
                                                    c0339p3M4370y.f1608O = 0;
                                                    c0339p3M4370y.f1606M = 0L;
                                                    if (zM780d2) {
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1635m, c0339p3M4370y.f1636n, c0339p3M4370y.f1637o, 24);
                                                    } else if (zM780d) {
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                    } else {
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1629g, c0339p3M4370y.f1630h, c0339p3M4370y.f1631i, 24);
                                                    }
                                                } else if (i4 != 2) {
                                                    final int i1116 = 4;
                                                    Runnable runnable1115 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i1116) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable1116 = c0339p3.f1617X;
                                                                        if (runnable1116 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable1116);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable1117 = c0339p4.f1617X;
                                                                        if (runnable1117 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable1117);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable1118 = c0339p5.f1618Y;
                                                                        if (runnable1118 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable1118);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable1119 = c0339p6.f1618Y;
                                                                        if (runnable1119 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable1119);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1617X = runnable1115;
                                                    handler.postDelayed(runnable1115, c0339p3M4370y.f1602I);
                                                } else if (zM780d2) {
                                                    c0339p3M4370y.f1608O = 0;
                                                    c0339p3M4370y.f1606M = 0L;
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                } else {
                                                    final int i1117 = 0;
                                                    Runnable runnable212 = new Runnable() { // from class: D2.n3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i1117) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.f1617X = null;
                                                                    if (!zM780d) {
                                                                        c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                    } else {
                                                                        c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                    }
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    c0339p4.f1609P = 0;
                                                                    c0339p4.f1607N = 0L;
                                                                    c0339p4.f1618Y = null;
                                                                    if (!zM780d) {
                                                                        c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                    } else {
                                                                        c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1617X = runnable212;
                                                    handler.postDelayed(runnable212, c0339p3M4370y.f1602I);
                                                }
                                            } else {
                                                c0339p3M4370y.f1608O = 0;
                                                c0339p3M4370y.f1606M = 0L;
                                                c0339p3M4370y.m787i(c0339p3M4370y.f1629g, c0339p3M4370y.f1630h, c0339p3M4370y.f1631i, 24);
                                            }
                                        }
                                    } else if (keyCode == 25) {
                                        c0339p3M4370y.f1605L = false;
                                        runnable3 = c0339p3M4370y.f1621a0;
                                        if (runnable3 != null) {
                                            handler.removeCallbacks(runnable3);
                                        }
                                        c0339p3M4370y.f1621a0 = null;
                                        if (c0339p3M4370y.f1614U) {
                                            if (!c0339p3M4370y.f1604K) {
                                                c0339p3M4370y.f1614U = false;
                                            }
                                        } else if (c0339p3M4370y.f1613T) {
                                            c0339p3M4370y.f1613T = false;
                                            c0339p3M4370y.f1609P = 0;
                                            c0339p3M4370y.f1607N = 0L;
                                        } else if (c0339p3M4370y.f1611R) {
                                            c0339p3M4370y.f1611R = false;
                                            c0339p3M4370y.f1609P = 0;
                                            c0339p3M4370y.f1607N = 0L;
                                        } else {
                                            zM780d3 = C0339p3.m780d(c0339p3M4370y.f1644v);
                                            zM780d4 = C0339p3.m780d(c0339p3M4370y.f1647y);
                                            if (zM780d3 || zM780d4) {
                                                j5 = jUptimeMillis - c0339p3M4370y.f1607N;
                                                if (1 <= j5 || j5 > c0339p3M4370y.f1602I) {
                                                    z7 = false;
                                                } else {
                                                    z7 = true;
                                                }
                                                if (z7) {
                                                    c0339p3M4370y.f1609P++;
                                                } else {
                                                    c0339p3M4370y.f1609P = 1;
                                                }
                                                c0339p3M4370y.f1607N = jUptimeMillis;
                                                runnable4 = c0339p3M4370y.f1618Y;
                                                if (runnable4 != null) {
                                                    handler.removeCallbacks(runnable4);
                                                }
                                                c0339p3M4370y.f1618Y = null;
                                                i5 = c0339p3M4370y.f1609P;
                                                if (i5 >= 3) {
                                                    c0339p3M4370y.f1609P = 0;
                                                    c0339p3M4370y.f1607N = 0L;
                                                    if (zM780d4) {
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1647y, c0339p3M4370y.f1648z, c0339p3M4370y.f1594A, 25);
                                                    } else if (zM780d3) {
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                    } else {
                                                        c0339p3M4370y.m787i(c0339p3M4370y.f1641s, c0339p3M4370y.f1642t, c0339p3M4370y.f1643u, 25);
                                                    }
                                                } else if (i5 != 2) {
                                                    final int i1118 = 5;
                                                    Runnable runnable213 = new Runnable() { // from class: D2.m3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i1118) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                        c0339p3.f1610Q = true;
                                                                        Runnable runnable1116 = c0339p3.f1617X;
                                                                        if (runnable1116 != null) {
                                                                            c0339p3.f1622b.removeCallbacks(runnable1116);
                                                                        }
                                                                        c0339p3.f1617X = null;
                                                                        c0339p3.f1608O = 0;
                                                                        c0339p3.f1606M = 0L;
                                                                        c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                        c0339p4.f1612S = true;
                                                                        Runnable runnable1117 = c0339p4.f1617X;
                                                                        if (runnable1117 != null) {
                                                                            c0339p4.f1622b.removeCallbacks(runnable1117);
                                                                        }
                                                                        c0339p4.f1617X = null;
                                                                        c0339p4.f1608O = 0;
                                                                        c0339p4.f1606M = 0L;
                                                                        c0339p4.m785g(24);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                    C0339p3 c0339p5 = c0339p3M4370y;
                                                                    if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                        c0339p5.f1611R = true;
                                                                        Runnable runnable1118 = c0339p5.f1618Y;
                                                                        if (runnable1118 != null) {
                                                                            c0339p5.f1622b.removeCallbacks(runnable1118);
                                                                        }
                                                                        c0339p5.f1618Y = null;
                                                                        c0339p5.f1609P = 0;
                                                                        c0339p5.f1607N = 0L;
                                                                        c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                    C0339p3 c0339p6 = c0339p3M4370y;
                                                                    if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                        c0339p6.f1613T = true;
                                                                        Runnable runnable1119 = c0339p6.f1618Y;
                                                                        if (runnable1119 != null) {
                                                                            c0339p6.f1622b.removeCallbacks(runnable1119);
                                                                        }
                                                                        c0339p6.f1618Y = null;
                                                                        c0339p6.f1609P = 0;
                                                                        c0339p6.f1607N = 0L;
                                                                        c0339p6.m785g(25);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                    C0339p3 c0339p7 = c0339p3M4370y;
                                                                    c0339p7.f1608O = 0;
                                                                    c0339p7.f1606M = 0L;
                                                                    c0339p7.f1617X = null;
                                                                    c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p8 = c0339p3M4370y;
                                                                    c0339p8.f1609P = 0;
                                                                    c0339p8.f1607N = 0L;
                                                                    c0339p8.f1618Y = null;
                                                                    c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1618Y = runnable213;
                                                    handler.postDelayed(runnable213, c0339p3M4370y.f1602I);
                                                } else if (zM780d4) {
                                                    c0339p3M4370y.f1609P = 0;
                                                    c0339p3M4370y.f1607N = 0L;
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                } else {
                                                    final int i1119 = 1;
                                                    Runnable runnable214 = new Runnable() { // from class: D2.n3
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i1119) {
                                                                case 0:
                                                                    C0339p3 c0339p3 = c0339p3M4370y;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.f1617X = null;
                                                                    if (!zM780d3) {
                                                                        c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                    } else {
                                                                        c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                    }
                                                                    break;
                                                                default:
                                                                    C0339p3 c0339p4 = c0339p3M4370y;
                                                                    c0339p4.f1609P = 0;
                                                                    c0339p4.f1607N = 0L;
                                                                    c0339p4.f1618Y = null;
                                                                    if (!zM780d3) {
                                                                        c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                    } else {
                                                                        c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    };
                                                    c0339p3M4370y.f1618Y = runnable214;
                                                    handler.postDelayed(runnable214, c0339p3M4370y.f1602I);
                                                }
                                            } else {
                                                c0339p3M4370y.f1609P = 0;
                                                c0339p3M4370y.f1607N = 0L;
                                                c0339p3M4370y.m787i(c0339p3M4370y.f1641s, c0339p3M4370y.f1642t, c0339p3M4370y.f1643u, 25);
                                            }
                                        }
                                    }
                                    z8 = true;
                                }
                            }
                        }
                    }
                } else {
                    powerManager = c0339p3M4370y.f1627e;
                    if (powerManager != null) {
                        zIsInteractive = powerManager.isInteractive();
                    } else {
                        zIsInteractive = true;
                    }
                    if (zIsInteractive) {
                        if (!C0339p3.m780d(c0339p3M4370y.f1598E)) {
                            z5 = true;
                        } else if (keyCode == 24) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (z5) {
                            jUptimeMillis = SystemClock.uptimeMillis();
                            if (keyEvent.getAction() == 0) {
                                if (keyEvent.getRepeatCount() > 0) {
                                    if (keyCode != 24) {
                                        if (keyCode == 25) {
                                            if (!C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                                c0339p3M4370y.f1613T = true;
                                                runnable9 = c0339p3M4370y.f1618Y;
                                                if (runnable9 != null) {
                                                    handler.removeCallbacks(runnable9);
                                                }
                                                c0339p3M4370y.f1618Y = null;
                                                runnable10 = c0339p3M4370y.f1621a0;
                                                if (runnable10 != null) {
                                                    handler.removeCallbacks(runnable10);
                                                }
                                                c0339p3M4370y.f1621a0 = null;
                                                c0339p3M4370y.f1609P = 0;
                                                c0339p3M4370y.f1607N = 0L;
                                                if (c0339p3M4370y.f1623b0 == null) {
                                                    c0339p3M4370y.m785g(25);
                                                }
                                            } else if (c0339p3M4370y.f1611R) {
                                                c0339p3M4370y.m781a(25);
                                            }
                                        }
                                    } else if (!C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                        c0339p3M4370y.f1612S = true;
                                        runnable7 = c0339p3M4370y.f1617X;
                                        if (runnable7 != null) {
                                            handler.removeCallbacks(runnable7);
                                        }
                                        c0339p3M4370y.f1617X = null;
                                        runnable8 = c0339p3M4370y.f1619Z;
                                        if (runnable8 != null) {
                                            handler.removeCallbacks(runnable8);
                                        }
                                        c0339p3M4370y.f1619Z = null;
                                        c0339p3M4370y.f1608O = 0;
                                        c0339p3M4370y.f1606M = 0L;
                                        if (c0339p3M4370y.f1623b0 == null) {
                                            c0339p3M4370y.m785g(24);
                                        }
                                    } else if (c0339p3M4370y.f1610Q) {
                                        c0339p3M4370y.m781a(24);
                                    }
                                } else if (keyCode != 24) {
                                    c0339p3M4370y.f1604K = true;
                                    c0339p3M4370y.f1610Q = false;
                                    c0339p3M4370y.f1612S = false;
                                    runnable5 = c0339p3M4370y.f1617X;
                                    if (runnable5 != null) {
                                        handler.removeCallbacks(runnable5);
                                    }
                                    c0339p3M4370y.f1617X = null;
                                    if (!c0339p3M4370y.f1605L) {
                                        if (C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                            final int i26 = 0;
                                            Runnable runnable1116 = new Runnable() { // from class: D2.m3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i26) {
                                                        case 0:
                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                c0339p3.f1610Q = true;
                                                                Runnable runnable1117 = c0339p3.f1617X;
                                                                if (runnable1117 != null) {
                                                                    c0339p3.f1622b.removeCallbacks(runnable1117);
                                                                }
                                                                c0339p3.f1617X = null;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                c0339p4.f1612S = true;
                                                                Runnable runnable1118 = c0339p4.f1617X;
                                                                if (runnable1118 != null) {
                                                                    c0339p4.f1622b.removeCallbacks(runnable1118);
                                                                }
                                                                c0339p4.f1617X = null;
                                                                c0339p4.f1608O = 0;
                                                                c0339p4.f1606M = 0L;
                                                                c0339p4.m785g(24);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                c0339p5.f1611R = true;
                                                                Runnable runnable1119 = c0339p5.f1618Y;
                                                                if (runnable1119 != null) {
                                                                    c0339p5.f1622b.removeCallbacks(runnable1119);
                                                                }
                                                                c0339p5.f1618Y = null;
                                                                c0339p5.f1609P = 0;
                                                                c0339p5.f1607N = 0L;
                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                c0339p6.f1613T = true;
                                                                Runnable runnable11110 = c0339p6.f1618Y;
                                                                if (runnable11110 != null) {
                                                                    c0339p6.f1622b.removeCallbacks(runnable11110);
                                                                }
                                                                c0339p6.f1618Y = null;
                                                                c0339p6.f1609P = 0;
                                                                c0339p6.f1607N = 0L;
                                                                c0339p6.m785g(25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                            c0339p7.f1608O = 0;
                                                            c0339p7.f1606M = 0L;
                                                            c0339p7.f1617X = null;
                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                            break;
                                                        default:
                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                            c0339p8.f1609P = 0;
                                                            c0339p8.f1607N = 0L;
                                                            c0339p8.f1618Y = null;
                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                            break;
                                                    }
                                                }
                                            };
                                            c0339p3M4370y.f1619Z = runnable1116;
                                            handler.postDelayed(runnable1116, c0339p3M4370y.f1601H);
                                        } else {
                                            final int i27 = 1;
                                            Runnable runnable1117 = new Runnable() { // from class: D2.m3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i27) {
                                                        case 0:
                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                c0339p3.f1610Q = true;
                                                                Runnable runnable1118 = c0339p3.f1617X;
                                                                if (runnable1118 != null) {
                                                                    c0339p3.f1622b.removeCallbacks(runnable1118);
                                                                }
                                                                c0339p3.f1617X = null;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                c0339p4.f1612S = true;
                                                                Runnable runnable1119 = c0339p4.f1617X;
                                                                if (runnable1119 != null) {
                                                                    c0339p4.f1622b.removeCallbacks(runnable1119);
                                                                }
                                                                c0339p4.f1617X = null;
                                                                c0339p4.f1608O = 0;
                                                                c0339p4.f1606M = 0L;
                                                                c0339p4.m785g(24);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                c0339p5.f1611R = true;
                                                                Runnable runnable11110 = c0339p5.f1618Y;
                                                                if (runnable11110 != null) {
                                                                    c0339p5.f1622b.removeCallbacks(runnable11110);
                                                                }
                                                                c0339p5.f1618Y = null;
                                                                c0339p5.f1609P = 0;
                                                                c0339p5.f1607N = 0L;
                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                c0339p6.f1613T = true;
                                                                Runnable runnable11111 = c0339p6.f1618Y;
                                                                if (runnable11111 != null) {
                                                                    c0339p6.f1622b.removeCallbacks(runnable11111);
                                                                }
                                                                c0339p6.f1618Y = null;
                                                                c0339p6.f1609P = 0;
                                                                c0339p6.f1607N = 0L;
                                                                c0339p6.m785g(25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                            c0339p7.f1608O = 0;
                                                            c0339p7.f1606M = 0L;
                                                            c0339p7.f1617X = null;
                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                            break;
                                                        default:
                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                            c0339p8.f1609P = 0;
                                                            c0339p8.f1607N = 0L;
                                                            c0339p8.f1618Y = null;
                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                            break;
                                                    }
                                                }
                                            };
                                            c0339p3M4370y.f1619Z = runnable1117;
                                            handler.postDelayed(runnable1117, c0339p3M4370y.f1601H);
                                        }
                                    } else if (C0339p3.m780d(c0339p3M4370y.f1638p)) {
                                        final int i28 = 0;
                                        Runnable runnable1118 = new Runnable() { // from class: D2.m3
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (i28) {
                                                    case 0:
                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                            c0339p3.f1610Q = true;
                                                            Runnable runnable1119 = c0339p3.f1617X;
                                                            if (runnable1119 != null) {
                                                                c0339p3.f1622b.removeCallbacks(runnable1119);
                                                            }
                                                            c0339p3.f1617X = null;
                                                            c0339p3.f1608O = 0;
                                                            c0339p3.f1606M = 0L;
                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                            c0339p4.f1612S = true;
                                                            Runnable runnable11110 = c0339p4.f1617X;
                                                            if (runnable11110 != null) {
                                                                c0339p4.f1622b.removeCallbacks(runnable11110);
                                                            }
                                                            c0339p4.f1617X = null;
                                                            c0339p4.f1608O = 0;
                                                            c0339p4.f1606M = 0L;
                                                            c0339p4.m785g(24);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                            c0339p5.f1611R = true;
                                                            Runnable runnable11111 = c0339p5.f1618Y;
                                                            if (runnable11111 != null) {
                                                                c0339p5.f1622b.removeCallbacks(runnable11111);
                                                            }
                                                            c0339p5.f1618Y = null;
                                                            c0339p5.f1609P = 0;
                                                            c0339p5.f1607N = 0L;
                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                            c0339p6.f1613T = true;
                                                            Runnable runnable11112 = c0339p6.f1618Y;
                                                            if (runnable11112 != null) {
                                                                c0339p6.f1622b.removeCallbacks(runnable11112);
                                                            }
                                                            c0339p6.f1618Y = null;
                                                            c0339p6.f1609P = 0;
                                                            c0339p6.f1607N = 0L;
                                                            c0339p6.m785g(25);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                        c0339p7.f1608O = 0;
                                                        c0339p7.f1606M = 0L;
                                                        c0339p7.f1617X = null;
                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                        break;
                                                    default:
                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                        c0339p8.f1609P = 0;
                                                        c0339p8.f1607N = 0L;
                                                        c0339p8.f1618Y = null;
                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                        break;
                                                }
                                            }
                                        };
                                        c0339p3M4370y.f1619Z = runnable1118;
                                        handler.postDelayed(runnable1118, c0339p3M4370y.f1601H);
                                    } else {
                                        final int i29 = 1;
                                        Runnable runnable1119 = new Runnable() { // from class: D2.m3
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (i29) {
                                                    case 0:
                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                            c0339p3.f1610Q = true;
                                                            Runnable runnable11110 = c0339p3.f1617X;
                                                            if (runnable11110 != null) {
                                                                c0339p3.f1622b.removeCallbacks(runnable11110);
                                                            }
                                                            c0339p3.f1617X = null;
                                                            c0339p3.f1608O = 0;
                                                            c0339p3.f1606M = 0L;
                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                            c0339p4.f1612S = true;
                                                            Runnable runnable11111 = c0339p4.f1617X;
                                                            if (runnable11111 != null) {
                                                                c0339p4.f1622b.removeCallbacks(runnable11111);
                                                            }
                                                            c0339p4.f1617X = null;
                                                            c0339p4.f1608O = 0;
                                                            c0339p4.f1606M = 0L;
                                                            c0339p4.m785g(24);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                            c0339p5.f1611R = true;
                                                            Runnable runnable11112 = c0339p5.f1618Y;
                                                            if (runnable11112 != null) {
                                                                c0339p5.f1622b.removeCallbacks(runnable11112);
                                                            }
                                                            c0339p5.f1618Y = null;
                                                            c0339p5.f1609P = 0;
                                                            c0339p5.f1607N = 0L;
                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                            c0339p6.f1613T = true;
                                                            Runnable runnable11113 = c0339p6.f1618Y;
                                                            if (runnable11113 != null) {
                                                                c0339p6.f1622b.removeCallbacks(runnable11113);
                                                            }
                                                            c0339p6.f1618Y = null;
                                                            c0339p6.f1609P = 0;
                                                            c0339p6.f1607N = 0L;
                                                            c0339p6.m785g(25);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                        c0339p7.f1608O = 0;
                                                        c0339p7.f1606M = 0L;
                                                        c0339p7.f1617X = null;
                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                        break;
                                                    default:
                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                        c0339p8.f1609P = 0;
                                                        c0339p8.f1607N = 0L;
                                                        c0339p8.f1618Y = null;
                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                        break;
                                                }
                                            }
                                        };
                                        c0339p3M4370y.f1619Z = runnable1119;
                                        handler.postDelayed(runnable1119, c0339p3M4370y.f1601H);
                                    }
                                } else if (keyCode == 25) {
                                    c0339p3M4370y.f1605L = true;
                                    c0339p3M4370y.f1611R = false;
                                    c0339p3M4370y.f1613T = false;
                                    runnable6 = c0339p3M4370y.f1618Y;
                                    if (runnable6 != null) {
                                        handler.removeCallbacks(runnable6);
                                    }
                                    c0339p3M4370y.f1618Y = null;
                                    if (!c0339p3M4370y.f1604K) {
                                        if (C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                            final int i11110 = 2;
                                            Runnable runnable11110 = new Runnable() { // from class: D2.m3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i11110) {
                                                        case 0:
                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                c0339p3.f1610Q = true;
                                                                Runnable runnable11111 = c0339p3.f1617X;
                                                                if (runnable11111 != null) {
                                                                    c0339p3.f1622b.removeCallbacks(runnable11111);
                                                                }
                                                                c0339p3.f1617X = null;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                c0339p4.f1612S = true;
                                                                Runnable runnable11112 = c0339p4.f1617X;
                                                                if (runnable11112 != null) {
                                                                    c0339p4.f1622b.removeCallbacks(runnable11112);
                                                                }
                                                                c0339p4.f1617X = null;
                                                                c0339p4.f1608O = 0;
                                                                c0339p4.f1606M = 0L;
                                                                c0339p4.m785g(24);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                c0339p5.f1611R = true;
                                                                Runnable runnable11113 = c0339p5.f1618Y;
                                                                if (runnable11113 != null) {
                                                                    c0339p5.f1622b.removeCallbacks(runnable11113);
                                                                }
                                                                c0339p5.f1618Y = null;
                                                                c0339p5.f1609P = 0;
                                                                c0339p5.f1607N = 0L;
                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                c0339p6.f1613T = true;
                                                                Runnable runnable11114 = c0339p6.f1618Y;
                                                                if (runnable11114 != null) {
                                                                    c0339p6.f1622b.removeCallbacks(runnable11114);
                                                                }
                                                                c0339p6.f1618Y = null;
                                                                c0339p6.f1609P = 0;
                                                                c0339p6.f1607N = 0L;
                                                                c0339p6.m785g(25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                            c0339p7.f1608O = 0;
                                                            c0339p7.f1606M = 0L;
                                                            c0339p7.f1617X = null;
                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                            break;
                                                        default:
                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                            c0339p8.f1609P = 0;
                                                            c0339p8.f1607N = 0L;
                                                            c0339p8.f1618Y = null;
                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                            break;
                                                    }
                                                }
                                            };
                                            c0339p3M4370y.f1621a0 = runnable11110;
                                            handler.postDelayed(runnable11110, c0339p3M4370y.f1601H);
                                        } else {
                                            final int i11111 = 3;
                                            Runnable runnable11111 = new Runnable() { // from class: D2.m3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i11111) {
                                                        case 0:
                                                            C0339p3 c0339p3 = c0339p3M4370y;
                                                            if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                c0339p3.f1610Q = true;
                                                                Runnable runnable11112 = c0339p3.f1617X;
                                                                if (runnable11112 != null) {
                                                                    c0339p3.f1622b.removeCallbacks(runnable11112);
                                                                }
                                                                c0339p3.f1617X = null;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            C0339p3 c0339p4 = c0339p3M4370y;
                                                            if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                c0339p4.f1612S = true;
                                                                Runnable runnable11113 = c0339p4.f1617X;
                                                                if (runnable11113 != null) {
                                                                    c0339p4.f1622b.removeCallbacks(runnable11113);
                                                                }
                                                                c0339p4.f1617X = null;
                                                                c0339p4.f1608O = 0;
                                                                c0339p4.f1606M = 0L;
                                                                c0339p4.m785g(24);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                            C0339p3 c0339p5 = c0339p3M4370y;
                                                            if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                c0339p5.f1611R = true;
                                                                Runnable runnable11114 = c0339p5.f1618Y;
                                                                if (runnable11114 != null) {
                                                                    c0339p5.f1622b.removeCallbacks(runnable11114);
                                                                }
                                                                c0339p5.f1618Y = null;
                                                                c0339p5.f1609P = 0;
                                                                c0339p5.f1607N = 0L;
                                                                c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                            C0339p3 c0339p6 = c0339p3M4370y;
                                                            if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                c0339p6.f1613T = true;
                                                                Runnable runnable11115 = c0339p6.f1618Y;
                                                                if (runnable11115 != null) {
                                                                    c0339p6.f1622b.removeCallbacks(runnable11115);
                                                                }
                                                                c0339p6.f1618Y = null;
                                                                c0339p6.f1609P = 0;
                                                                c0339p6.f1607N = 0L;
                                                                c0339p6.m785g(25);
                                                                break;
                                                            }
                                                            break;
                                                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                            C0339p3 c0339p7 = c0339p3M4370y;
                                                            c0339p7.f1608O = 0;
                                                            c0339p7.f1606M = 0L;
                                                            c0339p7.f1617X = null;
                                                            c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                            break;
                                                        default:
                                                            C0339p3 c0339p8 = c0339p3M4370y;
                                                            c0339p8.f1609P = 0;
                                                            c0339p8.f1607N = 0L;
                                                            c0339p8.f1618Y = null;
                                                            c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                            break;
                                                    }
                                                }
                                            };
                                            c0339p3M4370y.f1621a0 = runnable11111;
                                            handler.postDelayed(runnable11111, c0339p3M4370y.f1601H);
                                        }
                                    } else if (C0339p3.m780d(c0339p3M4370y.f1595B)) {
                                        final int i11112 = 2;
                                        Runnable runnable11112 = new Runnable() { // from class: D2.m3
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (i11112) {
                                                    case 0:
                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                            c0339p3.f1610Q = true;
                                                            Runnable runnable11113 = c0339p3.f1617X;
                                                            if (runnable11113 != null) {
                                                                c0339p3.f1622b.removeCallbacks(runnable11113);
                                                            }
                                                            c0339p3.f1617X = null;
                                                            c0339p3.f1608O = 0;
                                                            c0339p3.f1606M = 0L;
                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                            c0339p4.f1612S = true;
                                                            Runnable runnable11114 = c0339p4.f1617X;
                                                            if (runnable11114 != null) {
                                                                c0339p4.f1622b.removeCallbacks(runnable11114);
                                                            }
                                                            c0339p4.f1617X = null;
                                                            c0339p4.f1608O = 0;
                                                            c0339p4.f1606M = 0L;
                                                            c0339p4.m785g(24);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                            c0339p5.f1611R = true;
                                                            Runnable runnable11115 = c0339p5.f1618Y;
                                                            if (runnable11115 != null) {
                                                                c0339p5.f1622b.removeCallbacks(runnable11115);
                                                            }
                                                            c0339p5.f1618Y = null;
                                                            c0339p5.f1609P = 0;
                                                            c0339p5.f1607N = 0L;
                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                            c0339p6.f1613T = true;
                                                            Runnable runnable11116 = c0339p6.f1618Y;
                                                            if (runnable11116 != null) {
                                                                c0339p6.f1622b.removeCallbacks(runnable11116);
                                                            }
                                                            c0339p6.f1618Y = null;
                                                            c0339p6.f1609P = 0;
                                                            c0339p6.f1607N = 0L;
                                                            c0339p6.m785g(25);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                        c0339p7.f1608O = 0;
                                                        c0339p7.f1606M = 0L;
                                                        c0339p7.f1617X = null;
                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                        break;
                                                    default:
                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                        c0339p8.f1609P = 0;
                                                        c0339p8.f1607N = 0L;
                                                        c0339p8.f1618Y = null;
                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                        break;
                                                }
                                            }
                                        };
                                        c0339p3M4370y.f1621a0 = runnable11112;
                                        handler.postDelayed(runnable11112, c0339p3M4370y.f1601H);
                                    } else {
                                        final int i11113 = 3;
                                        Runnable runnable11113 = new Runnable() { // from class: D2.m3
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (i11113) {
                                                    case 0:
                                                        C0339p3 c0339p3 = c0339p3M4370y;
                                                        if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                            c0339p3.f1610Q = true;
                                                            Runnable runnable11114 = c0339p3.f1617X;
                                                            if (runnable11114 != null) {
                                                                c0339p3.f1622b.removeCallbacks(runnable11114);
                                                            }
                                                            c0339p3.f1617X = null;
                                                            c0339p3.f1608O = 0;
                                                            c0339p3.f1606M = 0L;
                                                            c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        C0339p3 c0339p4 = c0339p3M4370y;
                                                        if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                            c0339p4.f1612S = true;
                                                            Runnable runnable11115 = c0339p4.f1617X;
                                                            if (runnable11115 != null) {
                                                                c0339p4.f1622b.removeCallbacks(runnable11115);
                                                            }
                                                            c0339p4.f1617X = null;
                                                            c0339p4.f1608O = 0;
                                                            c0339p4.f1606M = 0L;
                                                            c0339p4.m785g(24);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                        C0339p3 c0339p5 = c0339p3M4370y;
                                                        if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                            c0339p5.f1611R = true;
                                                            Runnable runnable11116 = c0339p5.f1618Y;
                                                            if (runnable11116 != null) {
                                                                c0339p5.f1622b.removeCallbacks(runnable11116);
                                                            }
                                                            c0339p5.f1618Y = null;
                                                            c0339p5.f1609P = 0;
                                                            c0339p5.f1607N = 0L;
                                                            c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                        C0339p3 c0339p6 = c0339p3M4370y;
                                                        if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                            c0339p6.f1613T = true;
                                                            Runnable runnable11117 = c0339p6.f1618Y;
                                                            if (runnable11117 != null) {
                                                                c0339p6.f1622b.removeCallbacks(runnable11117);
                                                            }
                                                            c0339p6.f1618Y = null;
                                                            c0339p6.f1609P = 0;
                                                            c0339p6.f1607N = 0L;
                                                            c0339p6.m785g(25);
                                                            break;
                                                        }
                                                        break;
                                                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                        C0339p3 c0339p7 = c0339p3M4370y;
                                                        c0339p7.f1608O = 0;
                                                        c0339p7.f1606M = 0L;
                                                        c0339p7.f1617X = null;
                                                        c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                        break;
                                                    default:
                                                        C0339p3 c0339p8 = c0339p3M4370y;
                                                        c0339p8.f1609P = 0;
                                                        c0339p8.f1607N = 0L;
                                                        c0339p8.f1618Y = null;
                                                        c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                        break;
                                                }
                                            }
                                        };
                                        c0339p3M4370y.f1621a0 = runnable11113;
                                        handler.postDelayed(runnable11113, c0339p3M4370y.f1601H);
                                    }
                                }
                                z8 = true;
                            } else if (keyEvent.getAction() == 1) {
                                c0339p3M4370y.m786h();
                                if (keyCode != 24) {
                                    c0339p3M4370y.f1604K = false;
                                    runnable = c0339p3M4370y.f1619Z;
                                    if (runnable != null) {
                                        handler.removeCallbacks(runnable);
                                    }
                                    c0339p3M4370y.f1619Z = null;
                                    if (c0339p3M4370y.f1614U) {
                                        if (!c0339p3M4370y.f1605L) {
                                            c0339p3M4370y.f1614U = false;
                                        }
                                    } else if (c0339p3M4370y.f1612S) {
                                        c0339p3M4370y.f1612S = false;
                                        c0339p3M4370y.f1608O = 0;
                                        c0339p3M4370y.f1606M = 0L;
                                    } else if (c0339p3M4370y.f1610Q) {
                                        c0339p3M4370y.f1610Q = false;
                                        c0339p3M4370y.f1608O = 0;
                                        c0339p3M4370y.f1606M = 0L;
                                    } else {
                                        zM780d = C0339p3.m780d(c0339p3M4370y.f1632j);
                                        zM780d2 = C0339p3.m780d(c0339p3M4370y.f1635m);
                                        if (zM780d) {
                                            j4 = jUptimeMillis - c0339p3M4370y.f1606M;
                                            if (1 <= j4) {
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                c0339p3M4370y.f1608O++;
                                            } else {
                                                c0339p3M4370y.f1608O = 1;
                                            }
                                            c0339p3M4370y.f1606M = jUptimeMillis;
                                            runnable2 = c0339p3M4370y.f1617X;
                                            if (runnable2 != null) {
                                                handler.removeCallbacks(runnable2);
                                            }
                                            c0339p3M4370y.f1617X = null;
                                            i4 = c0339p3M4370y.f1608O;
                                            if (i4 >= 3) {
                                                c0339p3M4370y.f1608O = 0;
                                                c0339p3M4370y.f1606M = 0L;
                                                if (zM780d2) {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1635m, c0339p3M4370y.f1636n, c0339p3M4370y.f1637o, 24);
                                                } else if (zM780d) {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                } else {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1629g, c0339p3M4370y.f1630h, c0339p3M4370y.f1631i, 24);
                                                }
                                            } else if (i4 != 2) {
                                                final int i11114 = 4;
                                                Runnable runnable11114 = new Runnable() { // from class: D2.m3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i11114) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                    c0339p3.f1610Q = true;
                                                                    Runnable runnable11115 = c0339p3.f1617X;
                                                                    if (runnable11115 != null) {
                                                                        c0339p3.f1622b.removeCallbacks(runnable11115);
                                                                    }
                                                                    c0339p3.f1617X = null;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                    c0339p4.f1612S = true;
                                                                    Runnable runnable11116 = c0339p4.f1617X;
                                                                    if (runnable11116 != null) {
                                                                        c0339p4.f1622b.removeCallbacks(runnable11116);
                                                                    }
                                                                    c0339p4.f1617X = null;
                                                                    c0339p4.f1608O = 0;
                                                                    c0339p4.f1606M = 0L;
                                                                    c0339p4.m785g(24);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                C0339p3 c0339p5 = c0339p3M4370y;
                                                                if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                    c0339p5.f1611R = true;
                                                                    Runnable runnable11117 = c0339p5.f1618Y;
                                                                    if (runnable11117 != null) {
                                                                        c0339p5.f1622b.removeCallbacks(runnable11117);
                                                                    }
                                                                    c0339p5.f1618Y = null;
                                                                    c0339p5.f1609P = 0;
                                                                    c0339p5.f1607N = 0L;
                                                                    c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                C0339p3 c0339p6 = c0339p3M4370y;
                                                                if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                    c0339p6.f1613T = true;
                                                                    Runnable runnable11118 = c0339p6.f1618Y;
                                                                    if (runnable11118 != null) {
                                                                        c0339p6.f1622b.removeCallbacks(runnable11118);
                                                                    }
                                                                    c0339p6.f1618Y = null;
                                                                    c0339p6.f1609P = 0;
                                                                    c0339p6.f1607N = 0L;
                                                                    c0339p6.m785g(25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                C0339p3 c0339p7 = c0339p3M4370y;
                                                                c0339p7.f1608O = 0;
                                                                c0339p7.f1606M = 0L;
                                                                c0339p7.f1617X = null;
                                                                c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                break;
                                                            default:
                                                                C0339p3 c0339p8 = c0339p3M4370y;
                                                                c0339p8.f1609P = 0;
                                                                c0339p8.f1607N = 0L;
                                                                c0339p8.f1618Y = null;
                                                                c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1617X = runnable11114;
                                                handler.postDelayed(runnable11114, c0339p3M4370y.f1602I);
                                            } else if (zM780d2) {
                                                c0339p3M4370y.f1608O = 0;
                                                c0339p3M4370y.f1606M = 0L;
                                                c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                            } else {
                                                final int i11115 = 0;
                                                Runnable runnable215 = new Runnable() { // from class: D2.n3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i11115) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.f1617X = null;
                                                                if (!zM780d) {
                                                                    c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                } else {
                                                                    c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                }
                                                                break;
                                                            default:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                c0339p4.f1609P = 0;
                                                                c0339p4.f1607N = 0L;
                                                                c0339p4.f1618Y = null;
                                                                if (!zM780d) {
                                                                    c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                } else {
                                                                    c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1617X = runnable215;
                                                handler.postDelayed(runnable215, c0339p3M4370y.f1602I);
                                            }
                                        } else {
                                            j4 = jUptimeMillis - c0339p3M4370y.f1606M;
                                            if (1 <= j4) {
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                c0339p3M4370y.f1608O++;
                                            } else {
                                                c0339p3M4370y.f1608O = 1;
                                            }
                                            c0339p3M4370y.f1606M = jUptimeMillis;
                                            runnable2 = c0339p3M4370y.f1617X;
                                            if (runnable2 != null) {
                                                handler.removeCallbacks(runnable2);
                                            }
                                            c0339p3M4370y.f1617X = null;
                                            i4 = c0339p3M4370y.f1608O;
                                            if (i4 >= 3) {
                                                c0339p3M4370y.f1608O = 0;
                                                c0339p3M4370y.f1606M = 0L;
                                                if (zM780d2) {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1635m, c0339p3M4370y.f1636n, c0339p3M4370y.f1637o, 24);
                                                } else if (zM780d) {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                                } else {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1629g, c0339p3M4370y.f1630h, c0339p3M4370y.f1631i, 24);
                                                }
                                            } else if (i4 != 2) {
                                                final int i11116 = 4;
                                                Runnable runnable11115 = new Runnable() { // from class: D2.m3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i11116) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                    c0339p3.f1610Q = true;
                                                                    Runnable runnable11116 = c0339p3.f1617X;
                                                                    if (runnable11116 != null) {
                                                                        c0339p3.f1622b.removeCallbacks(runnable11116);
                                                                    }
                                                                    c0339p3.f1617X = null;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                    c0339p4.f1612S = true;
                                                                    Runnable runnable11117 = c0339p4.f1617X;
                                                                    if (runnable11117 != null) {
                                                                        c0339p4.f1622b.removeCallbacks(runnable11117);
                                                                    }
                                                                    c0339p4.f1617X = null;
                                                                    c0339p4.f1608O = 0;
                                                                    c0339p4.f1606M = 0L;
                                                                    c0339p4.m785g(24);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                C0339p3 c0339p5 = c0339p3M4370y;
                                                                if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                    c0339p5.f1611R = true;
                                                                    Runnable runnable11118 = c0339p5.f1618Y;
                                                                    if (runnable11118 != null) {
                                                                        c0339p5.f1622b.removeCallbacks(runnable11118);
                                                                    }
                                                                    c0339p5.f1618Y = null;
                                                                    c0339p5.f1609P = 0;
                                                                    c0339p5.f1607N = 0L;
                                                                    c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                C0339p3 c0339p6 = c0339p3M4370y;
                                                                if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                    c0339p6.f1613T = true;
                                                                    Runnable runnable11119 = c0339p6.f1618Y;
                                                                    if (runnable11119 != null) {
                                                                        c0339p6.f1622b.removeCallbacks(runnable11119);
                                                                    }
                                                                    c0339p6.f1618Y = null;
                                                                    c0339p6.f1609P = 0;
                                                                    c0339p6.f1607N = 0L;
                                                                    c0339p6.m785g(25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                C0339p3 c0339p7 = c0339p3M4370y;
                                                                c0339p7.f1608O = 0;
                                                                c0339p7.f1606M = 0L;
                                                                c0339p7.f1617X = null;
                                                                c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                break;
                                                            default:
                                                                C0339p3 c0339p8 = c0339p3M4370y;
                                                                c0339p8.f1609P = 0;
                                                                c0339p8.f1607N = 0L;
                                                                c0339p8.f1618Y = null;
                                                                c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1617X = runnable11115;
                                                handler.postDelayed(runnable11115, c0339p3M4370y.f1602I);
                                            } else if (zM780d2) {
                                                c0339p3M4370y.f1608O = 0;
                                                c0339p3M4370y.f1606M = 0L;
                                                c0339p3M4370y.m787i(c0339p3M4370y.f1632j, c0339p3M4370y.f1633k, c0339p3M4370y.f1634l, 24);
                                            } else {
                                                final int i11117 = 0;
                                                Runnable runnable216 = new Runnable() { // from class: D2.n3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i11117) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.f1617X = null;
                                                                if (!zM780d) {
                                                                    c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                } else {
                                                                    c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                }
                                                                break;
                                                            default:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                c0339p4.f1609P = 0;
                                                                c0339p4.f1607N = 0L;
                                                                c0339p4.f1618Y = null;
                                                                if (!zM780d) {
                                                                    c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                } else {
                                                                    c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1617X = runnable216;
                                                handler.postDelayed(runnable216, c0339p3M4370y.f1602I);
                                            }
                                        }
                                    }
                                } else if (keyCode == 25) {
                                    c0339p3M4370y.f1605L = false;
                                    runnable3 = c0339p3M4370y.f1621a0;
                                    if (runnable3 != null) {
                                        handler.removeCallbacks(runnable3);
                                    }
                                    c0339p3M4370y.f1621a0 = null;
                                    if (c0339p3M4370y.f1614U) {
                                        if (!c0339p3M4370y.f1604K) {
                                            c0339p3M4370y.f1614U = false;
                                        }
                                    } else if (c0339p3M4370y.f1613T) {
                                        c0339p3M4370y.f1613T = false;
                                        c0339p3M4370y.f1609P = 0;
                                        c0339p3M4370y.f1607N = 0L;
                                    } else if (c0339p3M4370y.f1611R) {
                                        c0339p3M4370y.f1611R = false;
                                        c0339p3M4370y.f1609P = 0;
                                        c0339p3M4370y.f1607N = 0L;
                                    } else {
                                        zM780d3 = C0339p3.m780d(c0339p3M4370y.f1644v);
                                        zM780d4 = C0339p3.m780d(c0339p3M4370y.f1647y);
                                        if (zM780d3) {
                                            j5 = jUptimeMillis - c0339p3M4370y.f1607N;
                                            if (1 <= j5) {
                                                z7 = false;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                c0339p3M4370y.f1609P++;
                                            } else {
                                                c0339p3M4370y.f1609P = 1;
                                            }
                                            c0339p3M4370y.f1607N = jUptimeMillis;
                                            runnable4 = c0339p3M4370y.f1618Y;
                                            if (runnable4 != null) {
                                                handler.removeCallbacks(runnable4);
                                            }
                                            c0339p3M4370y.f1618Y = null;
                                            i5 = c0339p3M4370y.f1609P;
                                            if (i5 >= 3) {
                                                c0339p3M4370y.f1609P = 0;
                                                c0339p3M4370y.f1607N = 0L;
                                                if (zM780d4) {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1647y, c0339p3M4370y.f1648z, c0339p3M4370y.f1594A, 25);
                                                } else if (zM780d3) {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                } else {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1641s, c0339p3M4370y.f1642t, c0339p3M4370y.f1643u, 25);
                                                }
                                            } else if (i5 != 2) {
                                                final int i11118 = 5;
                                                Runnable runnable217 = new Runnable() { // from class: D2.m3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i11118) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                    c0339p3.f1610Q = true;
                                                                    Runnable runnable11116 = c0339p3.f1617X;
                                                                    if (runnable11116 != null) {
                                                                        c0339p3.f1622b.removeCallbacks(runnable11116);
                                                                    }
                                                                    c0339p3.f1617X = null;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                    c0339p4.f1612S = true;
                                                                    Runnable runnable11117 = c0339p4.f1617X;
                                                                    if (runnable11117 != null) {
                                                                        c0339p4.f1622b.removeCallbacks(runnable11117);
                                                                    }
                                                                    c0339p4.f1617X = null;
                                                                    c0339p4.f1608O = 0;
                                                                    c0339p4.f1606M = 0L;
                                                                    c0339p4.m785g(24);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                C0339p3 c0339p5 = c0339p3M4370y;
                                                                if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                    c0339p5.f1611R = true;
                                                                    Runnable runnable11118 = c0339p5.f1618Y;
                                                                    if (runnable11118 != null) {
                                                                        c0339p5.f1622b.removeCallbacks(runnable11118);
                                                                    }
                                                                    c0339p5.f1618Y = null;
                                                                    c0339p5.f1609P = 0;
                                                                    c0339p5.f1607N = 0L;
                                                                    c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                C0339p3 c0339p6 = c0339p3M4370y;
                                                                if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                    c0339p6.f1613T = true;
                                                                    Runnable runnable11119 = c0339p6.f1618Y;
                                                                    if (runnable11119 != null) {
                                                                        c0339p6.f1622b.removeCallbacks(runnable11119);
                                                                    }
                                                                    c0339p6.f1618Y = null;
                                                                    c0339p6.f1609P = 0;
                                                                    c0339p6.f1607N = 0L;
                                                                    c0339p6.m785g(25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                C0339p3 c0339p7 = c0339p3M4370y;
                                                                c0339p7.f1608O = 0;
                                                                c0339p7.f1606M = 0L;
                                                                c0339p7.f1617X = null;
                                                                c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                break;
                                                            default:
                                                                C0339p3 c0339p8 = c0339p3M4370y;
                                                                c0339p8.f1609P = 0;
                                                                c0339p8.f1607N = 0L;
                                                                c0339p8.f1618Y = null;
                                                                c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1618Y = runnable217;
                                                handler.postDelayed(runnable217, c0339p3M4370y.f1602I);
                                            } else if (zM780d4) {
                                                c0339p3M4370y.f1609P = 0;
                                                c0339p3M4370y.f1607N = 0L;
                                                c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                            } else {
                                                final int i11119 = 1;
                                                Runnable runnable218 = new Runnable() { // from class: D2.n3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i11119) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.f1617X = null;
                                                                if (!zM780d3) {
                                                                    c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                } else {
                                                                    c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                }
                                                                break;
                                                            default:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                c0339p4.f1609P = 0;
                                                                c0339p4.f1607N = 0L;
                                                                c0339p4.f1618Y = null;
                                                                if (!zM780d3) {
                                                                    c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                } else {
                                                                    c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1618Y = runnable218;
                                                handler.postDelayed(runnable218, c0339p3M4370y.f1602I);
                                            }
                                        } else {
                                            j5 = jUptimeMillis - c0339p3M4370y.f1607N;
                                            if (1 <= j5) {
                                                z7 = false;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                c0339p3M4370y.f1609P++;
                                            } else {
                                                c0339p3M4370y.f1609P = 1;
                                            }
                                            c0339p3M4370y.f1607N = jUptimeMillis;
                                            runnable4 = c0339p3M4370y.f1618Y;
                                            if (runnable4 != null) {
                                                handler.removeCallbacks(runnable4);
                                            }
                                            c0339p3M4370y.f1618Y = null;
                                            i5 = c0339p3M4370y.f1609P;
                                            if (i5 >= 3) {
                                                c0339p3M4370y.f1609P = 0;
                                                c0339p3M4370y.f1607N = 0L;
                                                if (zM780d4) {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1647y, c0339p3M4370y.f1648z, c0339p3M4370y.f1594A, 25);
                                                } else if (zM780d3) {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                                } else {
                                                    c0339p3M4370y.m787i(c0339p3M4370y.f1641s, c0339p3M4370y.f1642t, c0339p3M4370y.f1643u, 25);
                                                }
                                            } else if (i5 != 2) {
                                                final int i111110 = 5;
                                                Runnable runnable219 = new Runnable() { // from class: D2.m3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i111110) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                if (c0339p3.f1604K && !c0339p3.f1614U) {
                                                                    c0339p3.f1610Q = true;
                                                                    Runnable runnable11116 = c0339p3.f1617X;
                                                                    if (runnable11116 != null) {
                                                                        c0339p3.f1622b.removeCallbacks(runnable11116);
                                                                    }
                                                                    c0339p3.f1617X = null;
                                                                    c0339p3.f1608O = 0;
                                                                    c0339p3.f1606M = 0L;
                                                                    c0339p3.m787i(c0339p3.f1638p, c0339p3.f1639q, c0339p3.f1640r, 24);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                if (c0339p4.f1604K && !c0339p4.f1614U) {
                                                                    c0339p4.f1612S = true;
                                                                    Runnable runnable11117 = c0339p4.f1617X;
                                                                    if (runnable11117 != null) {
                                                                        c0339p4.f1622b.removeCallbacks(runnable11117);
                                                                    }
                                                                    c0339p4.f1617X = null;
                                                                    c0339p4.f1608O = 0;
                                                                    c0339p4.f1606M = 0L;
                                                                    c0339p4.m785g(24);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                                                C0339p3 c0339p5 = c0339p3M4370y;
                                                                if (c0339p5.f1605L && !c0339p5.f1614U) {
                                                                    c0339p5.f1611R = true;
                                                                    Runnable runnable11118 = c0339p5.f1618Y;
                                                                    if (runnable11118 != null) {
                                                                        c0339p5.f1622b.removeCallbacks(runnable11118);
                                                                    }
                                                                    c0339p5.f1618Y = null;
                                                                    c0339p5.f1609P = 0;
                                                                    c0339p5.f1607N = 0L;
                                                                    c0339p5.m787i(c0339p5.f1595B, c0339p5.f1596C, c0339p5.f1597D, 25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                                                C0339p3 c0339p6 = c0339p3M4370y;
                                                                if (c0339p6.f1605L && !c0339p6.f1614U) {
                                                                    c0339p6.f1613T = true;
                                                                    Runnable runnable11119 = c0339p6.f1618Y;
                                                                    if (runnable11119 != null) {
                                                                        c0339p6.f1622b.removeCallbacks(runnable11119);
                                                                    }
                                                                    c0339p6.f1618Y = null;
                                                                    c0339p6.f1609P = 0;
                                                                    c0339p6.f1607N = 0L;
                                                                    c0339p6.m785g(25);
                                                                    break;
                                                                }
                                                                break;
                                                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                                                C0339p3 c0339p7 = c0339p3M4370y;
                                                                c0339p7.f1608O = 0;
                                                                c0339p7.f1606M = 0L;
                                                                c0339p7.f1617X = null;
                                                                c0339p7.m787i(c0339p7.f1629g, c0339p7.f1630h, c0339p7.f1631i, 24);
                                                                break;
                                                            default:
                                                                C0339p3 c0339p8 = c0339p3M4370y;
                                                                c0339p8.f1609P = 0;
                                                                c0339p8.f1607N = 0L;
                                                                c0339p8.f1618Y = null;
                                                                c0339p8.m787i(c0339p8.f1641s, c0339p8.f1642t, c0339p8.f1643u, 25);
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1618Y = runnable219;
                                                handler.postDelayed(runnable219, c0339p3M4370y.f1602I);
                                            } else if (zM780d4) {
                                                c0339p3M4370y.f1609P = 0;
                                                c0339p3M4370y.f1607N = 0L;
                                                c0339p3M4370y.m787i(c0339p3M4370y.f1644v, c0339p3M4370y.f1645w, c0339p3M4370y.f1646x, 25);
                                            } else {
                                                final int i111111 = 1;
                                                Runnable runnable2110 = new Runnable() { // from class: D2.n3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        switch (i111111) {
                                                            case 0:
                                                                C0339p3 c0339p3 = c0339p3M4370y;
                                                                c0339p3.f1608O = 0;
                                                                c0339p3.f1606M = 0L;
                                                                c0339p3.f1617X = null;
                                                                if (!zM780d3) {
                                                                    c0339p3.m787i(c0339p3.f1629g, c0339p3.f1630h, c0339p3.f1631i, 24);
                                                                } else {
                                                                    c0339p3.m787i(c0339p3.f1632j, c0339p3.f1633k, c0339p3.f1634l, 24);
                                                                }
                                                                break;
                                                            default:
                                                                C0339p3 c0339p4 = c0339p3M4370y;
                                                                c0339p4.f1609P = 0;
                                                                c0339p4.f1607N = 0L;
                                                                c0339p4.f1618Y = null;
                                                                if (!zM780d3) {
                                                                    c0339p4.m787i(c0339p4.f1641s, c0339p4.f1642t, c0339p4.f1643u, 25);
                                                                } else {
                                                                    c0339p4.m787i(c0339p4.f1644v, c0339p4.f1645w, c0339p4.f1646x, 25);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                };
                                                c0339p3M4370y.f1618Y = runnable2110;
                                                handler.postDelayed(runnable2110, c0339p3M4370y.f1602I);
                                            }
                                        }
                                    }
                                }
                                z8 = true;
                            }
                        }
                    }
                }
            }
            if (z8) {
                return true;
            }
        }
        return super.onKeyEvent(keyEvent);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onServiceConnected() {
        super.onServiceConnected();
        f6868F = this;
        m4168i();
        String strM4171y = m4171y();
        if (strM4171y == null) {
            strM4171y = this.f6881n;
        }
        AbstractC2686a.m5182N(this, strM4171y);
        if (this.f6893z == null) {
            ClipboardManagerOnPrimaryClipChangedListenerC0117i0 clipboardManagerOnPrimaryClipChangedListenerC0117i0 = new ClipboardManagerOnPrimaryClipChangedListenerC0117i0(0, this);
            this.f6893z = clipboardManagerOnPrimaryClipChangedListenerC0117i0;
            try {
                Object systemService = getSystemService("clipboard");
                ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager != null) {
                    clipboardManager.addPrimaryClipChangedListener(clipboardManagerOnPrimaryClipChangedListenerC0117i0);
                }
            } catch (Exception unused) {
            }
        }
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null) {
            gestureDetectionService.m4117x();
        }
        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = ComponentCallbacks2C0314k3.f1355U;
        if (componentCallbacks2C0314k3 != null) {
            componentCallbacks2C0314k3.m680c();
        }
        C0339p3.f1592d0.m4370y(this).m783e();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        ClipboardManagerOnPrimaryClipChangedListenerC0117i0 clipboardManagerOnPrimaryClipChangedListenerC0117i0 = this.f6893z;
        if (clipboardManagerOnPrimaryClipChangedListenerC0117i0 != null) {
            try {
                Object systemService = getSystemService("clipboard");
                ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager != null) {
                    clipboardManager.removePrimaryClipChangedListener(clipboardManagerOnPrimaryClipChangedListenerC0117i0);
                }
            } catch (Exception unused) {
            }
        }
        this.f6893z = null;
        f6868F = null;
        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null) {
            gestureDetectionService.m4117x();
        }
        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = ComponentCallbacks2C0314k3.f1355U;
        if (componentCallbacks2C0314k3 != null) {
            componentCallbacks2C0314k3.m680c();
        }
        C0339p3.f1592d0.m4370y(this).m783e();
        return super.onUnbind(intent);
    }

    /* JADX INFO: renamed from: y */
    public final String m4171y() {
        String string;
        Object next;
        AccessibilityNodeInfo root;
        Object next2;
        String str;
        try {
            List<AccessibilityWindowInfo> windows = getWindows();
            if (windows == null || windows.isEmpty()) {
                return this.f6881n;
            }
            ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(windows));
            Iterator<T> it = windows.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AccessibilityWindowInfo) it.next()).getId()));
            }
            Set setM4562h0 = AbstractC2349l.m4562h0(arrayList);
            LinkedHashMap linkedHashMap = this.f6883p;
            linkedHashMap.keySet().retainAll(setM4562h0);
            for (AccessibilityWindowInfo accessibilityWindowInfo : AbstractC2349l.m4557c0(windows, new C0110f(5))) {
                if (accessibilityWindowInfo.getType() == 1 && (str = (String) linkedHashMap.get(Integer.valueOf(accessibilityWindowInfo.getId()))) != null && str.length() != 0 && !str.equals(getPackageName()) && !m4137D(str)) {
                    return str;
                }
            }
            String str2 = this.f6881n;
            if (str2 != null && str2.length() != 0 && !str2.equals(getPackageName()) && !m4137D(str2)) {
                return str2;
            }
            Iterator it2 = AbstractC2349l.m4557c0(windows, new C0110f(6)).iterator();
            while (true) {
                string = null;
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                AccessibilityWindowInfo accessibilityWindowInfo2 = (AccessibilityWindowInfo) next;
                if (accessibilityWindowInfo2.getType() == 1 && (accessibilityWindowInfo2.isFocused() || accessibilityWindowInfo2.isActive())) {
                    break;
                }
            }
            AccessibilityWindowInfo accessibilityWindowInfo3 = (AccessibilityWindowInfo) next;
            if (accessibilityWindowInfo3 == null) {
                Iterator it3 = AbstractC2349l.m4557c0(windows, new C0110f(7)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (((AccessibilityWindowInfo) next2).getType() != 1);
                accessibilityWindowInfo3 = (AccessibilityWindowInfo) next2;
            }
            if (accessibilityWindowInfo3 != null) {
                try {
                    root = accessibilityWindowInfo3.getRoot();
                } catch (Throwable unused) {
                    root = null;
                }
                if (root != null) {
                    try {
                        CharSequence packageName = root.getPackageName();
                        if (packageName != null) {
                            string = packageName.toString();
                        }
                    } catch (Throwable unused2) {
                    }
                    try {
                        root.recycle();
                    } catch (Throwable unused3) {
                    }
                    if (string != null && string.length() != 0 && !string.equals(getPackageName()) && !m4137D(string)) {
                        linkedHashMap.put(Integer.valueOf(accessibilityWindowInfo3.getId()), string);
                        return string;
                    }
                }
            }
            return this.f6881n;
        } catch (Throwable unused4) {
            return this.f6881n;
        }
    }

    /* JADX INFO: renamed from: z */
    public final List m4172z() {
        ArrayList arrayList = new ArrayList();
        AccessibilityNodeInfo accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(this);
        try {
            if (accessibilityNodeInfoM2366L != null) {
                try {
                    m4138J(accessibilityNodeInfoM2366L, arrayList);
                } catch (Exception e2) {
                    Log.e("AccessibilityService", "Error traversing nodes", e2);
                }
            }
            return arrayList;
        } finally {
            try {
                accessibilityNodeInfoM2366L.recycle();
            } catch (Throwable unused) {
            }
        }
    }
}
