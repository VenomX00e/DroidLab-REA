package p110Z2;

import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: Z2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1532k implements InterfaceC1534m {

    /* JADX INFO: renamed from: a */
    public static final C1532k f5324a = new C1532k();

    @Override // p110Z2.InterfaceC1534m
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo2774a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objM5187S = AbstractC2686a.m5187S(obj);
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

    @Override // p110Z2.InterfaceC1534m
    /* JADX INFO: renamed from: b */
    public final Object mo2775b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            C1540s.f5331b.getClass();
            JSONTokener jSONTokener = new JSONTokener(C1540s.m2793c(byteBuffer));
            Object objNextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return objNextValue;
        } catch (JSONException e2) {
            throw new IllegalArgumentException("Invalid JSON", e2);
        }
    }
}
