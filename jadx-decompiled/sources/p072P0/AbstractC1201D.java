package p072P0;

import android.os.PersistableBundle;

/* JADX INFO: renamed from: P0.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1201D {
    /* JADX INFO: renamed from: a */
    public static C1203F m2149a(PersistableBundle persistableBundle) {
        String string = persistableBundle.getString("name");
        String string2 = persistableBundle.getString("uri");
        String string3 = persistableBundle.getString("key");
        boolean z4 = persistableBundle.getBoolean("isBot");
        boolean z5 = persistableBundle.getBoolean("isImportant");
        C1203F c1203f = new C1203F();
        c1203f.f4455a = string;
        c1203f.f4456b = null;
        c1203f.f4457c = string2;
        c1203f.f4458d = string3;
        c1203f.f4459e = z4;
        c1203f.f4460f = z5;
        return c1203f;
    }

    /* JADX INFO: renamed from: b */
    public static PersistableBundle m2150b(C1203F c1203f) {
        PersistableBundle persistableBundle = new PersistableBundle();
        CharSequence charSequence = c1203f.f4455a;
        persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
        persistableBundle.putString("uri", c1203f.f4457c);
        persistableBundle.putString("key", c1203f.f4458d);
        persistableBundle.putBoolean("isBot", c1203f.f4459e);
        persistableBundle.putBoolean("isImportant", c1203f.f4460f);
        return persistableBundle;
    }
}
