package p191r0;

import android.R;
import android.content.ClipDescription;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.p116ui.focus.C1660a;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.EnumC1775o;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import p002A1.C0017c;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p009B3.C0041a;
import p011C0.C0063j;
import p011C0.C0065l;
import p019D3.AbstractC0388i;
import p021E0.C0405b;
import p026F0.C0452g;
import p031G0.C0628a;
import p040I0.C0822c;
import p040I0.C0826g;
import p040I0.C0828i;
import p040I0.C0830k;
import p040I0.InterfaceC0829j;
import p045J0.InterfaceC0906b;
import p054L.C1008e;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p107Z.C1507d;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p119b1.AbstractC1829d;
import p119b1.C1828c;
import p119b1.C1833h;
import p152i3.C2246m;
import p152i3.InterfaceC2236c;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2362y;
import p156j3.C2357t;
import p176o.AbstractC2586E;
import p176o.C2591J;
import p176o.C2608q;
import p176o.C2609r;
import p176o.C2615x;
import p177o0.AbstractC2639e;
import p177o0.InterfaceC2644j;
import p180p.AbstractC2673a;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2760Z;
import p186q0.C2736A;
import p186q0.C2793q;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p213w0.AbstractC3247h;
import p213w0.AbstractC3256q;
import p213w0.C3240a;
import p213w0.C3241b;
import p213w0.C3244e;
import p213w0.C3245f;
import p213w0.C3246g;
import p213w0.C3248i;
import p213w0.C3252m;
import p213w0.C3255p;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p218x0.EnumC3334a;
import p223y0.AbstractC3388d;
import p223y0.AbstractC3392h;
import p223y0.C3383B;
import p223y0.C3384C;
import p223y0.C3386b;
import p223y0.C3387c;
import p223y0.C3391g;
import p223y0.C3405u;
import p223y0.C3408x;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C2984w extends C1496k {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2893B f10279k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2984w(C2893B c2893b) {
        super(15);
        this.f10279k = c2893b;
    }

    @Override // p106Y2.C1496k
    /* JADX INFO: renamed from: i */
    public final void mo2696i(int i4, C1833h c1833h, String str, Bundle bundle) {
        this.f10279k.m5535e(i4, c1833h, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:277:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:279:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:281:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:284:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:286:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:294:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:297:0x0600  */
    /* JADX WARN: Code duplicated, block: B:299:0x060a  */
    /* JADX WARN: Code duplicated, block: B:302:0x0621  */
    /* JADX WARN: Code duplicated, block: B:305:0x0626  */
    /* JADX WARN: Code duplicated, block: B:308:0x0639  */
    /* JADX WARN: Code duplicated, block: B:310:0x0643  */
    /* JADX WARN: Code duplicated, block: B:313:0x0648  */
    /* JADX WARN: Code duplicated, block: B:316:0x065f  */
    /* JADX WARN: Code duplicated, block: B:319:0x0664  */
    /* JADX WARN: Code duplicated, block: B:322:0x067c  */
    /* JADX WARN: Code duplicated, block: B:325:0x0681  */
    /* JADX WARN: Code duplicated, block: B:328:0x0698  */
    /* JADX WARN: Code duplicated, block: B:335:0x06af  */
    /* JADX WARN: Code duplicated, block: B:336:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:338:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:345:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:347:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:349:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:352:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:353:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:356:0x071b  */
    /* JADX WARN: Code duplicated, block: B:363:0x0729  */
    /* JADX WARN: Code duplicated, block: B:365:0x072c  */
    /* JADX WARN: Code duplicated, block: B:367:0x0736  */
    /* JADX WARN: Code duplicated, block: B:369:0x0740  */
    /* JADX WARN: Code duplicated, block: B:371:0x0748  */
    /* JADX WARN: Code duplicated, block: B:375:0x0752  */
    /* JADX WARN: Code duplicated, block: B:377:0x075a  */
    /* JADX WARN: Code duplicated, block: B:379:0x0760  */
    /* JADX WARN: Code duplicated, block: B:387:0x0778  */
    /* JADX WARN: Code duplicated, block: B:389:0x077e  */
    /* JADX WARN: Code duplicated, block: B:391:0x0788  */
    /* JADX WARN: Code duplicated, block: B:393:0x0790  */
    /* JADX WARN: Code duplicated, block: B:395:0x0793  */
    /* JADX WARN: Code duplicated, block: B:398:0x0798  */
    /* JADX WARN: Code duplicated, block: B:405:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:407:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:409:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:412:0x07da  */
    /* JADX WARN: Code duplicated, block: B:415:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:417:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:418:0x0804  */
    /* JADX WARN: Code duplicated, block: B:421:0x080f  */
    /* JADX WARN: Code duplicated, block: B:428:0x086c  */
    /* JADX WARN: Code duplicated, block: B:431:0x0871  */
    /* JADX WARN: Code duplicated, block: B:434:0x0896  */
    /* JADX WARN: Code duplicated, block: B:437:0x089b  */
    /* JADX WARN: Code duplicated, block: B:440:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:443:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:444:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:446:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:448:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:450:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:452:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:456:0x0905  */
    /* JADX WARN: Code duplicated, block: B:458:0x090b  */
    /* JADX WARN: Code duplicated, block: B:459:0x090d  */
    /* JADX WARN: Code duplicated, block: B:461:0x0913  */
    /* JADX WARN: Code duplicated, block: B:463:0x0919  */
    /* JADX WARN: Code duplicated, block: B:470:0x0950  */
    /* JADX WARN: Code duplicated, block: B:472:0x0953  */
    /* JADX WARN: Code duplicated, block: B:474:0x0961  */
    /* JADX WARN: Code duplicated, block: B:477:0x0965  */
    /* JADX WARN: Code duplicated, block: B:478:0x0967  */
    /* JADX WARN: Code duplicated, block: B:480:0x096a  */
    /* JADX WARN: Code duplicated, block: B:483:0x097f  */
    /* JADX WARN: Code duplicated, block: B:486:0x0989  */
    /* JADX WARN: Code duplicated, block: B:488:0x098f  */
    /* JADX WARN: Code duplicated, block: B:490:0x099a  */
    /* JADX WARN: Code duplicated, block: B:491:0x099d  */
    /* JADX WARN: Code duplicated, block: B:495:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:497:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:498:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:513:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:528:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:531:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:534:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:535:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:538:0x0a5e  */
    /* JADX WARN: Code duplicated, block: B:540:0x0a6c  */
    /* JADX WARN: Code duplicated, block: B:543:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:546:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:549:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:551:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:554:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:556:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:558:0x0b03 A[LOOP:10: B:557:0x0b01->B:558:0x0b03, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:561:0x0b18  */
    /* JADX WARN: Code duplicated, block: B:563:0x0b1e  */
    /* JADX WARN: Code duplicated, block: B:564:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:566:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:568:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:571:0x0b50  */
    /* JADX WARN: Code duplicated, block: B:573:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:575:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:578:0x0b7c  */
    /* JADX WARN: Code duplicated, block: B:579:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:581:0x0b86  */
    /* JADX WARN: Code duplicated, block: B:584:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:586:0x0b9f  */
    /* JADX WARN: Code duplicated, block: B:588:0x0ba3  */
    /* JADX WARN: Code duplicated, block: B:589:0x0bb6  */
    /* JADX WARN: Code duplicated, block: B:592:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:594:0x0bc6  */
    /* JADX WARN: Code duplicated, block: B:596:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:604:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:638:0x0775 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0770 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x08fc A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v48, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r10v88, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r2v11, types: [j3.t] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v101, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v109, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v110, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r4v72, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r8v35, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r8v41, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r8v49, types: [java.lang.Comparable] */
    @Override // p106Y2.C1496k
    /* JADX INFO: renamed from: l */
    public final C1833h mo2697l(int i4) {
        int i5;
        C2893B c2893b;
        C1833h c1833h;
        C1833h c1833h2;
        C2591J c2591j;
        C3252m c3252m;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C3248i c3248i;
        C3248i c3248i2;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        C1833h c1833h3;
        C3248i c3248i3;
        Object obj;
        Object obj2;
        C3240a c3240a;
        Object obj3;
        C3240a c3240a2;
        Object obj4;
        C3240a c3240a3;
        String strM5521r;
        boolean z4;
        int i6;
        ArrayList arrayList;
        CharSequence charSequenceM3739f;
        boolean z5;
        C3244e c3244e;
        Object obj5;
        C3241b c3241b;
        ArrayList arrayList2;
        Object obj6;
        boolean zM4578g;
        int size;
        int size2;
        List listM5837h;
        int size3;
        int i7;
        C3252m c3252m2;
        C3246g c3246g;
        C3246g c3246g2;
        boolean z6;
        CharSequence charSequence;
        boolean zM5548t;
        Bundle extras;
        C2608q c2608q;
        int iM5032c;
        int i8;
        C2974r c2974r;
        C2608q c2608q2;
        int iM5032c2;
        int i9;
        C3240a c3240a4;
        C3240a c3240a5;
        C3240a c3240a6;
        C3248i c3248iM5847k;
        C3259t c3259t;
        List list;
        int size4;
        C2609r c2609r;
        C2591J c2591j2;
        C2615x c2615x;
        C2609r c2609r2;
        int[] iArr;
        int i10;
        int i11;
        ArrayList arrayList3;
        boolean z7;
        Object obj7;
        boolean z8;
        C1828c c1828c;
        C1828c c1828c2;
        Object obj8;
        float f;
        C3248i c3248iM5847k2;
        C3259t c3259t2;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        Object obj9;
        C3240a c3240a7;
        String str;
        Object obj10;
        List list2;
        boolean z9;
        C2736A c2736aM5257q;
        C3248i c3248iM5254n;
        boolean zM5894a;
        Object obj11;
        C3248i c3248iM5254n2;
        boolean z10;
        Object obj12;
        Object obj13;
        C3240a c3240a8;
        Object obj14;
        C3240a c3240a9;
        Object obj15;
        C3240a c3240a10;
        Object obj16;
        C3240a c3240a11;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        Object obj17;
        boolean zBooleanValue;
        ?? arrayList4;
        ?? arrayList5;
        int i12;
        AbstractC1776p lifecycle;
        C2893B c2893b2 = this.f10279k;
        C2974r c2974r2 = c2893b2.f9896d;
        C2962l viewTreeOwners = c2974r2.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycle = viewTreeOwners.f10139a.getLifecycle()) == null) ? null : ((C1785y) lifecycle).f6139d) == EnumC1775o.f6123i) {
            i5 = i4;
            c2893b = c2893b2;
            c1833h = null;
        } else {
            ?? Obtain = AccessibilityNodeInfo.obtain();
            C1833h c1833h4 = new C1833h((AccessibilityNodeInfo) Obtain);
            C2987x0 c2987x0 = (C2987x0) c2893b2.m5545o().m5044e(i4);
            if (c2987x0 == null) {
                i5 = i4;
                c2893b = c2893b2;
                c1833h = null;
            } else {
                C3252m c3252m3 = c2987x0.f10286a;
                if (i4 == -1) {
                    ?? parentForAccessibility = c2974r2.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    c1833h4.f6413b = -1;
                    Obtain.setParent(view);
                } else {
                    C3252m c3252mM5846j = c3252m3.m5846j();
                    Integer numValueOf = c3252mM5846j != null ? Integer.valueOf(c3252mM5846j.f11042g) : null;
                    if (numValueOf == null) {
                        AbstractC2350m.m4567E("semanticsNode " + i4 + " has null parent");
                        throw null;
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == c2974r2.getSemanticsOwner().m5852a().f11042g) {
                        iIntValue = -1;
                    }
                    c1833h4.f6413b = iIntValue;
                    Obtain.setParent(c2974r2, iIntValue);
                }
                c1833h4.f6414c = i4;
                Obtain.setSource(c2974r2, i4);
                Obtain.setBoundsInScreen(c2893b2.m5536f(c2987x0));
                C2591J c2591j3 = c2893b2.f9912t;
                c1833h4.m3740g("android.view.View");
                C3248i c3248i4 = c3252m3.f11039d;
                C3248i c3248i5 = c3252m3.f11039d;
                LinkedHashMap linkedHashMap = c3248i4.f11031i;
                if (linkedHashMap.containsKey(C3255p.f11084w)) {
                    c1833h4.m3740g("android.widget.EditText");
                }
                C3259t c3259t3 = C3255p.f11081t;
                if (linkedHashMap.containsKey(c3259t3)) {
                    c1833h4.m3740g("android.widget.TextView");
                }
                Object obj18 = linkedHashMap.get(C3255p.f11079r);
                if (obj18 == null) {
                    obj18 = null;
                }
                if (((C3245f) obj18) != null && ((c3252m3.f11040e || C3252m.m5837h(c3252m3, 4).isEmpty()) && (c3252m3.m5849m() || c3248i4.f11032j))) {
                    c1833h4.m3740g("android.widget.ImageView");
                }
                if (linkedHashMap.containsKey(AbstractC3247h.f11013i)) {
                    c1833h4.m3740g("android.widget.EditText");
                }
                if (linkedHashMap.containsKey(c3259t3)) {
                    c1833h4.m3740g("android.widget.TextView");
                }
                Obtain.setPackageName(c2974r2.getContext().getPackageName());
                Obtain.setImportantForAccessibility(AbstractC2905H.m5571m(c3252m3));
                List listM5837h2 = C3252m.m5837h(c3252m3, 4);
                int size5 = listM5837h2.size();
                for (int i13 = 0; i13 < size5; i13++) {
                    C3252m c3252m4 = (C3252m) listM5837h2.get(i13);
                    if (c2893b2.m5545o().m5041b(c3252m4.f11042g)) {
                        if (c2974r2.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(c3252m4.f11038c) != null) {
                            throw new ClassCastException();
                        }
                        int i14 = c3252m4.f11042g;
                        if (i14 != -1) {
                            Obtain.addChild(c2974r2, i14);
                        }
                    }
                }
                int i15 = c2893b2.f9906n;
                AccessibilityNodeInfo accessibilityNodeInfo3 = c1833h4.f6412a;
                if (i4 == i15) {
                    accessibilityNodeInfo3.setAccessibilityFocused(true);
                    c1833h4.m3736b(C1828c.f6402d);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    c1833h4.m3736b(C1828c.f6401c);
                }
                Object obj19 = c3248i5.f11031i.get(C3255p.f11084w);
                if (obj19 == null) {
                    obj19 = null;
                }
                C3387c c3387c = (C3387c) obj19;
                Object obj20 = c3248i5.f11031i.get(C3255p.f11081t);
                if (obj20 == null) {
                    obj20 = null;
                }
                List list3 = (List) obj20;
                C3387c c3387c2 = list3 != null ? (C3387c) AbstractC2349l.m4548T(list3) : null;
                if (c3387c == null) {
                    c3387c = c3387c2;
                }
                if (c3387c != null) {
                    c2974r2.getFontFamilyResolver();
                    InterfaceC0906b density = c2974r2.getDensity();
                    C0039g c0039g = c2893b2.f9889G;
                    String str2 = c3387c.f11458i;
                    List list4 = c3387c.f11461l;
                    SpannableString spannableString2 = new SpannableString(str2);
                    List list5 = c3387c.f11459j;
                    if (list5 != null) {
                        int size6 = list5.size();
                        int i16 = 0;
                        while (i16 < size6) {
                            List list6 = list5;
                            C3386b c3386b = (C3386b) list5.get(i16);
                            int i17 = i16;
                            C3405u c3405u = (C3405u) c3386b.f11454a;
                            int i18 = size6;
                            int i19 = c3386b.f11455b;
                            int i20 = c3386b.f11456c;
                            C1833h c1833h5 = c1833h4;
                            C2591J c2591j4 = c2591j3;
                            long jMo1615b = c3405u.f11567a.mo1615b();
                            C3248i c3248i6 = c3248i4;
                            C3248i c3248i7 = c3248i5;
                            long j4 = c3405u.f11568b;
                            C0065l c0065l = c3405u.f11569c;
                            C0063j c0063j = c3405u.f11570d;
                            C0830k c0830k = c3405u.f11576j;
                            C0405b c0405b = c3405u.f11577k;
                            C3252m c3252m5 = c3252m3;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long j5 = c3405u.f11578l;
                            C0826g c0826g = c3405u.f11579m;
                            InterfaceC0829j interfaceC0829j = c3405u.f11567a;
                            C2893B c2893b3 = c2893b2;
                            AbstractC0388i.m918Q(spannableString2, (C1574r.m2987c(jMo1615b, interfaceC0829j.mo1615b()) ? interfaceC0829j : jMo1615b != 16 ? new C0822c(jMo1615b) : C0828i.f3244a).mo1615b(), i19, i20);
                            SpannableString spannableString3 = spannableString2;
                            AbstractC0388i.m919R(spannableString3, j4, density, i19, i20);
                            if (c0065l == null && c0063j == null) {
                                i12 = 33;
                            } else {
                                StyleSpan styleSpan = new StyleSpan(AbstractC2686a.m5205t(c0065l == null ? C0065l.f179m : c0065l, c0063j != null ? c0063j.f174a : 0));
                                i12 = 33;
                                spannableString3.setSpan(styleSpan, i19, i20, 33);
                            }
                            if (c0826g != null) {
                                int i21 = c0826g.f3242a;
                                if ((i21 | 1) == i21) {
                                    spannableString3.setSpan(new UnderlineSpan(), i19, i20, i12);
                                }
                                if ((i21 | 2) == i21) {
                                    spannableString3.setSpan(new StrikethroughSpan(), i19, i20, i12);
                                }
                            }
                            if (c0830k != null) {
                                spannableString3.setSpan(new ScaleXSpan(c0830k.f3246a), i19, i20, i12);
                            }
                            if (c0405b != null) {
                                spannableString3.setSpan(C0628a.f2616a.m1225a(c0405b), i19, i20, i12);
                            }
                            if (j5 != 16) {
                                spannableString3.setSpan(new BackgroundColorSpan(AbstractC1570n.m2977r(j5)), i19, i20, i12);
                            }
                            i16 = i17 + 1;
                            spannableString2 = spannableString3;
                            c2893b2 = c2893b3;
                            list5 = list6;
                            size6 = i18;
                            c1833h4 = c1833h5;
                            c2591j3 = c2591j4;
                            c3248i5 = c3248i7;
                            c3248i4 = c3248i6;
                            c3252m3 = c3252m5;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                        }
                    }
                    c1833h2 = c1833h4;
                    c2591j = c2591j3;
                    c3252m = c3252m3;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    c3248i = c3248i4;
                    c3248i2 = c3248i5;
                    SpannableString spannableString4 = spannableString2;
                    c2893b = c2893b2;
                    int length = str2.length();
                    ?? arrayList6 = C2357t.f8136i;
                    if (list4 != null) {
                        arrayList4 = new ArrayList(list4.size());
                        int size7 = list4.size();
                        for (int i22 = 0; i22 < size7; i22++) {
                            Object obj21 = list4.get(i22);
                            C3386b c3386b2 = (C3386b) obj21;
                            if ((c3386b2.f11454a instanceof C3384C) && AbstractC3388d.m5962b(0, length, c3386b2.f11455b, c3386b2.f11456c)) {
                                arrayList4.add(obj21);
                            }
                        }
                    } else {
                        arrayList4 = arrayList6;
                    }
                    int size8 = arrayList4.size();
                    for (int i23 = 0; i23 < size8; i23++) {
                        C3386b c3386b3 = (C3386b) arrayList4.get(i23);
                        C3384C c3384c = (C3384C) c3386b3.f11454a;
                        int i24 = c3386b3.f11455b;
                        int i25 = c3386b3.f11456c;
                        if (!(c3384c instanceof C3384C)) {
                            throw new C0017c();
                        }
                        spannableString4.setSpan(new TtsSpan.VerbatimBuilder(c3384c.f11447a).build(), i24, i25, 33);
                    }
                    int length2 = str2.length();
                    if (list4 != null) {
                        arrayList5 = new ArrayList(list4.size());
                        int size9 = list4.size();
                        for (int i26 = 0; i26 < size9; i26++) {
                            Object obj22 = list4.get(i26);
                            C3386b c3386b4 = (C3386b) obj22;
                            if ((c3386b4.f11454a instanceof C3383B) && AbstractC3388d.m5962b(0, length2, c3386b4.f11455b, c3386b4.f11456c)) {
                                arrayList5.add(obj22);
                            }
                        }
                    } else {
                        arrayList5 = arrayList6;
                    }
                    int size10 = arrayList5.size();
                    for (int i27 = 0; i27 < size10; i27++) {
                        C3386b c3386b5 = (C3386b) arrayList5.get(i27);
                        C3383B c3383b = (C3383B) c3386b5.f11454a;
                        int i28 = c3386b5.f11455b;
                        int i29 = c3386b5.f11456c;
                        WeakHashMap weakHashMap = (WeakHashMap) c0039g.f98j;
                        Object uRLSpan = weakHashMap.get(c3383b);
                        if (uRLSpan == null) {
                            uRLSpan = new URLSpan(c3383b.f11446a);
                            weakHashMap.put(c3383b, uRLSpan);
                        }
                        spannableString4.setSpan((URLSpan) uRLSpan, i28, i29, 33);
                    }
                    int length3 = str2.length();
                    if (list4 != null) {
                        arrayList6 = new ArrayList(list4.size());
                        int size11 = list4.size();
                        for (int i30 = 0; i30 < size11; i30++) {
                            Object obj23 = list4.get(i30);
                            C3386b c3386b6 = (C3386b) obj23;
                            if ((c3386b6.f11454a instanceof AbstractC3392h) && AbstractC3388d.m5962b(0, length3, c3386b6.f11455b, c3386b6.f11456c)) {
                                arrayList6.add(obj23);
                            }
                        }
                    }
                    int size12 = arrayList6.size();
                    for (int i31 = 0; i31 < size12; i31++) {
                        C3386b c3386b7 = (C3386b) arrayList6.get(i31);
                        Object obj24 = c3386b7.f11454a;
                        int i32 = c3386b7.f11456c;
                        int i33 = c3386b7.f11455b;
                        AbstractC3392h abstractC3392h = (AbstractC3392h) obj24;
                        if (abstractC3392h instanceof C3391g) {
                            abstractC3392h.getClass();
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                            C3391g c3391g = (C3391g) obj24;
                            C3386b c3386b8 = new C3386b(i33, i32, c3391g);
                            WeakHashMap weakHashMap2 = (WeakHashMap) c0039g.f99k;
                            Object uRLSpan2 = weakHashMap2.get(c3386b8);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(c3391g.f11473a);
                                weakHashMap2.put(c3386b8, uRLSpan2);
                            }
                            spannableString4.setSpan((URLSpan) uRLSpan2, i33, i32, 33);
                        } else {
                            WeakHashMap weakHashMap3 = (WeakHashMap) c0039g.f100l;
                            Object c0452g = weakHashMap3.get(c3386b7);
                            if (c0452g == null) {
                                c0452g = new C0452g(abstractC3392h);
                                weakHashMap3.put(c3386b7, c0452g);
                            }
                            spannableString4.setSpan((ClickableSpan) c0452g, i33, i32, 33);
                        }
                    }
                    spannableString = (SpannableString) C2893B.m5519K(spannableString4);
                } else {
                    c2974r2 = c2974r2;
                    c1833h2 = c1833h4;
                    c2591j = c2591j3;
                    c3252m = c3252m3;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    c3248i = c3248i4;
                    c3248i2 = c3248i5;
                    c2893b = c2893b2;
                    spannableString = null;
                }
                Obtain.setText(spannableString);
                C3259t c3259t4 = C3255p.f11058B;
                if (linkedHashMap.containsKey(c3259t4)) {
                    Obtain.setContentInvalid(true);
                    Object obj25 = linkedHashMap.get(c3259t4);
                    if (obj25 == null) {
                        obj25 = null;
                    }
                    Obtain.setError((CharSequence) obj25);
                }
                C3252m c3252m6 = c3252m;
                String strM5546q = c2893b.m5546q(c3252m6);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    AbstractC1829d.m3711c(accessibilityNodeInfo2, strM5546q);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strM5546q);
                }
                Obtain.setCheckable(C2893B.m5520p(c3252m6));
                Object obj26 = linkedHashMap.get(C3255p.f11087z);
                if (obj26 == null) {
                    obj26 = null;
                }
                EnumC3334a enumC3334a = (EnumC3334a) obj26;
                if (enumC3334a != null) {
                    if (enumC3334a == EnumC3334a.f11262i) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (enumC3334a == EnumC3334a.f11263j) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj27 = linkedHashMap.get(C3255p.f11086y);
                if (obj27 == null) {
                    obj27 = null;
                }
                Boolean bool = (Boolean) obj27;
                if (bool != null) {
                    accessibilityNodeInfo2.setChecked(bool.booleanValue());
                }
                C3248i c3248i8 = c3248i;
                if (!c3248i8.f11032j || C3252m.m5837h(c3252m6, 4).isEmpty()) {
                    Object obj28 = linkedHashMap.get(C3255p.f11062a);
                    if (obj28 == null) {
                        obj28 = null;
                    }
                    List list7 = (List) obj28;
                    Obtain.setContentDescription(list7 != null ? (String) AbstractC2349l.m4548T(list7) : null);
                }
                Object obj29 = linkedHashMap.get(C3255p.f11080s);
                if (obj29 == null) {
                    obj29 = null;
                }
                String str3 = (String) obj29;
                if (str3 != null) {
                    C3252m c3252mM5846j2 = c3252m6;
                    while (true) {
                        if (c3252mM5846j2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        C3248i c3248i9 = c3252mM5846j2.f11039d;
                        C3259t c3259t5 = AbstractC3256q.f11088a;
                        if (c3248i9.f11031i.containsKey(c3259t5)) {
                            zBooleanValue = ((Boolean) c3248i9.m5835c(c3259t5)).booleanValue();
                            break;
                        }
                        c3252mM5846j2 = c3252mM5846j2.m5846j();
                    }
                    if (zBooleanValue) {
                        Obtain.setViewIdResourceName(str3);
                    }
                }
                C3259t c3259t6 = C3255p.f11062a;
                Object obj30 = linkedHashMap.get(C3255p.f11069h);
                if (obj30 == null) {
                    obj30 = null;
                }
                if (((C2246m) obj30) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo2.setHeading(true);
                    } else {
                        Bundle extras2 = accessibilityNodeInfo2.getExtras();
                        if (extras2 != null) {
                            extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
                        }
                    }
                }
                Obtain.setPassword(linkedHashMap.containsKey(C3255p.f11057A));
                Obtain.setEditable(linkedHashMap.containsKey(C3255p.f11060D));
                Object obj31 = linkedHashMap.get(C3255p.f11061E);
                if (obj31 == null) {
                    obj31 = null;
                }
                Integer num = (Integer) obj31;
                Obtain.setMaxTextLength(num != null ? num.intValue() : -1);
                Obtain.setEnabled(AbstractC2905H.m5563e(c3252m6));
                C3259t c3259t7 = C3255p.f11072k;
                Obtain.setFocusable(linkedHashMap.containsKey(c3259t7));
                if (Obtain.isFocusable()) {
                    Obtain.setFocused(((Boolean) c3248i8.m5835c(c3259t7)).booleanValue());
                    if (Obtain.isFocused()) {
                        c1833h3 = c1833h2;
                        c1833h3.m3735a(2);
                    } else {
                        c1833h3 = c1833h2;
                        c1833h3.m3735a(1);
                    }
                } else {
                    c1833h3 = c1833h2;
                }
                AbstractC2760Z abstractC2760ZM5840c = c3252m6.m5840c();
                if (abstractC2760ZM5840c != null ? abstractC2760ZM5840c.m5376N0() : false) {
                    c3248i3 = c3248i2;
                } else {
                    c3248i3 = c3248i2;
                    boolean z11 = c3248i3.f11031i.containsKey(C3255p.f11074m) ? false : true;
                    Obtain.setVisibleToUser(z11);
                    obj = linkedHashMap.get(C3255p.f11071j);
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        throw new ClassCastException();
                    }
                    accessibilityNodeInfo2.setClickable(false);
                    obj2 = c3248i3.f11031i.get(AbstractC3247h.f11006b);
                    if (obj2 == null) {
                        obj2 = null;
                    }
                    c3240a = (C3240a) obj2;
                    if (c3240a != null) {
                        obj17 = c3248i3.f11031i.get(C3255p.f11086y);
                        if (obj17 == null) {
                            obj17 = null;
                        }
                        AbstractC3284h.m5894a(obj17, Boolean.TRUE);
                        accessibilityNodeInfo2.setClickable(true);
                        if (AbstractC2905H.m5563e(c3252m6) && accessibilityNodeInfo2.isClickable()) {
                            c1833h3.m3736b(new C1828c(null, 16, c3240a.f10994a, null));
                        }
                    }
                    accessibilityNodeInfo2.setLongClickable(false);
                    obj3 = c3248i3.f11031i.get(AbstractC3247h.f11007c);
                    if (obj3 == null) {
                        obj3 = null;
                    }
                    c3240a2 = (C3240a) obj3;
                    if (c3240a2 != null) {
                        accessibilityNodeInfo2.setLongClickable(true);
                        if (AbstractC2905H.m5563e(c3252m6)) {
                            c1833h3.m3736b(new C1828c(null, 32, c3240a2.f10994a, null));
                        }
                    }
                    obj4 = c3248i3.f11031i.get(AbstractC3247h.f11018n);
                    if (obj4 == null) {
                        obj4 = null;
                    }
                    c3240a3 = (C3240a) obj4;
                    if (c3240a3 != null) {
                        c1833h3.m3736b(new C1828c(null, 16384, c3240a3.f10994a, null));
                    }
                    if (AbstractC2905H.m5563e(c3252m6)) {
                        obj13 = c3248i3.f11031i.get(AbstractC3247h.f11013i);
                        if (obj13 == null) {
                            obj13 = null;
                        }
                        c3240a8 = (C3240a) obj13;
                        if (c3240a8 != null) {
                            c1833h3.m3736b(new C1828c(null, 2097152, c3240a8.f10994a, null));
                        }
                        obj14 = c3248i3.f11031i.get(AbstractC3247h.f11017m);
                        if (obj14 == null) {
                            obj14 = null;
                        }
                        c3240a9 = (C3240a) obj14;
                        if (c3240a9 != null) {
                            c1833h3.m3736b(new C1828c(null, R.id.accessibilityActionImeEnter, c3240a9.f10994a, null));
                        }
                        obj15 = c3248i3.f11031i.get(AbstractC3247h.f11019o);
                        if (obj15 == null) {
                            obj15 = null;
                        }
                        c3240a10 = (C3240a) obj15;
                        if (c3240a10 != null) {
                            c1833h3.m3736b(new C1828c(null, 65536, c3240a10.f10994a, null));
                        }
                        obj16 = c3248i3.f11031i.get(AbstractC3247h.f11020p);
                        if (obj16 == null) {
                            obj16 = null;
                        }
                        c3240a11 = (C3240a) obj16;
                        if (c3240a11 != null && accessibilityNodeInfo2.isFocused()) {
                            primaryClipDescription = c2974r2.getClipboardManager().f10108a.getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                c1833h3.m3736b(new C1828c(null, 32768, c3240a11.f10994a, null));
                            }
                        }
                    }
                    strM5521r = C2893B.m5521r(c3252m6);
                    if (strM5521r != null || strM5521r.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        accessibilityNodeInfo2.setTextSelection(c2893b.m5544n(c3252m6), c2893b.m5543m(c3252m6));
                        obj9 = c3248i3.f11031i.get(AbstractC3247h.f11012h);
                        if (obj9 == null) {
                            obj9 = null;
                        }
                        c3240a7 = (C3240a) obj9;
                        if (c3240a7 != null) {
                            str = c3240a7.f10994a;
                        } else {
                            str = null;
                        }
                        c1833h3.m3736b(new C1828c(null, 131072, str, null));
                        c1833h3.m3735a(256);
                        c1833h3.m3735a(512);
                        accessibilityNodeInfo2.setMovementGranularities(11);
                        obj10 = c3248i3.f11031i.get(C3255p.f11062a);
                        if (obj10 == null) {
                            obj10 = null;
                        }
                        list2 = (List) obj10;
                        if (list2 != null || list2.isEmpty()) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            if (c3248i3.f11031i.containsKey(AbstractC3247h.f11005a)) {
                                if (c3248i3.f11031i.containsKey(C3255p.f11084w)) {
                                    obj12 = c3248i3.f11031i.get(c3259t7);
                                    if (obj12 == null) {
                                        obj12 = null;
                                    }
                                    if (!AbstractC3284h.m5894a(obj12, Boolean.TRUE)) {
                                        c2736aM5257q = c3252m6.f11038c.m5257q();
                                        while (true) {
                                            if (c2736aM5257q == null) {
                                                c2736aM5257q = null;
                                                break;
                                            }
                                            c3248iM5254n2 = c2736aM5257q.m5254n();
                                            if (c3248iM5254n2 == null) {
                                            }
                                            c2736aM5257q = c2736aM5257q.m5257q();
                                        }
                                        if (c2736aM5257q != null) {
                                            c3248iM5254n = c2736aM5257q.m5254n();
                                            if (c3248iM5254n != null) {
                                                obj11 = c3248iM5254n.f11031i.get(C3255p.f11072k);
                                                if (obj11 == null) {
                                                    obj11 = null;
                                                }
                                                zM5894a = AbstractC3284h.m5894a(obj11, Boolean.TRUE);
                                            } else {
                                                zM5894a = false;
                                            }
                                            if (zM5894a) {
                                            }
                                        }
                                    }
                                } else {
                                    c2736aM5257q = c3252m6.f11038c.m5257q();
                                    while (true) {
                                        if (c2736aM5257q == null) {
                                            c2736aM5257q = null;
                                            break;
                                        }
                                        c3248iM5254n2 = c2736aM5257q.m5254n();
                                        if (c3248iM5254n2 == null && c3248iM5254n2.f11032j) {
                                            if (c3248iM5254n2.f11031i.containsKey(C3255p.f11084w)) {
                                                break;
                                            }
                                        }
                                        c2736aM5257q = c2736aM5257q.m5257q();
                                    }
                                    if (c2736aM5257q != null) {
                                        c3248iM5254n = c2736aM5257q.m5254n();
                                        if (c3248iM5254n != null) {
                                            obj11 = c3248iM5254n.f11031i.get(C3255p.f11072k);
                                            if (obj11 == null) {
                                                obj11 = null;
                                            }
                                            zM5894a = AbstractC3284h.m5894a(obj11, Boolean.TRUE);
                                        } else {
                                            zM5894a = false;
                                        }
                                        z10 = zM5894a ? false : true;
                                    }
                                }
                                if (!z10) {
                                    accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    i6 = Build.VERSION.SDK_INT;
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceM3739f = c1833h3.m3739f();
                    if (charSequenceM3739f != null || charSequenceM3739f.length() == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z5) {
                        if (c3248i3.f11031i.containsKey(AbstractC3247h.f11005a)) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                    }
                    if (c3252m6.m5847k().m5834b(C3255p.f11080s)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    accessibilityNodeInfo2.setAvailableExtraData(arrayList);
                    c3244e = (C3244e) AbstractC2362y.m4638k(c3252m6.m5847k(), C3255p.f11064c);
                    if (c3244e != null) {
                        f = c3244e.f11001a;
                        c3248iM5847k2 = c3252m6.m5847k();
                        c3259t2 = AbstractC3247h.f11011g;
                        if (c3248iM5847k2.m5834b(c3259t2)) {
                            c1833h3.m3740g("android.widget.SeekBar");
                        } else {
                            c1833h3.m3740g("android.widget.ProgressBar");
                        }
                        C3244e c3244e2 = C3244e.f11000c;
                        if (c3244e != C3244e.f11000c) {
                            accessibilityNodeInfo2.setRangeInfo((AccessibilityNodeInfo.RangeInfo) new C1008e(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) c3244e.m5833a().m129b()).floatValue(), ((Number) c3244e.m5833a().m128a()).floatValue(), f)).f3818i);
                        }
                        if (c3252m6.m5847k().m5834b(c3259t2) && AbstractC2905H.m5563e(c3252m6)) {
                            fFloatValue = ((Number) c3244e.m5833a().m128a()).floatValue();
                            fFloatValue2 = ((Number) c3244e.m5833a().m129b()).floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f < fFloatValue) {
                                c1833h3.m3736b(C1828c.f6403e);
                            }
                            fFloatValue3 = ((Number) c3244e.m5833a().m129b()).floatValue();
                            fFloatValue4 = ((Number) c3244e.m5833a().m128a()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f > fFloatValue3) {
                                c1833h3.m3736b(C1828c.f6404f);
                            }
                        }
                    }
                    AbstractC2980u.m5684a(c1833h3, c3252m6);
                    obj5 = c3252m6.m5845i().f11031i.get(C3255p.f11067f);
                    if (obj5 == null) {
                        obj5 = null;
                    }
                    c3241b = (C3241b) obj5;
                    if (c3241b != null) {
                        accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(c3241b.f10996a, c3241b.f10997b, false, 0));
                    } else {
                        arrayList2 = new ArrayList();
                        obj6 = c3252m6.m5845i().f11031i.get(C3255p.f11066e);
                        if (obj6 == null) {
                            obj6 = null;
                        }
                        if (obj6 != null) {
                            listM5837h = C3252m.m5837h(c3252m6, 4);
                            size3 = listM5837h.size();
                            for (i7 = 0; i7 < size3; i7++) {
                                c3252m2 = (C3252m) listM5837h.get(i7);
                                if (c3252m2.m5845i().f11031i.containsKey(C3255p.f11086y)) {
                                    arrayList2.add(c3252m2);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            zM4578g = AbstractC2350m.m4578g(arrayList2);
                            if (zM4578g) {
                                size = 1;
                            } else {
                                size = arrayList2.size();
                            }
                            if (zM4578g) {
                                size2 = arrayList2.size();
                            } else {
                                size2 = 1;
                            }
                            accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size, size2, false, 0));
                        }
                    }
                    AbstractC2350m.m4597z(c1833h3, c3252m6);
                    c3246g = (C3246g) AbstractC2362y.m4638k(c3252m6.m5847k(), C3255p.f11076o);
                    C3240a c3240a12 = (C3240a) AbstractC2362y.m4638k(c3252m6.m5847k(), AbstractC3247h.f11008d);
                    if (c3246g != null && c3240a12 != null) {
                        obj7 = c3252m6.m5845i().f11031i.get(C3255p.f11067f);
                        if (obj7 == null) {
                            obj7 = null;
                        }
                        if (obj7 == null) {
                            obj8 = c3252m6.m5845i().f11031i.get(C3255p.f11066e);
                            if (obj8 == null) {
                                obj8 = null;
                            }
                            if (obj8 != null) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                        } else {
                            z8 = true;
                        }
                        if (!z8) {
                            c1833h3.m3740g("android.widget.HorizontalScrollView");
                        }
                        if (((Number) c3246g.f11004b.mo135a()).floatValue() > 0.0f) {
                            accessibilityNodeInfo2.setScrollable(true);
                        }
                        if (AbstractC2905H.m5563e(c3252m6)) {
                            if (C2893B.m5524x(c3246g)) {
                                c1833h3.m3736b(C1828c.f6403e);
                                if (AbstractC2905H.m5564f(c3252m6)) {
                                    c1828c2 = C1828c.f6406h;
                                } else {
                                    c1828c2 = C1828c.f6408j;
                                }
                                c1833h3.m3736b(c1828c2);
                            }
                            if (C2893B.m5523w(c3246g)) {
                                c1833h3.m3736b(C1828c.f6404f);
                                if (AbstractC2905H.m5564f(c3252m6)) {
                                    c1828c = C1828c.f6408j;
                                } else {
                                    c1828c = C1828c.f6406h;
                                }
                                c1833h3.m3736b(c1828c);
                            }
                        }
                    }
                    c3246g2 = (C3246g) AbstractC2362y.m4638k(c3252m6.m5847k(), C3255p.f11077p);
                    if (c3246g2 != null || c3240a12 == null) {
                        z6 = true;
                    } else {
                        Object obj32 = c3252m6.m5845i().f11031i.get(C3255p.f11067f);
                        if (obj32 == null) {
                            obj32 = null;
                        }
                        if (obj32 == null) {
                            Object obj33 = c3252m6.m5845i().f11031i.get(C3255p.f11066e);
                            if (obj33 == null) {
                                obj33 = null;
                            }
                            if (obj33 != null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        } else {
                            z7 = true;
                        }
                        if (!z7) {
                            c1833h3.m3740g("android.widget.ScrollView");
                        }
                        if (((Number) c3246g2.f11004b.mo135a()).floatValue() > 0.0f) {
                            z6 = true;
                            accessibilityNodeInfo2.setScrollable(true);
                        } else {
                            z6 = true;
                        }
                        if (AbstractC2905H.m5563e(c3252m6)) {
                            if (C2893B.m5524x(c3246g2)) {
                                c1833h3.m3736b(C1828c.f6403e);
                                c1833h3.m3736b(C1828c.f6407i);
                            }
                            if (C2893B.m5523w(c3246g2)) {
                                c1833h3.m3736b(C1828c.f6404f);
                                c1833h3.m3736b(C1828c.f6405g);
                            }
                        }
                    }
                    if (i6 >= 29) {
                        AbstractC2982v.m5689a(c1833h3, c3252m6);
                    }
                    charSequence = (CharSequence) AbstractC2362y.m4638k(c3252m6.m5847k(), C3255p.f11065d);
                    if (i6 >= 28) {
                        accessibilityNodeInfo2.setPaneTitle(charSequence);
                    } else {
                        accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                    }
                    if (AbstractC2905H.m5563e(c3252m6)) {
                        c3240a4 = (C3240a) AbstractC2362y.m4638k(c3252m6.m5847k(), AbstractC3247h.f11021q);
                        if (c3240a4 != null) {
                            c1833h3.m3736b(new C1828c(262144, c3240a4.m5832a()));
                        }
                        c3240a5 = (C3240a) AbstractC2362y.m4638k(c3252m6.m5847k(), AbstractC3247h.f11022r);
                        if (c3240a5 != null) {
                            c1833h3.m3736b(new C1828c(524288, c3240a5.m5832a()));
                        }
                        c3240a6 = (C3240a) AbstractC2362y.m4638k(c3252m6.m5847k(), AbstractC3247h.f11023s);
                        if (c3240a6 != null) {
                            c1833h3.m3736b(new C1828c(1048576, c3240a6.m5832a()));
                        }
                        c3248iM5847k = c3252m6.m5847k();
                        c3259t = AbstractC3247h.f11025u;
                        if (c3248iM5847k.m5834b(c3259t)) {
                            list = (List) c3252m6.m5847k().m5835c(c3259t);
                            size4 = list.size();
                            c2609r = C2893B.f9882N;
                            if (size4 < c2609r.f8937b) {
                                throw new IllegalStateException(AbstractC0025a.m50l(new StringBuilder("Can't have more than "), c2609r.f8937b, " custom actions for one widget"));
                            }
                            C2591J c2591j5 = new C2591J(0);
                            C2615x c2615x2 = AbstractC2586E.f8882a;
                            C2615x c2615x3 = new C2615x();
                            c2591j2 = c2591j;
                            i5 = i4;
                            if (AbstractC2673a.m5132a(c2591j2.f8891k, i5, c2591j2.f8889i) < 0) {
                                z6 = false;
                            }
                            if (z6) {
                                c2615x = (C2615x) c2591j2.m5012c(i5);
                                c2609r2 = new C2609r();
                                iArr = c2609r.f8936a;
                                i10 = c2609r.f8937b;
                                for (i11 = 0; i11 < i10; i11++) {
                                    c2609r2.m5036a(iArr[i11]);
                                }
                                arrayList3 = new ArrayList();
                                if (list.size() <= 0) {
                                    AbstractC1489d.m2671u(list.get(0));
                                    AbstractC3284h.m5895b(c2615x);
                                    throw null;
                                }
                                if (arrayList3.size() <= 0) {
                                    AbstractC1489d.m2671u(arrayList3.get(0));
                                    c2609r2.m5037b(0);
                                    throw null;
                                }
                            } else if (list.size() > 0) {
                                AbstractC1489d.m2671u(list.get(0));
                                c2609r.m5037b(0);
                                throw null;
                            }
                            c2893b.f9911s.m5013d(i5, c2591j5);
                            c2591j2.m5013d(i5, c2615x3);
                        } else {
                            i5 = i4;
                        }
                    } else {
                        i5 = i4;
                    }
                    zM5548t = c2893b.m5548t(c3252m6);
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo2.setScreenReaderFocusable(zM5548t);
                    } else {
                        extras = accessibilityNodeInfo2.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zM5548t ? 1 : 0) | (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                        }
                    }
                    c2608q = c2893b.f9885C;
                    iM5032c = c2608q.m5032c(i5);
                    if (iM5032c >= 0) {
                        i8 = c2608q.f8932c[iM5032c];
                    } else {
                        i8 = -1;
                    }
                    if (i8 != -1) {
                        AbstractC2905H.m5576r(c2974r2.getAndroidViewsHandler$ui_release(), i8);
                        c2974r = c2974r2;
                        accessibilityNodeInfo2.setTraversalBefore(c2974r, i8);
                        c2893b.m5535e(i5, c1833h3, c2893b.f9887E, null);
                    } else {
                        c2974r = c2974r2;
                    }
                    c2608q2 = c2893b.f9886D;
                    iM5032c2 = c2608q2.m5032c(i5);
                    if (iM5032c2 >= 0) {
                        i9 = c2608q2.f8932c[iM5032c2];
                    } else {
                        i9 = -1;
                    }
                    if (i9 != -1) {
                        AbstractC2905H.m5576r(c2974r.getAndroidViewsHandler$ui_release(), i9);
                    }
                    c1833h = c1833h3;
                }
                Obtain.setVisibleToUser(z11);
                obj = linkedHashMap.get(C3255p.f11071j);
                if (obj == null) {
                    obj = null;
                }
                if (obj == null) {
                    throw new ClassCastException();
                }
                accessibilityNodeInfo2.setClickable(false);
                obj2 = c3248i3.f11031i.get(AbstractC3247h.f11006b);
                if (obj2 == null) {
                    obj2 = null;
                }
                c3240a = (C3240a) obj2;
                if (c3240a != null) {
                    obj17 = c3248i3.f11031i.get(C3255p.f11086y);
                    if (obj17 == null) {
                        obj17 = null;
                    }
                    AbstractC3284h.m5894a(obj17, Boolean.TRUE);
                    accessibilityNodeInfo2.setClickable(true);
                    if (AbstractC2905H.m5563e(c3252m6)) {
                        c1833h3.m3736b(new C1828c(null, 16, c3240a.f10994a, null));
                    }
                }
                accessibilityNodeInfo2.setLongClickable(false);
                obj3 = c3248i3.f11031i.get(AbstractC3247h.f11007c);
                if (obj3 == null) {
                    obj3 = null;
                }
                c3240a2 = (C3240a) obj3;
                if (c3240a2 != null) {
                    accessibilityNodeInfo2.setLongClickable(true);
                    if (AbstractC2905H.m5563e(c3252m6)) {
                        c1833h3.m3736b(new C1828c(null, 32, c3240a2.f10994a, null));
                    }
                }
                obj4 = c3248i3.f11031i.get(AbstractC3247h.f11018n);
                if (obj4 == null) {
                    obj4 = null;
                }
                c3240a3 = (C3240a) obj4;
                if (c3240a3 != null) {
                    c1833h3.m3736b(new C1828c(null, 16384, c3240a3.f10994a, null));
                }
                if (AbstractC2905H.m5563e(c3252m6)) {
                    obj13 = c3248i3.f11031i.get(AbstractC3247h.f11013i);
                    if (obj13 == null) {
                        obj13 = null;
                    }
                    c3240a8 = (C3240a) obj13;
                    if (c3240a8 != null) {
                        c1833h3.m3736b(new C1828c(null, 2097152, c3240a8.f10994a, null));
                    }
                    obj14 = c3248i3.f11031i.get(AbstractC3247h.f11017m);
                    if (obj14 == null) {
                        obj14 = null;
                    }
                    c3240a9 = (C3240a) obj14;
                    if (c3240a9 != null) {
                        c1833h3.m3736b(new C1828c(null, R.id.accessibilityActionImeEnter, c3240a9.f10994a, null));
                    }
                    obj15 = c3248i3.f11031i.get(AbstractC3247h.f11019o);
                    if (obj15 == null) {
                        obj15 = null;
                    }
                    c3240a10 = (C3240a) obj15;
                    if (c3240a10 != null) {
                        c1833h3.m3736b(new C1828c(null, 65536, c3240a10.f10994a, null));
                    }
                    obj16 = c3248i3.f11031i.get(AbstractC3247h.f11020p);
                    if (obj16 == null) {
                        obj16 = null;
                    }
                    c3240a11 = (C3240a) obj16;
                    if (c3240a11 != null) {
                        primaryClipDescription = c2974r2.getClipboardManager().f10108a.getPrimaryClipDescription();
                        if (primaryClipDescription != null) {
                            zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                        } else {
                            zHasMimeType = false;
                        }
                        if (zHasMimeType) {
                            c1833h3.m3736b(new C1828c(null, 32768, c3240a11.f10994a, null));
                        }
                    }
                }
                strM5521r = C2893B.m5521r(c3252m6);
                if (strM5521r != null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    accessibilityNodeInfo2.setTextSelection(c2893b.m5544n(c3252m6), c2893b.m5543m(c3252m6));
                    obj9 = c3248i3.f11031i.get(AbstractC3247h.f11012h);
                    if (obj9 == null) {
                        obj9 = null;
                    }
                    c3240a7 = (C3240a) obj9;
                    if (c3240a7 != null) {
                        str = c3240a7.f10994a;
                    } else {
                        str = null;
                    }
                    c1833h3.m3736b(new C1828c(null, 131072, str, null));
                    c1833h3.m3735a(256);
                    c1833h3.m3735a(512);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    obj10 = c3248i3.f11031i.get(C3255p.f11062a);
                    if (obj10 == null) {
                        obj10 = null;
                    }
                    list2 = (List) obj10;
                    if (list2 != null) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (z9) {
                        if (c3248i3.f11031i.containsKey(AbstractC3247h.f11005a)) {
                            if (c3248i3.f11031i.containsKey(C3255p.f11084w)) {
                                c2736aM5257q = c3252m6.f11038c.m5257q();
                                while (true) {
                                    if (c2736aM5257q == null) {
                                        c2736aM5257q = null;
                                        break;
                                    }
                                    c3248iM5254n2 = c2736aM5257q.m5254n();
                                    if (c3248iM5254n2 == null) {
                                    }
                                    c2736aM5257q = c2736aM5257q.m5257q();
                                }
                                if (c2736aM5257q != null) {
                                    c3248iM5254n = c2736aM5257q.m5254n();
                                    if (c3248iM5254n != null) {
                                        obj11 = c3248iM5254n.f11031i.get(C3255p.f11072k);
                                        if (obj11 == null) {
                                            obj11 = null;
                                        }
                                        zM5894a = AbstractC3284h.m5894a(obj11, Boolean.TRUE);
                                    } else {
                                        zM5894a = false;
                                    }
                                    if (zM5894a) {
                                    }
                                }
                            } else {
                                obj12 = c3248i3.f11031i.get(c3259t7);
                                if (obj12 == null) {
                                    obj12 = null;
                                }
                                if (!AbstractC3284h.m5894a(obj12, Boolean.TRUE)) {
                                    c2736aM5257q = c3252m6.f11038c.m5257q();
                                    while (true) {
                                        if (c2736aM5257q == null) {
                                            c2736aM5257q = null;
                                            break;
                                        }
                                        c3248iM5254n2 = c2736aM5257q.m5254n();
                                        if (c3248iM5254n2 == null) {
                                        }
                                        c2736aM5257q = c2736aM5257q.m5257q();
                                    }
                                    if (c2736aM5257q != null) {
                                        c3248iM5254n = c2736aM5257q.m5254n();
                                        if (c3248iM5254n != null) {
                                            obj11 = c3248iM5254n.f11031i.get(C3255p.f11072k);
                                            if (obj11 == null) {
                                                obj11 = null;
                                            }
                                            zM5894a = AbstractC3284h.m5894a(obj11, Boolean.TRUE);
                                        } else {
                                            zM5894a = false;
                                        }
                                        if (zM5894a) {
                                        }
                                    }
                                }
                            }
                            if (!z10) {
                                accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                            }
                        }
                    }
                }
                i6 = Build.VERSION.SDK_INT;
                arrayList = new ArrayList();
                arrayList.add("androidx.compose.ui.semantics.id");
                charSequenceM3739f = c1833h3.m3739f();
                if (charSequenceM3739f != null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (!z5) {
                    if (c3248i3.f11031i.containsKey(AbstractC3247h.f11005a)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                }
                if (c3252m6.m5847k().m5834b(C3255p.f11080s)) {
                    arrayList.add("androidx.compose.ui.semantics.testTag");
                }
                accessibilityNodeInfo2.setAvailableExtraData(arrayList);
                c3244e = (C3244e) AbstractC2362y.m4638k(c3252m6.m5847k(), C3255p.f11064c);
                if (c3244e != null) {
                    f = c3244e.f11001a;
                    c3248iM5847k2 = c3252m6.m5847k();
                    c3259t2 = AbstractC3247h.f11011g;
                    if (c3248iM5847k2.m5834b(c3259t2)) {
                        c1833h3.m3740g("android.widget.SeekBar");
                    } else {
                        c1833h3.m3740g("android.widget.ProgressBar");
                    }
                    C3244e c3244e3 = C3244e.f11000c;
                    if (c3244e != C3244e.f11000c) {
                        accessibilityNodeInfo2.setRangeInfo((AccessibilityNodeInfo.RangeInfo) new C1008e(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) c3244e.m5833a().m129b()).floatValue(), ((Number) c3244e.m5833a().m128a()).floatValue(), f)).f3818i);
                    }
                    if (c3252m6.m5847k().m5834b(c3259t2)) {
                        fFloatValue = ((Number) c3244e.m5833a().m128a()).floatValue();
                        fFloatValue2 = ((Number) c3244e.m5833a().m129b()).floatValue();
                        if (fFloatValue < fFloatValue2) {
                            fFloatValue = fFloatValue2;
                        }
                        if (f < fFloatValue) {
                            c1833h3.m3736b(C1828c.f6403e);
                        }
                        fFloatValue3 = ((Number) c3244e.m5833a().m129b()).floatValue();
                        fFloatValue4 = ((Number) c3244e.m5833a().m128a()).floatValue();
                        if (fFloatValue3 > fFloatValue4) {
                            fFloatValue3 = fFloatValue4;
                        }
                        if (f > fFloatValue3) {
                            c1833h3.m3736b(C1828c.f6404f);
                        }
                    }
                }
                AbstractC2980u.m5684a(c1833h3, c3252m6);
                obj5 = c3252m6.m5845i().f11031i.get(C3255p.f11067f);
                if (obj5 == null) {
                    obj5 = null;
                }
                c3241b = (C3241b) obj5;
                if (c3241b != null) {
                    accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(c3241b.f10996a, c3241b.f10997b, false, 0));
                } else {
                    arrayList2 = new ArrayList();
                    obj6 = c3252m6.m5845i().f11031i.get(C3255p.f11066e);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    if (obj6 != null) {
                        listM5837h = C3252m.m5837h(c3252m6, 4);
                        size3 = listM5837h.size();
                        while (i7 < size3) {
                            c3252m2 = (C3252m) listM5837h.get(i7);
                            if (c3252m2.m5845i().f11031i.containsKey(C3255p.f11086y)) {
                                arrayList2.add(c3252m2);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        zM4578g = AbstractC2350m.m4578g(arrayList2);
                        if (zM4578g) {
                            size = 1;
                        } else {
                            size = arrayList2.size();
                        }
                        if (zM4578g) {
                            size2 = arrayList2.size();
                        } else {
                            size2 = 1;
                        }
                        accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size, size2, false, 0));
                    }
                }
                AbstractC2350m.m4597z(c1833h3, c3252m6);
                c3246g = (C3246g) AbstractC2362y.m4638k(c3252m6.m5847k(), C3255p.f11076o);
                C3240a c3240a13 = (C3240a) AbstractC2362y.m4638k(c3252m6.m5847k(), AbstractC3247h.f11008d);
                if (c3246g != null) {
                    obj7 = c3252m6.m5845i().f11031i.get(C3255p.f11067f);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    if (obj7 == null) {
                        obj8 = c3252m6.m5845i().f11031i.get(C3255p.f11066e);
                        if (obj8 == null) {
                            obj8 = null;
                        }
                        if (obj8 != null) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                    } else {
                        z8 = true;
                    }
                    if (!z8) {
                        c1833h3.m3740g("android.widget.HorizontalScrollView");
                    }
                    if (((Number) c3246g.f11004b.mo135a()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (AbstractC2905H.m5563e(c3252m6)) {
                        if (C2893B.m5524x(c3246g)) {
                            c1833h3.m3736b(C1828c.f6403e);
                            if (AbstractC2905H.m5564f(c3252m6)) {
                                c1828c2 = C1828c.f6408j;
                            } else {
                                c1828c2 = C1828c.f6406h;
                            }
                            c1833h3.m3736b(c1828c2);
                        }
                        if (C2893B.m5523w(c3246g)) {
                            c1833h3.m3736b(C1828c.f6404f);
                            if (AbstractC2905H.m5564f(c3252m6)) {
                                c1828c = C1828c.f6406h;
                            } else {
                                c1828c = C1828c.f6408j;
                            }
                            c1833h3.m3736b(c1828c);
                        }
                    }
                }
                c3246g2 = (C3246g) AbstractC2362y.m4638k(c3252m6.m5847k(), C3255p.f11077p);
                if (c3246g2 != null) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i6 >= 29) {
                    AbstractC2982v.m5689a(c1833h3, c3252m6);
                }
                charSequence = (CharSequence) AbstractC2362y.m4638k(c3252m6.m5847k(), C3255p.f11065d);
                if (i6 >= 28) {
                    accessibilityNodeInfo2.setPaneTitle(charSequence);
                } else {
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                }
                if (AbstractC2905H.m5563e(c3252m6)) {
                    i5 = i4;
                } else {
                    c3240a4 = (C3240a) AbstractC2362y.m4638k(c3252m6.m5847k(), AbstractC3247h.f11021q);
                    if (c3240a4 != null) {
                        c1833h3.m3736b(new C1828c(262144, c3240a4.m5832a()));
                    }
                    c3240a5 = (C3240a) AbstractC2362y.m4638k(c3252m6.m5847k(), AbstractC3247h.f11022r);
                    if (c3240a5 != null) {
                        c1833h3.m3736b(new C1828c(524288, c3240a5.m5832a()));
                    }
                    c3240a6 = (C3240a) AbstractC2362y.m4638k(c3252m6.m5847k(), AbstractC3247h.f11023s);
                    if (c3240a6 != null) {
                        c1833h3.m3736b(new C1828c(1048576, c3240a6.m5832a()));
                    }
                    c3248iM5847k = c3252m6.m5847k();
                    c3259t = AbstractC3247h.f11025u;
                    if (c3248iM5847k.m5834b(c3259t)) {
                        list = (List) c3252m6.m5847k().m5835c(c3259t);
                        size4 = list.size();
                        c2609r = C2893B.f9882N;
                        if (size4 < c2609r.f8937b) {
                            throw new IllegalStateException(AbstractC0025a.m50l(new StringBuilder("Can't have more than "), c2609r.f8937b, " custom actions for one widget"));
                        }
                        C2591J c2591j6 = new C2591J(0);
                        C2615x c2615x4 = AbstractC2586E.f8882a;
                        C2615x c2615x5 = new C2615x();
                        c2591j2 = c2591j;
                        i5 = i4;
                        if (AbstractC2673a.m5132a(c2591j2.f8891k, i5, c2591j2.f8889i) < 0) {
                            z6 = false;
                        }
                        if (z6) {
                            c2615x = (C2615x) c2591j2.m5012c(i5);
                            c2609r2 = new C2609r();
                            iArr = c2609r.f8936a;
                            i10 = c2609r.f8937b;
                            while (i11 < i10) {
                                c2609r2.m5036a(iArr[i11]);
                            }
                            arrayList3 = new ArrayList();
                            if (list.size() <= 0) {
                                AbstractC1489d.m2671u(list.get(0));
                                AbstractC3284h.m5895b(c2615x);
                                throw null;
                            }
                            if (arrayList3.size() <= 0) {
                                AbstractC1489d.m2671u(arrayList3.get(0));
                                c2609r2.m5037b(0);
                                throw null;
                            }
                        } else if (list.size() > 0) {
                            AbstractC1489d.m2671u(list.get(0));
                            c2609r.m5037b(0);
                            throw null;
                        }
                        c2893b.f9911s.m5013d(i5, c2591j6);
                        c2591j2.m5013d(i5, c2615x5);
                    } else {
                        i5 = i4;
                    }
                }
                zM5548t = c2893b.m5548t(c3252m6);
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfo2.setScreenReaderFocusable(zM5548t);
                } else {
                    extras = accessibilityNodeInfo2.getExtras();
                    if (extras != null) {
                        extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zM5548t ? 1 : 0) | (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                    }
                }
                c2608q = c2893b.f9885C;
                iM5032c = c2608q.m5032c(i5);
                if (iM5032c >= 0) {
                    i8 = c2608q.f8932c[iM5032c];
                } else {
                    i8 = -1;
                }
                if (i8 != -1) {
                    AbstractC2905H.m5576r(c2974r2.getAndroidViewsHandler$ui_release(), i8);
                    c2974r = c2974r2;
                    accessibilityNodeInfo2.setTraversalBefore(c2974r, i8);
                    c2893b.m5535e(i5, c1833h3, c2893b.f9887E, null);
                } else {
                    c2974r = c2974r2;
                }
                c2608q2 = c2893b.f9886D;
                iM5032c2 = c2608q2.m5032c(i5);
                if (iM5032c2 >= 0) {
                    i9 = c2608q2.f8932c[iM5032c2];
                } else {
                    i9 = -1;
                }
                if (i9 != -1) {
                    AbstractC2905H.m5576r(c2974r.getAndroidViewsHandler$ui_release(), i9);
                }
                c1833h = c1833h3;
            }
        }
        if (c2893b.f9908p && i5 == c2893b.f9906n) {
            c2893b.f9907o = c1833h;
        }
        return c1833h;
    }

    @Override // p106Y2.C1496k
    /* JADX INFO: renamed from: n */
    public final C1833h mo2698n() {
        return mo2697l(this.f10279k.f9906n);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:137:0x01df  */
    /* JADX WARN: Code duplicated, block: B:234:0x0349  */
    /* JADX WARN: Code duplicated, block: B:236:0x034d  */
    /* JADX WARN: Code duplicated, block: B:237:0x034f  */
    /* JADX WARN: Code duplicated, block: B:240:0x0354  */
    /* JADX WARN: Code duplicated, block: B:241:0x0356  */
    /* JADX WARN: Code duplicated, block: B:244:0x035c  */
    /* JADX WARN: Code duplicated, block: B:245:0x035e  */
    /* JADX WARN: Code duplicated, block: B:248:0x0364  */
    /* JADX WARN: Code duplicated, block: B:249:0x0366  */
    /* JADX WARN: Code duplicated, block: B:252:0x036c  */
    /* JADX WARN: Code duplicated, block: B:253:0x036e  */
    /* JADX WARN: Code duplicated, block: B:256:0x0374  */
    /* JADX WARN: Code duplicated, block: B:257:0x0376  */
    /* JADX WARN: Code duplicated, block: B:264:0x0382  */
    /* JADX WARN: Code duplicated, block: B:273:0x0391  */
    /* JADX WARN: Code duplicated, block: B:275:0x0399  */
    /* JADX WARN: Code duplicated, block: B:278:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:281:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:283:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:285:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:286:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:290:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:293:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:298:0x03de  */
    /* JADX WARN: Code duplicated, block: B:300:0x0403  */
    /* JADX WARN: Code duplicated, block: B:303:0x0408  */
    /* JADX WARN: Code duplicated, block: B:308:0x0422  */
    /* JADX WARN: Code duplicated, block: B:311:0x042b  */
    /* JADX WARN: Code duplicated, block: B:315:0x0432  */
    /* JADX WARN: Code duplicated, block: B:317:0x043c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0441 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:360:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:362:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:365:0x04c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:367:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:368:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:370:0x04d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:371:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:374:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:376:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:383:0x0501  */
    /* JADX WARN: Code duplicated, block: B:385:0x0505  */
    /* JADX WARN: Code duplicated, block: B:387:0x050d  */
    /* JADX WARN: Code duplicated, block: B:388:0x050f  */
    /* JADX WARN: Code duplicated, block: B:390:0x0513  */
    /* JADX WARN: Code duplicated, block: B:392:0x0519  */
    /* JADX WARN: Code duplicated, block: B:393:0x051b  */
    /* JADX WARN: Code duplicated, block: B:396:0x0520  */
    /* JADX WARN: Code duplicated, block: B:490:0x0651  */
    /* JADX WARN: Code duplicated, block: B:495:0x066a  */
    /* JADX WARN: Code duplicated, block: B:502:0x067c  */
    /* JADX WARN: Code duplicated, block: B:504:0x0680  */
    /* JADX WARN: Code duplicated, block: B:506:0x0694  */
    /* JADX WARN: Code duplicated, block: B:508:0x0698  */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x017f, code lost:
    
        r1 = null;
     */
    @Override // p106Y2.C1496k
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo2705z(int i4, int i5, Bundle bundle) {
        C3252m c3252m;
        int i6;
        int i7;
        Integer num;
        AbstractC2942b abstractC2942b;
        int iM5544n;
        int i8;
        C3408x c3408xM5569k;
        InterfaceC3202a interfaceC3202a;
        InterfaceC3202a interfaceC3202a2;
        InterfaceC3202a interfaceC3202a3;
        InterfaceC3202a interfaceC3202a4;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object obj;
        C3244e c3244e;
        Object obj2;
        C3240a c3240a;
        C0041a c0041a;
        float f;
        float f4;
        float f5;
        float f6;
        InterfaceC3204c interfaceC3204c;
        long jM2831k;
        Object obj3;
        C3240a c3240a2;
        Float f7;
        Object obj4;
        C3240a c3240a3;
        Object obj5;
        C3246g c3246g;
        Object obj6;
        C3246g c3246g2;
        float fM2737b;
        C3259t c3259t;
        Object obj7;
        Object obj8;
        C3240a c3240a4;
        InterfaceC3202a interfaceC3202a5;
        Object obj9;
        Object obj10;
        C3240a c3240a5;
        InterfaceC3202a interfaceC3202a6;
        InterfaceC3204c interfaceC3204c2;
        InterfaceC3202a interfaceC3202a7;
        InterfaceC3202a interfaceC3202a8;
        InterfaceC3202a interfaceC3202a9;
        InterfaceC3202a interfaceC3202a10;
        InterfaceC3202a interfaceC3202a11;
        InterfaceC3204c interfaceC3204c3;
        C3240a c3240a6;
        long jM5378P0;
        InterfaceC3206e interfaceC3206e;
        InterfaceC3204c interfaceC3204c4;
        InterfaceC3202a interfaceC3202a12;
        InterfaceC3202a interfaceC3202a13;
        InterfaceC3202a interfaceC3202a14;
        InterfaceC3202a interfaceC3202a15;
        InterfaceC3202a interfaceC3202a16;
        Float fValueOf = Float.valueOf(0.0f);
        C2893B c2893b = this.f10279k;
        C2974r c2974r = c2893b.f9896d;
        C2987x0 c2987x0 = (C2987x0) c2893b.m5545o().m5044e(i4);
        if (c2987x0 != null && (c3252m = c2987x0.f10286a) != null) {
            int i9 = c3252m.f11042g;
            C3248i c3248i = c3252m.f11039d;
            LinkedHashMap linkedHashMap = c3248i.f11031i;
            boolean z11 = true;
            if (i5 == 64) {
                AccessibilityManager accessibilityManager = c2893b.f9899g;
                if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i6 = c2893b.f9906n) == i4) {
                    return false;
                }
                if (i6 != Integer.MIN_VALUE) {
                    i7 = 12;
                    num = null;
                    C2893B.m5518C(c2893b, i6, 65536, null, 12);
                } else {
                    i7 = 12;
                    num = null;
                }
                c2893b.f9906n = i4;
                c2974r.invalidate();
                C2893B.m5518C(c2893b, i4, 32768, num, i7);
                return true;
            }
            if (i5 == 128) {
                if (c2893b.f9906n != i4) {
                    return false;
                }
                c2893b.f9906n = Integer.MIN_VALUE;
                c2893b.f9907o = null;
                c2974r.invalidate();
                C2893B.m5518C(c2893b, i4, 65536, null, 12);
                return true;
            }
            if (i5 == 256 || i5 == 512) {
                if (bundle != null) {
                    int i10 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                    boolean z12 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                    boolean z13 = i5 == 256;
                    Integer num2 = c2893b.f9914v;
                    if (num2 == null || i9 != num2.intValue()) {
                        c2893b.f9913u = -1;
                        c2893b.f9914v = Integer.valueOf(i9);
                    }
                    String strM5521r = C2893B.m5521r(c3252m);
                    if (strM5521r != null && strM5521r.length() != 0) {
                        String strM5521r2 = C2893B.m5521r(c3252m);
                        if (strM5521r2 == null || strM5521r2.length() == 0) {
                            abstractC2942b = null;
                        } else if (i10 == 1) {
                            Locale locale = c2974r.getContext().getResources().getConfiguration().locale;
                            if (C2944c.f10090e == null) {
                                C2944c c2944c = new C2944c(0);
                                c2944c.f10094d = BreakIterator.getCharacterInstance(locale);
                                C2944c.f10090e = c2944c;
                            }
                            C2944c c2944c2 = C2944c.f10090e;
                            AbstractC3284h.m5896c(c2944c2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
                            c2944c2.m5598f(strM5521r2);
                            abstractC2942b = c2944c2;
                        } else if (i10 == 2) {
                            Locale locale2 = c2974r.getContext().getResources().getConfiguration().locale;
                            if (C2944c.f10091f == null) {
                                C2944c c2944c3 = new C2944c(1);
                                c2944c3.f10094d = BreakIterator.getWordInstance(locale2);
                                C2944c.f10091f = c2944c3;
                            }
                            C2944c c2944c4 = C2944c.f10091f;
                            AbstractC3284h.m5896c(c2944c4, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
                            c2944c4.m5598f(strM5521r2);
                            abstractC2942b = c2944c4;
                        } else if (i10 == 4) {
                            if (linkedHashMap.containsKey(AbstractC3247h.f11005a) || (c3408xM5569k = AbstractC2905H.m5569k(c3248i)) == null) {
                                abstractC2942b = null;
                            } else if (i10 == 4) {
                                if (C2944c.f10092g == null) {
                                    C2944c.f10092g = new C2944c(2);
                                }
                                C2944c c2944c5 = C2944c.f10092g;
                                AbstractC3284h.m5896c(c2944c5, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                                c2944c5.f10068a = strM5521r2;
                                c2944c5.f10094d = c3408xM5569k;
                                abstractC2942b = c2944c5;
                            } else {
                                if (C2946d.f10095e == null) {
                                    C2946d c2946d = new C2946d();
                                    new Rect();
                                    C2946d.f10095e = c2946d;
                                }
                                C2946d c2946d2 = C2946d.f10095e;
                                AbstractC3284h.m5896c(c2946d2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                                c2946d2.f10068a = strM5521r2;
                                c2946d2.f10096c = c3408xM5569k;
                                c2946d2.f10097d = c3252m;
                                abstractC2942b = c2946d2;
                            }
                        } else if (i10 == 8) {
                            if (C2948e.f10100c == null) {
                                C2948e.f10100c = new C2948e();
                            }
                            C2948e c2948e = C2948e.f10100c;
                            AbstractC3284h.m5896c(c2948e, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
                            c2948e.f10068a = strM5521r2;
                            abstractC2942b = c2948e;
                        } else if (i10 != 16) {
                            abstractC2942b = null;
                        } else if (linkedHashMap.containsKey(AbstractC3247h.f11005a)) {
                            abstractC2942b = null;
                        } else if (i10 == 4) {
                            if (C2944c.f10092g == null) {
                                C2944c.f10092g = new C2944c(2);
                            }
                            C2944c c2944c6 = C2944c.f10092g;
                            AbstractC3284h.m5896c(c2944c6, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                            c2944c6.f10068a = strM5521r2;
                            c2944c6.f10094d = c3408xM5569k;
                            abstractC2942b = c2944c6;
                        } else {
                            if (C2946d.f10095e == null) {
                                C2946d c2946d3 = new C2946d();
                                new Rect();
                                C2946d.f10095e = c2946d3;
                            }
                            C2946d c2946d4 = C2946d.f10095e;
                            AbstractC3284h.m5896c(c2946d4, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                            c2946d4.f10068a = strM5521r2;
                            c2946d4.f10096c = c3408xM5569k;
                            c2946d4.f10097d = c3252m;
                            abstractC2942b = c2946d4;
                        }
                        if (abstractC2942b != null) {
                            int iM5543m = c2893b.m5543m(c3252m);
                            if (iM5543m == -1) {
                                iM5543m = z13 ? 0 : strM5521r.length();
                            }
                            int[] iArrMo5591a = z13 ? abstractC2942b.mo5591a(iM5543m) : abstractC2942b.mo5594d(iM5543m);
                            if (iArrMo5591a != null) {
                                int i11 = iArrMo5591a[0];
                                int i12 = iArrMo5591a[1];
                                if (z12 && !linkedHashMap.containsKey(C3255p.f11062a) && linkedHashMap.containsKey(C3255p.f11084w)) {
                                    iM5544n = c2893b.m5544n(c3252m);
                                    if (iM5544n == -1) {
                                        iM5544n = z13 ? i11 : i12;
                                    }
                                    i8 = z13 ? i12 : i11;
                                } else {
                                    iM5544n = z13 ? i12 : i11;
                                    i8 = iM5544n;
                                }
                                c2893b.f9918z = new C2988y(c3252m, z13 ? 256 : 512, i10, i11, i12, SystemClock.uptimeMillis());
                                c2893b.m5532I(c3252m, iM5544n, i8, true);
                                return true;
                            }
                        }
                    }
                }
            } else if (i5 == 16384) {
                Object obj11 = linkedHashMap.get(AbstractC3247h.f11018n);
                C3240a c3240a7 = (C3240a) (obj11 == null ? null : obj11);
                if (c3240a7 != null && (interfaceC3202a = (InterfaceC3202a) c3240a7.f10995b) != null) {
                    return ((Boolean) interfaceC3202a.mo135a()).booleanValue();
                }
            } else {
                if (i5 == 131072) {
                    boolean zM5532I = c2893b.m5532I(c3252m, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1) : -1, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1) : -1, false);
                    if (zM5532I) {
                        C2893B.m5518C(c2893b, c2893b.m5550y(i9), 0, null, 12);
                    }
                    return zM5532I;
                }
                if (AbstractC2905H.m5563e(c3252m)) {
                    if (i5 == 1) {
                        Object obj12 = linkedHashMap.get(AbstractC3247h.f11024t);
                        C3240a c3240a8 = (C3240a) (obj12 == null ? null : obj12);
                        if (c3240a8 != null && (interfaceC3202a2 = (InterfaceC3202a) c3240a8.f10995b) != null) {
                            return ((Boolean) interfaceC3202a2.mo135a()).booleanValue();
                        }
                    } else if (i5 != 2) {
                        switch (i5) {
                            case 16:
                                Object obj13 = linkedHashMap.get(AbstractC3247h.f11006b);
                                if (obj13 == null) {
                                    obj13 = null;
                                }
                                C3240a c3240a9 = (C3240a) obj13;
                                Boolean bool = (c3240a9 == null || (interfaceC3202a3 = (InterfaceC3202a) c3240a9.f10995b) == null) ? null : (Boolean) interfaceC3202a3.mo135a();
                                C2893B.m5518C(c2893b, i4, 1, null, 12);
                                if (bool != null) {
                                    return bool.booleanValue();
                                }
                                break;
                            case 32:
                                Object obj14 = linkedHashMap.get(AbstractC3247h.f11007c);
                                C3240a c3240a10 = (C3240a) (obj14 == null ? null : obj14);
                                if (c3240a10 != null && (interfaceC3202a4 = (InterfaceC3202a) c3240a10.f10995b) != null) {
                                    return ((Boolean) interfaceC3202a4.mo135a()).booleanValue();
                                }
                                break;
                            case 4096:
                            case 8192:
                                if (i5 == 4096) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (i5 == 8192) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (i5 == 16908345) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (i5 == 16908347) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (i5 == 16908344) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (i5 == 16908346) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (!z6 || z7 || z4 || z5) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (!z8 && !z9 && !z4 && !z5) {
                                    z11 = false;
                                }
                                if (!z4 || z5) {
                                    obj = linkedHashMap.get(C3255p.f11064c);
                                    if (obj == null) {
                                        obj = null;
                                    }
                                    c3244e = (C3244e) obj;
                                    obj2 = linkedHashMap.get(AbstractC3247h.f11011g);
                                    if (obj2 == null) {
                                        obj2 = null;
                                    }
                                    c3240a = (C3240a) obj2;
                                    if (c3244e != null) {
                                        c0041a = c3244e.f11002b;
                                        if (c3240a != null) {
                                            f = c0041a.f106b;
                                            f4 = c0041a.f105a;
                                            if (f < f4) {
                                                f5 = f4;
                                            } else {
                                                f5 = f;
                                            }
                                            if (f4 <= f) {
                                                f = f4;
                                            }
                                            f6 = (f5 - f) / 20;
                                            if (z5) {
                                                f6 = -f6;
                                            }
                                            interfaceC3204c = (InterfaceC3204c) c3240a.f10995b;
                                            if (interfaceC3204c != null) {
                                                return ((Boolean) interfaceC3204c.mo64h(Float.valueOf(c3244e.f11001a + f6))).booleanValue();
                                            }
                                        } else {
                                            C1507d c1507dM5099d = AbstractC2639e.m5099d((C2793q) c3252m.f11038c.f9309C.f3043c);
                                            jM2831k = AbstractC1541a.m2831k(c1507dM5099d.m2731c(), c1507dM5099d.m2730b());
                                            ArrayList arrayList = new ArrayList();
                                            obj3 = linkedHashMap.get(AbstractC3247h.f11030z);
                                            if (obj3 == null) {
                                                obj3 = null;
                                            }
                                            c3240a2 = (C3240a) obj3;
                                            if (c3240a2 == null && (interfaceC3204c2 = (InterfaceC3204c) c3240a2.f10995b) != null && ((Boolean) interfaceC3204c2.mo64h(arrayList)).booleanValue()) {
                                                f7 = (Float) arrayList.get(0);
                                            } else {
                                                f7 = null;
                                            }
                                            obj4 = linkedHashMap.get(AbstractC3247h.f11008d);
                                            if (obj4 == null) {
                                                obj4 = null;
                                            }
                                            c3240a3 = (C3240a) obj4;
                                            if (c3240a3 != null) {
                                                InterfaceC2236c interfaceC2236c = c3240a3.f10995b;
                                                obj5 = linkedHashMap.get(C3255p.f11076o);
                                                if (obj5 == null) {
                                                    obj5 = null;
                                                }
                                                c3246g = (C3246g) obj5;
                                                if (c3246g == null && z10) {
                                                    float fFloatValue = f7 != null ? f7.floatValue() : C1509f.m2739d(jM2831k);
                                                    if (z6 || z5) {
                                                        fFloatValue = -fFloatValue;
                                                    }
                                                    if (AbstractC2905H.m5564f(c3252m) && (z6 || z7)) {
                                                        fFloatValue = -fFloatValue;
                                                    }
                                                    if (C2893B.m5522v(c3246g, fFloatValue)) {
                                                        C3259t c3259t2 = AbstractC3247h.f11027w;
                                                        if (linkedHashMap.containsKey(c3259t2) || linkedHashMap.containsKey(AbstractC3247h.f11029y)) {
                                                            if (fFloatValue > 0.0f) {
                                                                Object obj15 = linkedHashMap.get(AbstractC3247h.f11029y);
                                                                c3240a5 = (C3240a) (obj15 == null ? null : obj15);
                                                            } else {
                                                                Object obj16 = linkedHashMap.get(c3259t2);
                                                                c3240a5 = (C3240a) (obj16 == null ? null : obj16);
                                                            }
                                                            if (c3240a5 != null && (interfaceC3202a6 = (InterfaceC3202a) c3240a5.f10995b) != null) {
                                                                return ((Boolean) interfaceC3202a6.mo135a()).booleanValue();
                                                            }
                                                        } else {
                                                            InterfaceC3206e interfaceC3206e2 = (InterfaceC3206e) interfaceC2236c;
                                                            if (interfaceC3206e2 != null) {
                                                                return ((Boolean) interfaceC3206e2.mo63f(Float.valueOf(fFloatValue), fValueOf)).booleanValue();
                                                            }
                                                        }
                                                    } else {
                                                        obj6 = linkedHashMap.get(C3255p.f11077p);
                                                        if (obj6 == null) {
                                                            obj6 = null;
                                                        }
                                                        c3246g2 = (C3246g) obj6;
                                                        if (c3246g2 != null) {
                                                            if (f7 != null) {
                                                                fM2737b = f7.floatValue();
                                                            } else {
                                                                fM2737b = C1509f.m2737b(jM2831k);
                                                            }
                                                            if (z8) {
                                                                fM2737b = -fM2737b;
                                                            } else {
                                                                fM2737b = -fM2737b;
                                                            }
                                                            if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                c3259t = AbstractC3247h.f11026v;
                                                                if (linkedHashMap.containsKey(c3259t)) {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                } else {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    obj6 = linkedHashMap.get(C3255p.f11077p);
                                                    if (obj6 == null) {
                                                        obj6 = null;
                                                    }
                                                    c3246g2 = (C3246g) obj6;
                                                    if (c3246g2 != null && z11) {
                                                        if (f7 != null) {
                                                            fM2737b = f7.floatValue();
                                                        } else {
                                                            fM2737b = C1509f.m2737b(jM2831k);
                                                        }
                                                        if (z8 || z5) {
                                                            fM2737b = -fM2737b;
                                                        }
                                                        if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                            c3259t = AbstractC3247h.f11026v;
                                                            if (linkedHashMap.containsKey(c3259t) || linkedHashMap.containsKey(AbstractC3247h.f11028x)) {
                                                                if (fM2737b > 0.0f) {
                                                                    obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                    if (obj9 == null) {
                                                                        obj10 = null;
                                                                    } else {
                                                                        obj10 = obj9;
                                                                    }
                                                                    c3240a4 = (C3240a) obj10;
                                                                } else {
                                                                    obj7 = linkedHashMap.get(c3259t);
                                                                    if (obj7 == null) {
                                                                        obj8 = null;
                                                                    } else {
                                                                        obj8 = obj7;
                                                                    }
                                                                    c3240a4 = (C3240a) obj8;
                                                                }
                                                                if (c3240a4 != null && (interfaceC3202a5 = (InterfaceC3202a) c3240a4.f10995b) != null) {
                                                                    return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                }
                                                            } else {
                                                                InterfaceC3206e interfaceC3206e3 = (InterfaceC3206e) interfaceC2236c;
                                                                if (interfaceC3206e3 != null) {
                                                                    return ((Boolean) interfaceC3206e3.mo63f(fValueOf, Float.valueOf(fM2737b))).booleanValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        C1507d c1507dM5099d2 = AbstractC2639e.m5099d((C2793q) c3252m.f11038c.f9309C.f3043c);
                                        jM2831k = AbstractC1541a.m2831k(c1507dM5099d2.m2731c(), c1507dM5099d2.m2730b());
                                        ArrayList arrayList2 = new ArrayList();
                                        obj3 = linkedHashMap.get(AbstractC3247h.f11030z);
                                        if (obj3 == null) {
                                            obj3 = null;
                                        }
                                        c3240a2 = (C3240a) obj3;
                                        if (c3240a2 == null) {
                                            f7 = null;
                                        } else {
                                            f7 = null;
                                        }
                                        obj4 = linkedHashMap.get(AbstractC3247h.f11008d);
                                        if (obj4 == null) {
                                            obj4 = null;
                                        }
                                        c3240a3 = (C3240a) obj4;
                                        if (c3240a3 != null) {
                                            InterfaceC2236c interfaceC2236c2 = c3240a3.f10995b;
                                            obj5 = linkedHashMap.get(C3255p.f11076o);
                                            if (obj5 == null) {
                                                obj5 = null;
                                            }
                                            c3246g = (C3246g) obj5;
                                            if (c3246g == null) {
                                                obj6 = linkedHashMap.get(C3255p.f11077p);
                                                if (obj6 == null) {
                                                    obj6 = null;
                                                }
                                                c3246g2 = (C3246g) obj6;
                                                if (c3246g2 != null) {
                                                    if (f7 != null) {
                                                        fM2737b = f7.floatValue();
                                                    } else {
                                                        fM2737b = C1509f.m2737b(jM2831k);
                                                    }
                                                    if (z8) {
                                                        fM2737b = -fM2737b;
                                                    } else {
                                                        fM2737b = -fM2737b;
                                                    }
                                                    if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                        c3259t = AbstractC3247h.f11026v;
                                                        if (linkedHashMap.containsKey(c3259t)) {
                                                            if (fM2737b > 0.0f) {
                                                                obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                if (obj9 == null) {
                                                                    obj10 = null;
                                                                } else {
                                                                    obj10 = obj9;
                                                                }
                                                                c3240a4 = (C3240a) obj10;
                                                            } else {
                                                                obj7 = linkedHashMap.get(c3259t);
                                                                if (obj7 == null) {
                                                                    obj8 = null;
                                                                } else {
                                                                    obj8 = obj7;
                                                                }
                                                                c3240a4 = (C3240a) obj8;
                                                            }
                                                            if (c3240a4 != null) {
                                                                return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                            }
                                                        } else {
                                                            if (fM2737b > 0.0f) {
                                                                obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                if (obj9 == null) {
                                                                    obj10 = null;
                                                                } else {
                                                                    obj10 = obj9;
                                                                }
                                                                c3240a4 = (C3240a) obj10;
                                                            } else {
                                                                obj7 = linkedHashMap.get(c3259t);
                                                                if (obj7 == null) {
                                                                    obj8 = null;
                                                                } else {
                                                                    obj8 = obj7;
                                                                }
                                                                c3240a4 = (C3240a) obj8;
                                                            }
                                                            if (c3240a4 != null) {
                                                                return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                obj6 = linkedHashMap.get(C3255p.f11077p);
                                                if (obj6 == null) {
                                                    obj6 = null;
                                                }
                                                c3246g2 = (C3246g) obj6;
                                                if (c3246g2 != null) {
                                                    if (f7 != null) {
                                                        fM2737b = f7.floatValue();
                                                    } else {
                                                        fM2737b = C1509f.m2737b(jM2831k);
                                                    }
                                                    if (z8) {
                                                        fM2737b = -fM2737b;
                                                    } else {
                                                        fM2737b = -fM2737b;
                                                    }
                                                    if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                        c3259t = AbstractC3247h.f11026v;
                                                        if (linkedHashMap.containsKey(c3259t)) {
                                                            if (fM2737b > 0.0f) {
                                                                obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                if (obj9 == null) {
                                                                    obj10 = null;
                                                                } else {
                                                                    obj10 = obj9;
                                                                }
                                                                c3240a4 = (C3240a) obj10;
                                                            } else {
                                                                obj7 = linkedHashMap.get(c3259t);
                                                                if (obj7 == null) {
                                                                    obj8 = null;
                                                                } else {
                                                                    obj8 = obj7;
                                                                }
                                                                c3240a4 = (C3240a) obj8;
                                                            }
                                                            if (c3240a4 != null) {
                                                                return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                            }
                                                        } else {
                                                            if (fM2737b > 0.0f) {
                                                                obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                if (obj9 == null) {
                                                                    obj10 = null;
                                                                } else {
                                                                    obj10 = obj9;
                                                                }
                                                                c3240a4 = (C3240a) obj10;
                                                            } else {
                                                                obj7 = linkedHashMap.get(c3259t);
                                                                if (obj7 == null) {
                                                                    obj8 = null;
                                                                } else {
                                                                    obj8 = obj7;
                                                                }
                                                                c3240a4 = (C3240a) obj8;
                                                            }
                                                            if (c3240a4 != null) {
                                                                return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    C1507d c1507dM5099d3 = AbstractC2639e.m5099d((C2793q) c3252m.f11038c.f9309C.f3043c);
                                    jM2831k = AbstractC1541a.m2831k(c1507dM5099d3.m2731c(), c1507dM5099d3.m2730b());
                                    ArrayList arrayList3 = new ArrayList();
                                    obj3 = linkedHashMap.get(AbstractC3247h.f11030z);
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    c3240a2 = (C3240a) obj3;
                                    if (c3240a2 == null) {
                                        f7 = null;
                                    } else {
                                        f7 = null;
                                    }
                                    obj4 = linkedHashMap.get(AbstractC3247h.f11008d);
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    c3240a3 = (C3240a) obj4;
                                    if (c3240a3 != null) {
                                        InterfaceC2236c interfaceC2236c3 = c3240a3.f10995b;
                                        obj5 = linkedHashMap.get(C3255p.f11076o);
                                        if (obj5 == null) {
                                            obj5 = null;
                                        }
                                        c3246g = (C3246g) obj5;
                                        if (c3246g == null) {
                                            obj6 = linkedHashMap.get(C3255p.f11077p);
                                            if (obj6 == null) {
                                                obj6 = null;
                                            }
                                            c3246g2 = (C3246g) obj6;
                                            if (c3246g2 != null) {
                                                if (f7 != null) {
                                                    fM2737b = f7.floatValue();
                                                } else {
                                                    fM2737b = C1509f.m2737b(jM2831k);
                                                }
                                                if (z8) {
                                                    fM2737b = -fM2737b;
                                                } else {
                                                    fM2737b = -fM2737b;
                                                }
                                                if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                    c3259t = AbstractC3247h.f11026v;
                                                    if (linkedHashMap.containsKey(c3259t)) {
                                                        if (fM2737b > 0.0f) {
                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                            if (obj9 == null) {
                                                                obj10 = null;
                                                            } else {
                                                                obj10 = obj9;
                                                            }
                                                            c3240a4 = (C3240a) obj10;
                                                        } else {
                                                            obj7 = linkedHashMap.get(c3259t);
                                                            if (obj7 == null) {
                                                                obj8 = null;
                                                            } else {
                                                                obj8 = obj7;
                                                            }
                                                            c3240a4 = (C3240a) obj8;
                                                        }
                                                        if (c3240a4 != null) {
                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                        }
                                                    } else {
                                                        if (fM2737b > 0.0f) {
                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                            if (obj9 == null) {
                                                                obj10 = null;
                                                            } else {
                                                                obj10 = obj9;
                                                            }
                                                            c3240a4 = (C3240a) obj10;
                                                        } else {
                                                            obj7 = linkedHashMap.get(c3259t);
                                                            if (obj7 == null) {
                                                                obj8 = null;
                                                            } else {
                                                                obj8 = obj7;
                                                            }
                                                            c3240a4 = (C3240a) obj8;
                                                        }
                                                        if (c3240a4 != null) {
                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            obj6 = linkedHashMap.get(C3255p.f11077p);
                                            if (obj6 == null) {
                                                obj6 = null;
                                            }
                                            c3246g2 = (C3246g) obj6;
                                            if (c3246g2 != null) {
                                                if (f7 != null) {
                                                    fM2737b = f7.floatValue();
                                                } else {
                                                    fM2737b = C1509f.m2737b(jM2831k);
                                                }
                                                if (z8) {
                                                    fM2737b = -fM2737b;
                                                } else {
                                                    fM2737b = -fM2737b;
                                                }
                                                if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                    c3259t = AbstractC3247h.f11026v;
                                                    if (linkedHashMap.containsKey(c3259t)) {
                                                        if (fM2737b > 0.0f) {
                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                            if (obj9 == null) {
                                                                obj10 = null;
                                                            } else {
                                                                obj10 = obj9;
                                                            }
                                                            c3240a4 = (C3240a) obj10;
                                                        } else {
                                                            obj7 = linkedHashMap.get(c3259t);
                                                            if (obj7 == null) {
                                                                obj8 = null;
                                                            } else {
                                                                obj8 = obj7;
                                                            }
                                                            c3240a4 = (C3240a) obj8;
                                                        }
                                                        if (c3240a4 != null) {
                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                        }
                                                    } else {
                                                        if (fM2737b > 0.0f) {
                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                            if (obj9 == null) {
                                                                obj10 = null;
                                                            } else {
                                                                obj10 = obj9;
                                                            }
                                                            c3240a4 = (C3240a) obj10;
                                                        } else {
                                                            obj7 = linkedHashMap.get(c3259t);
                                                            if (obj7 == null) {
                                                                obj8 = null;
                                                            } else {
                                                                obj8 = obj7;
                                                            }
                                                            c3240a4 = (C3240a) obj8;
                                                        }
                                                        if (c3240a4 != null) {
                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case 32768:
                                Object obj17 = linkedHashMap.get(AbstractC3247h.f11020p);
                                C3240a c3240a11 = (C3240a) (obj17 == null ? null : obj17);
                                if (c3240a11 != null && (interfaceC3202a7 = (InterfaceC3202a) c3240a11.f10995b) != null) {
                                    return ((Boolean) interfaceC3202a7.mo135a()).booleanValue();
                                }
                                break;
                            case 65536:
                                Object obj18 = linkedHashMap.get(AbstractC3247h.f11019o);
                                C3240a c3240a12 = (C3240a) (obj18 == null ? null : obj18);
                                if (c3240a12 != null && (interfaceC3202a8 = (InterfaceC3202a) c3240a12.f10995b) != null) {
                                    return ((Boolean) interfaceC3202a8.mo135a()).booleanValue();
                                }
                                break;
                            case 262144:
                                Object obj19 = linkedHashMap.get(AbstractC3247h.f11021q);
                                C3240a c3240a13 = (C3240a) (obj19 == null ? null : obj19);
                                if (c3240a13 != null && (interfaceC3202a9 = (InterfaceC3202a) c3240a13.f10995b) != null) {
                                    return ((Boolean) interfaceC3202a9.mo135a()).booleanValue();
                                }
                                break;
                            case 524288:
                                Object obj20 = linkedHashMap.get(AbstractC3247h.f11022r);
                                C3240a c3240a14 = (C3240a) (obj20 == null ? null : obj20);
                                if (c3240a14 != null && (interfaceC3202a10 = (InterfaceC3202a) c3240a14.f10995b) != null) {
                                    return ((Boolean) interfaceC3202a10.mo135a()).booleanValue();
                                }
                                break;
                            case 1048576:
                                Object obj21 = linkedHashMap.get(AbstractC3247h.f11023s);
                                C3240a c3240a15 = (C3240a) (obj21 == null ? null : obj21);
                                if (c3240a15 != null && (interfaceC3202a11 = (InterfaceC3202a) c3240a15.f10995b) != null) {
                                    return ((Boolean) interfaceC3202a11.mo135a()).booleanValue();
                                }
                                break;
                            case 2097152:
                                String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                Object obj22 = linkedHashMap.get(AbstractC3247h.f11013i);
                                if (obj22 == null) {
                                    obj22 = null;
                                }
                                C3240a c3240a16 = (C3240a) obj22;
                                if (c3240a16 != null && (interfaceC3204c3 = (InterfaceC3204c) c3240a16.f10995b) != null) {
                                    if (string == null) {
                                        string = "";
                                    }
                                    return ((Boolean) interfaceC3204c3.mo64h(new C3387c(string, null, null, null))).booleanValue();
                                }
                                break;
                            case R.id.accessibilityActionShowOnScreen:
                                C3252m c3252mM5846j = c3252m.m5846j();
                                if (c3252mM5846j != null) {
                                    Object obj23 = c3252mM5846j.f11039d.f11031i.get(AbstractC3247h.f11008d);
                                    if (obj23 == null) {
                                        obj23 = null;
                                    }
                                    c3240a6 = (C3240a) obj23;
                                    while (c3252mM5846j != null && c3240a6 == null) {
                                        c3252mM5846j = c3252mM5846j.m5846j();
                                        if (c3252mM5846j != null) {
                                            Object obj24 = c3252mM5846j.f11039d.f11031i.get(AbstractC3247h.f11008d);
                                            if (obj24 == null) {
                                                obj24 = null;
                                            }
                                            c3240a6 = (C3240a) obj24;
                                        } else {
                                            c3240a6 = null;
                                        }
                                    }
                                    if (c3252mM5846j != null) {
                                        LinkedHashMap linkedHashMap2 = c3252mM5846j.f11039d.f11031i;
                                        C2736A c2736a = c3252mM5846j.f11038c;
                                        C1507d c1507dM5099d4 = AbstractC2639e.m5099d((C2793q) c2736a.f9309C.f3043c);
                                        InterfaceC2644j interfaceC2644jMo5107h = ((C2793q) c2736a.f9309C.f3043c).mo5107h();
                                        C1507d c1507dM2733e = c1507dM5099d4.m2733e(interfaceC2644jMo5107h != null ? ((AbstractC2760Z) interfaceC2644jMo5107h).m5378P0(0L) : 0L);
                                        AbstractC2760Z abstractC2760ZM5840c = c3252m.m5840c();
                                        if (abstractC2760ZM5840c == null) {
                                            jM5378P0 = 0;
                                        } else {
                                            if (!abstractC2760ZM5840c.mo5369G0().f4914u) {
                                                abstractC2760ZM5840c = null;
                                            }
                                            if (abstractC2760ZM5840c != null) {
                                                jM5378P0 = abstractC2760ZM5840c.m5378P0(0L);
                                            } else {
                                                jM5378P0 = 0;
                                            }
                                        }
                                        AbstractC2760Z abstractC2760ZM5840c2 = c3252m.m5840c();
                                        C1507d c1507dM6046h = AbstractC3457a.m6046h(jM5378P0, AbstractC3457a.m6027V(abstractC2760ZM5840c2 != null ? abstractC2760ZM5840c2.f8987k : 0L));
                                        Object obj25 = linkedHashMap2.get(C3255p.f11076o);
                                        if (obj25 == null) {
                                            obj25 = null;
                                        }
                                        Object obj26 = linkedHashMap2.get(C3255p.f11077p);
                                        float f8 = c1507dM6046h.f5256a - c1507dM2733e.f5256a;
                                        float f9 = c1507dM6046h.f5258c - c1507dM2733e.f5258c;
                                        if (Math.signum(f8) != Math.signum(f9)) {
                                            f8 = 0.0f;
                                        } else if (Math.abs(f8) >= Math.abs(f9)) {
                                            f8 = f9;
                                        }
                                        if (AbstractC2905H.m5564f(c3252m)) {
                                            f8 = -f8;
                                        }
                                        float f10 = c1507dM6046h.f5257b - c1507dM2733e.f5257b;
                                        float f11 = c1507dM6046h.f5259d - c1507dM2733e.f5259d;
                                        if (Math.signum(f10) != Math.signum(f11)) {
                                            f11 = 0.0f;
                                        } else if (Math.abs(f10) < Math.abs(f11)) {
                                            f11 = f10;
                                        }
                                        if (c3240a6 != null && (interfaceC3206e = (InterfaceC3206e) c3240a6.f10995b) != null) {
                                            return ((Boolean) interfaceC3206e.mo63f(Float.valueOf(f8), Float.valueOf(f11))).booleanValue();
                                        }
                                    }
                                } else {
                                    c3240a6 = null;
                                }
                                break;
                            case R.id.accessibilityActionSetProgress:
                                if (bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                    Object obj27 = linkedHashMap.get(AbstractC3247h.f11011g);
                                    C3240a c3240a17 = (C3240a) (obj27 == null ? null : obj27);
                                    if (c3240a17 != null && (interfaceC3204c4 = (InterfaceC3204c) c3240a17.f10995b) != null) {
                                        return ((Boolean) interfaceC3204c4.mo64h(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                                    }
                                }
                                break;
                            case R.id.accessibilityActionImeEnter:
                                Object obj28 = linkedHashMap.get(AbstractC3247h.f11017m);
                                C3240a c3240a18 = (C3240a) (obj28 == null ? null : obj28);
                                if (c3240a18 != null && (interfaceC3202a12 = (InterfaceC3202a) c3240a18.f10995b) != null) {
                                    return ((Boolean) interfaceC3202a12.mo135a()).booleanValue();
                                }
                                break;
                            default:
                                switch (i5) {
                                    case R.id.accessibilityActionScrollUp:
                                    case R.id.accessibilityActionScrollLeft:
                                    case R.id.accessibilityActionScrollDown:
                                    case R.id.accessibilityActionScrollRight:
                                        if (i5 == 4096) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (i5 == 8192) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (i5 == 16908345) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (i5 == 16908347) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (i5 == 16908344) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (i5 == 16908346) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z6) {
                                            z10 = true;
                                        } else {
                                            z10 = true;
                                        }
                                        if (!z8) {
                                            z11 = false;
                                        }
                                        if (z4) {
                                            obj = linkedHashMap.get(C3255p.f11064c);
                                            if (obj == null) {
                                                obj = null;
                                            }
                                            c3244e = (C3244e) obj;
                                            obj2 = linkedHashMap.get(AbstractC3247h.f11011g);
                                            if (obj2 == null) {
                                                obj2 = null;
                                            }
                                            c3240a = (C3240a) obj2;
                                            if (c3244e != null) {
                                                c0041a = c3244e.f11002b;
                                                if (c3240a != null) {
                                                    f = c0041a.f106b;
                                                    f4 = c0041a.f105a;
                                                    if (f < f4) {
                                                        f5 = f4;
                                                    } else {
                                                        f5 = f;
                                                    }
                                                    if (f4 <= f) {
                                                        f = f4;
                                                    }
                                                    f6 = (f5 - f) / 20;
                                                    if (z5) {
                                                        f6 = -f6;
                                                    }
                                                    interfaceC3204c = (InterfaceC3204c) c3240a.f10995b;
                                                    if (interfaceC3204c != null) {
                                                        return ((Boolean) interfaceC3204c.mo64h(Float.valueOf(c3244e.f11001a + f6))).booleanValue();
                                                    }
                                                } else {
                                                    C1507d c1507dM5099d5 = AbstractC2639e.m5099d((C2793q) c3252m.f11038c.f9309C.f3043c);
                                                    jM2831k = AbstractC1541a.m2831k(c1507dM5099d5.m2731c(), c1507dM5099d5.m2730b());
                                                    ArrayList arrayList4 = new ArrayList();
                                                    obj3 = linkedHashMap.get(AbstractC3247h.f11030z);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    c3240a2 = (C3240a) obj3;
                                                    if (c3240a2 == null) {
                                                        f7 = null;
                                                    } else {
                                                        f7 = null;
                                                    }
                                                    obj4 = linkedHashMap.get(AbstractC3247h.f11008d);
                                                    if (obj4 == null) {
                                                        obj4 = null;
                                                    }
                                                    c3240a3 = (C3240a) obj4;
                                                    if (c3240a3 != null) {
                                                        InterfaceC2236c interfaceC2236c4 = c3240a3.f10995b;
                                                        obj5 = linkedHashMap.get(C3255p.f11076o);
                                                        if (obj5 == null) {
                                                            obj5 = null;
                                                        }
                                                        c3246g = (C3246g) obj5;
                                                        if (c3246g == null) {
                                                            obj6 = linkedHashMap.get(C3255p.f11077p);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            c3246g2 = (C3246g) obj6;
                                                            if (c3246g2 != null) {
                                                                if (f7 != null) {
                                                                    fM2737b = f7.floatValue();
                                                                } else {
                                                                    fM2737b = C1509f.m2737b(jM2831k);
                                                                }
                                                                if (z8) {
                                                                    fM2737b = -fM2737b;
                                                                } else {
                                                                    fM2737b = -fM2737b;
                                                                }
                                                                if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                    c3259t = AbstractC3247h.f11026v;
                                                                    if (linkedHashMap.containsKey(c3259t)) {
                                                                        if (fM2737b > 0.0f) {
                                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                            if (obj9 == null) {
                                                                                obj10 = null;
                                                                            } else {
                                                                                obj10 = obj9;
                                                                            }
                                                                            c3240a4 = (C3240a) obj10;
                                                                        } else {
                                                                            obj7 = linkedHashMap.get(c3259t);
                                                                            if (obj7 == null) {
                                                                                obj8 = null;
                                                                            } else {
                                                                                obj8 = obj7;
                                                                            }
                                                                            c3240a4 = (C3240a) obj8;
                                                                        }
                                                                        if (c3240a4 != null) {
                                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                        }
                                                                    } else {
                                                                        if (fM2737b > 0.0f) {
                                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                            if (obj9 == null) {
                                                                                obj10 = null;
                                                                            } else {
                                                                                obj10 = obj9;
                                                                            }
                                                                            c3240a4 = (C3240a) obj10;
                                                                        } else {
                                                                            obj7 = linkedHashMap.get(c3259t);
                                                                            if (obj7 == null) {
                                                                                obj8 = null;
                                                                            } else {
                                                                                obj8 = obj7;
                                                                            }
                                                                            c3240a4 = (C3240a) obj8;
                                                                        }
                                                                        if (c3240a4 != null) {
                                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            obj6 = linkedHashMap.get(C3255p.f11077p);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            c3246g2 = (C3246g) obj6;
                                                            if (c3246g2 != null) {
                                                                if (f7 != null) {
                                                                    fM2737b = f7.floatValue();
                                                                } else {
                                                                    fM2737b = C1509f.m2737b(jM2831k);
                                                                }
                                                                if (z8) {
                                                                    fM2737b = -fM2737b;
                                                                } else {
                                                                    fM2737b = -fM2737b;
                                                                }
                                                                if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                    c3259t = AbstractC3247h.f11026v;
                                                                    if (linkedHashMap.containsKey(c3259t)) {
                                                                        if (fM2737b > 0.0f) {
                                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                            if (obj9 == null) {
                                                                                obj10 = null;
                                                                            } else {
                                                                                obj10 = obj9;
                                                                            }
                                                                            c3240a4 = (C3240a) obj10;
                                                                        } else {
                                                                            obj7 = linkedHashMap.get(c3259t);
                                                                            if (obj7 == null) {
                                                                                obj8 = null;
                                                                            } else {
                                                                                obj8 = obj7;
                                                                            }
                                                                            c3240a4 = (C3240a) obj8;
                                                                        }
                                                                        if (c3240a4 != null) {
                                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                        }
                                                                    } else {
                                                                        if (fM2737b > 0.0f) {
                                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                            if (obj9 == null) {
                                                                                obj10 = null;
                                                                            } else {
                                                                                obj10 = obj9;
                                                                            }
                                                                            c3240a4 = (C3240a) obj10;
                                                                        } else {
                                                                            obj7 = linkedHashMap.get(c3259t);
                                                                            if (obj7 == null) {
                                                                                obj8 = null;
                                                                            } else {
                                                                                obj8 = obj7;
                                                                            }
                                                                            c3240a4 = (C3240a) obj8;
                                                                        }
                                                                        if (c3240a4 != null) {
                                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                C1507d c1507dM5099d6 = AbstractC2639e.m5099d((C2793q) c3252m.f11038c.f9309C.f3043c);
                                                jM2831k = AbstractC1541a.m2831k(c1507dM5099d6.m2731c(), c1507dM5099d6.m2730b());
                                                ArrayList arrayList5 = new ArrayList();
                                                obj3 = linkedHashMap.get(AbstractC3247h.f11030z);
                                                if (obj3 == null) {
                                                    obj3 = null;
                                                }
                                                c3240a2 = (C3240a) obj3;
                                                if (c3240a2 == null) {
                                                    f7 = null;
                                                } else {
                                                    f7 = null;
                                                }
                                                obj4 = linkedHashMap.get(AbstractC3247h.f11008d);
                                                if (obj4 == null) {
                                                    obj4 = null;
                                                }
                                                c3240a3 = (C3240a) obj4;
                                                if (c3240a3 != null) {
                                                    InterfaceC2236c interfaceC2236c5 = c3240a3.f10995b;
                                                    obj5 = linkedHashMap.get(C3255p.f11076o);
                                                    if (obj5 == null) {
                                                        obj5 = null;
                                                    }
                                                    c3246g = (C3246g) obj5;
                                                    if (c3246g == null) {
                                                        obj6 = linkedHashMap.get(C3255p.f11077p);
                                                        if (obj6 == null) {
                                                            obj6 = null;
                                                        }
                                                        c3246g2 = (C3246g) obj6;
                                                        if (c3246g2 != null) {
                                                            if (f7 != null) {
                                                                fM2737b = f7.floatValue();
                                                            } else {
                                                                fM2737b = C1509f.m2737b(jM2831k);
                                                            }
                                                            if (z8) {
                                                                fM2737b = -fM2737b;
                                                            } else {
                                                                fM2737b = -fM2737b;
                                                            }
                                                            if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                c3259t = AbstractC3247h.f11026v;
                                                                if (linkedHashMap.containsKey(c3259t)) {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                } else {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        obj6 = linkedHashMap.get(C3255p.f11077p);
                                                        if (obj6 == null) {
                                                            obj6 = null;
                                                        }
                                                        c3246g2 = (C3246g) obj6;
                                                        if (c3246g2 != null) {
                                                            if (f7 != null) {
                                                                fM2737b = f7.floatValue();
                                                            } else {
                                                                fM2737b = C1509f.m2737b(jM2831k);
                                                            }
                                                            if (z8) {
                                                                fM2737b = -fM2737b;
                                                            } else {
                                                                fM2737b = -fM2737b;
                                                            }
                                                            if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                c3259t = AbstractC3247h.f11026v;
                                                                if (linkedHashMap.containsKey(c3259t)) {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                } else {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            obj = linkedHashMap.get(C3255p.f11064c);
                                            if (obj == null) {
                                                obj = null;
                                            }
                                            c3244e = (C3244e) obj;
                                            obj2 = linkedHashMap.get(AbstractC3247h.f11011g);
                                            if (obj2 == null) {
                                                obj2 = null;
                                            }
                                            c3240a = (C3240a) obj2;
                                            if (c3244e != null) {
                                                c0041a = c3244e.f11002b;
                                                if (c3240a != null) {
                                                    f = c0041a.f106b;
                                                    f4 = c0041a.f105a;
                                                    if (f < f4) {
                                                        f5 = f4;
                                                    } else {
                                                        f5 = f;
                                                    }
                                                    if (f4 <= f) {
                                                        f = f4;
                                                    }
                                                    f6 = (f5 - f) / 20;
                                                    if (z5) {
                                                        f6 = -f6;
                                                    }
                                                    interfaceC3204c = (InterfaceC3204c) c3240a.f10995b;
                                                    if (interfaceC3204c != null) {
                                                        return ((Boolean) interfaceC3204c.mo64h(Float.valueOf(c3244e.f11001a + f6))).booleanValue();
                                                    }
                                                } else {
                                                    C1507d c1507dM5099d7 = AbstractC2639e.m5099d((C2793q) c3252m.f11038c.f9309C.f3043c);
                                                    jM2831k = AbstractC1541a.m2831k(c1507dM5099d7.m2731c(), c1507dM5099d7.m2730b());
                                                    ArrayList arrayList6 = new ArrayList();
                                                    obj3 = linkedHashMap.get(AbstractC3247h.f11030z);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    c3240a2 = (C3240a) obj3;
                                                    if (c3240a2 == null) {
                                                        f7 = null;
                                                    } else {
                                                        f7 = null;
                                                    }
                                                    obj4 = linkedHashMap.get(AbstractC3247h.f11008d);
                                                    if (obj4 == null) {
                                                        obj4 = null;
                                                    }
                                                    c3240a3 = (C3240a) obj4;
                                                    if (c3240a3 != null) {
                                                        InterfaceC2236c interfaceC2236c6 = c3240a3.f10995b;
                                                        obj5 = linkedHashMap.get(C3255p.f11076o);
                                                        if (obj5 == null) {
                                                            obj5 = null;
                                                        }
                                                        c3246g = (C3246g) obj5;
                                                        if (c3246g == null) {
                                                            obj6 = linkedHashMap.get(C3255p.f11077p);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            c3246g2 = (C3246g) obj6;
                                                            if (c3246g2 != null) {
                                                                if (f7 != null) {
                                                                    fM2737b = f7.floatValue();
                                                                } else {
                                                                    fM2737b = C1509f.m2737b(jM2831k);
                                                                }
                                                                if (z8) {
                                                                    fM2737b = -fM2737b;
                                                                } else {
                                                                    fM2737b = -fM2737b;
                                                                }
                                                                if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                    c3259t = AbstractC3247h.f11026v;
                                                                    if (linkedHashMap.containsKey(c3259t)) {
                                                                        if (fM2737b > 0.0f) {
                                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                            if (obj9 == null) {
                                                                                obj10 = null;
                                                                            } else {
                                                                                obj10 = obj9;
                                                                            }
                                                                            c3240a4 = (C3240a) obj10;
                                                                        } else {
                                                                            obj7 = linkedHashMap.get(c3259t);
                                                                            if (obj7 == null) {
                                                                                obj8 = null;
                                                                            } else {
                                                                                obj8 = obj7;
                                                                            }
                                                                            c3240a4 = (C3240a) obj8;
                                                                        }
                                                                        if (c3240a4 != null) {
                                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                        }
                                                                    } else {
                                                                        if (fM2737b > 0.0f) {
                                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                            if (obj9 == null) {
                                                                                obj10 = null;
                                                                            } else {
                                                                                obj10 = obj9;
                                                                            }
                                                                            c3240a4 = (C3240a) obj10;
                                                                        } else {
                                                                            obj7 = linkedHashMap.get(c3259t);
                                                                            if (obj7 == null) {
                                                                                obj8 = null;
                                                                            } else {
                                                                                obj8 = obj7;
                                                                            }
                                                                            c3240a4 = (C3240a) obj8;
                                                                        }
                                                                        if (c3240a4 != null) {
                                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            obj6 = linkedHashMap.get(C3255p.f11077p);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            c3246g2 = (C3246g) obj6;
                                                            if (c3246g2 != null) {
                                                                if (f7 != null) {
                                                                    fM2737b = f7.floatValue();
                                                                } else {
                                                                    fM2737b = C1509f.m2737b(jM2831k);
                                                                }
                                                                if (z8) {
                                                                    fM2737b = -fM2737b;
                                                                } else {
                                                                    fM2737b = -fM2737b;
                                                                }
                                                                if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                    c3259t = AbstractC3247h.f11026v;
                                                                    if (linkedHashMap.containsKey(c3259t)) {
                                                                        if (fM2737b > 0.0f) {
                                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                            if (obj9 == null) {
                                                                                obj10 = null;
                                                                            } else {
                                                                                obj10 = obj9;
                                                                            }
                                                                            c3240a4 = (C3240a) obj10;
                                                                        } else {
                                                                            obj7 = linkedHashMap.get(c3259t);
                                                                            if (obj7 == null) {
                                                                                obj8 = null;
                                                                            } else {
                                                                                obj8 = obj7;
                                                                            }
                                                                            c3240a4 = (C3240a) obj8;
                                                                        }
                                                                        if (c3240a4 != null) {
                                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                        }
                                                                    } else {
                                                                        if (fM2737b > 0.0f) {
                                                                            obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                            if (obj9 == null) {
                                                                                obj10 = null;
                                                                            } else {
                                                                                obj10 = obj9;
                                                                            }
                                                                            c3240a4 = (C3240a) obj10;
                                                                        } else {
                                                                            obj7 = linkedHashMap.get(c3259t);
                                                                            if (obj7 == null) {
                                                                                obj8 = null;
                                                                            } else {
                                                                                obj8 = obj7;
                                                                            }
                                                                            c3240a4 = (C3240a) obj8;
                                                                        }
                                                                        if (c3240a4 != null) {
                                                                            return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                C1507d c1507dM5099d8 = AbstractC2639e.m5099d((C2793q) c3252m.f11038c.f9309C.f3043c);
                                                jM2831k = AbstractC1541a.m2831k(c1507dM5099d8.m2731c(), c1507dM5099d8.m2730b());
                                                ArrayList arrayList7 = new ArrayList();
                                                obj3 = linkedHashMap.get(AbstractC3247h.f11030z);
                                                if (obj3 == null) {
                                                    obj3 = null;
                                                }
                                                c3240a2 = (C3240a) obj3;
                                                if (c3240a2 == null) {
                                                    f7 = null;
                                                } else {
                                                    f7 = null;
                                                }
                                                obj4 = linkedHashMap.get(AbstractC3247h.f11008d);
                                                if (obj4 == null) {
                                                    obj4 = null;
                                                }
                                                c3240a3 = (C3240a) obj4;
                                                if (c3240a3 != null) {
                                                    InterfaceC2236c interfaceC2236c7 = c3240a3.f10995b;
                                                    obj5 = linkedHashMap.get(C3255p.f11076o);
                                                    if (obj5 == null) {
                                                        obj5 = null;
                                                    }
                                                    c3246g = (C3246g) obj5;
                                                    if (c3246g == null) {
                                                        obj6 = linkedHashMap.get(C3255p.f11077p);
                                                        if (obj6 == null) {
                                                            obj6 = null;
                                                        }
                                                        c3246g2 = (C3246g) obj6;
                                                        if (c3246g2 != null) {
                                                            if (f7 != null) {
                                                                fM2737b = f7.floatValue();
                                                            } else {
                                                                fM2737b = C1509f.m2737b(jM2831k);
                                                            }
                                                            if (z8) {
                                                                fM2737b = -fM2737b;
                                                            } else {
                                                                fM2737b = -fM2737b;
                                                            }
                                                            if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                c3259t = AbstractC3247h.f11026v;
                                                                if (linkedHashMap.containsKey(c3259t)) {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                } else {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        obj6 = linkedHashMap.get(C3255p.f11077p);
                                                        if (obj6 == null) {
                                                            obj6 = null;
                                                        }
                                                        c3246g2 = (C3246g) obj6;
                                                        if (c3246g2 != null) {
                                                            if (f7 != null) {
                                                                fM2737b = f7.floatValue();
                                                            } else {
                                                                fM2737b = C1509f.m2737b(jM2831k);
                                                            }
                                                            if (z8) {
                                                                fM2737b = -fM2737b;
                                                            } else {
                                                                fM2737b = -fM2737b;
                                                            }
                                                            if (C2893B.m5522v(c3246g2, fM2737b)) {
                                                                c3259t = AbstractC3247h.f11026v;
                                                                if (linkedHashMap.containsKey(c3259t)) {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                } else {
                                                                    if (fM2737b > 0.0f) {
                                                                        obj9 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                                        if (obj9 == null) {
                                                                            obj10 = null;
                                                                        } else {
                                                                            obj10 = obj9;
                                                                        }
                                                                        c3240a4 = (C3240a) obj10;
                                                                    } else {
                                                                        obj7 = linkedHashMap.get(c3259t);
                                                                        if (obj7 == null) {
                                                                            obj8 = null;
                                                                        } else {
                                                                            obj8 = obj7;
                                                                        }
                                                                        c3240a4 = (C3240a) obj8;
                                                                    }
                                                                    if (c3240a4 != null) {
                                                                        return ((Boolean) interfaceC3202a5.mo135a()).booleanValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        switch (i5) {
                                            case R.id.accessibilityActionPageUp:
                                                Object obj29 = linkedHashMap.get(AbstractC3247h.f11026v);
                                                C3240a c3240a19 = (C3240a) (obj29 == null ? null : obj29);
                                                if (c3240a19 != null && (interfaceC3202a13 = (InterfaceC3202a) c3240a19.f10995b) != null) {
                                                    return ((Boolean) interfaceC3202a13.mo135a()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageDown:
                                                Object obj30 = linkedHashMap.get(AbstractC3247h.f11028x);
                                                C3240a c3240a20 = (C3240a) (obj30 == null ? null : obj30);
                                                if (c3240a20 != null && (interfaceC3202a14 = (InterfaceC3202a) c3240a20.f10995b) != null) {
                                                    return ((Boolean) interfaceC3202a14.mo135a()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageLeft:
                                                Object obj31 = linkedHashMap.get(AbstractC3247h.f11027w);
                                                C3240a c3240a21 = (C3240a) (obj31 == null ? null : obj31);
                                                if (c3240a21 != null && (interfaceC3202a15 = (InterfaceC3202a) c3240a21.f10995b) != null) {
                                                    return ((Boolean) interfaceC3202a15.mo135a()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageRight:
                                                Object obj32 = linkedHashMap.get(AbstractC3247h.f11029y);
                                                C3240a c3240a22 = (C3240a) (obj32 == null ? null : obj32);
                                                if (c3240a22 != null && (interfaceC3202a16 = (InterfaceC3202a) c3240a22.f10995b) != null) {
                                                    return ((Boolean) interfaceC3202a16.mo135a()).booleanValue();
                                                }
                                                break;
                                            default:
                                                C2591J c2591j = (C2591J) c2893b.f9911s.m5012c(i4);
                                                if (c2591j != null && ((CharSequence) c2591j.m5012c(i5)) != null) {
                                                    Object obj33 = linkedHashMap.get(AbstractC3247h.f11025u);
                                                    List list = (List) (obj33 == null ? null : obj33);
                                                    if (list != null && list.size() > 0) {
                                                        list.get(0).getClass();
                                                        throw new ClassCastException();
                                                    }
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        Object obj34 = linkedHashMap.get(C3255p.f11072k);
                        if (AbstractC3284h.m5894a(obj34 == null ? null : obj34, Boolean.TRUE)) {
                            ((C1660a) c2974r.getFocusOwner()).m3294a(8, false, true);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
