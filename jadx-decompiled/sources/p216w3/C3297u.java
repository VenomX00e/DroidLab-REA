package p216w3;

/* JADX INFO: renamed from: w3.u */
/* JADX INFO: loaded from: classes.dex */
public final class C3297u {
    /* JADX INFO: renamed from: a */
    public static String m5906a(InterfaceC3281e interfaceC3281e) {
        String string = interfaceC3281e.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
