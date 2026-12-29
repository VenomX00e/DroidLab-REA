package p191r0;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.lightsourcelabs.droidlab.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import p002A1.C0017c;
import p008B2.C0039g;
import p009B3.C0041a;
import p013C2.C0105c0;
import p013C2.RunnableC0104c;
import p018D2.C0321m0;
import p018D2.ViewOnAttachStateChangeListenerC0368x;
import p035H.C0743r;
import p038H3.AbstractC0777j;
import p038H3.C0770c;
import p079R.C1293k;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p107Z.C1506c;
import p107Z.C1507d;
import p113a1.C1608b;
import p119b1.C1833h;
import p152i3.C2239f;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2354q;
import p156j3.C2357t;
import p167m.C2528a;
import p176o.AbstractC2600i;
import p176o.AbstractC2601j;
import p176o.AbstractC2602k;
import p176o.C2591J;
import p176o.C2597f;
import p176o.C2608q;
import p176o.C2609r;
import p176o.C2610s;
import p176o.C2611t;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2760Z;
import p186q0.C2736A;
import p211v3.InterfaceC3207f;
import p213w0.AbstractC3247h;
import p213w0.C3240a;
import p213w0.C3244e;
import p213w0.C3246g;
import p213w0.C3248i;
import p213w0.C3252m;
import p213w0.C3255p;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p217x.C3332y;
import p218x0.EnumC3334a;
import p223y0.C3385a;
import p223y0.C3387c;
import p223y0.C3394j;
import p223y0.C3408x;
import p223y0.C3410z;
import p226y3.AbstractC3457a;
import p228z0.C3487w;

/* JADX INFO: renamed from: r0.B */
/* JADX INFO: loaded from: classes.dex */
public final class C2893B extends C1608b {

    /* JADX INFO: renamed from: N */
    public static final C2609r f9882N;

    /* JADX INFO: renamed from: A */
    public C2610s f9883A;

    /* JADX INFO: renamed from: B */
    public final C2611t f9884B;

    /* JADX INFO: renamed from: C */
    public final C2608q f9885C;

    /* JADX INFO: renamed from: D */
    public final C2608q f9886D;

    /* JADX INFO: renamed from: E */
    public final String f9887E;

    /* JADX INFO: renamed from: F */
    public final String f9888F;

    /* JADX INFO: renamed from: G */
    public final C0039g f9889G;

    /* JADX INFO: renamed from: H */
    public final C2610s f9890H;

    /* JADX INFO: renamed from: I */
    public C2985w0 f9891I;

    /* JADX INFO: renamed from: J */
    public boolean f9892J;

    /* JADX INFO: renamed from: K */
    public final RunnableC0104c f9893K;

    /* JADX INFO: renamed from: L */
    public final ArrayList f9894L;

    /* JADX INFO: renamed from: M */
    public final C2891A f9895M;

    /* JADX INFO: renamed from: d */
    public final C2974r f9896d;

    /* JADX INFO: renamed from: e */
    public int f9897e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f */
    public final C2891A f9898f = new C2891A(this, 0);

    /* JADX INFO: renamed from: g */
    public final AccessibilityManager f9899g;

    /* JADX INFO: renamed from: h */
    public long f9900h;

    /* JADX INFO: renamed from: i */
    public final AccessibilityManagerAccessibilityStateChangeListenerC2976s f9901i;

    /* JADX INFO: renamed from: j */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC2978t f9902j;

    /* JADX INFO: renamed from: k */
    public List f9903k;

    /* JADX INFO: renamed from: l */
    public final Handler f9904l;

    /* JADX INFO: renamed from: m */
    public final C2984w f9905m;

    /* JADX INFO: renamed from: n */
    public int f9906n;

    /* JADX INFO: renamed from: o */
    public C1833h f9907o;

    /* JADX INFO: renamed from: p */
    public boolean f9908p;

    /* JADX INFO: renamed from: q */
    public final C2610s f9909q;

    /* JADX INFO: renamed from: r */
    public final C2610s f9910r;

    /* JADX INFO: renamed from: s */
    public final C2591J f9911s;

    /* JADX INFO: renamed from: t */
    public final C2591J f9912t;

    /* JADX INFO: renamed from: u */
    public int f9913u;

    /* JADX INFO: renamed from: v */
    public Integer f9914v;

    /* JADX INFO: renamed from: w */
    public final C2597f f9915w;

    /* JADX INFO: renamed from: x */
    public final C0770c f9916x;

    /* JADX INFO: renamed from: y */
    public boolean f9917y;

