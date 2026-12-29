package p133e3;

import java.nio.ByteBuffer;
import java.util.List;
import p110Z2.C1537p;
import p110Z2.C1538q;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2063i extends C1538q {
    @Override // p110Z2.C1538q
    /* JADX INFO: renamed from: f */
    public final Object mo2791f(byte b4, ByteBuffer byteBuffer) {
        AbstractC3284h.m5898e(byteBuffer, "buffer");
        int i4 = 0;
        if (b4 == -127) {
            Long l4 = (Long) m2790e(byteBuffer);
            if (l4 != null) {
                int iLongValue = (int) l4.longValue();
                EnumC2072r.f7170j.getClass();
                EnumC2072r[] enumC2072rArrValues = EnumC2072r.values();
                int length = enumC2072rArrValues.length;
                while (i4 < length) {
                    EnumC2072r enumC2072r = enumC2072rArrValues[i4];
                    if (enumC2072r.f7184i == iLongValue) {
                        return enumC2072r;
                    }
                    i4++;
                }
            }
        } else if (b4 == -126) {
            Long l5 = (Long) m2790e(byteBuffer);
            if (l5 != null) {
                int iLongValue2 = (int) l5.longValue();
                EnumC2049I.f7104j.getClass();
                EnumC2049I[] enumC2049IArrValues = EnumC2049I.values();
                int length2 = enumC2049IArrValues.length;
                while (i4 < length2) {
                    EnumC2049I enumC2049I = enumC2049IArrValues[i4];
                    if (enumC2049I.f7107i == iLongValue2) {
                        return enumC2049I;
                    }
                    i4++;
                }
            }
        } else if (b4 == -125) {
            Long l6 = (Long) m2790e(byteBuffer);
            if (l6 != null) {
                int iLongValue3 = (int) l6.longValue();
                EnumC2041A.f7060j.getClass();
                EnumC2041A[] enumC2041AArrValues = EnumC2041A.values();
                int length3 = enumC2041AArrValues.length;
                while (i4 < length3) {
                    EnumC2041A enumC2041A = enumC2041AArrValues[i4];
                    if (enumC2041A.f7064i == iLongValue3) {
                        return enumC2041A;
                    }
                    i4++;
                }
            }
        } else if (b4 == -124) {
            Long l7 = (Long) m2790e(byteBuffer);
            if (l7 != null) {
                int iLongValue4 = (int) l7.longValue();
                EnumC2068n.f7155j.getClass();
                EnumC2068n[] enumC2068nArrValues = EnumC2068n.values();
                int length4 = enumC2068nArrValues.length;
                while (i4 < length4) {
                    EnumC2068n enumC2068n = enumC2068nArrValues[i4];
                    if (enumC2068n.f7157i == iLongValue4) {
                        return enumC2068n;
                    }
                    i4++;
                }
            }
        } else if (b4 == -123) {
            Long l8 = (Long) m2790e(byteBuffer);
            if (l8 != null) {
                int iLongValue5 = (int) l8.longValue();
                EnumC2069o.f7158j.getClass();
                EnumC2069o[] enumC2069oArrValues = EnumC2069o.values();
                int length5 = enumC2069oArrValues.length;
                while (i4 < length5) {
                    EnumC2069o enumC2069o = enumC2069oArrValues[i4];
                    if (enumC2069o.f7160i == iLongValue5) {
                        return enumC2069o;
                    }
                    i4++;
                }
            }
        } else if (b4 == -122) {
            Long l9 = (Long) m2790e(byteBuffer);
            if (l9 != null) {
                int iLongValue6 = (int) l9.longValue();
                EnumC2045E.f7088j.getClass();
                EnumC2045E[] enumC2045EArrValues = EnumC2045E.values();
                int length6 = enumC2045EArrValues.length;
                while (i4 < length6) {
                    EnumC2045E enumC2045E = enumC2045EArrValues[i4];
                    if (enumC2045E.f7093i == iLongValue6) {
                        return enumC2045E;
                    }
                    i4++;
                }
            }
        } else if (b4 == -121) {
            Long l10 = (Long) m2790e(byteBuffer);
            if (l10 != null) {
                int iLongValue7 = (int) l10.longValue();
                EnumC2048H.f7098j.getClass();
                EnumC2048H[] enumC2048HArrValues = EnumC2048H.values();
                int length7 = enumC2048HArrValues.length;
                while (i4 < length7) {
                    EnumC2048H enumC2048H = enumC2048HArrValues[i4];
                    if (enumC2048H.f7103i == iLongValue7) {
                        return enumC2048H;
                    }
                    i4++;
                }
            }
        } else if (b4 == -120) {
            Object objM2790e = m2790e(byteBuffer);
            List list = objM2790e instanceof List ? (List) objM2790e : null;
            if (list != null) {
                Object obj = list.get(0);
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = list.get(1);
                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformProductType");
                return new C2047G((String) obj, (EnumC2041A) obj2);
            }
        } else if (b4 == -119) {
            Object objM2790e2 = m2790e(byteBuffer);
            List list2 = objM2790e2 instanceof List ? (List) objM2790e2 : null;
            if (list2 != null) {
                return new C2066l((String) list2.get(0), (String) list2.get(1));
            }
        } else if (b4 == -118) {
            Object objM2790e3 = m2790e(byteBuffer);
            List list3 = objM2790e3 instanceof List ? (List) objM2790e3 : null;
            if (list3 != null) {
                Object obj3 = list3.get(0);
                AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformBillingResponse");
                Object obj4 = list3.get(1);
                AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type kotlin.String");
                Object obj5 = list3.get(2);
                AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.Long");
                return new C2073s((EnumC2072r) obj3, (String) obj4, ((Long) obj5).longValue());
            }
        } else if (b4 == -117) {
            Object objM2790e4 = m2790e(byteBuffer);
            List list4 = objM2790e4 instanceof List ? (List) objM2790e4 : null;
            if (list4 != null) {
                Object obj6 = list4.get(0);
                AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) obj6).longValue();
                Object obj7 = list4.get(1);
                AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type kotlin.String");
                Object obj8 = list4.get(2);
                AbstractC3284h.m5896c(obj8, "null cannot be cast to non-null type kotlin.String");
                return new C2075u(jLongValue, (String) obj7, (String) obj8);
            }
        } else {
            if (b4 != -116) {
                if (b4 == -115) {
                    Object objM2790e5 = m2790e(byteBuffer);
                    List list5 = objM2790e5 instanceof List ? (List) objM2790e5 : null;
                    if (list5 == null) {
                        return null;
                    }
                    Object obj9 = list5.get(0);
                    AbstractC3284h.m5896c(obj9, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformBillingResult");
                    Object obj10 = list5.get(1);
                    AbstractC3284h.m5896c(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.inapppurchase.PlatformProductDetails>");
                    Object obj11 = list5.get(2);
                    AbstractC3284h.m5896c(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.inapppurchase.PlatformUnfetchedProduct>");
                    return new C2080z((C2073s) obj9, (List) obj10, (List) obj11);
                }
                if (b4 == -114) {
                    Object objM2790e6 = m2790e(byteBuffer);
                    List list6 = objM2790e6 instanceof List ? (List) objM2790e6 : null;
                    if (list6 == null) {
                        return null;
                    }
                    Object obj12 = list6.get(0);
                    AbstractC3284h.m5896c(obj12, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformBillingResult");
                    Object obj13 = list6.get(1);
                    AbstractC3284h.m5896c(obj13, "null cannot be cast to non-null type kotlin.String");
                    return new C2067m((C2073s) obj12, (String) obj13);
                }
                if (b4 == -113) {
                    Object objM2790e7 = m2790e(byteBuffer);
                    List list7 = objM2790e7 instanceof List ? (List) objM2790e7 : null;
                    if (list7 == null) {
                        return null;
                    }
                    Object obj14 = list7.get(0);
                    AbstractC3284h.m5896c(obj14, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformBillingResult");
                    Object obj15 = list7.get(1);
                    AbstractC3284h.m5896c(obj15, "null cannot be cast to non-null type kotlin.String");
                    return new C2070p((C2073s) obj14, (String) obj15);
                }
                if (b4 == -112) {
                    Object objM2790e8 = m2790e(byteBuffer);
                    List list8 = objM2790e8 instanceof List ? (List) objM2790e8 : null;
                    if (list8 == null) {
                        return null;
                    }
                    Object obj16 = list8.get(0);
                    AbstractC3284h.m5896c(obj16, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj16;
                    Object obj17 = list8.get(1);
                    AbstractC3284h.m5896c(obj17, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformReplacementMode");
                    return new C2071q(str, (EnumC2049I) obj17, (String) list8.get(2), (String) list8.get(3), (String) list8.get(4), (String) list8.get(5), (String) list8.get(6));
                }
                if (b4 == -111) {
                    Object objM2790e9 = m2790e(byteBuffer);
                    List list9 = objM2790e9 instanceof List ? (List) objM2790e9 : null;
                    if (list9 == null) {
                        return null;
                    }
                    Object obj18 = list9.get(0);
                    AbstractC3284h.m5896c(obj18, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue2 = ((Long) obj18).longValue();
                    Object obj19 = list9.get(1);
                    AbstractC3284h.m5896c(obj19, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformRecurrenceMode");
                    EnumC2048H enumC2048H2 = (EnumC2048H) obj19;
                    Object obj20 = list9.get(2);
                    AbstractC3284h.m5896c(obj20, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue3 = ((Long) obj20).longValue();
                    Object obj21 = list9.get(3);
                    AbstractC3284h.m5896c(obj21, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) obj21;
                    Object obj22 = list9.get(4);
                    AbstractC3284h.m5896c(obj22, "null cannot be cast to non-null type kotlin.String");
                    Object obj23 = list9.get(5);
                    AbstractC3284h.m5896c(obj23, "null cannot be cast to non-null type kotlin.String");
                    return new C2078x(jLongValue2, enumC2048H2, jLongValue3, str2, (String) obj22, (String) obj23);
                }
                if (b4 == -110) {
                    Object objM2790e10 = m2790e(byteBuffer);
                    List list10 = objM2790e10 instanceof List ? (List) objM2790e10 : null;
                    if (list10 == null) {
                        return null;
                    }
                    String str3 = (String) list10.get(0);
                    Object obj24 = list10.get(1);
                    AbstractC3284h.m5896c(obj24, "null cannot be cast to non-null type kotlin.String");
                    String str4 = (String) obj24;
                    Object obj25 = list10.get(2);
                    AbstractC3284h.m5896c(obj25, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue4 = ((Long) obj25).longValue();
                    Object obj26 = list10.get(3);
                    AbstractC3284h.m5896c(obj26, "null cannot be cast to non-null type kotlin.String");
                    String str5 = (String) obj26;
                    Object obj27 = list10.get(4);
                    AbstractC3284h.m5896c(obj27, "null cannot be cast to non-null type kotlin.String");
                    String str6 = (String) obj27;
                    Object obj28 = list10.get(5);
                    AbstractC3284h.m5896c(obj28, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    List list11 = (List) obj28;
                    Object obj29 = list10.get(6);
                    AbstractC3284h.m5896c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean zBooleanValue = ((Boolean) obj29).booleanValue();
                    Object obj30 = list10.get(7);
                    AbstractC3284h.m5896c(obj30, "null cannot be cast to non-null type kotlin.String");
                    String str7 = (String) obj30;
                    Object obj31 = list10.get(8);
                    AbstractC3284h.m5896c(obj31, "null cannot be cast to non-null type kotlin.String");
                    String str8 = (String) obj31;
                    Object obj32 = list10.get(9);
                    AbstractC3284h.m5896c(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean zBooleanValue2 = ((Boolean) obj32).booleanValue();
                    Object obj33 = list10.get(10);
                    AbstractC3284h.m5896c(obj33, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue5 = ((Long) obj33).longValue();
                    Object obj34 = list10.get(11);
                    AbstractC3284h.m5896c(obj34, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformPurchaseState");
                    return new C2042B(str3, str4, jLongValue4, str5, str6, list11, zBooleanValue, str7, str8, zBooleanValue2, jLongValue5, (EnumC2045E) obj34, (C2066l) list10.get(12), (C2076v) list10.get(13));
                }
                if (b4 == -109) {
                    Object objM2790e11 = m2790e(byteBuffer);
                    List list12 = objM2790e11 instanceof List ? (List) objM2790e11 : null;
                    if (list12 == null) {
                        return null;
                    }
                    Object obj35 = list12.get(0);
                    AbstractC3284h.m5896c(obj35, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    Object obj36 = list12.get(1);
                    AbstractC3284h.m5896c(obj36, "null cannot be cast to non-null type kotlin.String");
                    return new C2076v((String) obj36, (List) obj35);
                }
                if (b4 == -108) {
                    Object objM2790e12 = m2790e(byteBuffer);
                    List list13 = objM2790e12 instanceof List ? (List) objM2790e12 : null;
                    if (list13 == null) {
                        return null;
                    }
                    Object obj37 = list13.get(0);
                    AbstractC3284h.m5896c(obj37, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue6 = ((Long) obj37).longValue();
                    Object obj38 = list13.get(1);
                    AbstractC3284h.m5896c(obj38, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue7 = ((Long) obj38).longValue();
                    String str9 = (String) list13.get(2);
                    Object obj39 = list13.get(3);
                    AbstractC3284h.m5896c(obj39, "null cannot be cast to non-null type kotlin.String");
                    String str10 = (String) obj39;
                    Object obj40 = list13.get(4);
                    AbstractC3284h.m5896c(obj40, "null cannot be cast to non-null type kotlin.String");
                    String str11 = (String) obj40;
                    Object obj41 = list13.get(5);
                    AbstractC3284h.m5896c(obj41, "null cannot be cast to non-null type kotlin.String");
                    Object obj42 = list13.get(6);
                    AbstractC3284h.m5896c(obj42, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    return new C2043C(jLongValue6, jLongValue7, str9, str10, str11, (String) obj41, (List) obj42);
                }
                if (b4 == -107) {
                    Object objM2790e13 = m2790e(byteBuffer);
                    List list14 = objM2790e13 instanceof List ? (List) objM2790e13 : null;
                    if (list14 == null) {
                        return null;
                    }
                    Object obj43 = list14.get(0);
                    AbstractC3284h.m5896c(obj43, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformBillingResult");
                    Object obj44 = list14.get(1);
                    AbstractC3284h.m5896c(obj44, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.inapppurchase.PlatformPurchaseHistoryRecord>");
                    return new C2044D((C2073s) obj43, (List) obj44);
                }
                if (b4 == -106) {
                    Object objM2790e14 = m2790e(byteBuffer);
                    List list15 = objM2790e14 instanceof List ? (List) objM2790e14 : null;
                    if (list15 == null) {
                        return null;
                    }
                    Object obj45 = list15.get(0);
                    AbstractC3284h.m5896c(obj45, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformBillingResult");
                    Object obj46 = list15.get(1);
                    AbstractC3284h.m5896c(obj46, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.inapppurchase.PlatformPurchase>");
                    return new C2046F((C2073s) obj45, (List) obj46);
                }
                if (b4 == -105) {
                    Object objM2790e15 = m2790e(byteBuffer);
                    List list16 = objM2790e15 instanceof List ? (List) objM2790e15 : null;
                    if (list16 == null) {
                        return null;
                    }
                    Object obj47 = list16.get(0);
                    AbstractC3284h.m5896c(obj47, "null cannot be cast to non-null type kotlin.String");
                    String str12 = (String) obj47;
                    String str13 = (String) list16.get(1);
                    Object obj48 = list16.get(2);
                    AbstractC3284h.m5896c(obj48, "null cannot be cast to non-null type kotlin.String");
                    String str14 = (String) obj48;
                    Object obj49 = list16.get(3);
                    AbstractC3284h.m5896c(obj49, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    List list17 = (List) obj49;
                    Object obj50 = list16.get(4);
                    AbstractC3284h.m5896c(obj50, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.inapppurchase.PlatformPricingPhase>");
                    return new C2050J(str12, str13, str14, list17, (List) obj50, (C2074t) list16.get(5));
                }
                if (b4 == -104) {
                    Object objM2790e16 = m2790e(byteBuffer);
                    List list18 = objM2790e16 instanceof List ? (List) objM2790e16 : null;
                    if (list18 == null) {
                        return null;
                    }
                    String str15 = (String) list18.get(0);
                    Object obj51 = list18.get(1);
                    AbstractC3284h.m5896c(obj51, "null cannot be cast to non-null type kotlin.String");
                    Object obj52 = list18.get(2);
                    AbstractC3284h.m5896c(obj52, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.inapppurchase.PlatformUserChoiceProduct>");
                    return new C2052L(str15, (String) obj51, (List) obj52);
                }
                if (b4 == -103) {
                    Object objM2790e17 = m2790e(byteBuffer);
                    List list19 = objM2790e17 instanceof List ? (List) objM2790e17 : null;
                    if (list19 == null) {
                        return null;
                    }
                    Object obj53 = list19.get(0);
                    AbstractC3284h.m5896c(obj53, "null cannot be cast to non-null type kotlin.String");
                    String str16 = (String) list19.get(1);
                    Object obj54 = list19.get(2);
                    AbstractC3284h.m5896c(obj54, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformProductType");
                    return new C2053M((String) obj53, str16, (EnumC2041A) obj54);
                }
                if (b4 == -102) {
                    Object objM2790e18 = m2790e(byteBuffer);
                    List list20 = objM2790e18 instanceof List ? (List) objM2790e18 : null;
                    if (list20 == null) {
                        return null;
                    }
                    Object obj55 = list20.get(0);
                    AbstractC3284h.m5896c(obj55, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue8 = ((Long) obj55).longValue();
                    Object obj56 = list20.get(1);
                    AbstractC3284h.m5896c(obj56, "null cannot be cast to non-null type kotlin.Long");
                    return new C2074t(jLongValue8, ((Long) obj56).longValue());
                }
                if (b4 == -101) {
                    Object objM2790e19 = m2790e(byteBuffer);
                    List list21 = objM2790e19 instanceof List ? (List) objM2790e19 : null;
                    if (list21 == null) {
                        return null;
                    }
                    Object obj57 = list21.get(0);
                    AbstractC3284h.m5896c(obj57, "null cannot be cast to non-null type kotlin.Boolean");
                    return new C2077w(((Boolean) obj57).booleanValue());
                }
                if (b4 != -100) {
                    return super.mo2791f(b4, byteBuffer);
                }
                Object objM2790e20 = m2790e(byteBuffer);
                List list22 = objM2790e20 instanceof List ? (List) objM2790e20 : null;
                if (list22 == null) {
                    return null;
                }
                Object obj58 = list22.get(0);
                AbstractC3284h.m5896c(obj58, "null cannot be cast to non-null type kotlin.String");
                return new C2051K((String) obj58);
            }
            Object objM2790e21 = m2790e(byteBuffer);
            List list23 = objM2790e21 instanceof List ? (List) objM2790e21 : null;
            if (list23 != null) {
                Object obj59 = list23.get(0);
                AbstractC3284h.m5896c(obj59, "null cannot be cast to non-null type kotlin.String");
                String str17 = (String) obj59;
                Object obj60 = list23.get(1);
                AbstractC3284h.m5896c(obj60, "null cannot be cast to non-null type kotlin.String");
                String str18 = (String) obj60;
                Object obj61 = list23.get(2);
                AbstractC3284h.m5896c(obj61, "null cannot be cast to non-null type kotlin.String");
                String str19 = (String) obj61;
                Object obj62 = list23.get(3);
                AbstractC3284h.m5896c(obj62, "null cannot be cast to non-null type io.flutter.plugins.inapppurchase.PlatformProductType");
                EnumC2041A enumC2041A2 = (EnumC2041A) obj62;
                Object obj63 = list23.get(4);
                AbstractC3284h.m5896c(obj63, "null cannot be cast to non-null type kotlin.String");
                return new C2079y(str17, str18, str19, enumC2041A2, (String) obj63, (C2075u) list23.get(5), (List) list23.get(6), (List) list23.get(7));
            }
        }
        return null;
    }

    @Override // p110Z2.C1538q
    /* JADX INFO: renamed from: k */
    public final void mo2792k(C1537p c1537p, Object obj) {
        if (obj instanceof EnumC2072r) {
            c1537p.write(129);
            mo2792k(c1537p, Long.valueOf(((EnumC2072r) obj).f7184i));
            return;
        }
        if (obj instanceof EnumC2049I) {
            c1537p.write(130);
            mo2792k(c1537p, Long.valueOf(((EnumC2049I) obj).f7107i));
            return;
        }
        if (obj instanceof EnumC2041A) {
            c1537p.write(131);
            mo2792k(c1537p, Long.valueOf(((EnumC2041A) obj).f7064i));
            return;
        }
        if (obj instanceof EnumC2068n) {
            c1537p.write(132);
            mo2792k(c1537p, Long.valueOf(((EnumC2068n) obj).f7157i));
            return;
        }
        if (obj instanceof EnumC2069o) {
            c1537p.write(133);
            mo2792k(c1537p, Long.valueOf(((EnumC2069o) obj).f7160i));
            return;
        }
        if (obj instanceof EnumC2045E) {
            c1537p.write(134);
            mo2792k(c1537p, Long.valueOf(((EnumC2045E) obj).f7093i));
            return;
        }
        if (obj instanceof EnumC2048H) {
            c1537p.write(135);
            mo2792k(c1537p, Long.valueOf(((EnumC2048H) obj).f7103i));
            return;
        }
        if (obj instanceof C2047G) {
            c1537p.write(136);
            C2047G c2047g = (C2047G) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2047g.f7096a, c2047g.f7097b}));
            return;
        }
        if (obj instanceof C2066l) {
            c1537p.write(137);
            C2066l c2066l = (C2066l) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new String[]{c2066l.f7151a, c2066l.f7152b}));
            return;
        }
        if (obj instanceof C2073s) {
            c1537p.write(138);
            C2073s c2073s = (C2073s) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2073s.f7185a, c2073s.f7186b, Long.valueOf(c2073s.f7187c)}));
            return;
        }
        if (obj instanceof C2075u) {
            c1537p.write(139);
            C2075u c2075u = (C2075u) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{Long.valueOf(c2075u.f7190a), c2075u.f7191b, c2075u.f7192c}));
            return;
        }
        if (obj instanceof C2079y) {
            c1537p.write(140);
            C2079y c2079y = (C2079y) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2079y.f7202a, c2079y.f7203b, c2079y.f7204c, c2079y.f7205d, c2079y.f7206e, c2079y.f7207f, c2079y.f7208g, c2079y.f7209h}));
            return;
        }
        if (obj instanceof C2080z) {
            c1537p.write(141);
            C2080z c2080z = (C2080z) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2080z.f7210a, c2080z.f7211b, c2080z.f7212c}));
            return;
        }
        if (obj instanceof C2067m) {
            c1537p.write(142);
            C2067m c2067m = (C2067m) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2067m.f7153a, c2067m.f7154b}));
            return;
        }
        if (obj instanceof C2070p) {
            c1537p.write(143);
            C2070p c2070p = (C2070p) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2070p.f7161a, c2070p.f7162b}));
            return;
        }
        if (obj instanceof C2071q) {
            c1537p.write(144);
            C2071q c2071q = (C2071q) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2071q.f7163a, c2071q.f7164b, c2071q.f7165c, c2071q.f7166d, c2071q.f7167e, c2071q.f7168f, c2071q.f7169g}));
            return;
        }
        if (obj instanceof C2078x) {
            c1537p.write(145);
            C2078x c2078x = (C2078x) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{Long.valueOf(c2078x.f7196a), c2078x.f7197b, Long.valueOf(c2078x.f7198c), c2078x.f7199d, c2078x.f7200e, c2078x.f7201f}));
            return;
        }
        if (obj instanceof C2042B) {
            c1537p.write(146);
            C2042B c2042b = (C2042B) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2042b.f7065a, c2042b.f7066b, Long.valueOf(c2042b.f7067c), c2042b.f7068d, c2042b.f7069e, c2042b.f7070f, Boolean.valueOf(c2042b.f7071g), c2042b.f7072h, c2042b.f7073i, Boolean.valueOf(c2042b.f7074j), Long.valueOf(c2042b.f7075k), c2042b.f7076l, c2042b.f7077m, c2042b.f7078n}));
            return;
        }
        if (obj instanceof C2076v) {
            c1537p.write(147);
            C2076v c2076v = (C2076v) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2076v.f7193a, c2076v.f7194b}));
            return;
        }
        if (obj instanceof C2043C) {
            c1537p.write(148);
            C2043C c2043c = (C2043C) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{Long.valueOf(c2043c.f7079a), Long.valueOf(c2043c.f7080b), c2043c.f7081c, c2043c.f7082d, c2043c.f7083e, c2043c.f7084f, c2043c.f7085g}));
            return;
        }
        if (obj instanceof C2044D) {
            c1537p.write(149);
            C2044D c2044d = (C2044D) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2044d.f7086a, c2044d.f7087b}));
            return;
        }
        if (obj instanceof C2046F) {
            c1537p.write(150);
            C2046F c2046f = (C2046F) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2046f.f7094a, c2046f.f7095b}));
            return;
        }
        if (obj instanceof C2050J) {
            c1537p.write(151);
            C2050J c2050j = (C2050J) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2050j.f7108a, c2050j.f7109b, c2050j.f7110c, c2050j.f7111d, c2050j.f7112e, c2050j.f7113f}));
            return;
        }
        if (obj instanceof C2052L) {
            c1537p.write(152);
            C2052L c2052l = (C2052L) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2052l.f7115a, c2052l.f7116b, c2052l.f7117c}));
            return;
        }
        if (obj instanceof C2053M) {
            c1537p.write(153);
            C2053M c2053m = (C2053M) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Object[]{c2053m.f7118a, c2053m.f7119b, c2053m.f7120c}));
        } else if (obj instanceof C2074t) {
            c1537p.write(154);
            C2074t c2074t = (C2074t) obj;
            mo2792k(c1537p, AbstractC2348k.m4531m0(new Long[]{Long.valueOf(c2074t.f7188a), Long.valueOf(c2074t.f7189b)}));
        } else if (obj instanceof C2077w) {
            c1537p.write(155);
            mo2792k(c1537p, AbstractC2350m.m4591t(Boolean.valueOf(((C2077w) obj).f7195a)));
        } else if (!(obj instanceof C2051K)) {
            super.mo2792k(c1537p, obj);
        } else {
            c1537p.write(156);
            mo2792k(c1537p, AbstractC2350m.m4591t(((C2051K) obj).f7114a));
        }
    }
}
