package p076Q0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: renamed from: Q0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1259a {
    /* JADX INFO: renamed from: a */
    public static File m2253a(Context context) {
        return context.getCodeCacheDir();
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m2254b(Context context, int i4) {
        return context.getDrawable(i4);
    }

    /* JADX INFO: renamed from: c */
    public static File m2255c(Context context) {
        return context.getNoBackupFilesDir();
    }
}
