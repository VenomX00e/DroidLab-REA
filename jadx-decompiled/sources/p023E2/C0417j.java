package p023E2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.view.accessibility.AccessibilityNodeInfo;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.AbstractC2297l;
import io.flutter.view.C2295j;
import java.io.File;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import p008B2.C0039g;
import p009B3.C0043c;
import p024E3.AbstractC0437g;
import p029F3.C0602m;
import p052K2.C0979e;
import p065N3.C1112c;
import p065N3.InterfaceC1110a;
import p074P2.C1240i;
import p095V1.InterfaceC1421b;
import p109Z1.C1513c;
import p109Z1.C1521k;
import p110Z2.C1522a;
import p110Z2.C1523b;
import p110Z2.InterfaceC1524c;
import p110Z2.InterfaceC1525d;
import p110Z2.InterfaceC1528g;
import p110Z2.InterfaceC1534m;
import p114a2.InterfaceC1636d;
import p120b2.InterfaceC1844c;
import p146h2.C2148g;
import p147h3.InterfaceC2156a;
import p150i1.C2173L;
import p150i1.C2186Z;
import p150i1.C2191c;
import p150i1.C2196e0;
import p150i1.C2203i;
import p150i1.C2208l;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p158k0.C2396o;
import p173n1.C2571p;
import p173n1.C2572q;
import p175n3.EnumC2577a;
import p178o1.C2661a;
import p178o1.C2662b;
import p179o3.AbstractC2666c;
import p185q.AbstractC2699K;
import p185q.AbstractC2711b;
import p185q.C2698J;
import p190r.AbstractC2864i;
import p190r.AbstractC2882r;
import p190r.InterfaceC2823A;
import p190r.InterfaceC2877o0;
import p190r.InterfaceC2883s;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0417j implements InterfaceC1421b, InterfaceC2877o0 {

    /* JADX INFO: renamed from: i */
    public Object f2043i;

    /* JADX INFO: renamed from: j */
    public Object f2044j;

    /* JADX INFO: renamed from: k */
    public Object f2045k;

    /* JADX INFO: renamed from: l */
    public Object f2046l;

    public /* synthetic */ C0417j(Object obj) {
        this.f2043i = obj;
    }

    /* JADX INFO: renamed from: f */
    public static C0416i m970f(AccessibilityNodeInfo accessibilityNodeInfo, List list, List list2, boolean z4) {
        String lowerCase;
        String lowerCase2;
        int i4;
        String string;
        if (accessibilityNodeInfo == null) {
            return null;
        }
        Rect rect = new Rect();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        C0416i c0416i = null;
        int i5 = 0;
        while (!arrayDeque.isEmpty() && i5 < 700) {
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2 != null) {
                i5++;
                int childCount = accessibilityNodeInfo2.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i6);
                    if (child != null) {
                        arrayDeque.add(child);
                    }
                }
                if (accessibilityNodeInfo2.isVisibleToUser()) {
                    if (!accessibilityNodeInfo2.isClickable()) {
                        List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo2.getActionList();
                        AbstractC3284h.m5897d(actionList, "getActionList(...)");
                        if (!actionList.isEmpty()) {
                            Iterator<T> it = actionList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((AccessibilityNodeInfo.AccessibilityAction) it.next()).getId() == 16) {
                                    }
                                }
                            }
                        }
                    }
                    accessibilityNodeInfo2.getBoundsInScreen(rect);
                    if (!rect.isEmpty()) {
                        String viewIdResourceName = accessibilityNodeInfo2.getViewIdResourceName();
                        if (viewIdResourceName != null) {
                            lowerCase = AbstractC0437g.m1005B0(viewIdResourceName, '/', viewIdResourceName).toLowerCase(Locale.ROOT);
                            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                        } else {
                            lowerCase = null;
                        }
                        if (lowerCase == null) {
                            lowerCase = "";
                        }
                        CharSequence contentDescription = accessibilityNodeInfo2.getContentDescription();
                        if (contentDescription == null || (string = contentDescription.toString()) == null) {
                            lowerCase2 = null;
                        } else {
                            lowerCase2 = string.toLowerCase(Locale.ROOT);
                            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                        }
                        String str = lowerCase2 != null ? lowerCase2 : "";
                        if (list != null && list.isEmpty()) {
                            i4 = 0;
                            break;
                        }
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i4 = 0;
                                break;
                            }
                            if (AbstractC0437g.m1009h0(lowerCase, (String) it2.next(), false)) {
                                i4 = 100;
                                break;
                            }
                        }
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                if (AbstractC0437g.m1009h0(str, (String) it3.next(), false)) {
                                    i4 += 60;
                                    break;
                                }
                            }
                        }
                        if (i4 == 0 && z4) {
                            Rect rect2 = new Rect();
                            accessibilityNodeInfo.getBoundsInScreen(rect2);
                            float fMin = Math.min(rect.width(), rect.height());
                            int iMax = Math.max(rect.width(), rect.height());
                            if (iMax < 1) {
                                iMax = 1;
                            }
                            float f = fMin / iMax;
                            boolean z5 = ((float) Math.abs(rect.centerX() - rect2.centerX())) < ((float) rect2.width()) * 0.15f;
                            boolean z6 = ((float) rect.centerY()) > (((float) rect2.height()) * 0.66f) + ((float) rect2.top);
                            boolean z7 = ((float) rect.width()) > ((float) rect2.width()) * 0.12f;
                            if (f > 0.7f && z5 && z6 && z7) {
                                i4 = 20;
                            }
                        }
                        if (i4 > (c0416i != null ? c0416i.f2042c : 0)) {
                            c0416i = new C0416i(accessibilityNodeInfo2, new Rect(rect), i4);
                        }
                    }
                }
            }
        }
        return c0416i;
    }

    /* JADX INFO: renamed from: b */
    public SpannableString m971b() {
        if (((String) this.f2044j) == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString((String) this.f2044j);
        List<AbstractC2297l> list = (List) this.f2043i;
        if (list != null) {
            for (AbstractC2297l abstractC2297l : list) {
                int iM5506d = AbstractC2864i.m5506d(abstractC2297l.f7969c);
                if (iM5506d == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), abstractC2297l.f7967a, abstractC2297l.f7968b, 0);
                } else if (iM5506d == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((C2295j) abstractC2297l).f7966d)), abstractC2297l.f7967a, abstractC2297l.f7968b, 0);
                }
            }
        }
        String str = (String) this.f2046l;
        if (str != null && !str.isEmpty()) {
            spannableString.setSpan(new URLSpan((String) this.f2046l), 0, ((String) this.f2044j).length(), 0);
        }
        String str2 = (String) this.f2045k;
        if (str2 != null && !str2.isEmpty()) {
            spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag((String) this.f2045k)), 0, ((String) this.f2044j).length(), 0);
        }
        return spannableString;
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: c */
    public AbstractC2882r mo972c(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        if (((AbstractC2882r) this.f2044j) == null) {
            this.f2044j = abstractC2882r.mo5513c();
        }
        AbstractC2882r abstractC2882r4 = (AbstractC2882r) this.f2044j;
        if (abstractC2882r4 == null) {
            AbstractC3284h.m5903j("valueVector");
            throw null;
        }
        int iMo5512b = abstractC2882r4.mo5512b();
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            AbstractC2882r abstractC2882r5 = (AbstractC2882r) this.f2044j;
            if (abstractC2882r5 == null) {
                AbstractC3284h.m5903j("valueVector");
                throw null;
            }
            abstractC2882r5.mo5515e(((InterfaceC2883s) this.f2043i).get(i4).mo5453c(abstractC2882r.mo5511a(i4), abstractC2882r2.mo5511a(i4), abstractC2882r3.mo5511a(i4), j4), i4);
        }
        AbstractC2882r abstractC2882r6 = (AbstractC2882r) this.f2044j;
        if (abstractC2882r6 != null) {
            return abstractC2882r6;
        }
        AbstractC3284h.m5903j("valueVector");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: d */
    public Object m973d(AbstractC2666c abstractC2666c) {
        C2203i c2203i;
        C0417j c0417j;
        C2191c c2191c;
        C2173L c2173l = (C2173L) this.f2046l;
        if (abstractC2666c instanceof C2203i) {
            c2203i = (C2203i) abstractC2666c;
            int i4 = c2203i.f7594o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2203i.f7594o = i4 - Integer.MIN_VALUE;
            } else {
                c2203i = new C2203i(this, abstractC2666c);
            }
        } else {
            c2203i = new C2203i(this, abstractC2666c);
        }
        Object objM4381e = c2203i.f7592m;
        int i5 = c2203i.f7594o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objM4381e);
            List list = (List) this.f2043i;
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (list == null || list.isEmpty()) {
                c2203i.f7591l = this;
                c2203i.f7594o = 1;
                objM4381e = C2173L.m4381e(c2173l, false, c2203i);
                if (objM4381e != enumC2577a) {
                    c0417j = this;
                    c2191c = (C2191c) objM4381e;
                }
            } else {
                C2196e0 c2196e0M4382f = c2173l.m4382f();
                C2208l c2208l = new C2208l(c2173l, this, null);
                c2203i.f7591l = this;
                c2203i.f7594o = 2;
                objM4381e = c2196e0M4382f.m4393b(c2208l, c2203i);
                if (objM4381e != enumC2577a) {
                    c0417j = this;
                    c2191c = (C2191c) objM4381e;
                }
            }
            return enumC2577a;
        }
        if (i5 == 1) {
            c0417j = c2203i.f7591l;
            AbstractC3457a.m6026U(objM4381e);
            c2191c = (C2191c) objM4381e;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0417j = c2203i.f7591l;
            AbstractC3457a.m6026U(objM4381e);
            c2191c = (C2191c) objM4381e;
        }
        ((C2173L) c0417j.f2046l).f7505p.m2691E(c2191c);
        return C2246m.f7694a;
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: e */
    public AbstractC2882r mo974e(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        if (((AbstractC2882r) this.f2045k) == null) {
            this.f2045k = abstractC2882r3.mo5513c();
        }
        AbstractC2882r abstractC2882r4 = (AbstractC2882r) this.f2045k;
        if (abstractC2882r4 == null) {
            AbstractC3284h.m5903j("velocityVector");
            throw null;
        }
        int iMo5512b = abstractC2882r4.mo5512b();
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            AbstractC2882r abstractC2882r5 = (AbstractC2882r) this.f2045k;
            if (abstractC2882r5 == null) {
                AbstractC3284h.m5903j("velocityVector");
                throw null;
            }
            abstractC2882r5.mo5515e(((InterfaceC2883s) this.f2043i).get(i4).mo5454d(abstractC2882r.mo5511a(i4), abstractC2882r2.mo5511a(i4), abstractC2882r3.mo5511a(i4), j4), i4);
        }
        AbstractC2882r abstractC2882r6 = (AbstractC2882r) this.f2045k;
        if (abstractC2882r6 != null) {
            return abstractC2882r6;
        }
        AbstractC3284h.m5903j("velocityVector");
        throw null;
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: g */
    public long mo975g(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        Iterator it = AbstractC3457a.m6028W(0, abstractC2882r.mo5512b()).iterator();
        long jMax = 0;
        while (((C0043c) it).f112k) {
            int iNextInt = ((C0043c) it).nextInt();
            jMax = Math.max(jMax, ((InterfaceC2883s) this.f2043i).get(iNextInt).mo5452b(abstractC2882r.mo5511a(iNextInt), abstractC2882r2.mo5511a(iNextInt), abstractC2882r3.mo5511a(iNextInt)));
        }
        return jMax;
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        return new C1521k((Executor) ((InterfaceC2156a) this.f2043i).get(), (InterfaceC1636d) ((InterfaceC2156a) this.f2044j).get(), (C1513c) ((C0039g) this.f2045k).get(), (InterfaceC1844c) ((InterfaceC2156a) this.f2046l).get());
    }

    /* JADX INFO: renamed from: h */
    public AbstractC2882r m976h(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2) {
        if (((AbstractC2882r) this.f2046l) == null) {
            this.f2046l = abstractC2882r.mo5513c();
        }
        AbstractC2882r abstractC2882r3 = (AbstractC2882r) this.f2046l;
        if (abstractC2882r3 == null) {
            AbstractC3284h.m5903j("targetVector");
            throw null;
        }
        int i4 = 0;
        for (int iMo5512b = abstractC2882r3.mo5512b(); i4 < iMo5512b; iMo5512b = iMo5512b) {
            AbstractC2882r abstractC2882r4 = (AbstractC2882r) this.f2046l;
            if (abstractC2882r4 == null) {
                AbstractC3284h.m5903j("targetVector");
                throw null;
            }
            C2396o c2396o = (C2396o) this.f2043i;
            float fMo5511a = abstractC2882r.mo5511a(i4);
            float fMo5511a2 = abstractC2882r2.mo5511a(i4);
            C0979e c0979e = (C0979e) c2396o.f8324j;
            double dM1776b = c0979e.m1776b(fMo5511a2);
            double d3 = AbstractC2699K.f9189a;
            float f = c0979e.f3758a * c0979e.f3759b;
            abstractC2882r4.mo5515e((Math.signum(fMo5511a2) * ((float) (Math.exp((d3 / (d3 - 1.0d)) * dM1776b) * ((double) f)))) + fMo5511a, i4);
            i4++;
        }
        AbstractC2882r abstractC2882r5 = (AbstractC2882r) this.f2046l;
        if (abstractC2882r5 != null) {
            return abstractC2882r5;
        }
        AbstractC3284h.m5903j("targetVector");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC2882r m977i(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2) {
        if (((AbstractC2882r) this.f2045k) == null) {
            this.f2045k = abstractC2882r.mo5513c();
        }
        AbstractC2882r abstractC2882r3 = (AbstractC2882r) this.f2045k;
        if (abstractC2882r3 == null) {
            AbstractC3284h.m5903j("velocityVector");
            throw null;
        }
        int iMo5512b = abstractC2882r3.mo5512b();
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            AbstractC2882r abstractC2882r4 = (AbstractC2882r) this.f2045k;
            if (abstractC2882r4 == null) {
                AbstractC3284h.m5903j("velocityVector");
                throw null;
            }
            C2396o c2396o = (C2396o) this.f2043i;
            abstractC2882r.getClass();
            long j5 = j4 / 1000000;
            C2698J c2698jM1775a = ((C0979e) c2396o.f8324j).m1775a(abstractC2882r2.mo5511a(i4));
            long j6 = c2698jM1775a.f9188c;
            abstractC2882r4.mo5515e((((Math.signum(c2698jM1775a.f9186a) * AbstractC2711b.m5219a(j6 > 0 ? j5 / j6 : 1.0f).f9215b) * c2698jM1775a.f9187b) / j6) * 1000.0f, i4);
        }
        AbstractC2882r abstractC2882r5 = (AbstractC2882r) this.f2045k;
        if (abstractC2882r5 != null) {
            return abstractC2882r5;
        }
        AbstractC3284h.m5903j("velocityVector");
        throw null;
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: j */
    public AbstractC2882r mo978j(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        if (((AbstractC2882r) this.f2046l) == null) {
            this.f2046l = abstractC2882r3.mo5513c();
        }
        AbstractC2882r abstractC2882r4 = (AbstractC2882r) this.f2046l;
        if (abstractC2882r4 == null) {
            AbstractC3284h.m5903j("endVelocityVector");
            throw null;
        }
        int iMo5512b = abstractC2882r4.mo5512b();
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            AbstractC2882r abstractC2882r5 = (AbstractC2882r) this.f2046l;
            if (abstractC2882r5 == null) {
                AbstractC3284h.m5903j("endVelocityVector");
                throw null;
            }
            abstractC2882r5.mo5515e(((InterfaceC2883s) this.f2043i).get(i4).mo5455e(abstractC2882r.mo5511a(i4), abstractC2882r2.mo5511a(i4), abstractC2882r3.mo5511a(i4)), i4);
        }
        AbstractC2882r abstractC2882r6 = (AbstractC2882r) this.f2046l;
        if (abstractC2882r6 != null) {
            return abstractC2882r6;
        }
        AbstractC3284h.m5903j("endVelocityVector");
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public File m979k(Context context) {
        ((C2148g) this.f2044j).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    /* JADX INFO: renamed from: l */
    public void m980l(String str, Object... objArr) {
        String str2 = String.format(Locale.US, str, objArr);
        if (((C1240i) this.f2046l) != null) {
            FlutterJNI.lambda$loadLibrary$0(str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX INFO: renamed from: m */
    public Object m981m(AbstractC2666c abstractC2666c) {
        C2186Z c2186z;
        C0417j c0417j;
        InterfaceC1110a interfaceC1110a;
        C0417j c0417j2;
        ?? r4;
        if (abstractC2666c instanceof C2186Z) {
            c2186z = (C2186Z) abstractC2666c;
            int i4 = c2186z.f7555p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2186z.f7555p = i4 - Integer.MIN_VALUE;
            } else {
                c2186z = new C2186Z(this, abstractC2666c);
            }
        } else {
            c2186z = new C2186Z(this, abstractC2666c);
        }
        Object obj = c2186z.f7553n;
        ?? r5 = c2186z.f7555p;
        C2246m c2246m = C2246m.f7694a;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (r5 == 0) {
                AbstractC3457a.m6026U(obj);
                if (((C0602m) this.f2045k).m1148P()) {
                    return c2246m;
                }
                C1112c c1112c = (C1112c) this.f2044j;
                c2186z.f7551l = this;
                c2186z.f7552m = c1112c;
                c2186z.f7555p = 1;
                if (c1112c.m1999c(c2186z) != enumC2577a) {
                    c0417j = this;
                    interfaceC1110a = c1112c;
                }
                return enumC2577a;
            }
            if (r5 == 1) {
                InterfaceC1110a interfaceC1110a2 = c2186z.f7552m;
                c0417j = c2186z.f7551l;
                AbstractC3457a.m6026U(obj);
                interfaceC1110a = interfaceC1110a2;
            } else {
                if (r5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC1110a interfaceC1110a3 = c2186z.f7552m;
                c0417j2 = c2186z.f7551l;
                AbstractC3457a.m6026U(obj);
                r5 = interfaceC1110a3;
            }
            ((C0602m) c0417j2.f2045k).m1150R(c2246m);
            r4 = r5;
            ((C1112c) r4).m2001e(null);
            return c2246m;
            r4 = interfaceC1110a;
            if (!((C0602m) c0417j.f2045k).m1148P()) {
                c2186z.f7551l = c0417j;
                c2186z.f7552m = interfaceC1110a;
                c2186z.f7555p = 2;
                if (c0417j.m973d(c2186z) != enumC2577a) {
                    c0417j2 = c0417j;
                    r5 = interfaceC1110a;
                    ((C0602m) c0417j2.f2045k).m1150R(c2246m);
                    r4 = r5;
                }
                return enumC2577a;
            }
            ((C1112c) r4).m2001e(null);
            return c2246m;
        } catch (Throwable th) {
            ((C1112c) r5).m2001e(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m982n(Object obj, InterfaceC1525d interfaceC1525d) {
        ((InterfaceC1528g) this.f2043i).mo19g((String) this.f2044j, ((InterfaceC1534m) this.f2045k).mo2774a(obj), interfaceC1525d == null ? null : new C1523b(this, 0, interfaceC1525d));
    }

    /* JADX INFO: renamed from: o */
    public void m983o(InterfaceC1524c interfaceC1524c) {
        String str = (String) this.f2044j;
        InterfaceC1528g interfaceC1528g = (InterfaceC1528g) this.f2043i;
        C2148g c2148g = (C2148g) this.f2046l;
        if (c2148g != null) {
            interfaceC1528g.mo13a(str, interfaceC1524c != null ? new C1522a(this, 0, interfaceC1524c) : null, c2148g);
        } else {
            interfaceC1528g.mo14b(str, interfaceC1524c != null ? new C1522a(this, 0, interfaceC1524c) : null);
        }
    }

    public /* synthetic */ C0417j(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2043i = obj;
        this.f2044j = obj2;
        this.f2045k = obj3;
        this.f2046l = obj4;
    }

    public C0417j(int i4) {
        switch (i4) {
            case 1:
                C2148g c2148g = new C2148g(22);
                C2148g c2148g2 = new C2148g(21);
                this.f2043i = new HashSet();
                this.f2044j = c2148g;
                this.f2045k = c2148g2;
                break;
            default:
                this.f2043i = AbstractC2350m.m4592u("shutter", "capture", "take_photo", "takephoto", "snap");
                this.f2044j = AbstractC2350m.m4592u("shutter", "capture", "take photo", "take picture", "record");
                this.f2045k = AbstractC2350m.m4592u("switch", "flip", "front_back", "facing", "toggle_camera", "camera_switch");
                this.f2046l = AbstractC2350m.m4592u("switch camera", "flip camera", "front camera", "rear camera", "selfie");
                break;
        }
    }

    public C0417j(Typeface typeface, C2662b c2662b) {
        int i4;
        int i5;
        int i6;
        int i7;
        this.f2046l = typeface;
        this.f2043i = c2662b;
        this.f2045k = new C2571p(1024);
        int iM5124a = c2662b.m5124a(6);
        if (iM5124a != 0) {
            int i8 = iM5124a + c2662b.f9063a;
            i4 = c2662b.f9064b.getInt(c2662b.f9064b.getInt(i8) + i8);
        } else {
            i4 = 0;
        }
        this.f2044j = new char[i4 * 2];
        int iM5124a2 = c2662b.m5124a(6);
        if (iM5124a2 != 0) {
            int i9 = iM5124a2 + c2662b.f9063a;
            i5 = c2662b.f9064b.getInt(c2662b.f9064b.getInt(i9) + i9);
        } else {
            i5 = 0;
        }
        for (int i10 = 0; i10 < i5; i10++) {
            C2572q c2572q = new C2572q(this, i10);
            C2661a c2661aM4972b = c2572q.m4972b();
            int iM5124a3 = c2661aM4972b.m5124a(4);
            Character.toChars(iM5124a3 != 0 ? c2661aM4972b.f9064b.getInt(iM5124a3 + c2661aM4972b.f9063a) : 0, (char[]) this.f2044j, i10 * 2);
            C2661a c2661aM4972b2 = c2572q.m4972b();
            int iM5124a4 = c2661aM4972b2.m5124a(16);
            if (iM5124a4 != 0) {
                int i11 = iM5124a4 + c2661aM4972b2.f9063a;
                i6 = c2661aM4972b2.f9064b.getInt(c2661aM4972b2.f9064b.getInt(i11) + i11);
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                C2571p c2571p = (C2571p) this.f2045k;
                C2661a c2661aM4972b3 = c2572q.m4972b();
                int iM5124a5 = c2661aM4972b3.m5124a(16);
                if (iM5124a5 != 0) {
                    int i12 = iM5124a5 + c2661aM4972b3.f9063a;
                    i7 = c2661aM4972b3.f9064b.getInt(c2661aM4972b3.f9064b.getInt(i12) + i12);
                } else {
                    i7 = 0;
                }
                c2571p.m4970a(c2572q, 0, i7 - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public C0417j(InterfaceC2823A interfaceC2823A) {
        this(new C2396o(12, interfaceC2823A));
    }
}
