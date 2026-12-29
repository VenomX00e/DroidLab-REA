package p003A2;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p225y2.InterfaceC3455f;
import p225y2.InterfaceC3456g;

/* JADX INFO: renamed from: A2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0021d implements InterfaceC3455f {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f44a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f44a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        ((InterfaceC3456g) obj2).mo32c(f44a.format((Date) obj));
    }
}
