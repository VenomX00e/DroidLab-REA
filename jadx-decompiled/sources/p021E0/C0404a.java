package p021E0;

import java.util.Locale;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0404a {

    /* JADX INFO: renamed from: a */
    public final Locale f1964a;

    public C0404a(Locale locale) {
        this.f1964a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0404a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC3284h.m5894a(this.f1964a.toLanguageTag(), ((C0404a) obj).f1964a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f1964a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f1964a.toLanguageTag();
    }
}
