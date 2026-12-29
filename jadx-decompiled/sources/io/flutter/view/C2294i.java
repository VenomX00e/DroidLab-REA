package io.flutter.view;

import android.R;
import android.content.ContentResolver;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.InterfaceC2275g;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p003A2.C0020c;
import p008B2.C0039g;
import p023E2.C0417j;
import p069O2.C1173j;
import p113a1.AbstractC1605X;

/* JADX INFO: renamed from: io.flutter.view.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2294i extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f7942x = 0;

    /* JADX INFO: renamed from: a */
    public final View f7943a;

    /* JADX INFO: renamed from: b */
    public final C0039g f7944b;

    /* JADX INFO: renamed from: c */
    public final AccessibilityManager f7945c;

    /* JADX INFO: renamed from: d */
    public final AccessibilityViewEmbedder f7946d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2275g f7947e;

    /* JADX INFO: renamed from: f */
    public final ContentResolver f7948f;

    /* JADX INFO: renamed from: g */
    public final HashMap f7949g;

    /* JADX INFO: renamed from: h */
    public final HashMap f7950h;

    /* JADX INFO: renamed from: i */
    public C2293h f7951i;

    /* JADX INFO: renamed from: j */
    public Integer f7952j;

    /* JADX INFO: renamed from: k */
    public int f7953k;

    /* JADX INFO: renamed from: l */
    public String f7954l;

    /* JADX INFO: renamed from: m */
    public C2293h f7955m;

    /* JADX INFO: renamed from: n */
    public C2293h f7956n;

    /* JADX INFO: renamed from: o */
    public C2293h f7957o;

    /* JADX INFO: renamed from: p */
    public final ArrayList f7958p;

    /* JADX INFO: renamed from: q */
    public int f7959q;

    /* JADX INFO: renamed from: r */
    public C0020c f7960r;

    /* JADX INFO: renamed from: s */
    public boolean f7961s;

    /* JADX INFO: renamed from: t */
    public boolean f7962t;

    /* JADX INFO: renamed from: u */
    public final AccessibilityManagerAccessibilityStateChangeListenerC2289d f7963u;

    /* JADX INFO: renamed from: v */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC2290e f7964v;

    /* JADX INFO: renamed from: w */
    public final C1173j f7965w;

    public C2294i(View view, C0039g c0039g, AccessibilityManager accessibilityManager, ContentResolver contentResolver, InterfaceC2275g interfaceC2275g) {
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f7949g = new HashMap();
        this.f7950h = new HashMap();
        this.f7953k = 0;
        this.f7958p = new ArrayList();
        this.f7959q = 0;
        this.f7961s = false;
        this.f7962t = false;
        C2288c c2288c = new C2288c(this);
        AccessibilityManagerAccessibilityStateChangeListenerC2289d accessibilityManagerAccessibilityStateChangeListenerC2289d = new AccessibilityManagerAccessibilityStateChangeListenerC2289d(this);
        this.f7963u = accessibilityManagerAccessibilityStateChangeListenerC2289d;
        C1173j c1173j = new C1173j(this, new Handler(), 2);
        this.f7965w = c1173j;
        this.f7943a = view;
        this.f7944b = c0039g;
        this.f7945c = accessibilityManager;
        this.f7948f = contentResolver;
        this.f7946d = accessibilityViewEmbedder;
        this.f7947e = interfaceC2275g;
        c0039g.f100l = c2288c;
        ((FlutterJNI) c0039g.f99k).setAccessibilityDelegate(c2288c);
        accessibilityManagerAccessibilityStateChangeListenerC2289d.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(accessibilityManagerAccessibilityStateChangeListenerC2289d);
        AccessibilityManagerTouchExplorationStateChangeListenerC2290e accessibilityManagerTouchExplorationStateChangeListenerC2290e = new AccessibilityManagerTouchExplorationStateChangeListenerC2290e(this, accessibilityManager);
        this.f7964v = accessibilityManagerTouchExplorationStateChangeListenerC2290e;
        accessibilityManagerTouchExplorationStateChangeListenerC2290e.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC2290e);
        this.f7953k |= 128;
        c1173j.onChange(false, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, c1173j);
        if (Build.VERSION.SDK_INT >= 31 && view != null && view.getResources() != null) {
            int i4 = view.getResources().getConfiguration().fontWeightAdjustment;
            if (i4 == Integer.MAX_VALUE || i4 < 300) {
                this.f7953k &= -9;
            } else {
                this.f7953k |= 8;
            }
            ((FlutterJNI) c0039g.f99k).setAccessibilityFeatures(this.f7953k);
        }
        interfaceC2275g.mo2755c(this);
    }

    /* JADX INFO: renamed from: c */
    public static String m4465c(ByteBuffer byteBuffer, String[] strArr) {
        int i4 = byteBuffer.getInt();
        if (i4 == -1) {
            return null;
        }
        return strArr[i4];
    }

    /* JADX INFO: renamed from: a */
    public final C2292g m4466a(int i4) {
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.f7950h;
        C2292g c2292g = (C2292g) map.get(numValueOf);
        if (c2292g != null) {
            return c2292g;
        }
        C2292g c2292g2 = new C2292g();
        c2292g2.f7884c = -1;
        c2292g2.f7883b = i4;
        c2292g2.f7882a = 267386881 + i4;
        map.put(Integer.valueOf(i4), c2292g2);
        return c2292g2;
    }

    /* JADX INFO: renamed from: b */
    public final C2293h m4467b(int i4) {
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.f7949g;
        C2293h c2293h = (C2293h) map.get(numValueOf);
        if (c2293h != null) {
            return c2293h;
        }
        C2293h c2293h2 = new C2293h(this);
        c2293h2.f7915b = i4;
        map.put(Integer.valueOf(i4), c2293h2);
        return c2293h2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v10, types: [int] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [int] */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [int] */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
        boolean zM4461g;
        boolean z4;
        String str;
        int i5;
        int i6;
        m4473i(true);
        if (i4 >= 65536) {
            return this.f7946d.createAccessibilityNodeInfo(i4);
        }
        HashMap map = this.f7949g;
        View view = this.f7943a;
        if (i4 == -1) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            if (map.containsKey(0)) {
                accessibilityNodeInfoObtain.addChild(view, 0);
            }
            accessibilityNodeInfoObtain.setImportantForAccessibility(false);
            return accessibilityNodeInfoObtain;
        }
        C2293h c2293h = (C2293h) map.get(Integer.valueOf(i4));
        if (c2293h == null) {
            return null;
        }
        int i7 = c2293h.f7924i;
        InterfaceC2275g interfaceC2275g = this.f7947e;
        if (i7 != -1 && interfaceC2275g.mo2756f(i7)) {
            interfaceC2275g.mo2759l(c2293h.f7924i);
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(view, i4);
        accessibilityNodeInfoObtain2.setImportantForAccessibility((c2293h.m4461g(12) || (C2293h.m4455b(c2293h) == null && c2293h.f7919d == 0)) ? false : true);
        accessibilityNodeInfoObtain2.setViewIdResourceName("");
        String str2 = c2293h.f7930o;
        if (str2 != null) {
            accessibilityNodeInfoObtain2.setViewIdResourceName(str2);
        }
        accessibilityNodeInfoObtain2.setPackageName(view.getContext().getPackageName());
        accessibilityNodeInfoObtain2.setClassName("android.view.View");
        accessibilityNodeInfoObtain2.setSource(view, i4);
        accessibilityNodeInfoObtain2.setFocusable(c2293h.m4463i());
        C2293h c2293h2 = this.f7955m;
        if (c2293h2 != null) {
            accessibilityNodeInfoObtain2.setFocused(c2293h2.f7915b == i4);
        }
        C2293h c2293h3 = this.f7951i;
        if (c2293h3 != null) {
            accessibilityNodeInfoObtain2.setAccessibilityFocused(c2293h3.f7915b == i4);
        }
        if (c2293h.m4461g(5)) {
            accessibilityNodeInfoObtain2.setPassword(c2293h.m4461g(11));
            if (!c2293h.m4461g(21)) {
                accessibilityNodeInfoObtain2.setClassName("android.widget.EditText");
            }
            accessibilityNodeInfoObtain2.setEditable(!c2293h.m4461g(21));
            int i8 = c2293h.f7922g;
            if (i8 != -1 && (i6 = c2293h.f7923h) != -1) {
                accessibilityNodeInfoObtain2.setTextSelection(i8, i6);
            }
            C2293h c2293h4 = this.f7951i;
            if (c2293h4 != null && c2293h4.f7915b == i4) {
                accessibilityNodeInfoObtain2.setLiveRegion(1);
            }
            if (C2293h.m4454a(c2293h, EnumC2291f.f7873s)) {
                accessibilityNodeInfoObtain2.addAction(256);
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (C2293h.m4454a(c2293h, EnumC2291f.f7874t)) {
                accessibilityNodeInfoObtain2.addAction(512);
                i5 = 1;
            }
            if (C2293h.m4454a(c2293h, EnumC2291f.f7858C)) {
                accessibilityNodeInfoObtain2.addAction(256);
                i5 |= 2;
            }
            if (C2293h.m4454a(c2293h, EnumC2291f.f7859D)) {
                accessibilityNodeInfoObtain2.addAction(512);
                i5 |= 2;
            }
            accessibilityNodeInfoObtain2.setMovementGranularities(i5);
            if (c2293h.f7920e >= 0) {
                String str3 = c2293h.f7933r;
                accessibilityNodeInfoObtain2.setMaxTextLength(((str3 == null ? 0 : str3.length()) - c2293h.f7921f) + c2293h.f7920e);
            }
        }
        if (C2293h.m4454a(c2293h, EnumC2291f.f7875u)) {
            accessibilityNodeInfoObtain2.addAction(131072);
        }
        if (C2293h.m4454a(c2293h, EnumC2291f.f7876v)) {
            accessibilityNodeInfoObtain2.addAction(16384);
        }
        if (C2293h.m4454a(c2293h, EnumC2291f.f7877w)) {
            accessibilityNodeInfoObtain2.addAction(65536);
        }
        if (C2293h.m4454a(c2293h, EnumC2291f.f7878x)) {
            accessibilityNodeInfoObtain2.addAction(32768);
        }
        if (C2293h.m4454a(c2293h, EnumC2291f.f7860E)) {
            accessibilityNodeInfoObtain2.addAction(2097152);
        }
        if (c2293h.m4461g(4)) {
            zM4461g = true;
        } else {
            String str4 = c2293h.f7887A;
            zM4461g = (str4 == null || str4.isEmpty()) ? c2293h.m4461g(23) : false;
        }
        if (zM4461g) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.Button");
        }
        if (c2293h.m4461g(15)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.ImageView");
        }
        if (C2293h.m4454a(c2293h, EnumC2291f.f7857B)) {
            accessibilityNodeInfoObtain2.setDismissable(true);
            accessibilityNodeInfoObtain2.addAction(1048576);
        }
        C2293h c2293h5 = c2293h.f7905S;
        if (c2293h5 != null) {
            accessibilityNodeInfoObtain2.setParent(view, c2293h5.f7915b);
        } else {
            accessibilityNodeInfoObtain2.setParent(view);
        }
        int i9 = c2293h.f7890D;
        if (i9 != -1) {
            accessibilityNodeInfoObtain2.setTraversalAfter(view, i9);
        }
        Rect rect = c2293h.f7918c0;
        C2293h c2293h6 = c2293h.f7905S;
        if (c2293h6 != null) {
            Rect rect2 = c2293h6.f7918c0;
            Rect rect3 = new Rect(rect);
            rect3.offset(-rect2.left, -rect2.top);
            accessibilityNodeInfoObtain2.setBoundsInParent(rect3);
        } else {
            accessibilityNodeInfoObtain2.setBoundsInParent(rect);
        }
        Rect rect4 = new Rect(rect);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect4.offset(iArr[0], iArr[1]);
        accessibilityNodeInfoObtain2.setBoundsInScreen(rect4);
        accessibilityNodeInfoObtain2.setVisibleToUser(true);
        accessibilityNodeInfoObtain2.setEnabled(!c2293h.m4461g(7) || c2293h.m4461g(8));
        if (C2293h.m4454a(c2293h, EnumC2291f.f7864j)) {
            if (c2293h.f7909W != null) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, c2293h.f7909W.f7886e));
                accessibilityNodeInfoObtain2.setClickable(true);
            } else {
                accessibilityNodeInfoObtain2.addAction(16);
                accessibilityNodeInfoObtain2.setClickable(true);
            }
        } else if (c2293h.m4461g(24)) {
            accessibilityNodeInfoObtain2.addAction(16);
            accessibilityNodeInfoObtain2.setClickable(true);
        }
        if (C2293h.m4454a(c2293h, EnumC2291f.f7865k)) {
            if (c2293h.f7910X != null) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, c2293h.f7910X.f7886e));
                accessibilityNodeInfoObtain2.setLongClickable(true);
            } else {
                accessibilityNodeInfoObtain2.addAction(32);
                accessibilityNodeInfoObtain2.setLongClickable(true);
            }
        }
        EnumC2291f enumC2291f = EnumC2291f.f7866l;
        boolean zM4454a = C2293h.m4454a(c2293h, enumC2291f);
        EnumC2291f enumC2291f2 = EnumC2291f.f7869o;
        EnumC2291f enumC2291f3 = EnumC2291f.f7868n;
        EnumC2291f enumC2291f4 = EnumC2291f.f7867m;
        if (zM4454a || C2293h.m4454a(c2293h, enumC2291f3) || C2293h.m4454a(c2293h, enumC2291f4) || C2293h.m4454a(c2293h, enumC2291f2)) {
            accessibilityNodeInfoObtain2.setScrollable(true);
            if (c2293h.m4461g(19)) {
                if (C2293h.m4454a(c2293h, enumC2291f) || C2293h.m4454a(c2293h, enumC2291f4)) {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.HorizontalScrollView");
                } else {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.ScrollView");
                }
            }
        }
        if (m4474j(c2293h)) {
            if (C2293h.m4454a(c2293h, enumC2291f) || C2293h.m4454a(c2293h, enumC2291f4)) {
                if (Build.VERSION.SDK_INT < 33) {
                    accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, c2293h.f7925j, false));
                } else {
                    accessibilityNodeInfoObtain2.setCollectionInfo(AbstractC1605X.m3087p(c2293h.f7925j));
                }
            } else if (Build.VERSION.SDK_INT < 33) {
                accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(c2293h.f7925j, 1, false));
            } else {
                accessibilityNodeInfoObtain2.setCollectionInfo(AbstractC1605X.m3075d(c2293h.f7925j));
            }
        }
        C2293h c2293h7 = c2293h.f7905S;
        if (c2293h7 != null && m4474j(c2293h7) && c2293h.f7905S.m4461g(19)) {
            C2293h c2293h8 = c2293h.f7905S;
            ArrayList arrayList = c2293h8.f7906T;
            boolean z5 = (C2293h.m4454a(c2293h8, enumC2291f) || C2293h.m4454a(c2293h8, enumC2291f4)) ? false : true;
            int iIndexOf = arrayList.indexOf(c2293h);
            if (z5) {
                if (Build.VERSION.SDK_INT < 33) {
                    accessibilityNodeInfoObtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(iIndexOf, 1, 0, 1, c2293h.m4461g(10)));
                } else {
                    accessibilityNodeInfoObtain2.setCollectionItemInfo(AbstractC1605X.m3076e(iIndexOf, c2293h.m4461g(10)));
                }
            } else if (Build.VERSION.SDK_INT < 33) {
                accessibilityNodeInfoObtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, iIndexOf, 1, c2293h.m4461g(10)));
            } else {
                accessibilityNodeInfoObtain2.setCollectionItemInfo(AbstractC1605X.m3088q(iIndexOf, c2293h.m4461g(10)));
            }
        }
        if (C2293h.m4454a(c2293h, enumC2291f) || C2293h.m4454a(c2293h, enumC2291f3)) {
            accessibilityNodeInfoObtain2.addAction(4096);
        }
        if (C2293h.m4454a(c2293h, enumC2291f4) || C2293h.m4454a(c2293h, enumC2291f2)) {
            accessibilityNodeInfoObtain2.addAction(8192);
        }
        EnumC2291f enumC2291f5 = EnumC2291f.f7870p;
        boolean zM4454a2 = C2293h.m4454a(c2293h, enumC2291f5);
        EnumC2291f enumC2291f6 = EnumC2291f.f7871q;
        if (zM4454a2 || C2293h.m4454a(c2293h, enumC2291f6)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.SeekBar");
            if (C2293h.m4454a(c2293h, enumC2291f5)) {
                accessibilityNodeInfoObtain2.addAction(4096);
            }
            if (C2293h.m4454a(c2293h, enumC2291f6)) {
                accessibilityNodeInfoObtain2.addAction(8192);
            }
        }
        if (c2293h.m4461g(16)) {
            accessibilityNodeInfoObtain2.setLiveRegion(1);
        }
        if (c2293h.m4461g(5)) {
            C0417j c0417j = new C0417j();
            c0417j.f2044j = c2293h.f7933r;
            c0417j.f2043i = c2293h.f7934s;
            c0417j.f2045k = c2293h.m4459d();
            accessibilityNodeInfoObtain2.setText(c0417j.m971b());
            if (Build.VERSION.SDK_INT >= 28) {
                C0417j c0417j2 = new C0417j();
                c0417j2.f2044j = c2293h.f7931p;
                c0417j2.f2043i = c2293h.f7932q;
                c0417j2.f2046l = c2293h.f7887A;
                c0417j2.f2045k = c2293h.m4459d();
                SpannableString spannableStringM971b = c0417j2.m971b();
                C0417j c0417j3 = new C0417j();
                c0417j3.f2044j = c2293h.f7939x;
                c0417j3.f2043i = c2293h.f7940y;
                c0417j3.f2045k = c2293h.m4459d();
                CharSequence[] charSequenceArr = {spannableStringM971b, c0417j3.m971b()};
                int i10 = 0;
                CharSequence charSequenceConcat = null;
                for (int i11 = 2; i10 < i11; i11 = 2) {
                    CharSequence charSequence = charSequenceArr[i10];
                    if (charSequence != null && charSequence.length() > 0) {
                        charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
                    }
                    i10++;
                }
                z4 = false;
                accessibilityNodeInfoObtain2.setHintText(charSequenceConcat);
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
            if (!c2293h.m4461g(12)) {
                CharSequence charSequenceM4455b = C2293h.m4455b(c2293h);
                if (Build.VERSION.SDK_INT < 28 && c2293h.f7941z != null) {
                    charSequenceM4455b = ((Object) (charSequenceM4455b != null ? charSequenceM4455b : "")) + "\n" + c2293h.f7941z;
                }
                if (charSequenceM4455b != null) {
                    accessibilityNodeInfoObtain2.setContentDescription(charSequenceM4455b);
                }
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 28 && (str = c2293h.f7941z) != null) {
            accessibilityNodeInfoObtain2.setTooltipText(str);
            if (C2293h.m4455b(c2293h) == null) {
                accessibilityNodeInfoObtain2.setContentDescription(c2293h.f7941z);
            }
        }
        boolean zM4461g2 = c2293h.m4461g(1);
        boolean zM4461g3 = c2293h.m4461g(17);
        accessibilityNodeInfoObtain2.setCheckable((zM4461g2 || zM4461g3) ? true : z4);
        if (zM4461g2) {
            accessibilityNodeInfoObtain2.setChecked(c2293h.m4461g(2));
            if (c2293h.m4461g(9)) {
                accessibilityNodeInfoObtain2.setClassName("android.widget.RadioButton");
            } else {
                accessibilityNodeInfoObtain2.setClassName("android.widget.CheckBox");
            }
        } else if (zM4461g3) {
            accessibilityNodeInfoObtain2.setChecked(c2293h.m4461g(18));
            accessibilityNodeInfoObtain2.setClassName("android.widget.Switch");
        }
        accessibilityNodeInfoObtain2.setSelected(c2293h.m4461g(3));
        if (i12 >= 36 && c2293h.m4461g(27)) {
            accessibilityNodeInfoObtain2.setExpandedState(c2293h.m4461g(28) ? 3 : 1);
            if (C2293h.m4454a(c2293h, EnumC2291f.f7861F)) {
                accessibilityNodeInfoObtain2.addAction(262144);
            }
            if (C2293h.m4454a(c2293h, EnumC2291f.f7862G)) {
                accessibilityNodeInfoObtain2.addAction(524288);
            }
        }
        if (i12 >= 28) {
            accessibilityNodeInfoObtain2.setHeading(c2293h.f7889C > 0 ? true : z4);
        }
        C2293h c2293h9 = this.f7951i;
        if (c2293h9 == null || c2293h9.f7915b != i4) {
            accessibilityNodeInfoObtain2.addAction(64);
        } else {
            accessibilityNodeInfoObtain2.addAction(128);
        }
        ?? r4 = c2293h.f7908V;
        if (r4 != 0) {
            int size = r4.size();
            for (?? r7 = z4; r7 < size; r7++) {
                C2292g c2292g = (C2292g) r4.get(r7);
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(c2292g.f7882a, c2292g.f7885d));
            }
        }
        ?? r5 = c2293h.f7906T;
        int size2 = r5.size();
        ?? r8 = z4;
        while (r8 < size2) {
            Object obj = r5.get(r8);
            r8++;
            C2293h c2293h10 = (C2293h) obj;
            if (!c2293h10.m4461g(14)) {
                int i13 = c2293h10.f7924i;
                if (i13 != -1) {
                    interfaceC2275g.mo2759l(i13);
                    interfaceC2275g.mo2756f(c2293h10.f7924i);
                }
                accessibilityNodeInfoObtain2.addChild(view, c2293h10.f7915b);
            }
        }
        return accessibilityNodeInfoObtain2;
    }

    /* JADX INFO: renamed from: d */
    public final AccessibilityEvent m4468d(int i4, int i5) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i5);
        View view = this.f7943a;
        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        accessibilityEventObtain.setSource(view, i4);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4469e(MotionEvent motionEvent, boolean z4) {
        C2293h c2293hM4462h;
        if (this.f7945c.isTouchExplorationEnabled()) {
            HashMap map = this.f7949g;
            if (!map.isEmpty()) {
                C2293h c2293hM4462h2 = ((C2293h) map.get(0)).m4462h(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z4);
                if (c2293hM4462h2 == null || c2293hM4462h2.f7924i == -1) {
                    if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                        float x4 = motionEvent.getX();
                        float y4 = motionEvent.getY();
                        if (!map.isEmpty() && (c2293hM4462h = ((C2293h) map.get(0)).m4462h(new float[]{x4, y4, 0.0f, 1.0f}, z4)) != this.f7957o) {
                            if (c2293hM4462h != null) {
                                m4471g(c2293hM4462h.f7915b, 128);
                            }
                            C2293h c2293h = this.f7957o;
                            if (c2293h != null) {
                                m4471g(c2293h.f7915b, 256);
                            }
                            this.f7957o = c2293hM4462h;
                        }
                    } else {
                        if (motionEvent.getAction() != 10) {
                            motionEvent.toString();
                            return false;
                        }
                        C2293h c2293h2 = this.f7957o;
                        if (c2293h2 != null) {
                            m4471g(c2293h2.f7915b, 256);
                            this.f7957o = null;
                        }
                    }
                    return true;
                }
                if (!z4) {
                    return this.f7946d.onAccessibilityHoverEvent(c2293hM4462h2.f7915b, motionEvent);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4470f(C2293h c2293h, int i4, Bundle bundle, boolean z4) {
        int i5;
        int i6 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z5 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i7 = c2293h.f7922g;
        int i8 = c2293h.f7923h;
        if (i8 >= 0 && i7 >= 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 4) {
                        if (i6 == 8 || i6 == 16) {
                            if (z4) {
                                c2293h.f7923h = c2293h.f7933r.length();
                            } else {
                                c2293h.f7923h = 0;
                            }
                        }
                    } else if (z4 && i8 < c2293h.f7933r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(c2293h.f7933r.substring(c2293h.f7923h));
                        if (matcher.find()) {
                            c2293h.f7923h += matcher.start(1);
                        } else {
                            c2293h.f7923h = c2293h.f7933r.length();
                        }
                    } else if (!z4 && c2293h.f7923h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(c2293h.f7933r.substring(0, c2293h.f7923h));
                        if (matcher2.find()) {
                            c2293h.f7923h = matcher2.start(1);
                        } else {
                            c2293h.f7923h = 0;
                        }
                    }
                } else if (z4 && i8 < c2293h.f7933r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(c2293h.f7933r.substring(c2293h.f7923h));
                    matcher3.find();
                    if (matcher3.find()) {
                        c2293h.f7923h += matcher3.start(1);
                    } else {
                        c2293h.f7923h = c2293h.f7933r.length();
                    }
                } else if (!z4 && c2293h.f7923h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(c2293h.f7933r.substring(0, c2293h.f7923h));
                    if (matcher4.find()) {
                        c2293h.f7923h = matcher4.start(1);
                    }
                }
            } else if (z4 && i8 < c2293h.f7933r.length()) {
                c2293h.f7923h++;
            } else if (!z4 && (i5 = c2293h.f7923h) > 0) {
                c2293h.f7923h = i5 - 1;
            }
            if (!z5) {
                c2293h.f7922g = c2293h.f7923h;
            }
        }
        if (i7 != c2293h.f7922g || i8 != c2293h.f7923h) {
            String str = c2293h.f7933r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent accessibilityEventM4468d = m4468d(c2293h.f7915b, 8192);
            accessibilityEventM4468d.getText().add(str);
            accessibilityEventM4468d.setFromIndex(c2293h.f7922g);
            accessibilityEventM4468d.setToIndex(c2293h.f7923h);
            accessibilityEventM4468d.setItemCount(str.length());
            m4472h(accessibilityEventM4468d);
        }
        C0039g c0039g = this.f7944b;
        if (i6 == 1) {
            if (z4) {
                EnumC2291f enumC2291f = EnumC2291f.f7873s;
                if (C2293h.m4454a(c2293h, enumC2291f)) {
                    c0039g.m84B(i4, enumC2291f, Boolean.valueOf(z5));
                    return true;
                }
            }
            if (!z4) {
                EnumC2291f enumC2291f2 = EnumC2291f.f7874t;
                if (C2293h.m4454a(c2293h, enumC2291f2)) {
                    c0039g.m84B(i4, enumC2291f2, Boolean.valueOf(z5));
                    return true;
                }
            }
        } else if (i6 == 2) {
            if (z4) {
                EnumC2291f enumC2291f3 = EnumC2291f.f7858C;
                if (C2293h.m4454a(c2293h, enumC2291f3)) {
                    c0039g.m84B(i4, enumC2291f3, Boolean.valueOf(z5));
                    return true;
                }
            }
            if (!z4) {
                EnumC2291f enumC2291f4 = EnumC2291f.f7859D;
                if (C2293h.m4454a(c2293h, enumC2291f4)) {
                    c0039g.m84B(i4, enumC2291f4, Boolean.valueOf(z5));
                    return true;
                }
            }
        } else if (i6 == 4 || i6 == 8 || i6 == 16) {
            return true;
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i4) {
        if (i4 == 1) {
            C2293h c2293h = this.f7955m;
            if (c2293h != null) {
                return createAccessibilityNodeInfo(c2293h.f7915b);
            }
        } else if (i4 != 2) {
            return null;
        }
        C2293h c2293h2 = this.f7951i;
        if (c2293h2 != null) {
            return createAccessibilityNodeInfo(c2293h2.f7915b);
        }
        Integer num = this.f7952j;
        if (num != null) {
            return createAccessibilityNodeInfo(num.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m4471g(int i4, int i5) {
        if (this.f7945c.isEnabled()) {
            m4472h(m4468d(i4, i5));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4472h(AccessibilityEvent accessibilityEvent) {
        if (this.f7945c.isEnabled()) {
            View view = this.f7943a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4473i(boolean z4) {
        if (this.f7961s == z4) {
            return;
        }
        this.f7961s = z4;
        if (z4) {
            this.f7953k |= 1;
        } else {
            this.f7953k &= -2;
        }
        ((FlutterJNI) this.f7944b.f99k).setAccessibilityFeatures(this.f7953k);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m4474j(C2293h c2293h) {
        if (c2293h.f7925j > 1) {
            C2293h c2293h2 = this.f7951i;
            C2293h c2293h3 = null;
            if (c2293h2 != null) {
                C2293h c2293h4 = c2293h2.f7905S;
                while (true) {
                    if (c2293h4 == null) {
                        c2293h4 = null;
                        break;
                    }
                    if (c2293h4 == c2293h) {
                        break;
                    }
                    c2293h4 = c2293h4.f7905S;
                }
                if (c2293h4 != null) {
                    return true;
                }
            }
            C2293h c2293h5 = this.f7951i;
            C2287b c2287b = new C2287b();
            if (c2293h5 != null) {
                for (C2293h c2293h6 = c2293h5.f7905S; c2293h6 != null; c2293h6 = c2293h6.f7905S) {
                    if (c2287b.test(c2293h6)) {
                        c2293h3 = c2293h6;
                        break;
                    }
                }
                if (c2293h3 != null) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i4, int i5, Bundle bundle) {
        if (i4 >= 65536) {
            boolean zPerformAction = this.f7946d.performAction(i4, i5, bundle);
            if (zPerformAction && i5 == 128) {
                this.f7952j = null;
            }
            return zPerformAction;
        }
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.f7949g;
        C2293h c2293h = (C2293h) map.get(numValueOf);
        if (c2293h != null) {
            EnumC2291f enumC2291f = EnumC2291f.f7870p;
            EnumC2291f enumC2291f2 = EnumC2291f.f7871q;
            C0039g c0039g = this.f7944b;
            switch (i5) {
                case 16:
                    c0039g.m83A(i4, EnumC2291f.f7864j);
                    return true;
                case 32:
                    c0039g.m83A(i4, EnumC2291f.f7865k);
                    return true;
                case 64:
                    if (this.f7951i == null) {
                        this.f7943a.invalidate();
                    }
                    this.f7951i = c2293h;
                    c0039g.m83A(i4, EnumC2291f.f7879y);
                    HashMap map2 = new HashMap();
                    map2.put("type", "didGainFocus");
                    map2.put("nodeId", Integer.valueOf(c2293h.f7915b));
                    ((C0417j) c0039g.f98j).m982n(map2, null);
                    m4471g(i4, 32768);
                    if (!C2293h.m4454a(c2293h, enumC2291f) && !C2293h.m4454a(c2293h, enumC2291f2)) {
                        return true;
                    }
                    m4471g(i4, 4);
                    return true;
                case 128:
                    C2293h c2293h2 = this.f7951i;
                    if (c2293h2 != null && c2293h2.f7915b == i4) {
                        this.f7951i = null;
                    }
                    Integer num = this.f7952j;
                    if (num != null && num.intValue() == i4) {
                        this.f7952j = null;
                    }
                    c0039g.m83A(i4, EnumC2291f.f7880z);
                    m4471g(i4, 65536);
                    return true;
                case 256:
                    return m4470f(c2293h, i4, bundle, true);
                case 512:
                    return m4470f(c2293h, i4, bundle, false);
                case 4096:
                    EnumC2291f enumC2291f3 = EnumC2291f.f7868n;
                    if (C2293h.m4454a(c2293h, enumC2291f3)) {
                        c0039g.m83A(i4, enumC2291f3);
                        return true;
                    }
                    EnumC2291f enumC2291f4 = EnumC2291f.f7866l;
                    if (C2293h.m4454a(c2293h, enumC2291f4)) {
                        c0039g.m83A(i4, enumC2291f4);
                        return true;
                    }
                    if (C2293h.m4454a(c2293h, enumC2291f)) {
                        c2293h.f7933r = c2293h.f7935t;
                        c2293h.f7934s = c2293h.f7936u;
                        m4471g(i4, 4);
                        c0039g.m83A(i4, enumC2291f);
                        return true;
                    }
                    break;
                case 8192:
                    EnumC2291f enumC2291f5 = EnumC2291f.f7869o;
                    if (C2293h.m4454a(c2293h, enumC2291f5)) {
                        c0039g.m83A(i4, enumC2291f5);
                        return true;
                    }
                    EnumC2291f enumC2291f6 = EnumC2291f.f7867m;
                    if (C2293h.m4454a(c2293h, enumC2291f6)) {
                        c0039g.m83A(i4, enumC2291f6);
                        return true;
                    }
                    if (C2293h.m4454a(c2293h, enumC2291f2)) {
                        c2293h.f7933r = c2293h.f7937v;
                        c2293h.f7934s = c2293h.f7938w;
                        m4471g(i4, 4);
                        c0039g.m83A(i4, enumC2291f2);
                        return true;
                    }
                    break;
                case 16384:
                    c0039g.m83A(i4, EnumC2291f.f7876v);
                    return true;
                case 32768:
                    c0039g.m83A(i4, EnumC2291f.f7878x);
                    return true;
                case 65536:
                    c0039g.m83A(i4, EnumC2291f.f7877w);
                    return true;
                case 131072:
                    HashMap map3 = new HashMap();
                    if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                        map3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                        map3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                    } else {
                        map3.put("base", Integer.valueOf(c2293h.f7923h));
                        map3.put("extent", Integer.valueOf(c2293h.f7923h));
                    }
                    c0039g.m84B(i4, EnumC2291f.f7875u, map3);
                    C2293h c2293h3 = (C2293h) map.get(Integer.valueOf(i4));
                    c2293h3.f7922g = ((Integer) map3.get("base")).intValue();
                    c2293h3.f7923h = ((Integer) map3.get("extent")).intValue();
                    return true;
                case 262144:
                    c0039g.m83A(i4, EnumC2291f.f7861F);
                    return true;
                case 524288:
                    c0039g.m83A(i4, EnumC2291f.f7862G);
                    return true;
                case 1048576:
                    c0039g.m83A(i4, EnumC2291f.f7857B);
                    return true;
                case 2097152:
                    String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                    c0039g.m84B(i4, EnumC2291f.f7860E, string);
                    c2293h.f7933r = string;
                    c2293h.f7934s = null;
                    return true;
                case R.id.accessibilityActionShowOnScreen:
                    c0039g.m83A(i4, EnumC2291f.f7872r);
                    return true;
                default:
                    C2292g c2292g = (C2292g) this.f7950h.get(Integer.valueOf(i5 - 267386881));
                    if (c2292g != null) {
                        c0039g.m84B(i4, EnumC2291f.f7856A, Integer.valueOf(c2292g.f7883b));
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
