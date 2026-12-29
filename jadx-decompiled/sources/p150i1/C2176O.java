package p150i1;

import java.io.File;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: i1.O */
/* JADX INFO: loaded from: classes.dex */
public final class C2176O extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public static final C2176O f7517j = new C2176O(1);

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        File file = (File) obj;
        AbstractC3284h.m5898e(file, "it");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        AbstractC3284h.m5897d(absolutePath, "file.canonicalFile.absolutePath");
        return new C2196e0(absolutePath);
    }
}
