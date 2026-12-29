package p137f3;

import android.content.SharedPreferences;
import android.util.Log;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p023E2.C0417j;
import p096V2.C1422a;
import p096V2.InterfaceC1423b;
import p105Y1.C1485d;
import p110Z2.C1533l;
import p110Z2.InterfaceC1524c;
import p110Z2.InterfaceC1528g;
import p146h2.C2148g;
import p159k1.C2412i;
import p224y1.C3422L;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.a */
/* JADX INFO: loaded from: classes.dex */
public class C2100a implements InterfaceC1423b {

    /* JADX INFO: renamed from: i */
    public SharedPreferences f7280i;

    /* JADX INFO: renamed from: j */
    public final C1485d f7281j = new C1485d(24);

    /* JADX INFO: renamed from: d */
    public static void m4315d(InterfaceC1528g interfaceC1528g, final C2100a c2100a) {
        C2148g c2148gMo17e = interfaceC1528g.mo17e(new C1533l());
        C2101b c2101b = C2101b.f7282e;
        C0417j c0417j = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", c2101b, c2148gMo17e);
        if (c2100a != null) {
            final int i4 = 0;
            c0417j.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i4) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0417j.m983o(null);
        }
        C0417j c0417j2 = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", c2101b, c2148gMo17e);
        if (c2100a != null) {
            final int i5 = 1;
            c0417j2.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i5) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0417j2.m983o(null);
        }
        C0417j c0417j3 = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", c2101b, c2148gMo17e);
        if (c2100a != null) {
            final int i6 = 2;
            c0417j3.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i6) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0417j3.m983o(null);
        }
        C0417j c0417j4 = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", c2101b, c2148gMo17e);
        if (c2100a != null) {
            final int i7 = 3;
            c0417j4.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i7) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0417j4.m983o(null);
        }
        C0417j c0417j5 = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", c2101b, c2148gMo17e);
        if (c2100a != null) {
            final int i8 = 4;
            c0417j5.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i8) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0417j5.m983o(null);
        }
        C0417j c0417j6 = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", c2101b, c2148gMo17e);
        if (c2100a != null) {
            final int i9 = 5;
            c0417j6.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i9) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0417j6.m983o(null);
        }
        C0417j c0417j7 = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", c2101b, c2148gMo17e);
        if (c2100a != null) {
            final int i10 = 6;
            c0417j7.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i10) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0417j7.m983o(null);
        }
        C0417j c0417j8 = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", c2101b, c2148gMo17e);
        if (c2100a != null) {
            final int i11 = 7;
            c0417j8.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i11) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0417j8.m983o(null);
        }
        C0417j c0417j9 = new C0417j(interfaceC1528g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", c2101b, c2148gMo17e);
        if (c2100a == null) {
            c0417j9.m983o(null);
        } else {
            final int i12 = 8;
            c0417j9.m983o(new InterfaceC1524c(c2100a) { // from class: f3.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2100a f7285j;

                {
                    this.f7285j = c2100a;
                }

                @Override // p110Z2.InterfaceC1524c
                /* JADX INFO: renamed from: d */
                public final void mo16d(Object obj, C3422L c3422l) throws Throwable {
                    switch (i12) {
                        case 0:
                            C2100a c2100a2 = this.f7285j;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c2100a2.f7280i.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC3457a.m6030Y(th);
                            }
                            c3422l.mo157d(arrayList);
                            break;
                        case 1:
                            C2100a c2100a3 = this.f7285j;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c2100a3.f7280i.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC3457a.m6030Y(th2);
                            }
                            c3422l.mo157d(arrayList2);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C2100a c2100a4 = this.f7285j;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c2100a4.m4318c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC3457a.m6030Y(th3);
                            }
                            c3422l.mo157d(arrayList4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            C2100a c2100a5 = this.f7285j;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c2100a5.f7280i.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC3457a.m6030Y(th4);
                            }
                            c3422l.mo157d(arrayList6);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            C2100a c2100a6 = this.f7285j;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c2100a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c2100a6.f7280i.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC3457a.m6030Y(th5);
                            }
                            c3422l.mo157d(arrayList8);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            C2100a c2100a7 = this.f7285j;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c2100a7.f7280i.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC3457a.m6030Y(th6);
                            }
                            c3422l.mo157d(arrayList10);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            C2100a c2100a8 = this.f7285j;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c2100a8.f7280i.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c2100a8.f7281j.m2647g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC3457a.m6030Y(th7);
                            }
                            c3422l.mo157d(arrayList12);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            C2100a c2100a9 = this.f7285j;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c2100a9.m4316a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC3457a.m6030Y(th8);
                            }
                            c3422l.mo157d(arrayList14);
                            break;
                        default:
                            C2100a c2100a10 = this.f7285j;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c2100a10.m4317b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC3457a.m6030Y(th9);
                            }
                            c3422l.mo157d(arrayList16);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m4316a(String str, List list) {
        SharedPreferences.Editor editorEdit = this.f7280i.edit();
        Map<String, ?> all = this.f7280i.getAll();
        ArrayList arrayList = new ArrayList();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (list == null || list.contains(str2))) {
                arrayList.add(str2);
            }
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            editorEdit.remove((String) obj);
        }
        return Boolean.valueOf(editorEdit.commit());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final HashMap m4317b(String str, List list) throws ClassNotFoundException, IOException {
        Object bigInteger;
        Object objValueOf;
        Set hashSet = list == null ? null : new HashSet(list);
        Map<String, ?> all = this.f7280i.getAll();
        HashMap map = new HashMap();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (hashSet == null || hashSet.contains(str2))) {
                Object obj = all.get(str2);
                Objects.requireNonNull(obj);
                boolean z4 = obj instanceof String;
                C1485d c1485d = this.f7281j;
                if (z4) {
                    String str3 = (String) obj;
                    if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                        objValueOf = obj;
                        if (!str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                            objValueOf = c1485d.m2646e(str3.substring(40));
                        }
                    } else if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy")) {
                        bigInteger = new BigInteger(str3.substring(44), 36);
                        objValueOf = bigInteger;
                    } else {
                        objValueOf = obj;
                        if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                            objValueOf = Double.valueOf(str3.substring(40));
                        }
                    }
                } else {
                    boolean z5 = obj instanceof Set;
                    objValueOf = obj;
                    if (z5) {
                        ArrayList arrayList = new ArrayList((Set) obj);
                        this.f7280i.edit().remove(str2).putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1485d.m2647g(arrayList)).apply();
                        bigInteger = arrayList;
                        objValueOf = bigInteger;
                    }
                }
                map.put(str2, objValueOf);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public final Boolean m4318c(String str, String str2) {
        if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
        }
        return Boolean.valueOf(this.f7280i.edit().putString(str, str2).commit());
    }

    @Override // p096V2.InterfaceC1423b
    public final void onAttachedToEngine(C1422a c1422a) {
        InterfaceC1528g interfaceC1528g = c1422a.f5051c;
        this.f7280i = c1422a.f5049a.getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            m4315d(interfaceC1528g, this);
        } catch (Exception e2) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e2);
        }
    }

    @Override // p096V2.InterfaceC1423b
    public final void onDetachedFromEngine(C1422a c1422a) {
        m4315d(c1422a.f5051c, null);
    }
}
