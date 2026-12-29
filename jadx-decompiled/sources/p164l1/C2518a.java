package p164l1;

import java.util.Map;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: l1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2518a extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public static final C2518a f8730j = new C2518a(1);

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        String strValueOf;
        Map.Entry entry = (Map.Entry) obj;
        AbstractC3284h.m5898e(entry, "entry");
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            byte[] bArr = (byte[]) value;
            AbstractC3284h.m5898e(bArr, "<this>");
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "[");
            int i4 = 0;
            for (byte b4 : bArr) {
                i4++;
                if (i4 > 1) {
                    sb.append((CharSequence) ", ");
                }
                sb.append((CharSequence) String.valueOf((int) b4));
            }
            sb.append((CharSequence) "]");
            strValueOf = sb.toString();
        } else {
            strValueOf = String.valueOf(entry.getValue());
        }
        return "  " + ((C2521d) entry.getKey()).f8736a + " = " + strValueOf;
    }
}
