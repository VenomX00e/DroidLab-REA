package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p019D3.AbstractC0388i;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.M */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1678M {

    /* JADX INFO: renamed from: a */
    public static final char[] f5914a;

    static {
        char[] cArr = new char[80];
        f5914a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m3335a(int i4, StringBuilder sb) {
        while (i4 > 0) {
            int i5 = 80;
            if (i4 <= 80) {
                i5 = i4;
            }
            sb.append(f5914a, 0, i5);
            i4 -= i5;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3336b(StringBuilder sb, int i4, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m3336b(sb, i4, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m3336b(sb, i4, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m3335a(i4, sb);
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
            C1703g c1703g = C1703g.f5979k;
            sb.append(AbstractC0388i.m951w(new C1703g(((String) obj).getBytes(AbstractC1734x.f6052a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C1703g) {
            sb.append(": \"");
            sb.append(AbstractC0388i.m951w((C1703g) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1732v) {
            sb.append(" {");
            m3337c((AbstractC1732v) obj, sb, i4 + 2);
            sb.append("\n");
            m3335a(i4, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i6 = i4 + 2;
        m3336b(sb, i6, "key", entry.getKey());
        m3336b(sb, i6, "value", entry.getValue());
        sb.append("\n");
        m3335a(i4, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0202  */
    /* JADX WARN: Code duplicated, block: B:106:0x0204  */
    /* JADX WARN: Code duplicated, block: B:108:0x0212  */
    /* JADX WARN: Code duplicated, block: B:127:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0166  */
    /* JADX WARN: Code duplicated, block: B:66:0x0178  */
    /* JADX WARN: Code duplicated, block: B:68:0x0180  */
    /* JADX WARN: Code duplicated, block: B:70:0x0185  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0193  */
    /* JADX WARN: Code duplicated, block: B:75:0x019c  */
    /* JADX WARN: Code duplicated, block: B:76:0x019e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01de  */
    /* JADX INFO: renamed from: c */
    public static void m3337c(AbstractC1732v abstractC1732v, StringBuilder sb, int i4) {
        int i5;
        int i6;
        Method method;
        Method method2;
        Object objM3551e;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC1732v.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i7 = 0;
        while (true) {
            i5 = 3;
            if (i7 >= length) {
                break;
            }
            Method method5 = declaredMethods[i7];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i7++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i5);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null) {
                i6 = i5;
            } else {
                i6 = i5;
                if (method4.getReturnType().equals(List.class)) {
                    m3336b(sb, i4, strSubstring.substring(0, strSubstring.length() - 4), AbstractC1732v.m3551e(method4, abstractC1732v, new Object[0]));
                }
                i5 = i6;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                m3336b(sb, i4, strSubstring.substring(0, strSubstring.length() - 3), AbstractC1732v.m3551e(method3, abstractC1732v, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objM3551e = AbstractC1732v.m3551e(method, abstractC1732v, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objM3551e instanceof Boolean) {
                                    zEquals = !((Boolean) objM3551e).booleanValue();
                                } else if (objM3551e instanceof Integer) {
                                    if (((Integer) objM3551e).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM3551e instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objM3551e).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM3551e instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objM3551e).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM3551e instanceof String) {
                                    zEquals = objM3551e.equals("");
                                } else if (objM3551e instanceof C1703g) {
                                    zEquals = objM3551e.equals(C1703g.f5979k);
                                } else if ((objM3551e instanceof AbstractC1691a) ? !((objM3551e instanceof Enum) && ((Enum) objM3551e).ordinal() == 0) : objM3551e != ((AbstractC1732v) ((AbstractC1732v) ((AbstractC1691a) objM3551e)).mo3554c(6))) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) AbstractC1732v.m3551e(method2, abstractC1732v, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                m3336b(sb, i4, strSubstring, objM3551e);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objM3551e = AbstractC1732v.m3551e(method, abstractC1732v, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objM3551e instanceof Boolean) {
                                zEquals = !((Boolean) objM3551e).booleanValue();
                            } else if (objM3551e instanceof Integer) {
                                if (((Integer) objM3551e).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM3551e instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objM3551e).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM3551e instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objM3551e).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM3551e instanceof String) {
                                zEquals = objM3551e.equals("");
                            } else if (objM3551e instanceof C1703g) {
                                zEquals = objM3551e.equals(C1703g.f5979k);
                            } else if (objM3551e instanceof AbstractC1691a) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) AbstractC1732v.m3551e(method2, abstractC1732v, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            m3336b(sb, i4, strSubstring, objM3551e);
                        }
                    }
                }
            }
            i5 = i6;
        }
        C1700e0 c1700e0 = abstractC1732v.unknownFields;
        if (c1700e0 != null) {
            for (int i8 = 0; i8 < c1700e0.f5972a; i8++) {
                m3336b(sb, i4, String.valueOf(c1700e0.f5973b[i8] >>> 3), c1700e0.f5974c[i8]);
            }
        }
    }
}
