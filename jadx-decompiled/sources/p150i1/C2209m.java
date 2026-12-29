package p150i1;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import p010C.C0051g;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: i1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2209m extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f7619j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2173L f7620k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2209m(C2173L c2173l, int i4) {
        super(0);
        this.f7619j = i4;
        this.f7620k = c2173l;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() throws IOException {
        switch (this.f7619j) {
            case 0:
                return ((C2180T) this.f7620k.f7507r.getValue()).f7536b;
            default:
                C2177P c2177p = this.f7620k.f7498i;
                File canonicalFile = ((File) c2177p.f7521b.mo135a()).getCanonicalFile();
                synchronized (C2177P.f7519d) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = C2177P.f7518c;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    AbstractC3284h.m5897d(absolutePath, "path");
                    linkedHashSet.add(absolutePath);
                }
                return new C2180T(canonicalFile, (C2196e0) c2177p.f7520a.mo64h(canonicalFile), new C0051g(13, canonicalFile));
        }
    }
}
