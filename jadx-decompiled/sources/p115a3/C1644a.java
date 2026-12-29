package p115a3;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;
import p011C0.C0072s;
import p106Y2.C1496k;
import p110Z2.C1530i;

/* JADX INFO: renamed from: a3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1644a {

    /* JADX INFO: renamed from: a */
    public final C0072s f5512a;

    /* JADX INFO: renamed from: b */
    public final Context f5513b;

    public C1644a(Context context, C0072s c0072s) {
        C1496k c1496k = new C1496k(13, this);
        this.f5513b = context;
        this.f5512a = c0072s;
        c0072s.f201k = c1496k;
    }

    /* JADX INFO: renamed from: a */
    public static Locale m3211a(String str) {
        Locale.Builder builder = new Locale.Builder();
        String[] strArrSplit = str.replace('_', '-').split("-");
        builder.setLanguage(strArrSplit[0]);
        int i4 = 1;
        if (strArrSplit.length > 1 && strArrSplit[1].length() == 4) {
            builder.setScript(strArrSplit[1]);
            i4 = 2;
        }
        if (strArrSplit.length > i4 && strArrSplit[i4].length() >= 2 && strArrSplit[i4].length() <= 3) {
            builder.setRegion(strArrSplit[i4]);
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: b */
    public final void m3212b(Configuration configuration) {
        ArrayList arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        int size = locales.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(locales.get(i5));
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i4 < size2) {
            Object obj = arrayList.get(i4);
            i4++;
            Locale locale = (Locale) obj;
            locale.getLanguage();
            locale.getCountry();
            locale.getVariant();
            arrayList2.add(locale.getLanguage());
            arrayList2.add(locale.getCountry());
            arrayList2.add(locale.getScript());
            arrayList2.add(locale.getVariant());
        }
        ((C1530i) this.f5512a.f200j).m2770a("setLocale", arrayList2, null);
    }
}
