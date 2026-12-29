package p073P1;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: renamed from: P1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1231a implements FilenameFilter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f4506a;

    public C1231a(String str) {
        this.f4506a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.f4506a);
    }
}
