package p024E3;

import java.nio.charset.Charset;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0431a {

    /* JADX INFO: renamed from: a */
    public static final Charset f2122a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        AbstractC3284h.m5897d(charsetForName, "forName(...)");
        f2122a = charsetForName;
        AbstractC3284h.m5897d(Charset.forName("UTF-16"), "forName(...)");
        AbstractC3284h.m5897d(Charset.forName("UTF-16BE"), "forName(...)");
        AbstractC3284h.m5897d(Charset.forName("UTF-16LE"), "forName(...)");
        AbstractC3284h.m5897d(Charset.forName("US-ASCII"), "forName(...)");
        AbstractC3284h.m5897d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
