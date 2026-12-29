package p106Y2;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import io.flutter.plugin.editing.C2267i;
import io.flutter.plugin.editing.C2268j;
import io.flutter.plugin.platform.AbstractC2284p;
import io.flutter.plugin.platform.C2272d;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p002A1.C0017c;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p011C0.C0072s;
import p013C2.C0128o;
import p018D2.C0344r;
import p023E2.C0417j;
import p043I3.AbstractC0860G;
import p043I3.C0870Q;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p048J3.AbstractC0940c;
import p053K3.C1000t;
import p068O1.C1143g;
import p068O1.C1144h;
import p069O2.C1176m;
import p069O2.C1186w;
import p074P2.C1239h;
import p074P2.C1240i;
import p078Q2.C1268b;
import p107Z.C1506c;
import p107Z.C1509f;
import p110Z2.C1522a;
import p110Z2.C1530i;
import p110Z2.C1533l;
import p110Z2.C1539r;
import p110Z2.InterfaceC1534m;
import p110Z2.InterfaceC1535n;
import p111a.AbstractC1541a;
import p112a0.InterfaceC1571o;
import p113a1.C1618l;
import p115a3.C1644a;
import p117b.RunnableC1789c;
import p119b1.C1833h;
import p119b1.C1834i;
import p121b3.InterfaceC1845a;
import p125c3.C1855a;
import p133e3.C2046F;
import p133e3.C2060f;
import p133e3.C2061g;
import p137f3.C2125z;
import p150i1.AbstractC2198f0;
import p150i1.C2183W;
import p150i1.C2185Y;
import p150i1.C2191c;
import p150i1.C2200g0;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p157k.C2367e;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;
import p157k.RunnableC2366d;
import p157k.ViewOnKeyListenerC2368f;
import p159k1.C2412i;
import p162l.InterfaceC2453J;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p183p2.AbstractC2686a;
import p190r.AbstractC2864i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: Y2.k */
/* JADX INFO: loaded from: classes.dex */
public class C1496k implements InterfaceC1535n, InterfaceC0879g, InterfaceC1495j, InterfaceC2453J {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5211i;

    /* JADX INFO: renamed from: j */
    public Object f5212j;

    public /* synthetic */ C1496k(int i4, Object obj) {
        this.f5211i = i4;
        this.f5212j = obj;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m2686x(int i4) {
        return (48 <= i4 && i4 <= 57) || i4 == 35 || i4 == 42;
    }

    /* JADX INFO: renamed from: A */
    public void m2687A(float f, long j4) {
        InterfaceC1571o interfaceC1571oM87E = ((C0039g) this.f5212j).m87E();
        interfaceC1571oM87E.mo2938j(C1506c.m2722d(j4), C1506c.m2723e(j4));
        interfaceC1571oM87E.mo2933d(f);
        interfaceC1571oM87E.mo2938j(-C1506c.m2722d(j4), -C1506c.m2723e(j4));
    }

    /* JADX INFO: renamed from: B */
    public void m2688B(float f, float f4, long j4) {
        InterfaceC1571o interfaceC1571oM87E = ((C0039g) this.f5212j).m87E();
        interfaceC1571oM87E.mo2938j(C1506c.m2722d(j4), C1506c.m2723e(j4));
        interfaceC1571oM87E.mo2932c(f, f4);
        interfaceC1571oM87E.mo2938j(-C1506c.m2722d(j4), -C1506c.m2723e(j4));
    }

    /* JADX INFO: renamed from: C */
    public void m2689C(ArrayList arrayList) {
        C2272d c2272d = (C2272d) this.f5212j;
        int i4 = arrayList.isEmpty() ? 5894 : 1798;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            int iOrdinal = ((EnumC1492g) arrayList.get(i5)).ordinal();
            if (iOrdinal == 0) {
                i4 &= -5;
            } else if (iOrdinal == 1) {
                i4 &= -515;
            }
        }
        c2272d.f7807e = i4;
        c2272d.m4430b();
    }

