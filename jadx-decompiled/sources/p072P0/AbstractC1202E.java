package p072P0;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;
import p092U0.AbstractC1405b;

/* JADX INFO: renamed from: P0.E */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1202E {
    /* JADX INFO: renamed from: a */
    public static C1203F m2151a(Person person) {
        IconCompat iconCompatM3305a;
        CharSequence name = person.getName();
        if (person.getIcon() != null) {
            Icon icon = person.getIcon();
            PorterDuff.Mode mode = IconCompat.f5847k;
            icon.getClass();
            int iM2497c = AbstractC1405b.m2497c(icon);
            if (iM2497c == 2) {
                iconCompatM3305a = IconCompat.m3305a(AbstractC1405b.m2495a(icon), AbstractC1405b.m2496b(icon));
            } else if (iM2497c == 4) {
                Uri uriM2498d = AbstractC1405b.m2498d(icon);
                uriM2498d.getClass();
                String string = uriM2498d.toString();
                string.getClass();
                iconCompatM3305a = new IconCompat(4);
                iconCompatM3305a.f5849b = string;
            } else if (iM2497c != 6) {
                iconCompatM3305a = new IconCompat(-1);
                iconCompatM3305a.f5849b = icon;
            } else {
                Uri uriM2498d2 = AbstractC1405b.m2498d(icon);
                uriM2498d2.getClass();
                String string2 = uriM2498d2.toString();
                string2.getClass();
                iconCompatM3305a = new IconCompat(6);
                iconCompatM3305a.f5849b = string2;
            }
        } else {
            iconCompatM3305a = null;
        }
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        C1203F c1203f = new C1203F();
        c1203f.f4455a = name;
        c1203f.f4456b = iconCompatM3305a;
        c1203f.f4457c = uri;
        c1203f.f4458d = key;
        c1203f.f4459e = zIsBot;
        c1203f.f4460f = zIsImportant;
        return c1203f;
    }

    /* JADX INFO: renamed from: b */
    public static Person m2152b(C1203F c1203f) {
        Person.Builder name = new Person.Builder().setName(c1203f.f4455a);
        IconCompat iconCompat = c1203f.f4456b;
        Icon iconM2500f = null;
        if (iconCompat != null) {
            iconCompat.getClass();
            iconM2500f = AbstractC1405b.m2500f(iconCompat, null);
        }
        return name.setIcon(iconM2500f).setUri(c1203f.f4457c).setKey(c1203f.f4458d).setBot(c1203f.f4459e).setImportant(c1203f.f4460f).build();
    }
}
