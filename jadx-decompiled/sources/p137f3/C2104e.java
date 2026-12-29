package p137f3;

import android.util.Log;
import java.util.List;
import p005B.AbstractC0025a;
import p023E2.C0417j;
import p033G2.C0639h;
import p106Y2.AbstractC1489d;
import p110Z2.C1533l;
import p110Z2.InterfaceC1524c;
import p110Z2.InterfaceC1528g;
import p110Z2.InterfaceC1534m;
import p146h2.C2148g;
import p152i3.C2243j;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p224y1.C3422L;

/* JADX INFO: renamed from: f3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2104e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C2104e f7288a = new C2104e();

    /* JADX INFO: renamed from: b */
    public static final C2243j f7289b = AbstractC2686a.m5179I(new C0639h(11));

    /* JADX INFO: renamed from: a */
    public static InterfaceC1534m m4319a() {
        return (InterfaceC1534m) f7289b.getValue();
    }

    /* JADX INFO: renamed from: b */
    public static void m4320b(InterfaceC1528g interfaceC1528g, final InterfaceC2105f interfaceC2105f, String str) {
        AbstractC3284h.m5898e(interfaceC1528g, "binaryMessenger");
        String strConcat = str.length() > 0 ? ".".concat(str) : "";
        C2148g c2148gMo17e = interfaceC1528g.mo17e(new C1533l());
        C0417j c0417j = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i4 = 6;
            c0417j.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i4) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j.m983o(null);
        }
        C0417j c0417j2 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i5 = 12;
            c0417j2.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i5) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j2.m983o(null);
        }
        C0417j c0417j3 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i6 = 13;
            c0417j3.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i6) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j3.m983o(null);
        }
        C0417j c0417j4 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i7 = 14;
            c0417j4.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i7) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j4.m983o(null);
        }
        C0417j c0417j5 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setEncodedStringList", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i8 = 0;
            c0417j5.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i8) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j5.m983o(null);
        }
        C0417j c0417j6 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDeprecatedStringList", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i9 = 1;
            c0417j6.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i9) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j6.m983o(null);
        }
        C0417j c0417j7 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i10 = 2;
            c0417j7.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i10) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j7.m983o(null);
        }
        C0417j c0417j8 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i11 = 3;
            c0417j8.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i11) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j8.m983o(null);
        }
        C0417j c0417j9 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i12 = 4;
            c0417j9.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i12) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j9.m983o(null);
        }
        C0417j c0417j10 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i13 = 5;
            c0417j10.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i13) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j10.m983o(null);
        }
        C0417j c0417j11 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getPlatformEncodedStringList", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i14 = 7;
            c0417j11.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i14) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j11.m983o(null);
        }
        C0417j c0417j12 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i15 = 8;
            c0417j12.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i15) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j12.m983o(null);
        }
        C0417j c0417j13 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i16 = 9;
            c0417j13.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i16) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j13.m983o(null);
        }
        C0417j c0417j14 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f != null) {
            final int i17 = 10;
            c0417j14.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i17) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        } else {
            c0417j14.m983o(null);
        }
        C0417j c0417j15 = new C0417j(interfaceC1528g, AbstractC0025a.m58t("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys", strConcat), m4319a(), c2148gMo17e);
        if (interfaceC2105f == null) {
            c0417j15.m983o(null);
        } else {
            final int i18 = 11;
            c0417j15.m983o(new InterfaceC1524c() { // from class: f3.d
                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    List listM4531m0;
                    List listM4531m1;
                    List listM4531m2;
                    List listM4531m3;
                    List listM4531m4;
                    List listM4531m5;
                    List listM4531m6;
                    List listM4531m7;
                    List listM4531m8;
                    List listM4531m9;
                    List listM4531m10;
                    List listM4531m11;
                    List listM4531m12;
                    List listM4531m13;
                    List listM4531m14;
                    switch (i18) {
                        case 0:
                            InterfaceC2105f interfaceC2105f2 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f2.mo104b(str2, str3, (C2106g) obj4);
                                listM4531m0 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th) {
                                listM4531m0 = AbstractC2348k.m4531m0(new String[]{th.getClass().getSimpleName(), th.toString(), AbstractC1489d.m2666p("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            c3422l.mo157d(listM4531m0);
                            break;
                        case 1:
                            InterfaceC2105f interfaceC2105f3 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f3.mo118r(str4, list3, (C2106g) obj7);
                                listM4531m1 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th2) {
                                listM4531m1 = AbstractC2348k.m4531m0(new String[]{th2.getClass().getSimpleName(), th2.toString(), AbstractC1489d.m2666p("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            c3422l.mo157d(listM4531m1);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            InterfaceC2105f interfaceC2105f4 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m2 = AbstractC2350m.m4591t(interfaceC2105f4.mo105c(str5, (C2106g) obj9));
                            } catch (Throwable th3) {
                                listM4531m2 = AbstractC2348k.m4531m0(new String[]{th3.getClass().getSimpleName(), th3.toString(), AbstractC1489d.m2666p("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            c3422l.mo157d(listM4531m2);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            InterfaceC2105f interfaceC2105f5 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m3 = AbstractC2350m.m4591t(interfaceC2105f5.mo103a(str6, (C2106g) obj11));
                            } catch (Throwable th4) {
                                listM4531m3 = AbstractC2348k.m4531m0(new String[]{th4.getClass().getSimpleName(), th4.toString(), AbstractC1489d.m2666p("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            c3422l.mo157d(listM4531m3);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            InterfaceC2105f interfaceC2105f6 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m4 = AbstractC2350m.m4591t(interfaceC2105f6.mo115n(str7, (C2106g) obj13));
                            } catch (Throwable th5) {
                                listM4531m4 = AbstractC2348k.m4531m0(new String[]{th5.getClass().getSimpleName(), th5.toString(), AbstractC1489d.m2666p("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            c3422l.mo157d(listM4531m4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC2105f interfaceC2105f7 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m5 = AbstractC2350m.m4591t(interfaceC2105f7.mo107e(str8, (C2106g) obj15));
                            } catch (Throwable th6) {
                                listM4531m5 = AbstractC2348k.m4531m0(new String[]{th6.getClass().getSimpleName(), th6.toString(), AbstractC1489d.m2666p("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            c3422l.mo157d(listM4531m5);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2105f interfaceC2105f8 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f8.mo114m(str9, zBooleanValue, (C2106g) obj18);
                                listM4531m6 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th7) {
                                listM4531m6 = AbstractC2348k.m4531m0(new String[]{th7.getClass().getSimpleName(), th7.toString(), AbstractC1489d.m2666p("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            c3422l.mo157d(listM4531m6);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2105f interfaceC2105f9 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m7 = AbstractC2350m.m4591t(interfaceC2105f9.mo119s(str10, (C2106g) obj20));
                            } catch (Throwable th8) {
                                listM4531m7 = AbstractC2348k.m4531m0(new String[]{th8.getClass().getSimpleName(), th8.toString(), AbstractC1489d.m2666p("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            c3422l.mo157d(listM4531m7);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC2105f interfaceC2105f10 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m8 = AbstractC2350m.m4591t(interfaceC2105f10.mo108f(str11, (C2106g) obj22));
                            } catch (Throwable th9) {
                                listM4531m8 = AbstractC2348k.m4531m0(new String[]{th9.getClass().getSimpleName(), th9.toString(), AbstractC1489d.m2666p("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            c3422l.mo157d(listM4531m8);
                            break;
                        case 9:
                            InterfaceC2105f interfaceC2105f11 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f11.mo112k(list12, (C2106g) obj23);
                                listM4531m9 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th10) {
                                listM4531m9 = AbstractC2348k.m4531m0(new String[]{th10.getClass().getSimpleName(), th10.toString(), AbstractC1489d.m2666p("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            c3422l.mo157d(listM4531m9);
                            break;
                        case 10:
                            InterfaceC2105f interfaceC2105f12 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m10 = AbstractC2350m.m4591t(interfaceC2105f12.mo117p(list14, (C2106g) obj24));
                            } catch (Throwable th11) {
                                listM4531m10 = AbstractC2348k.m4531m0(new String[]{th11.getClass().getSimpleName(), th11.toString(), AbstractC1489d.m2666p("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            c3422l.mo157d(listM4531m10);
                            break;
                        case 11:
                            InterfaceC2105f interfaceC2105f13 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM4531m11 = AbstractC2350m.m4591t(interfaceC2105f13.mo113l(list16, (C2106g) obj25));
                            } catch (Throwable th12) {
                                listM4531m11 = AbstractC2348k.m4531m0(new String[]{th12.getClass().getSimpleName(), th12.toString(), AbstractC1489d.m2666p("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            c3422l.mo157d(listM4531m11);
                            break;
                        case 12:
                            InterfaceC2105f interfaceC2105f14 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f14.mo116o(str12, str13, (C2106g) obj28);
                                listM4531m12 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th13) {
                                listM4531m12 = AbstractC2348k.m4531m0(new String[]{th13.getClass().getSimpleName(), th13.toString(), AbstractC1489d.m2666p("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            c3422l.mo157d(listM4531m12);
                            break;
                        case 13:
                            InterfaceC2105f interfaceC2105f15 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f15.mo111i(str14, jLongValue, (C2106g) obj31);
                                listM4531m13 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th14) {
                                listM4531m13 = AbstractC2348k.m4531m0(new String[]{th14.getClass().getSimpleName(), th14.toString(), AbstractC1489d.m2666p("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            c3422l.mo157d(listM4531m13);
                            break;
                        default:
                            InterfaceC2105f interfaceC2105f16 = interfaceC2105f;
                            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC2105f16.mo106d(str15, dDoubleValue, (C2106g) obj34);
                                listM4531m14 = AbstractC2350m.m4591t(null);
                            } catch (Throwable th15) {
                                listM4531m14 = AbstractC2348k.m4531m0(new String[]{th15.getClass().getSimpleName(), th15.toString(), AbstractC1489d.m2666p("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            c3422l.mo157d(listM4531m14);
                            break;
                    }
                }
            });
        }
    }
}
