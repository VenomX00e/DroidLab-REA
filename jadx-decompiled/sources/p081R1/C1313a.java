package p081R1;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p077Q1.C1265b;
import p089T1.InterfaceC1388l;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: R1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1313a implements InterfaceC1388l {

    /* JADX INFO: renamed from: c */
    public static final String f4763c;

    /* JADX INFO: renamed from: d */
    public static final Set f4764d;

    /* JADX INFO: renamed from: e */
    public static final C1313a f4765e;

    /* JADX INFO: renamed from: a */
    public final String f4766a;

    /* JADX INFO: renamed from: b */
    public final String f4767b;

    static {
        String strM6013H = AbstractC3457a.m6013H("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f4763c = strM6013H;
        AbstractC3457a.m6013H("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        AbstractC3457a.m6013H("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f4764d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C1265b("proto"), new C1265b("json"))));
        f4765e = new C1313a(strM6013H, null);
    }

    public C1313a(String str, String str2) {
        this.f4766a = str;
        this.f4767b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C1313a m2402a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C1313a(str2, str3);
    }
}
