package p031G0;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p021E0.C0404a;
import p021E0.C0405b;
import p026F0.C0451f;
import p156j3.AbstractC2351n;

/* JADX INFO: renamed from: G0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0628a {

    /* JADX INFO: renamed from: a */
    public static final C0628a f2616a = new C0628a();

    /* JADX INFO: renamed from: a */
    public final Object m1225a(C0405b c0405b) {
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(c0405b));
        Iterator it = c0405b.f1966i.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0404a) it.next()).f1964a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    /* JADX INFO: renamed from: b */
    public final void m1226b(C0451f c0451f, C0405b c0405b) {
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(c0405b));
        Iterator it = c0405b.f1966i.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0404a) it.next()).f1964a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        c0451f.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
