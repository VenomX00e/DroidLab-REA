package p023E2;

import p184p3.C2688a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: E2.w */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0430w {

    /* JADX INFO: renamed from: i */
    public static final EnumC0430w f2117i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0430w f2118j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0430w f2119k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC0430w[] f2120l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ C2688a f2121m;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0430w EF0;

    static {
        EnumC0430w enumC0430w = new EnumC0430w("FLIP", 0);
        EnumC0430w enumC0430w2 = new EnumC0430w("ZOOM", 1);
        f2117i = enumC0430w2;
        EnumC0430w enumC0430w3 = new EnumC0430w("EXPOSURE", 2);
        f2118j = enumC0430w3;
        EnumC0430w enumC0430w4 = new EnumC0430w("STYLE", 3);
        f2119k = enumC0430w4;
        EnumC0430w[] enumC0430wArr = {enumC0430w, enumC0430w2, enumC0430w3, enumC0430w4, new EnumC0430w("CAPTURE", 4)};
        f2120l = enumC0430wArr;
        f2121m = new C2688a(enumC0430wArr);
    }

    public static EnumC0430w valueOf(String str) {
        return (EnumC0430w) Enum.valueOf(EnumC0430w.class, str);
    }

    public static EnumC0430w[] values() {
        return (EnumC0430w[]) f2120l.clone();
    }
}
