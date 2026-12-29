package p080R0;

import android.app.Person;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p072P0.AbstractC1201D;
import p072P0.AbstractC1202E;
import p072P0.C1203F;
import p092U0.AbstractC1405b;

/* JADX INFO: renamed from: R0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1310b {

    /* JADX INFO: renamed from: a */
    public Context f4750a;

    /* JADX INFO: renamed from: b */
    public String f4751b;

    /* JADX INFO: renamed from: c */
    public Intent[] f4752c;

    /* JADX INFO: renamed from: d */
    public String f4753d;

    /* JADX INFO: renamed from: e */
    public String f4754e;

    /* JADX INFO: renamed from: f */
    public IconCompat f4755f;

    /* JADX INFO: renamed from: g */
    public C1203F[] f4756g;

    /* JADX INFO: renamed from: h */
    public boolean f4757h;

    /* JADX INFO: renamed from: i */
    public PersistableBundle f4758i;

    /* JADX INFO: renamed from: a */
    public final ShortcutInfo m2354a() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f4750a, this.f4751b).setShortLabel(this.f4753d).setIntents(this.f4752c);
        intents.setIcon(AbstractC1405b.m2500f(this.f4755f, this.f4750a));
        if (!TextUtils.isEmpty(this.f4754e)) {
            intents.setLongLabel(this.f4754e);
        }
        if (!TextUtils.isEmpty(null)) {
            intents.setDisabledMessage(null);
        }
        int i4 = 0;
        intents.setRank(0);
        PersistableBundle persistableBundle = this.f4758i;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            C1203F[] c1203fArr = this.f4756g;
            if (c1203fArr != null && c1203fArr.length > 0) {
                int length = c1203fArr.length;
                Person[] personArr = new Person[length];
                while (i4 < length) {
                    C1203F c1203f = this.f4756g[i4];
                    c1203f.getClass();
                    personArr[i4] = AbstractC1202E.m2152b(c1203f);
                    i4++;
                }
                intents.setPersons(personArr);
            }
            intents.setLongLived(this.f4757h);
        } else {
            if (this.f4758i == null) {
                this.f4758i = new PersistableBundle();
            }
            C1203F[] c1203fArr2 = this.f4756g;
            if (c1203fArr2 != null && c1203fArr2.length > 0) {
                this.f4758i.putInt("extraPersonCount", c1203fArr2.length);
                while (i4 < this.f4756g.length) {
                    PersistableBundle persistableBundle2 = this.f4758i;
                    StringBuilder sb = new StringBuilder("extraPerson_");
                    int i5 = i4 + 1;
                    sb.append(i5);
                    String string = sb.toString();
                    C1203F c1203f2 = this.f4756g[i4];
                    c1203f2.getClass();
                    persistableBundle2.putPersistableBundle(string, AbstractC1201D.m2150b(c1203f2));
                    i4 = i5;
                }
            }
            this.f4758i.putBoolean("extraLongLived", this.f4757h);
            intents.setExtras(this.f4758i);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC1309a.m2353a(intents);
        }
        return intents.build();
    }
}
