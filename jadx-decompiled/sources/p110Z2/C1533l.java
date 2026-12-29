package p110Z2;

import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: Z2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1533l implements InterfaceC1536o {

    /* JADX INFO: renamed from: a */
    public static final C1533l f5325a = new C1533l();

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo2776a(Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(AbstractC2686a.m5187S(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objM5187S = AbstractC2686a.m5187S(jSONArrayPut);
        if (objM5187S instanceof String) {
            C1540s c1540s = C1540s.f5331b;
            String strQuote = JSONObject.quote((String) objM5187S);
            c1540s.getClass();
            return C1540s.m2794d(strQuote);
        }
        C1540s c1540s2 = C1540s.f5331b;
        String string = objM5187S.toString();
        c1540s2.getClass();
        return C1540s.m2794d(string);
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo2777b(String str, String str2) {
        JSONArray jSONArrayPut = new JSONArray().put("error").put(AbstractC2686a.m5187S(str)).put(JSONObject.NULL).put(AbstractC2686a.m5187S(str2));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objM5187S = AbstractC2686a.m5187S(jSONArrayPut);
        if (objM5187S instanceof String) {
            C1540s c1540s = C1540s.f5331b;
            String strQuote = JSONObject.quote((String) objM5187S);
            c1540s.getClass();
            return C1540s.m2794d(strQuote);
        }
        C1540s c1540s2 = C1540s.f5331b;
        String string = objM5187S.toString();
        c1540s2.getClass();
        return C1540s.m2794d(string);
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: c */
    public ByteBuffer mo2778c(String str, String str2, Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(str).put(AbstractC2686a.m5187S(str2)).put(AbstractC2686a.m5187S(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objM5187S = AbstractC2686a.m5187S(jSONArrayPut);
        if (objM5187S instanceof String) {
            C1540s c1540s = C1540s.f5331b;
            String strQuote = JSONObject.quote((String) objM5187S);
            c1540s.getClass();
            return C1540s.m2794d(strQuote);
        }
        C1540s c1540s2 = C1540s.f5331b;
        String string = objM5187S.toString();
        c1540s2.getClass();
        return C1540s.m2794d(string);
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: d */
    public C1522a mo2779d(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        if (byteBuffer == null) {
            objNextValue = null;
        } else {
            try {
                try {
                    C1540s.f5331b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(C1540s.m2793c(byteBuffer));
                    objNextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e2) {
                    throw new IllegalArgumentException("Invalid JSON", e2);
                }
            } catch (JSONException e4) {
                throw new IllegalArgumentException("Invalid JSON", e4);
            }
        }
        if (objNextValue instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) objNextValue;
            Object obj2 = jSONObject.get("method");
            Object objOpt = jSONObject.opt("args");
            if (objOpt != JSONObject.NULL) {
                obj = objOpt;
            }
            if (obj2 instanceof String) {
                return new C1522a(1, (String) obj2, obj, false);
            }
        }
        throw new IllegalArgumentException("Invalid method call: " + objNextValue);
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: e */
    public Object mo2780e(ByteBuffer byteBuffer) {
        try {
            try {
                C1540s.f5331b.getClass();
                JSONTokener jSONTokener = new JSONTokener(C1540s.m2793c(byteBuffer));
                Object objNextValue = jSONTokener.nextValue();
                if (jSONTokener.more()) {
                    throw new IllegalArgumentException("Invalid JSON");
                }
                if (objNextValue instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objNextValue;
                    Object obj = null;
                    if (jSONArray.length() == 1) {
                        Object objOpt = jSONArray.opt(0);
                        if (objOpt == JSONObject.NULL) {
                            return null;
                        }
                        return objOpt;
                    }
                    if (jSONArray.length() == 3) {
                        Object obj2 = jSONArray.get(0);
                        Object objOpt2 = jSONArray.opt(1);
                        Object obj3 = JSONObject.NULL;
                        if (objOpt2 == obj3) {
                            objOpt2 = null;
                        }
                        Object objOpt3 = jSONArray.opt(2);
                        if (objOpt3 != obj3) {
                            obj = objOpt3;
                        }
                        if ((obj2 instanceof String) && (objOpt2 == null || (objOpt2 instanceof String))) {
                            throw new C1531j((String) obj2, (String) objOpt2, obj);
                        }
                    }
                }
                throw new IllegalArgumentException("Invalid envelope: " + objNextValue);
            } catch (JSONException e2) {
                throw new IllegalArgumentException("Invalid JSON", e2);
            }
        } catch (JSONException e4) {
            throw new IllegalArgumentException("Invalid JSON", e4);
        }
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: f */
    public ByteBuffer mo2781f(C1522a c1522a) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", (String) c1522a.f5312j);
            jSONObject.put("args", AbstractC2686a.m5187S(c1522a.f5313k));
            Object objM5187S = AbstractC2686a.m5187S(jSONObject);
            if (objM5187S instanceof String) {
                C1540s c1540s = C1540s.f5331b;
                String strQuote = JSONObject.quote((String) objM5187S);
                c1540s.getClass();
                return C1540s.m2794d(strQuote);
            }
            C1540s c1540s2 = C1540s.f5331b;
            String string = objM5187S.toString();
            c1540s2.getClass();
            return C1540s.m2794d(string);
        } catch (JSONException e2) {
            throw new IllegalArgumentException("Invalid JSON", e2);
        }
    }
}