    /* JADX INFO: renamed from: D */
    public void m2690D(float f, float f4) {
        ((C0039g) this.f5212j).m87E().mo2938j(f, f4);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX INFO: renamed from: E */
    public void m2691E(AbstractC2198f0 abstractC2198f0) {
        Object value;
        Object obj;
        AbstractC3284h.m5898e(abstractC2198f0, "newState");
        C0870Q c0870q = (C0870Q) this.f5212j;
        do {
            value = c0870q.getValue();
            AbstractC2198f0 abstractC2198f1 = (AbstractC2198f0) value;
            if (abstractC2198f1 instanceof C2185Y ? true : AbstractC3284h.m5894a(abstractC2198f1, C2200g0.f7589b)) {
                obj = abstractC2198f0;
            } else if (abstractC2198f1 instanceof C2191c) {
                int i4 = abstractC2198f0.f7582a;
                int i5 = abstractC2198f1.f7582a;
                obj = abstractC2198f1;
                if (i4 > i5) {
                    obj = abstractC2198f0;
                }
            } else {
                boolean z4 = abstractC2198f1 instanceof C2183W;
                obj = abstractC2198f1;
                if (!z4) {
                    throw new C0017c();
                }
            }
            C1000t c1000t = AbstractC0940c.f3660b;
            if (value == null) {
                value = c1000t;
            }
            if (obj == null) {
                obj = c1000t;
            }
        } while (!c0870q.m1671g(value, obj));
    }

    /* JADX INFO: renamed from: F */
    public void m2692F(int i4) {
        View decorView = ((C2272d) this.f5212j).f7803a.getWindow().getDecorView();
        switch (AbstractC2864i.m5506d(i4)) {
            case 0:
                decorView.performHapticFeedback(0);
                break;
            case 1:
                decorView.performHapticFeedback(1);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                decorView.performHapticFeedback(3);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                decorView.performHapticFeedback(6);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                decorView.performHapticFeedback(4);
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(16);
                }
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(3);
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(17);
                }
                break;
        }
    }

    @Override // p162l.InterfaceC2453J
    /* JADX INFO: renamed from: a */
    public void mo2693a(MenuC2371i menuC2371i, MenuItemC2372j menuItemC2372j) {
        ViewOnKeyListenerC2368f viewOnKeyListenerC2368f = (ViewOnKeyListenerC2368f) this.f5212j;
        Handler handler = viewOnKeyListenerC2368f.f8175n;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC2368f.f8177p;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (menuC2371i == ((C2367e) arrayList.get(i4)).f8161b) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 == -1) {
            return;
        }
        int i5 = i4 + 1;
        handler.postAtTime(new RunnableC2366d(this, i5 < arrayList.size() ? (C2367e) arrayList.get(i5) : null, menuItemC2372j, menuC2371i), menuC2371i, SystemClock.uptimeMillis() + 200);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: b */
    public void mo2677b(boolean z4) {
        ((C2277i) this.f5212j).f7840y = z4;
    }

    @Override // p162l.InterfaceC2453J
    /* JADX INFO: renamed from: c */
    public void mo2694c(MenuC2371i menuC2371i, MenuItem menuItem) {
        ((ViewOnKeyListenerC2368f) this.f5212j).f8175n.removeCallbacksAndMessages(menuC2371i);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: d */
    public void mo2678d(int i4, double d3, double d4) {
        C2277i c2277i = (C2277i) this.f5212j;
        if (c2277i.mo2756f(i4)) {
            return;
        }
        Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i4);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: e */
    public void mo2679e(int i4, int i5) {
        C2277i c2277i = (C2277i) this.f5212j;
        if (i5 != 0 && i5 != 1) {
            throw new IllegalStateException("Trying to set unknown direction value: " + i5 + "(view id: " + i4 + ")");
        }
        if (c2277i.mo2756f(i4)) {
            ((AbstractC2284p) c2277i.f7832q.get(Integer.valueOf(i4))).getClass();
            Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i4);
            return;
        }
        if (c2277i.f7834s.get(i4) != null) {
            throw new ClassCastException();
        }
        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i4);
    }

    @Override // p110Z2.InterfaceC1535n
    /* JADX INFO: renamed from: f */
    public void mo18f(C1522a c1522a, C1497l c1497l) {
        Bundle bundle;
        int i4 = 3;
        int i5 = 2;
        boolean z4 = false;
        z4 = false;
        switch (this.f5211i) {
            case 1:
                C0072s c0072s = (C0072s) this.f5212j;
                if (((C1855a) c0072s.f201k) == null) {
                    return;
                }
                String str = (String) c1522a.f5312j;
                Object obj = c1522a.f5313k;
                str.getClass();
                if (str.equals("ProcessText.processTextAction")) {
                    try {
                        ArrayList arrayList = (ArrayList) obj;
                        ((C1855a) c0072s.f201k).m3768a((String) arrayList.get(0), (String) arrayList.get(1), ((Boolean) arrayList.get(2)).booleanValue(), c1497l);
                        return;
                    } catch (IllegalStateException e2) {
                        c1497l.m2707a("error", e2.getMessage(), null);
                        return;
                    }
                }
                if (!str.equals("ProcessText.queryTextActions")) {
                    c1497l.m2708b();
                    return;
                }
                try {
                    c1497l.m2709d(((C1855a) c0072s.f201k).m3769b());
                    return;
                } catch (IllegalStateException e4) {
                    c1497l.m2707a("error", e4.getMessage(), null);
                    return;
                }
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1498m c1498m = (C1498m) this.f5212j;
                String str2 = (String) c1522a.f5312j;
                Object obj2 = c1522a.f5313k;
                str2.getClass();
                if (!str2.equals("get")) {
                    if (!str2.equals("put")) {
                        c1497l.m2708b();
                        return;
                    } else {
                        c1498m.f5217b = (byte[]) obj2;
                        c1497l.m2709d(null);
                        return;
                    }
                }
                c1498m.f5221f = true;
                if (c1498m.f5220e || !c1498m.f5216a) {
                    c1497l.m2709d(C1498m.m2710a(c1498m.f5217b));
                    return;
                } else {
                    c1498m.f5219d = c1497l;
                    return;
                }
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C1496k c1496k = (C1496k) this.f5212j;
                if (((C1522a) c1496k.f5212j) == null) {
                    return;
                }
                String str3 = (String) c1522a.f5312j;
                str3.getClass();
                switch (str3) {
                    case "Scribe.isFeatureAvailable":
                        try {
                            C1522a c1522a2 = (C1522a) c1496k.f5212j;
                            if (Build.VERSION.SDK_INT < 34) {
                                c1522a2.getClass();
                            } else if (((InputMethodManager) c1522a2.f5312j).isStylusHandwritingAvailable()) {
                                z4 = true;
                            }
                            c1497l.m2709d(Boolean.valueOf(z4));
                            return;
                        } catch (IllegalStateException e5) {
                            c1497l.m2707a("error", e5.getMessage(), null);
                            return;
                        }
                    case "Scribe.startStylusHandwriting":
                        if (Build.VERSION.SDK_INT < 33) {
                            c1497l.m2707a("error", "Requires API level 33 or higher.", null);
                            return;
                        }
                        try {
                            C1522a c1522a3 = (C1522a) c1496k.f5212j;
                            ((InputMethodManager) c1522a3.f5312j).startStylusHandwriting((View) c1522a3.f5313k);
                            c1497l.m2709d(null);
                            return;
                        } catch (IllegalStateException e6) {
                            c1497l.m2707a("error", e6.getMessage(), null);
                            return;
                        }
                    case "Scribe.isStylusHandwritingAvailable":
                        if (Build.VERSION.SDK_INT < 34) {
                            c1497l.m2707a("error", "Requires API level 34 or higher.", null);
                            return;
                        }
                        try {
                            c1497l.m2709d(Boolean.valueOf(((InputMethodManager) ((C1522a) c1496k.f5212j).f5312j).isStylusHandwritingAvailable()));
                            return;
                        } catch (IllegalStateException e7) {
                            c1497l.m2707a("error", e7.getMessage(), null);
                            return;
                        }
                    default:
                        c1497l.m2708b();
                        return;
                }
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                C0072s c0072s2 = (C0072s) this.f5212j;
                if (((C2267i) c0072s2.f201k) == null) {
                    return;
                }
                String str4 = (String) c1522a.f5312j;
                Object obj3 = c1522a.f5313k;
                str4.getClass();
                switch (str4.hashCode()) {
                    case -1779068172:
                        if (str4.equals("TextInput.setPlatformViewClient")) {
                        }
                        break;
                    case -1015421462:
                        if (str4.equals("TextInput.setEditingState")) {
                        }
                        break;
                    case -37561188:
                        if (str4.equals("TextInput.setClient")) {
                        }
                        break;
                    case 270476819:
                        if (str4.equals("TextInput.hide")) {
                        }
                        break;
                    case 270803918:
                        if (str4.equals("TextInput.show")) {
                        }
                        break;
                    case 649192816:
                        if (str4.equals("TextInput.sendAppPrivateCommand")) {
                        }
                        break;
                    case 1204752139:
                        if (str4.equals("TextInput.setEditableSizeAndTransform")) {
                        }
                        break;
                    case 1727570905:
                        if (str4.equals("TextInput.finishAutofillContext")) {
                        }
                        break;
                    case 1904427655:
                        if (str4.equals("TextInput.clearClient")) {
                        }
                        break;
                    case 2113369584:
                        if (str4.equals("TextInput.requestAutofill")) {
                        }
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    */
                /*
                    Method dump skipped, instruction units count: 1382
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: p106Y2.C1496k.mo18f(Z2.a, Y2.l):void");
            }

            @Override // p106Y2.InterfaceC1495j
            /* JADX INFO: renamed from: g */
            public void mo2680g(C1494i c1494i, C1240i c1240i) {
                C2277i c2277i = (C2277i) this.f5212j;
                int iM4436g = c2277i.m4436g(c1494i.f5209b);
                int iM4436g2 = c2277i.m4436g(c1494i.f5210c);
                int i4 = c1494i.f5208a;
                if (!c2277i.mo2756f(i4)) {
                    if (c2277i.f7834s.get(i4) != null) {
                        throw new ClassCastException();
                    }
                    Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i4);
                    return;
                }
                float f = c2277i.f7825j.getResources().getDisplayMetrics().density;
                AbstractC2284p abstractC2284p = (AbstractC2284p) c2277i.f7832q.get(Integer.valueOf(i4));
                C2268j c2268j = c2277i.f7829n;
                if (c2268j != null) {
                    if (c2268j.f7787e.f4270b == 3) {
                        c2268j.f7798p = true;
                    }
                    abstractC2284p.getClass();
                }
                abstractC2284p.getClass();
                if ((iM4436g == 0 && iM4436g2 == 0) || Build.VERSION.SDK_INT < 31) {
                    throw null;
                }
                throw null;
            }

            /* JADX INFO: renamed from: h */
            public void m2695h(String str) {
                InterfaceC1845a interfaceC1845a = (InterfaceC1845a) ((C1522a) this.f5212j).f5312j;
                if (C1522a.f5310l == null) {
                    C1186w c1186w = new C1186w();
                    c1186w.put("alias", 1010);
                    c1186w.put("allScroll", 1013);
                    c1186w.put("basic", 1000);
                    c1186w.put("cell", 1006);
                    c1186w.put("click", 1002);
                    c1186w.put("contextMenu", 1001);
                    c1186w.put("copy", 1011);
                    c1186w.put("forbidden", 1012);
                    c1186w.put("grab", 1020);
                    c1186w.put("grabbing", 1021);
                    c1186w.put("help", 1003);
                    c1186w.put("move", 1013);
                    c1186w.put("none", 0);
                    c1186w.put("noDrop", 1012);
                    c1186w.put("precise", 1007);
                    c1186w.put("text", 1008);
                    c1186w.put("resizeColumn", 1014);
                    c1186w.put("resizeDown", 1015);
                    c1186w.put("resizeUpLeft", 1016);
                    c1186w.put("resizeDownRight", 1017);
                    c1186w.put("resizeLeft", 1014);
                    c1186w.put("resizeLeftRight", 1014);
                    c1186w.put("resizeRight", 1014);
                    c1186w.put("resizeRow", 1015);
                    c1186w.put("resizeUp", 1015);
                    c1186w.put("resizeUpDown", 1015);
                    c1186w.put("resizeUpLeft", 1017);
                    c1186w.put("resizeUpRight", 1016);
                    c1186w.put("resizeUpLeftDownRight", 1017);
                    c1186w.put("resizeUpRightDownLeft", 1016);
                    c1186w.put("verticalText", 1009);
                    c1186w.put("wait", 1004);
                    c1186w.put("zoomIn", 1018);
                    c1186w.put("zoomOut", 1019);
                    C1522a.f5310l = c1186w;
                }
                interfaceC1845a.setPointerIcon(PointerIcon.getSystemIcon(((C1176m) interfaceC1845a).getContext(), ((Integer) C1522a.f5310l.getOrDefault(str, 1000)).intValue()));
            }

            /* JADX INFO: renamed from: i */
            public void mo2696i(int i4, C1833h c1833h, String str, Bundle bundle) {
            }

            @Override // p106Y2.InterfaceC1495j
            /* JADX INFO: renamed from: k */
            public void mo2681k(C1493h c1493h) {
                int i4 = c1493h.f5192a;
                C2277i c2277i = (C2277i) this.f5212j;
                float f = c2277i.f7825j.getResources().getDisplayMetrics().density;
                if (!c2277i.mo2756f(i4)) {
                    if (c2277i.f7834s.get(i4) != null) {
                        throw new ClassCastException();
                    }
                    Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i4);
                    return;
                }
                AbstractC2284p abstractC2284p = (AbstractC2284p) c2277i.f7832q.get(Integer.valueOf(i4));
                long j4 = c1493h.f5207p;
                int i5 = c1493h.f5196e;
                C0072s c0072s = c2277i.f7822B;
                c0072s.getClass();
                LongSparseArray longSparseArray = (LongSparseArray) c0072s.f200j;
                PriorityQueue priorityQueue = (PriorityQueue) c0072s.f201k;
                while (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() < j4) {
                    longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
                }
                if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j4) {
                    priorityQueue.poll();
                }
                longSparseArray.remove(j4);
                List<List> list = (List) c1493h.f5198g;
                ArrayList arrayList = new ArrayList();
                for (List list2 : list) {
                    MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                    pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
                    pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
                    pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
                    double d3 = f;
                    pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d3);
                    pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d3);
                    pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d3);
                    pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d3);
                    pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d3);
                    pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d3);
                    arrayList.add(pointerCoords);
                }
                MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i5]);
                List<List> list3 = (List) c1493h.f5197f;
                ArrayList arrayList2 = new ArrayList();
                for (List list4 : list3) {
                    MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                    pointerProperties.id = ((Integer) list4.get(0)).intValue();
                    pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
                    arrayList2.add(pointerProperties);
                }
                MotionEvent.obtain(c1493h.f5193b.longValue(), c1493h.f5194c.longValue(), c1493h.f5195d, c1493h.f5196e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i5]), pointerCoordsArr, c1493h.f5199h, c1493h.f5200i, c1493h.f5201j, c1493h.f5202k, c1493h.f5203l, c1493h.f5204m, c1493h.f5205n, c1493h.f5206o);
                abstractC2284p.getClass();
            }

            /* JADX INFO: renamed from: l */
            public C1833h mo2697l(int i4) {
                return null;
            }

            @Override // p106Y2.InterfaceC1495j
            /* JADX INFO: renamed from: m */
            public void mo2682m(int i4) {
                C2277i c2277i = (C2277i) this.f5212j;
                if (c2277i.mo2756f(i4)) {
                    ((AbstractC2284p) c2277i.f7832q.get(Integer.valueOf(i4))).getClass();
                    Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i4);
                    return;
                }
                if (c2277i.f7834s.get(i4) != null) {
                    throw new ClassCastException();
                }
                Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i4);
            }

            /* JADX INFO: renamed from: n */
            public C1833h mo2698n() {
                return null;
            }

            /* JADX INFO: renamed from: o */
            public CharSequence m2699o(EnumC1490e enumC1490e) {
                Activity activity = ((C2272d) this.f5212j).f7803a;
                ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
                CharSequence charSequence = null;
                if (clipboardManager.hasPrimaryClip()) {
                    try {
                        try {
                            ClipData primaryClip = clipboardManager.getPrimaryClip();
                            if (primaryClip != null) {
                                if (enumC1490e != null) {
                                    if (enumC1490e == EnumC1490e.f5179i) {
                                    }
                                }
                                ClipData.Item itemAt = primaryClip.getItemAt(0);
                                CharSequence text = itemAt.getText();
                                if (text != null) {
                                    return text;
                                }
                                try {
                                    Uri uri = itemAt.getUri();
                                    if (uri == null) {
                                        Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                                        return null;
                                    }
                                    String scheme = uri.getScheme();
                                    if (!scheme.equals("content")) {
                                        Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                                        return null;
                                    }
                                    AssetFileDescriptor assetFileDescriptorOpenTypedAssetFileDescriptor = activity.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                                    CharSequence charSequenceCoerceToText = itemAt.coerceToText(activity);
                                    if (assetFileDescriptorOpenTypedAssetFileDescriptor == null) {
                                        return charSequenceCoerceToText;
                                    }
                                    try {
                                        assetFileDescriptorOpenTypedAssetFileDescriptor.close();
                                        return charSequenceCoerceToText;
                                    } catch (IOException e2) {
                                        charSequence = charSequenceCoerceToText;
                                        e = e2;
                                        Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
                                        return charSequence;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    charSequence = text;
                                }
                            }
                        } catch (IOException e5) {
                            e = e5;
                        }
                    } catch (FileNotFoundException unused) {
                        Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                        return charSequence;
                    } catch (SecurityException e6) {
                        Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e6);
                        return charSequence;
                    }
                }
                return null;
            }

            @Override // p106Y2.InterfaceC1495j
            /* JADX INFO: renamed from: p */
            public void mo2683p(C1143g c1143g) {
                C2277i c2277i = (C2277i) this.f5212j;
                C2277i.m4432a(c2277i, c1143g);
                if (c2277i.f7827l.IsSurfaceControlEnabled()) {
                    throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
                }
                C1239h c1239h = c2277i.f7824i;
                String str = c1143g.f4263b;
                if (c1239h.f4551a.get(str) != null) {
                    throw new ClassCastException();
                }
                throw new IllegalStateException(AbstractC0025a.m58t("Trying to create a platform view of unregistered type: ", str));
            }

            @Override // p043I3.InterfaceC0879g
            /* JADX INFO: renamed from: q */
            public Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
                switch (this.f5211i) {
                    case 20:
                        Object objMo27q = ((InterfaceC0879g) this.f5212j).mo27q(new C2125z(interfaceC0880h, 0), interfaceC2542c);
                        return objMo27q == EnumC2577a.f8847i ? objMo27q : C2246m.f7694a;
                    default:
                        Object objMo27q2 = ((C0072s) this.f5212j).mo27q(new C2125z(interfaceC0880h, 1), interfaceC2542c);
                        return objMo27q2 == EnumC2577a.f8847i ? objMo27q2 : C2246m.f7694a;
                }
            }

            @Override // p106Y2.InterfaceC1495j
            /* JADX INFO: renamed from: r */
            public void mo2684r(int i4) {
                switch (this.f5211i) {
                    case 26:
                        if (((C2277i) this.f5212j).f7834s.get(i4) != null) {
                            throw new ClassCastException();
                        }
                        Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i4);
                        return;
                    default:
                        if (((C2276h) this.f5212j).f7814o.get(i4) != null) {
                            throw new ClassCastException();
                        }
                        Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + i4);
                        return;
                }
            }

            @Override // p106Y2.InterfaceC1495j
            /* JADX INFO: renamed from: s */
            public long mo2685s(C1143g c1143g) {
                C2277i c2277i = (C2277i) this.f5212j;
                C2277i.m4432a(c2277i, c1143g);
                int i4 = c1143g.f4262a;
                if (c2277i.f7837v.get(i4) != null) {
                    throw new IllegalStateException(AbstractC1489d.m2665o(i4, "Trying to create an already created platform view, view id: "));
                }
                if (c2277i.f7828m == null) {
                    throw new IllegalStateException(AbstractC1489d.m2665o(i4, "Texture registry is null. This means that platform views controller was detached, view id: "));
                }
                if (c2277i.f7826k == null) {
                    throw new IllegalStateException(AbstractC1489d.m2665o(i4, "Flutter view is null. This means the platform views controller doesn't have an attached view, view id: "));
                }
                C1239h c1239h = c2277i.f7824i;
                String str = c1143g.f4263b;
                if (c1239h.f4551a.get(str) == null) {
                    throw new IllegalStateException(AbstractC0025a.m58t("Trying to create a platform view of unregistered type: ", str));
                }
                throw new ClassCastException();
            }

            /* JADX INFO: renamed from: t */
            public AbstractC2198f0 m2700t() {
                return (AbstractC2198f0) ((C0870Q) this.f5212j).getValue();
            }

            /* JADX INFO: renamed from: u */
            public String m2701u(String str, String str2) {
                C1644a c1644a = (C1644a) this.f5212j;
                Context contextCreateConfigurationContext = c1644a.f5513b;
                if (str2 != null) {
                    Locale localeM3211a = C1644a.m3211a(str2);
                    Configuration configuration = new Configuration(c1644a.f5513b.getResources().getConfiguration());
                    configuration.setLocale(localeM3211a);
                    contextCreateConfigurationContext = c1644a.f5513b.createConfigurationContext(configuration);
                }
                int identifier = contextCreateConfigurationContext.getResources().getIdentifier(str, "string", c1644a.f5513b.getPackageName());
                if (identifier != 0) {
                    return contextCreateConfigurationContext.getResources().getString(identifier);
                }
                return null;
            }

            /* JADX INFO: renamed from: v */
            public void mo2702v() {
                View view = (View) this.f5212j;
                if (view != null) {
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }

            /* JADX INFO: renamed from: w */
            public void m2703w(float f, float f4, float f5, float f6) {
                C0039g c0039g = (C0039g) this.f5212j;
                InterfaceC1571o interfaceC1571oM87E = c0039g.m87E();
                long jM2831k = AbstractC1541a.m2831k(C1509f.m2739d(c0039g.m88F()) - (f5 + f), C1509f.m2737b(c0039g.m88F()) - (f6 + f4));
                if (C1509f.m2739d(jM2831k) < 0.0f || C1509f.m2737b(jM2831k) < 0.0f) {
                    throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
                }
                c0039g.m101T(jM2831k);
                interfaceC1571oM87E.mo2938j(f, f4);
            }

            /* JADX INFO: renamed from: y */
            public void m2704y(C1144h c1144h, List list) {
                C2046F c2046f = new C2046F(AbstractC2686a.m5202q(c1144h), AbstractC2686a.m5203r(list));
                C2061g c2061g = (C2061g) this.f5212j;
                C0128o c0128o = new C0128o(9, new C0344r(14));
                c2061g.getClass();
                String strM58t = AbstractC0025a.m58t("dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated", "");
                new C0417j(c2061g.f7138a, strM58t, (InterfaceC1534m) C2061g.f7137b.getValue(), null).m982n(AbstractC2350m.m4591t(c2046f), new C2060f(c0128o, strM58t, 0));
            }

            /* JADX INFO: renamed from: z */
            public boolean mo2705z(int i4, int i5, Bundle bundle) {
                return false;
            }

            public C1496k(View view) {
                this.f5211i = 12;
                if (Build.VERSION.SDK_INT < 30) {
                    this.f5212j = new C1496k(11, view);
                    return;
                }
                C1618l c1618l = new C1618l(11, view);
                c1618l.f5471k = view;
                this.f5212j = c1618l;
            }

            public C1496k(RunnableC1789c runnableC1789c) {
                this.f5211i = 10;
                this.f5212j = new CopyOnWriteArrayList();
                new HashMap();
            }

            public C1496k(int i4) {
                this.f5211i = i4;
                switch (i4) {
                    case 21:
                        this.f5212j = new AtomicInteger(0);
                        break;
                    case 22:
                    default:
                        this.f5212j = new C1834i(this);
                        break;
                    case 23:
                        this.f5212j = AbstractC0860G.m1659a(C2200g0.f7589b);
                        break;
                }
            }

            public C1496k(C1268b c1268b, int i4) {
                this.f5211i = i4;
                switch (i4) {
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        new C1530i(c1268b, "flutter/scribe", C1533l.f5325a).m2772c(new C1496k(3, this));
                        break;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    default:
                        new C1530i(c1268b, "flutter/platform_views", C1539r.f5329a).m2772c(new C0020c(27, this));
                        break;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        new C1530i(c1268b, "flutter/sensitivecontent", C1539r.f5329a).m2772c(new C1496k(5, this));
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        new C1530i(c1268b, "flutter/spellcheck", C1539r.f5329a).m2772c(new C1496k(7, this));
                        break;
                }
            }
        }
