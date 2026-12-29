package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.K0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1891K0 {

    /* JADX INFO: renamed from: a */
    public static final char[] f6564a;

    static {
        char[] cArr = new char[80];
        f6564a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m3836a(StringBuilder sb, int i4, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m3836a(sb, i4, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m3836a(sb, i4, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m3837b(i4, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i5 = 1; i5 < str.length(); i5++) {
                char cCharAt = str.charAt(i5);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            C1961n0 c1961n0 = C1961n0.f6679k;
            sb.append(AbstractC1541a.m2816Y(new C1961n0(((String) obj).getBytes(AbstractC1861A0.f6498a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C1961n0) {
            sb.append(": \"");
            sb.append(AbstractC1541a.m2816Y((C1961n0) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1985v0) {
            sb.append(" {");
            m3838c((AbstractC1985v0) obj, sb, i4 + 2);
            sb.append("\n");
            m3837b(i4, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i6 = i4 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        m3836a(sb, i6, "key", entry.getKey());
        m3836a(sb, i6, "value", entry.getValue());
        sb.append("\n");
        m3837b(i4, sb);
        sb.append("}");
    }

    /* JADX INFO: renamed from: b */
    public static void m3837b(int i4, StringBuilder sb) {
        while (i4 > 0) {
            int i5 = 80;
            if (i4 <= 80) {
                i5 = i4;
            }
            sb.append(f6564a, 0, i5);
            i4 -= i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0204  */
    /* JADX INFO: renamed from: c */
    public static void m3838c(AbstractC1985v0 abstractC1985v0, StringBuilder sb, int i4) {
        int i5;
        int i6;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC1985v0.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i7 = 0;
        while (true) {
            i5 = 3;
            if (i7 >= length) {
                break;
            }
            Method method3 = declaredMethods[i7];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i7++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i5);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i6 = i5;
            } else {
                i6 = i5;
                if (method2.getReturnType().equals(List.class)) {
                    m3836a(sb, i4, strSubstring.substring(0, strSubstring.length() - 4), AbstractC1985v0.m4053i(method2, abstractC1985v0, new Object[0]));
                }
                i5 = i6;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m3836a(sb, i4, strSubstring.substring(0, strSubstring.length() - 3), AbstractC1985v0.m4053i(method, abstractC1985v0, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM4053i = AbstractC1985v0.m4053i(method4, abstractC1985v0, new Object[0]);
                    if (method5 == null) {
                        if (objM4053i instanceof Boolean) {
                            if (((Boolean) objM4053i).booleanValue()) {
                                m3836a(sb, i4, strSubstring, objM4053i);
                            }
                        } else if (objM4053i instanceof Integer) {
                            if (((Integer) objM4053i).intValue() != 0) {
                                m3836a(sb, i4, strSubstring, objM4053i);
                            }
                        } else if (objM4053i instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM4053i).floatValue()) != 0) {
                                m3836a(sb, i4, strSubstring, objM4053i);
                            }
                        } else if (!(objM4053i instanceof Double)) {
                            if (objM4053i instanceof String) {
                                zEquals = objM4053i.equals("");
                            } else if (objM4053i instanceof C1961n0) {
                                zEquals = objM4053i.equals(C1961n0.f6679k);
                            } else if (objM4053i instanceof AbstractC1943h0) {
                                if (objM4053i != ((AbstractC1985v0) ((AbstractC1985v0) ((AbstractC1943h0) objM4053i)).mo3806d(6))) {
                                    m3836a(sb, i4, strSubstring, objM4053i);
                                }
                            } else if (!(objM4053i instanceof Enum) || ((Enum) objM4053i).ordinal() != 0) {
                                m3836a(sb, i4, strSubstring, objM4053i);
                            }
                            if (!zEquals) {
                                m3836a(sb, i4, strSubstring, objM4053i);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM4053i).doubleValue()) != 0) {
                            m3836a(sb, i4, strSubstring, objM4053i);
                        }
                    } else if (((Boolean) AbstractC1985v0.m4053i(method5, abstractC1985v0, new Object[0])).booleanValue()) {
                        m3836a(sb, i4, strSubstring, objM4053i);
                    }
                }
            }
            i5 = i6;
        }
        C1912V0 c1912v0 = abstractC1985v0.zzc;
        if (c1912v0 != null) {
            for (int i8 = 0; i8 < c1912v0.f6621a; i8++) {
                m3836a(sb, i4, String.valueOf(c1912v0.f6622b[i8] >>> 3), c1912v0.f6623c[i8]);
            }
        }
    }
}
