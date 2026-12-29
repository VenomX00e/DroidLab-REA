package p098W0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: W0.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1433f {
    /* JADX INFO: renamed from: a */
    public static LocaleList m2540a(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    /* JADX INFO: renamed from: b */
    public static LocaleList m2541b() {
        return LocaleList.getAdjustedDefault();
    }

    /* JADX INFO: renamed from: c */
    public static LocaleList m2542c() {
        return LocaleList.getDefault();
    }
}