    /* JADX INFO: renamed from: z */
    public C2988y f9918z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i4 = AbstractC2600i.f8911a;
        C2609r c2609r = new C2609r(32);
        int i5 = c2609r.f8937b;
        if (i5 < 0) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i5, "Index ", " must be in 0..");
            sbM2668r.append(c2609r.f8937b);
            throw new IndexOutOfBoundsException(sbM2668r.toString());
        }
        int i6 = i5 + 32;
        int[] iArr2 = c2609r.f8936a;
        if (iArr2.length < i6) {
            int[] iArrCopyOf = Arrays.copyOf(iArr2, Math.max(i6, (iArr2.length * 3) / 2));
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            c2609r.f8936a = iArrCopyOf;
        }
        int[] iArr3 = c2609r.f8936a;
        int i7 = c2609r.f8937b;
        if (i5 != i7) {
            AbstractC2348k.m4532n0(i6, i5, i7, iArr3, iArr3);
        }
        AbstractC2348k.m4534p0(i5, 0, 12, iArr, iArr3);
        c2609r.f8937b += 32;
        f9882N = c2609r;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [r0.s] */
    /* JADX WARN: Type inference failed for: r2v5, types: [r0.t] */
    public C2893B(C2974r c2974r) {
        this.f9896d = c2974r;
        Object systemService = c2974r.getContext().getSystemService("accessibility");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f9899g = accessibilityManager;
        this.f9900h = 100L;
        this.f9901i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: r0.s
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z4) {
                C2893B c2893b = this.f10256a;
                c2893b.f9903k = z4 ? c2893b.f9899g.getEnabledAccessibilityServiceList(-1) : C2357t.f8136i;
            }
        };
        this.f9902j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: r0.t
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z4) {
                C2893B c2893b = this.f10270a;
                c2893b.f9903k = c2893b.f9899g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f9903k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f9904l = new Handler(Looper.getMainLooper());
        this.f9905m = new C2984w(this);
        this.f9906n = Integer.MIN_VALUE;
        this.f9909q = new C2610s();
        this.f9910r = new C2610s();
        this.f9911s = new C2591J(0);
        this.f9912t = new C2591J(0);
        this.f9913u = -1;
        this.f9915w = new C2597f(0);
        this.f9916x = AbstractC0777j.m1561a(1, 6, null);
        this.f9917y = true;
        C2610s c2610s = AbstractC2601j.f8912a;
        AbstractC3284h.m5896c(c2610s, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f9883A = c2610s;
        this.f9884B = new C2611t();
        this.f9885C = new C2608q();
        this.f9886D = new C2608q();
        this.f9887E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f9888F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f9889G = new C0039g(4);
        this.f9890H = new C2610s();
        C3252m c3252mM5852a = c2974r.getSemanticsOwner().m5852a();
        AbstractC3284h.m5896c(c2610s, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f9891I = new C2985w0(c3252mM5852a, c2610s);
        c2974r.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0368x(3, this));
        this.f9893K = new RunnableC0104c(27, this);
        this.f9894L = new ArrayList();
        this.f9895M = new C2891A(this, 1);
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m5518C(C2893B c2893b, int i4, int i5, Integer num, int i6) {
        if ((i6 & 4) != 0) {
            num = null;
        }
        c2893b.m5526B(i4, i5, num, null);
    }

    /* JADX INFO: renamed from: K */
    public static CharSequence m5519K(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i4 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i4 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i4);
                AbstractC3284h.m5896c(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m5520p(C3252m c3252m) {
        Object obj = c3252m.f11039d.f11031i.get(C3255p.f11087z);
        if (obj == null) {
            obj = null;
        }
        EnumC3334a enumC3334a = (EnumC3334a) obj;
        LinkedHashMap linkedHashMap = c3252m.f11039d.f11031i;
        Object obj2 = linkedHashMap.get(C3255p.f11079r);
        if (obj2 == null) {
            obj2 = null;
        }
        boolean z4 = enumC3334a != null;
        Object obj3 = linkedHashMap.get(C3255p.f11086y);
        if (((Boolean) (obj3 != null ? obj3 : null)) != null) {
            return true;
        }
        return z4;
    }

    /* JADX INFO: renamed from: r */
    public static String m5521r(C3252m c3252m) {
        C3387c c3387c;
        if (c3252m != null) {
            C3248i c3248i = c3252m.f11039d;
            LinkedHashMap linkedHashMap = c3248i.f11031i;
            C3259t c3259t = C3255p.f11062a;
            if (linkedHashMap.containsKey(c3259t)) {
                return AbstractC2686a.m5201p(",", (List) c3248i.m5835c(c3259t));
            }
            C3259t c3259t2 = C3255p.f11084w;
            if (linkedHashMap.containsKey(c3259t2)) {
                Object obj = linkedHashMap.get(c3259t2);
                if (obj == null) {
                    obj = null;
                }
                C3387c c3387c2 = (C3387c) obj;
                if (c3387c2 != null) {
                    return c3387c2.f11458i;
                }
            } else {
                Object obj2 = linkedHashMap.get(C3255p.f11081t);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null && (c3387c = (C3387c) AbstractC2349l.m4548T(list)) != null) {
                    return c3387c.f11458i;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m5522v(C3246g c3246g, float f) {
        C3332y c3332y = c3246g.f11003a;
        if (f >= 0.0f || ((Number) c3332y.mo135a()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) c3332y.mo135a()).floatValue() < ((Number) c3246g.f11004b.mo135a()).floatValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m5523w(C3246g c3246g) {
        C3332y c3332y = c3246g.f11003a;
        if (((Number) c3332y.mo135a()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) c3332y.mo135a()).floatValue();
        ((Number) c3246g.f11004b.mo135a()).floatValue();
        return false;
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m5524x(C3246g c3246g) {
        C3332y c3332y = c3246g.f11003a;
        if (((Number) c3332y.mo135a()).floatValue() < ((Number) c3246g.f11004b.mo135a()).floatValue()) {
            return true;
        }
        ((Number) c3332y.mo135a()).floatValue();
        return false;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m5525A(AccessibilityEvent accessibilityEvent) {
        if (!m5547s()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f9908p = true;
        }
        try {
            return ((Boolean) this.f9898f.mo64h(accessibilityEvent)).booleanValue();
        } finally {
            this.f9908p = false;
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m5526B(int i4, int i5, Integer num, List list) {
        if (i4 == Integer.MIN_VALUE || !m5547s()) {
            return false;
        }
        AccessibilityEvent accessibilityEventM5540j = m5540j(i4, i5);
        if (num != null) {
            accessibilityEventM5540j.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventM5540j.setContentDescription(AbstractC2686a.m5201p(",", list));
        }
        Trace.beginSection("sendEvent");
        try {
            return m5525A(accessibilityEventM5540j);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m5527D(int i4, int i5, String str) {
        AccessibilityEvent accessibilityEventM5540j = m5540j(m5550y(i4), 32);
        accessibilityEventM5540j.setContentChangeTypes(i5);
        if (str != null) {
            accessibilityEventM5540j.getText().add(str);
        }
        m5525A(accessibilityEventM5540j);
    }

    /* JADX INFO: renamed from: E */
    public final void m5528E(int i4) {
        C2988y c2988y = this.f9918z;
        if (c2988y != null) {
            C3252m c3252m = c2988y.f10288a;
            if (i4 != c3252m.f11042g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c2988y.f10293f <= 1000) {
                AccessibilityEvent accessibilityEventM5540j = m5540j(m5550y(c3252m.f11042g), 131072);
                accessibilityEventM5540j.setFromIndex(c2988y.f10291d);
                accessibilityEventM5540j.setToIndex(c2988y.f10292e);
                accessibilityEventM5540j.setAction(c2988y.f10289b);
                accessibilityEventM5540j.setMovementGranularity(c2988y.f10290c);
                accessibilityEventM5540j.getText().add(m5521r(c3252m));
                m5525A(accessibilityEventM5540j);
            }
        }
        this.f9918z = null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13771. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: F */
    public final void m5529F(p176o.C2610s r41) {
        /*
            Method dump skipped, instruction units count: 1377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p191r0.C2893B.m5529F(o.s):void");
    }

    /* JADX INFO: renamed from: G */
    public final void m5530G(C2736A c2736a, C2611t c2611t) {
        C3248i c3248iM5254n;
        if (c2736a.m5227C() && !this.f9896d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c2736a)) {
            C2736A c2736a2 = null;
            if (!c2736a.f9309C.m1494f(8)) {
                c2736a = c2736a.m5257q();
                while (true) {
                    if (c2736a == null) {
                        c2736a = null;
                        break;
                    } else if (c2736a.f9309C.m1494f(8)) {
                        break;
                    } else {
                        c2736a = c2736a.m5257q();
                    }
                }
            }
            if (c2736a == null || (c3248iM5254n = c2736a.m5254n()) == null) {
                return;
            }
            if (!c3248iM5254n.f11032j) {
                for (C2736A c2736aM5257q = c2736a.m5257q(); c2736aM5257q != null; c2736aM5257q = c2736aM5257q.m5257q()) {
                    C3248i c3248iM5254n2 = c2736aM5257q.m5254n();
                    if (c3248iM5254n2 != null && c3248iM5254n2.f11032j) {
                        c2736a2 = c2736aM5257q;
                        break;
                    }
                }
                if (c2736a2 != null) {
                    c2736a = c2736a2;
                }
            }
            int i4 = c2736a.f9321j;
            if (c2611t.m5048a(i4)) {
                m5518C(this, m5550y(i4), 2048, 1, 8);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m5531H(C2736A c2736a) {
        if (c2736a.m5227C() && !this.f9896d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c2736a)) {
            int i4 = c2736a.f9321j;
            C3246g c3246g = (C3246g) this.f9909q.m5044e(i4);
            C3246g c3246g2 = (C3246g) this.f9910r.m5044e(i4);
            if (c3246g == null && c3246g2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventM5540j = m5540j(i4, 4096);
            if (c3246g != null) {
                accessibilityEventM5540j.setScrollX((int) ((Number) c3246g.f11003a.mo135a()).floatValue());
                accessibilityEventM5540j.setMaxScrollX((int) ((Number) c3246g.f11004b.mo135a()).floatValue());
            }
            if (c3246g2 != null) {
                accessibilityEventM5540j.setScrollY((int) ((Number) c3246g2.f11003a.mo135a()).floatValue());
                accessibilityEventM5540j.setMaxScrollY((int) ((Number) c3246g2.f11004b.mo135a()).floatValue());
            }
            m5525A(accessibilityEventM5540j);
        }
    }

    /* JADX INFO: renamed from: I */
    public final boolean m5532I(C3252m c3252m, int i4, int i5, boolean z4) {
        String strM5521r;
        C3248i c3248i = c3252m.f11039d;
        int i6 = c3252m.f11042g;
        C3259t c3259t = AbstractC3247h.f11012h;
        if (c3248i.f11031i.containsKey(c3259t) && AbstractC2905H.m5563e(c3252m)) {
            InterfaceC3207f interfaceC3207f = (InterfaceC3207f) ((C3240a) c3252m.f11039d.m5835c(c3259t)).f10995b;
            if (interfaceC3207f != null) {
                return ((Boolean) interfaceC3207f.mo955c(Integer.valueOf(i4), Integer.valueOf(i5), Boolean.valueOf(z4))).booleanValue();
            }
        } else if ((i4 != i5 || i5 != this.f9913u) && (strM5521r = m5521r(c3252m)) != null) {
            if (i4 < 0 || i4 != i5 || i5 > strM5521r.length()) {
                i4 = -1;
            }
            this.f9913u = i4;
            boolean z5 = strM5521r.length() > 0;
            m5525A(m5541k(m5550y(i6), z5 ? Integer.valueOf(this.f9913u) : null, z5 ? Integer.valueOf(this.f9913u) : null, z5 ? Integer.valueOf(strM5521r.length()) : null, strM5521r));
            m5528E(i6);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ba A[EDGE_INSN: B:28:0x00ba->B:29:0x00ce BREAK  A[LOOP:2: B:17:0x0052->B:27:0x00b7]] */
    /* JADX INFO: renamed from: J */
    public final ArrayList m5533J(boolean z4, ArrayList arrayList) {
        int i4;
        C2610s c2610s = AbstractC2601j.f8912a;
        C2610s c2610s2 = new C2610s();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            m5542l((C3252m) arrayList.get(i5), arrayList2, c2610s2);
        }
        ArrayList arrayList3 = new ArrayList();
        int iM4588q = AbstractC2350m.m4588q(arrayList2);
        if (iM4588q >= 0) {
            int i6 = 0;
            while (true) {
                C3252m c3252m = (C3252m) arrayList2.get(i6);
                if (i6 == 0) {
                    arrayList3.add(new C2239f(c3252m.m5843f(), AbstractC2350m.m4593v(c3252m)));
                    break;
                }
                float f = c3252m.m5843f().f5257b;
                float f4 = c3252m.m5843f().f5259d;
                boolean z5 = f >= f4;
                int iM4588q2 = AbstractC2350m.m4588q(arrayList3);
                if (iM4588q2 < 0) {
                    arrayList3.add(new C2239f(c3252m.m5843f(), AbstractC2350m.m4593v(c3252m)));
                    break;
                }
                int i7 = 0;
                while (true) {
                    C1507d c1507d = (C1507d) ((C2239f) arrayList3.get(i7)).f7683i;
                    float f5 = c1507d.f5257b;
                    float f6 = c1507d.f5259d;
                    boolean z6 = f5 >= f6;
                    if (!z5 && !z6 && Math.max(f, f5) < Math.min(f4, f6)) {
                        arrayList3.set(i7, new C2239f(new C1507d(Math.max(c1507d.f5256a, 0.0f), Math.max(c1507d.f5257b, f), Math.min(c1507d.f5258c, Float.POSITIVE_INFINITY), Math.min(f6, f4)), ((C2239f) arrayList3.get(i7)).f7684j));
                        ((List) ((C2239f) arrayList3.get(i7)).f7684j).add(c3252m);
                        break;
                    }
                    if (i7 == iM4588q2) {
                        arrayList3.add(new C2239f(c3252m.m5843f(), AbstractC2350m.m4593v(c3252m)));
                        break;
                    }
                    i7++;
                }
                if (i6 == iM4588q) {
                    break;
                }
                i6++;
            }
        }
        AbstractC2354q.m4599K(arrayList3, C2986x.f10284d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i8 = 0;
        while (true) {
            i4 = 3;
            if (i8 >= size2) {
                break;
            }
            C2239f c2239f = (C2239f) arrayList3.get(i8);
            AbstractC2354q.m4599K((List) c2239f.f7684j, new C0105c0(new C0105c0(z4 ? C2986x.f10283c : C2986x.f10282b), i4));
            arrayList4.addAll((Collection) c2239f.f7684j);
            i8++;
        }
        AbstractC2354q.m4599K(arrayList4, new C0743r(i4));
        int size3 = 0;
        while (size3 <= AbstractC2350m.m4588q(arrayList4)) {
            List list = (List) c2610s2.m5044e(((C3252m) arrayList4.get(size3)).f11042g);
            if (list != null) {
                if (m5548t((C3252m) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public final void m5534L() {
        long j4;
        long j5;
        long j6;
        char c2;
        long[] jArr;
        long[] jArr2;
        long j7;
        int i4;
        int iNumberOfTrailingZeros;
        char c4;
        C2985w0 c2985w0;
        C2611t c2611t = new C2611t();
        C2611t c2611t2 = this.f9884B;
        int[] iArr = c2611t2.f8945b;
        long[] jArr3 = c2611t2.f8944a;
        int length = jArr3.length - 2;
        C2610s c2610s = this.f9890H;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            j4 = 128;
            j5 = 255;
            while (true) {
                long j8 = jArr3[i6];
                char c5 = 7;
                j6 = -9187201950435737472L;
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j8 & 255) < 128) {
                            int i9 = iArr[(i6 << 3) + i8];
                            c4 = c5;
                            C2987x0 c2987x0 = (C2987x0) m5545o().m5044e(i9);
                            Object obj = null;
                            C3252m c3252m = c2987x0 != null ? c2987x0.f10286a : null;
                            if (c3252m != null) {
                                if (!c3252m.f11039d.f11031i.containsKey(C3255p.f11065d)) {
                                    c2611t.m5048a(i9);
                                    c2985w0 = (C2985w0) c2610s.m5044e(i9);
                                    if (c2985w0 != null) {
                                        Object obj2 = c2985w0.f10280a.f11031i.get(C3255p.f11065d);
                                        obj = (String) (obj2 != null ? obj2 : null);
                                    }
                                    m5527D(i9, 32, obj);
                                }
                            } else {
                                c2611t.m5048a(i9);
                                c2985w0 = (C2985w0) c2610s.m5044e(i9);
                                if (c2985w0 != null) {
                                    Object obj3 = c2985w0.f10280a.f11031i.get(C3255p.f11065d);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                m5527D(i9, 32, obj);
                            }
                        } else {
                            c4 = c5;
                        }
                        j8 >>= 8;
                        i8++;
                        c5 = c4;
                    }
                    c2 = c5;
                    if (i7 != 8) {
                        break;
                    }
                } else {
                    c2 = 7;
                }
                if (i6 == length) {
                    break;
                } else {
                    i6++;
                }
            }
        } else {
            j4 = 128;
            j5 = 255;
            j6 = -9187201950435737472L;
            c2 = 7;
        }
        int[] iArr2 = c2611t.f8945b;
        long[] jArr4 = c2611t.f8944a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i10 = 0;
            while (true) {
                long j9 = jArr4[i10];
                if ((((~j9) << c2) & j9 & j6) != j6) {
                    int i11 = 8 - ((~(i10 - length2)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j9 & j5) < j4) {
                            int i13 = iArr2[(i10 << 3) + i12];
                            int iHashCode = Integer.hashCode(i13) * (-862048943);
                            int i14 = iHashCode ^ (iHashCode << 16);
                            int i15 = i14 & 127;
                            int i16 = c2611t2.f8946c;
                            int i17 = (i14 >>> 7) & i16;
                            i4 = i5;
                            int i18 = 0;
                            while (true) {
                                long[] jArr5 = c2611t2.f8944a;
                                int i19 = i17 >> 3;
                                jArr2 = jArr4;
                                int i20 = (i17 & 7) << 3;
                                j7 = j9;
                                long j10 = (jArr5[i19] >>> i20) | ((jArr5[i19 + 1] << (64 - i20)) & ((-i20) >> 63));
                                int i21 = i16;
                                long j11 = (((long) i15) * 72340172838076673L) ^ j10;
                                long j12 = (j11 - 72340172838076673L) & (~j11) & j6;
                                while (j12 != 0) {
                                    iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j12) >> 3)) & i21;
                                    int i22 = i21;
                                    if (c2611t2.f8945b[iNumberOfTrailingZeros] == i13) {
                                        break;
                                    }
                                    j12 &= j12 - 1;
                                    i21 = i22;
                                }
                                int i23 = i21;
                                if ((j10 & ((~j10) << 6) & j6) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i18 += 8;
                                i17 = (i17 + i18) & i23;
                                jArr4 = jArr2;
                                i16 = i23;
                                j9 = j7;
                            }
                            int i24 = iNumberOfTrailingZeros;
                            if (i24 >= 0) {
                                c2611t2.m5053f(i24);
                            }
                        } else {
                            jArr2 = jArr4;
                            j7 = j9;
                            i4 = i5;
                        }
                        j9 = j7 >> i4;
                        i12++;
                        i5 = i4;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i11 != i5) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i10 == length2) {
                    break;
                }
                i10++;
                jArr4 = jArr;
                i5 = 8;
            }
        }
        c2610s.m5040a();
        C2610s c2610sM5545o = m5545o();
        int[] iArr3 = c2610sM5545o.f8939b;
        Object[] objArr = c2610sM5545o.f8940c;
        long[] jArr6 = c2610sM5545o.f8938a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i25 = 0;
            while (true) {
                long j13 = jArr6[i25];
                if ((((~j13) << c2) & j13 & j6) != j6) {
                    int i26 = 8 - ((~(i25 - length3)) >>> 31);
                    for (int i27 = 0; i27 < i26; i27++) {
                        if ((j13 & j5) < j4) {
                            int i28 = (i25 << 3) + i27;
                            int i29 = iArr3[i28];
                            C3252m c3252m2 = ((C2987x0) objArr[i28]).f10286a;
                            C3248i c3248i = c3252m2.f11039d;
                            C3259t c3259t = C3255p.f11065d;
                            if (c3248i.f11031i.containsKey(c3259t) && c2611t2.m5048a(i29)) {
                                m5527D(i29, 16, (String) c3252m2.f11039d.m5835c(c3259t));
                            }
                            c2610s.m5047h(i29, new C2985w0(c3252m2, m5545o()));
                        }
                        j13 >>= 8;
                    }
                    if (i26 != 8) {
                        break;
                    }
                }
                if (i25 == length3) {
                    break;
                } else {
                    i25++;
                }
            }
        }
        this.f9891I = new C2985w0(this.f9896d.getSemanticsOwner().m5852a(), m5545o());
    }

    @Override // p113a1.C1608b
    /* JADX INFO: renamed from: a */
    public final C1496k mo3091a(View view) {
        return this.f9905m;
    }

    /* JADX INFO: renamed from: e */
    public final void m5535e(int i4, C1833h c1833h, String str, Bundle bundle) {
        C3252m c3252m;
        float fM6115h;
        float fM6115h2;
        float fM6114g;
        float fM6114g2;
        RectF rectF;
        AccessibilityNodeInfo accessibilityNodeInfo = c1833h.f6412a;
        C2987x0 c2987x0 = (C2987x0) m5545o().m5044e(i4);
        if (c2987x0 == null || (c3252m = c2987x0.f10286a) == null) {
            return;
        }
        C3248i c3248i = c3252m.f11039d;
        LinkedHashMap linkedHashMap = c3248i.f11031i;
        String strM5521r = m5521r(c3252m);
        if (AbstractC3284h.m5894a(str, this.f9887E)) {
            C2608q c2608q = this.f9885C;
            int iM5032c = c2608q.m5032c(i4);
            int i5 = iM5032c >= 0 ? c2608q.f8932c[iM5032c] : -1;
            if (i5 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, i5);
                return;
            }
            return;
        }
        if (AbstractC3284h.m5894a(str, this.f9888F)) {
            C2608q c2608q2 = this.f9886D;
            int iM5032c2 = c2608q2.m5032c(i4);
            int i6 = iM5032c2 >= 0 ? c2608q2.f8932c[iM5032c2] : -1;
            if (i6 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, i6);
                return;
            }
            return;
        }
        boolean z4 = false;
        if (!linkedHashMap.containsKey(AbstractC3247h.f11005a) || bundle == null || !AbstractC3284h.m5894a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            C3259t c3259t = C3255p.f11080s;
            if (!linkedHashMap.containsKey(c3259t) || bundle == null || !AbstractC3284h.m5894a(str, "androidx.compose.ui.semantics.testTag")) {
                if (AbstractC3284h.m5894a(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, c3252m.f11042g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(c3259t);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i7 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i8 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i8 > 0 && i7 >= 0) {
            if (i7 < (strM5521r != null ? strM5521r.length() : Integer.MAX_VALUE)) {
                C3408x c3408xM5569k = AbstractC2905H.m5569k(c3248i);
                if (c3408xM5569k == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                while (i9 < i8) {
                    int i10 = i7 + i9;
                    if (i10 >= c3408xM5569k.f11596a.f11586a.f11458i.length()) {
                        arrayList.add(z4);
                        accessibilityNodeInfo = accessibilityNodeInfo;
                    } else {
                        C1293k c1293k = c3408xM5569k.f11597b;
                        C3387c c3387c = (C3387c) ((C0321m0) c1293k.f4685c).f1420j;
                        if (i10 < 0 || i10 >= c3387c.f11458i.length()) {
                            StringBuilder sbM2668r = AbstractC1489d.m2668r(i10, "offset(", ") is out of bounds [0, ");
                            sbM2668r.append(c3387c.f11458i.length());
                            sbM2668r.append(')');
                            throw new IllegalArgumentException(sbM2668r.toString().toString());
                        }
                        ArrayList arrayList2 = (ArrayList) c1293k.f4687e;
                        C3394j c3394j = (C3394j) arrayList2.get(C2528a.m4941j(i10, arrayList2));
                        C3385a c3385a = c3394j.f11477a;
                        int iM5963a = c3394j.m5963a(i10);
                        CharSequence charSequence = c3385a.f11452e;
                        if (iM5963a < 0 || iM5963a >= charSequence.length()) {
                            StringBuilder sbM2668r2 = AbstractC1489d.m2668r(iM5963a, "offset(", ") is out of bounds [0,");
                            sbM2668r2.append(charSequence.length());
                            sbM2668r2.append(')');
                            throw new IllegalArgumentException(sbM2668r2.toString().toString());
                        }
                        C3487w c3487w = c3385a.f11451d;
                        Layout layout = c3487w.f11794d;
                        int lineForOffset = layout.getLineForOffset(iM5963a);
                        float fM6113f = c3487w.m6113f(lineForOffset);
                        float fM6111d = c3487w.m6111d(lineForOffset);
                        boolean z5 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean zIsRtlCharAt = layout.isRtlCharAt(iM5963a);
                        if (!z5 || zIsRtlCharAt) {
                            if (z5 && zIsRtlCharAt) {
                                fM6114g = c3487w.m6115h(iM5963a, false);
                                fM6114g2 = c3487w.m6115h(iM5963a + 1, true);
                            } else if (zIsRtlCharAt) {
                                fM6114g = c3487w.m6114g(iM5963a, false);
                                fM6114g2 = c3487w.m6114g(iM5963a + 1, true);
                            } else {
                                fM6115h = c3487w.m6115h(iM5963a, false);
                                fM6115h2 = c3487w.m6115h(iM5963a + 1, true);
                            }
                            float f = fM6114g;
                            fM6115h = fM6114g2;
                            fM6115h2 = f;
                        } else {
                            fM6115h = c3487w.m6114g(iM5963a, false);
                            fM6115h2 = c3487w.m6114g(iM5963a + 1, true);
                        }
                        RectF rectF2 = new RectF(fM6115h, fM6113f, fM6115h2, fM6111d);
                        float f4 = rectF2.left;
                        float f5 = rectF2.top;
                        float f6 = rectF2.right;
                        float f7 = rectF2.bottom;
                        long jM5193e = AbstractC2686a.m5193e(0.0f, c3394j.f11482f);
                        float fM2722d = C1506c.m2722d(jM5193e) + f4;
                        float fM2723e = C1506c.m2723e(jM5193e) + f5;
                        float fM2722d2 = C1506c.m2722d(jM5193e) + f6;
                        float fM2723e2 = C1506c.m2723e(jM5193e) + f7;
                        AbstractC2760Z abstractC2760ZM5840c = c3252m.m5840c();
                        long jM5378P0 = 0;
                        if (abstractC2760ZM5840c != null) {
                            if (!abstractC2760ZM5840c.mo5369G0().f4914u) {
                                abstractC2760ZM5840c = null;
                            }
                            if (abstractC2760ZM5840c != null) {
                                jM5378P0 = abstractC2760ZM5840c.m5378P0(0L);
                            }
                        }
                        float fM2722d3 = C1506c.m2722d(jM5378P0) + fM2722d;
                        float fM2723e3 = C1506c.m2723e(jM5378P0) + fM2723e;
                        float fM2722d4 = C1506c.m2722d(jM5378P0) + fM2722d2;
                        float fM2723e4 = C1506c.m2723e(jM5378P0) + fM2723e2;
                        C1507d c1507dM5842e = c3252m.m5842e();
                        float f8 = c1507dM5842e.f5259d;
                        float f9 = c1507dM5842e.f5257b;
                        float f10 = c1507dM5842e.f5258c;
                        float f11 = c1507dM5842e.f5256a;
                        C1507d c1507d = (fM2722d4 <= f11 || f10 <= fM2722d3 || fM2723e4 <= f9 || f8 <= fM2723e3) ? null : new C1507d(Math.max(fM2722d3, f11), Math.max(fM2723e3, f9), Math.min(fM2722d4, f10), Math.min(fM2723e4, f8));
                        if (c1507d != null) {
                            long jM5193e2 = AbstractC2686a.m5193e(c1507d.f5256a, c1507d.f5257b);
                            C2974r c2974r = this.f9896d;
                            long jM5672r = c2974r.m5672r(jM5193e2);
                            long jM5672r2 = c2974r.m5672r(AbstractC2686a.m5193e(c1507d.f5258c, c1507d.f5259d));
                            rectF = new RectF(C1506c.m2722d(jM5672r), C1506c.m2723e(jM5672r), C1506c.m2722d(jM5672r2), C1506c.m2723e(jM5672r2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i9++;
                    i7 = i7;
                    accessibilityNodeInfo = accessibilityNodeInfo;
                    z4 = false;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    /* JADX INFO: renamed from: f */
    public final Rect m5536f(C2987x0 c2987x0) {
        Rect rect = c2987x0.f10287b;
        long jM5193e = AbstractC2686a.m5193e(rect.left, rect.top);
        C2974r c2974r = this.f9896d;
        long jM5672r = c2974r.m5672r(jM5193e);
        long jM5672r2 = c2974r.m5672r(AbstractC2686a.m5193e(rect.right, rect.bottom));
        return new Rect((int) Math.floor(C1506c.m2722d(jM5672r)), (int) Math.floor(C1506c.m2723e(jM5672r)), (int) Math.ceil(C1506c.m2722d(jM5672r2)), (int) Math.ceil(C1506c.m2723e(jM5672r2)));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[Catch: all -> 0x0031, LOOP:0: B:35:0x0082->B:36:0x0084, LOOP_END, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007d -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00be -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m5537g(p179o3.AbstractC2666c r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p191r0.C2893B.m5537g(o3.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX INFO: renamed from: h */
    public final boolean m5538h(boolean z4, int i4, long j4) {
        C3259t c3259t;
        long[] jArr;
        long[] jArr2;
        int i5;
        if (!AbstractC3284h.m5894a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        C2610s c2610sM5545o = m5545o();
        if (C1506c.m2720b(j4, 9205357640488583168L) || !C1506c.m2724f(j4)) {
            return false;
        }
        if (z4) {
            c3259t = C3255p.f11077p;
        } else {
            if (z4) {
                throw new C0017c();
            }
            c3259t = C3255p.f11076o;
        }
        Object[] objArr = c2610sM5545o.f8940c;
        long[] jArr3 = c2610sM5545o.f8938a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return false;
        }
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            long j5 = jArr3[i6];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((255 & j5) < 128) {
                        C2987x0 c2987x0 = (C2987x0) objArr[(i6 << 3) + i9];
                        Rect rect = c2987x0.f10287b;
                        float f = rect.left;
                        i5 = i7;
                        float f4 = rect.top;
                        jArr2 = jArr3;
                        float f5 = rect.right;
                        float f6 = rect.bottom;
                        if (C1506c.m2722d(j4) >= f && C1506c.m2722d(j4) < f5 && C1506c.m2723e(j4) >= f4 && C1506c.m2723e(j4) < f6) {
                            Object obj = c2987x0.f10286a.f11039d.f11031i.get(c3259t);
                            if (obj == null) {
                                obj = null;
                            }
                            C3246g c3246g = (C3246g) obj;
                            if (c3246g != null) {
                                C3332y c3332y = c3246g.f11003a;
                                if (i4 < 0) {
                                    if (((Number) c3332y.mo135a()).floatValue() > 0.0f) {
                                        z5 = true;
                                    }
                                } else if (((Number) c3332y.mo135a()).floatValue() < ((Number) c3246g.f11004b.mo135a()).floatValue()) {
                                    z5 = true;
                                }
                            }
                        }
                    } else {
                        jArr2 = jArr3;
                        i5 = i7;
                    }
                    j5 >>= i5;
                    i9++;
                    i7 = i5;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i8 != i7) {
                    return z5;
                }
            } else {
                jArr = jArr3;
            }
            if (i6 == length) {
                return z5;
            }
            i6++;
            jArr3 = jArr;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5539i() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m5547s()) {
                m5551z(this.f9896d.getSemanticsOwner().m5852a(), this.f9891I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                m5529F(m5545o());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    m5534L();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final AccessibilityEvent m5540j(int i4, int i5) {
        C2987x0 c2987x0;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i5);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        C2974r c2974r = this.f9896d;
        accessibilityEventObtain.setPackageName(c2974r.getContext().getPackageName());
        accessibilityEventObtain.setSource(c2974r, i4);
        if (m5547s() && (c2987x0 = (C2987x0) m5545o().m5044e(i4)) != null) {
            accessibilityEventObtain.setPassword(c2987x0.f10286a.f11039d.f11031i.containsKey(C3255p.f11057A));
        }
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: k */
    public final AccessibilityEvent m5541k(int i4, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventM5540j = m5540j(i4, 8192);
        if (num != null) {
            accessibilityEventM5540j.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventM5540j.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventM5540j.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventM5540j.getText().add(charSequence);
        }
        return accessibilityEventM5540j;
    }

    /* JADX INFO: renamed from: l */
    public final void m5542l(C3252m c3252m, ArrayList arrayList, C2610s c2610s) {
        boolean zM5564f = AbstractC2905H.m5564f(c3252m);
        int i4 = c3252m.f11042g;
        C3248i c3248i = c3252m.f11039d;
        Object obj = c3248i.f11031i.get(C3255p.f11073l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if ((zBooleanValue || m5548t(c3252m)) && m5545o().m5042c(i4)) {
            arrayList.add(c3252m);
        }
        if (zBooleanValue) {
            c2610s.m5047h(i4, m5533J(zM5564f, AbstractC2349l.m4561g0(C3252m.m5837h(c3252m, 7))));
            return;
        }
        List listM5837h = C3252m.m5837h(c3252m, 7);
        int size = listM5837h.size();
        for (int i5 = 0; i5 < size; i5++) {
            m5542l((C3252m) listM5837h.get(i5), arrayList, c2610s);
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m5543m(C3252m c3252m) {
        C3248i c3248i = c3252m.f11039d;
        if (!c3248i.f11031i.containsKey(C3255p.f11062a)) {
            C3259t c3259t = C3255p.f11085x;
            if (c3248i.f11031i.containsKey(c3259t)) {
                return (int) (((C3410z) c3248i.m5835c(c3259t)).f11608a & 4294967295L);
            }
        }
        return this.f9913u;
    }

    /* JADX INFO: renamed from: n */
    public final int m5544n(C3252m c3252m) {
        C3248i c3248i = c3252m.f11039d;
        if (!c3248i.f11031i.containsKey(C3255p.f11062a)) {
            C3259t c3259t = C3255p.f11085x;
            if (c3248i.f11031i.containsKey(c3259t)) {
                return (int) (((C3410z) c3248i.m5835c(c3259t)).f11608a >> 32);
            }
        }
        return this.f9913u;
    }

    /* JADX INFO: renamed from: o */
    public final C2610s m5545o() {
        if (this.f9917y) {
            this.f9917y = false;
            this.f9883A = AbstractC2905H.m5567i(this.f9896d.getSemanticsOwner());
            if (m5547s()) {
                C2608q c2608q = this.f9885C;
                c2608q.m5030a();
                C2608q c2608q2 = this.f9886D;
                c2608q2.m5030a();
                C2987x0 c2987x0 = (C2987x0) m5545o().m5044e(-1);
                C3252m c3252m = c2987x0 != null ? c2987x0.f10286a : null;
                AbstractC3284h.m5895b(c3252m);
                ArrayList arrayListM5533J = m5533J(AbstractC2905H.m5564f(c3252m), AbstractC2350m.m4593v(c3252m));
                int iM4588q = AbstractC2350m.m4588q(arrayListM5533J);
                int i4 = 1;
                if (1 <= iM4588q) {
                    while (true) {
                        int i5 = ((C3252m) arrayListM5533J.get(i4 - 1)).f11042g;
                        int i6 = ((C3252m) arrayListM5533J.get(i4)).f11042g;
                        c2608q.m5035f(i5, i6);
                        c2608q2.m5035f(i6, i5);
                        if (i4 == iM4588q) {
                            break;
                        }
                        i4++;
                    }
                }
            }
        }
        return this.f9883A;
    }

    /* JADX INFO: renamed from: q */
    public final String m5546q(C3252m c3252m) {
        int iM6059p;
        int iOrdinal;
        C3248i c3248i = c3252m.f11039d;
        C3248i c3248i2 = c3252m.f11039d;
        Object string = c3248i.f11031i.get(C3255p.f11063b);
        String string2 = null;
        if (string == null) {
            string = null;
        }
        LinkedHashMap linkedHashMap = c3248i2.f11031i;
        Object obj = linkedHashMap.get(C3255p.f11087z);
        if (obj == null) {
            obj = null;
        }
        EnumC3334a enumC3334a = (EnumC3334a) obj;
        Object obj2 = linkedHashMap.get(C3255p.f11079r);
        if (obj2 == null) {
            obj2 = null;
        }
        C2974r c2974r = this.f9896d;
        if (enumC3334a != null && (iOrdinal = enumC3334a.ordinal()) != 0 && iOrdinal != 1 && iOrdinal == 2 && string == null) {
            string = c2974r.getContext().getResources().getString(R.string.indeterminate);
        }
        Object obj3 = linkedHashMap.get(C3255p.f11086y);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (string == null) {
                string = zBooleanValue ? c2974r.getContext().getResources().getString(R.string.selected) : c2974r.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(C3255p.f11064c);
        if (obj4 == null) {
            obj4 = null;
        }
        C3244e c3244e = (C3244e) obj4;
        if (c3244e != null) {
            if (c3244e != C3244e.f11000c) {
                if (string == null) {
                    C0041a c0041a = c3244e.f11002b;
                    float f = c0041a.f106b;
                    float f4 = c0041a.f105a;
                    float f5 = f - f4 == 0.0f ? 0.0f : (c3244e.f11001a - f4) / (f - f4);
                    if (f5 < 0.0f) {
                        f5 = 0.0f;
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    if (f5 == 0.0f) {
                        iM6059p = 0;
                    } else {
                        iM6059p = f5 == 1.0f ? 100 : AbstractC3457a.m6059p(Math.round(f5 * 100), 1, 99);
                    }
                    string = c2974r.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iM6059p));
                }
            } else if (string == null) {
                string = c2974r.getContext().getResources().getString(R.string.in_progress);
            }
        }
        C3259t c3259t = C3255p.f11084w;
        if (linkedHashMap.containsKey(c3259t)) {
            LinkedHashMap linkedHashMap2 = new C3252m(c3252m.f11036a, true, c3252m.f11038c, c3248i2).m5845i().f11031i;
            Object obj5 = linkedHashMap2.get(C3255p.f11062a);
            if (obj5 == null) {
                obj5 = null;
            }
            Collection collection = (Collection) obj5;
            if (collection == null || collection.isEmpty()) {
                Object obj6 = linkedHashMap2.get(C3255p.f11081t);
                if (obj6 == null) {
                    obj6 = null;
                }
                Collection collection2 = (Collection) obj6;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj7 = linkedHashMap2.get(c3259t);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj7;
                    if (charSequence == null || charSequence.length() == 0) {
                        string2 = c2974r.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            string = string2;
        }
        return (String) string;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m5547s() {
        return this.f9899g.isEnabled() && !this.f9903k.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX INFO: renamed from: t */
    public final boolean m5548t(C3252m c3252m) {
        boolean z4;
        C3248i c3248i = c3252m.f11039d;
        C3248i c3248i2 = c3252m.f11039d;
        Object obj = c3248i.f11031i.get(C3255p.f11062a);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        if ((list != null ? (String) AbstractC2349l.m4548T(list) : null) == null) {
            Object obj2 = c3248i2.f11031i.get(C3255p.f11084w);
            if (obj2 == null) {
                obj2 = null;
            }
            C3387c c3387c = (C3387c) obj2;
            Object obj3 = c3248i2.f11031i.get(C3255p.f11081t);
            if (obj3 == null) {
                obj3 = null;
            }
            List list2 = (List) obj3;
            C3387c c3387c2 = list2 != null ? (C3387c) AbstractC2349l.m4548T(list2) : null;
            if (c3387c == null) {
                c3387c = c3387c2;
            }
            if (c3387c == null && m5546q(c3252m) == null && !m5520p(c3252m)) {
                z4 = false;
            } else {
                z4 = true;
            }
        } else {
            z4 = true;
        }
        return c3248i2.f11032j || (c3252m.m5849m() && z4);
    }

    /* JADX INFO: renamed from: u */
    public final void m5549u(C2736A c2736a) {
        if (this.f9915w.add(c2736a)) {
            this.f9916x.mo1552q(C2246m.f7694a);
        }
    }

    /* JADX INFO: renamed from: y */
    public final int m5550y(int i4) {
        if (i4 == this.f9896d.getSemanticsOwner().m5852a().f11042g) {
            return -1;
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x008b A[EDGE_INSN: B:42:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    /* JADX INFO: renamed from: z */
    public final void m5551z(C3252m c3252m, C2985w0 c2985w0) {
        int[] iArr = AbstractC2602k.f8913a;
        C2611t c2611t = new C2611t();
        List listM5837h = C3252m.m5837h(c3252m, 4);
        C2736A c2736a = c3252m.f11038c;
        int size = listM5837h.size();
        for (int i4 = 0; i4 < size; i4++) {
            C3252m c3252m2 = (C3252m) listM5837h.get(i4);
            C2610s c2610sM5545o = m5545o();
            int i5 = c3252m2.f11042g;
            if (c2610sM5545o.m5041b(i5)) {
                if (!c2985w0.f10281b.m5050c(i5)) {
                    m5549u(c2736a);
                    return;
                }
                c2611t.m5048a(i5);
            }
        }
        C2611t c2611t2 = c2985w0.f10281b;
        int[] iArr2 = c2611t2.f8945b;
        long[] jArr = c2611t2.f8944a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j4 = jArr[i6];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i6 != length) {
                        break;
                        break;
                    }
                    i6++;
                } else {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j4) < 128 && !c2611t.m5050c(iArr2[(i6 << 3) + i8])) {
                            m5549u(c2736a);
                            return;
                        }
                        j4 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    } else if (i6 != length) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
        }
        List listM5837h2 = C3252m.m5837h(c3252m, 4);
        int size2 = listM5837h2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            C3252m c3252m3 = (C3252m) listM5837h2.get(i9);
            if (m5545o().m5041b(c3252m3.f11042g)) {
                Object objM5044e = this.f9890H.m5044e(c3252m3.f11042g);
                AbstractC3284h.m5895b(objM5044e);
                m5551z(c3252m3, (C2985w0) objM5044e);
            }
        }
    }
}
