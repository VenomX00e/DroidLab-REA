package p018D2;

import android.util.Log;
import java.util.Locale;
import p029F3.AbstractC0612r;
import p107Z.C1509f;
import p112a0.AbstractC1570n;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p133e3.C2054N;
import p152i3.C2246m;
import p159k1.C2412i;
import p171m3.InterfaceC2545f;
import p183p2.AbstractC2686a;
import p185q.AbstractC2690B;
import p185q.C2724o;
import p185q.C2731v;
import p190r.AbstractC2854d;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p231z3.AbstractC3500d;

/* JADX INFO: renamed from: D2.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0344r implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1689i;

    public /* synthetic */ C0344r(int i4) {
        this.f1689i = i4;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        String strValueOf;
        switch (this.f1689i) {
            case 0:
                String str = (String) obj;
                AbstractC3284h.m5898e(str, "word");
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                char cCharAt = str.charAt(0);
                if (Character.isLowerCase(cCharAt)) {
                    String strValueOf2 = String.valueOf(cCharAt);
                    AbstractC3284h.m5896c(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                    Locale locale = Locale.ROOT;
                    strValueOf = strValueOf2.toUpperCase(locale);
                    AbstractC3284h.m5897d(strValueOf, "toUpperCase(...)");
                    if (strValueOf.length() <= 1) {
                        strValueOf = String.valueOf(Character.toTitleCase(cCharAt));
                    } else if (cCharAt != 329) {
                        char cCharAt2 = strValueOf.charAt(0);
                        String strSubstring = strValueOf.substring(1);
                        AbstractC3284h.m5897d(strSubstring, "substring(...)");
                        String lowerCase = strSubstring.toLowerCase(locale);
                        AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                        strValueOf = cCharAt2 + lowerCase;
                    }
                } else {
                    strValueOf = String.valueOf(cCharAt);
                }
                sb.append((Object) strValueOf);
                String strSubstring2 = str.substring(1);
                AbstractC3284h.m5897d(strSubstring2, "substring(...)");
                sb.append(strSubstring2);
                return sb.toString();
            case 1:
                String str2 = (String) obj;
                AbstractC3284h.m5898e(str2, "it");
                if (str2.length() <= 0) {
                    return str2;
                }
                StringBuilder sb2 = new StringBuilder();
                String strValueOf3 = String.valueOf(str2.charAt(0));
                AbstractC3284h.m5896c(strValueOf3, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf3.toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                sb2.append((Object) upperCase);
                String strSubstring3 = str2.substring(1);
                AbstractC3284h.m5897d(strSubstring3, "substring(...)");
                sb2.append(strSubstring3);
                return sb2.toString();
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                String str3 = (String) obj;
                AbstractC3284h.m5898e(str3, "it");
                if (str3.length() <= 0) {
                    return str3;
                }
                StringBuilder sb3 = new StringBuilder();
                String strValueOf4 = String.valueOf(str3.charAt(0));
                AbstractC3284h.m5896c(strValueOf4, "null cannot be cast to non-null type java.lang.String");
                String upperCase2 = strValueOf4.toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase2, "toUpperCase(...)");
                sb3.append((Object) upperCase2);
                String strSubstring4 = str3.substring(1);
                AbstractC3284h.m5897d(strSubstring4, "substring(...)");
                sb3.append(strSubstring4);
                return sb3.toString();
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC3284h.m5898e(obj, "it");
                return Integer.valueOf(AbstractC3500d.f11821i.mo6125e(2147418112) + 65536);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return Boolean.valueOf(obj == null);
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                AbstractC3284h.m5898e((C2724o) obj, "$this$AnimatedContent");
                return new C2731v(AbstractC2690B.m5213a(AbstractC2854d.m5487n(800, 6, null), 2), AbstractC2690B.m5214b(AbstractC2854d.m5487n(800, 6, null), 2));
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC3284h.m5898e((C2724o) obj, "$this$AnimatedContent");
                return new C2731v(AbstractC2690B.m5213a(AbstractC2854d.m5487n(220, 6, null), 2), AbstractC2690B.m5214b(AbstractC2854d.m5487n(220, 6, null), 2));
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 9:
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                InterfaceC1850d.m3757B(interfaceC1850d, AbstractC1570n.m2962b(4293781206L), 0L, 0L, new C1853g(2.0f, 30), 110);
                float f = 2;
                interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4293781206L), AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) / f, 3.0f), AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) / f, C1509f.m2737b(interfaceC1850d.mo3767c()) - 3.0f), 2.0f, (496 & 16) != 0 ? 0 : 0);
                return C2246m.f7694a;
            case 10:
                AbstractC3284h.m5898e((C2724o) obj, "$this$AnimatedContent");
                return new C2731v(AbstractC2690B.m5213a(AbstractC2854d.m5487n(140, 6, null), 2), AbstractC2690B.m5214b(AbstractC2854d.m5487n(140, 6, null), 2));
            case 11:
                InterfaceC2545f interfaceC2545f = (InterfaceC2545f) obj;
                if (interfaceC2545f instanceof AbstractC0612r) {
                    return (AbstractC0612r) interfaceC2545f;
                }
                return null;
            case 12:
                Throwable th = ((C2054N) obj).f7123c;
                if (th != null) {
                    Log.e("IN_APP_PURCHASE", "userSelectedalternativeBilling handler error: " + th);
                }
                return C2246m.f7694a;
            case 13:
                Throwable th2 = ((C2054N) obj).f7123c;
                if (th2 != null) {
                    Log.e("IN_APP_PURCHASE", "onBillingServiceDisconnected handler error: " + th2);
                }
                return C2246m.f7694a;
            default:
                Throwable th3 = ((C2054N) obj).f7123c;
                if (th3 != null) {
                    Log.e("IN_APP_PURCHASE", "onPurchaseUpdated handler error: " + th3);
                }
                return C2246m.f7694a;
        }
    }
}
