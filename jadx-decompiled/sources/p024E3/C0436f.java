package p024E3;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p011C0.C0072s;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0436f implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Pattern f2138i;

    public C0436f(String str) {
        Pattern patternCompile = Pattern.compile(str);
        AbstractC3284h.m5897d(patternCompile, "compile(...)");
        this.f2138i = patternCompile;
    }

    /* JADX INFO: renamed from: a */
    public static C0072s m1003a(C0436f c0436f, String str) {
        c0436f.getClass();
        AbstractC3284h.m5898e(str, "input");
        Matcher matcher = c0436f.f2138i.matcher(str);
        AbstractC3284h.m5897d(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new C0072s(matcher, str);
        }
        return null;
    }

    public final String toString() {
        String string = this.f2138i.toString();
        AbstractC3284h.m5897d(string, "toString(...)");
        return string;
    }
}
