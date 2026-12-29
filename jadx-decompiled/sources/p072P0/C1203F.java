package p072P0;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;
import p159k1.C2412i;

/* JADX INFO: renamed from: P0.F */
/* JADX INFO: loaded from: classes.dex */
public final class C1203F {

    /* JADX INFO: renamed from: a */
    public CharSequence f4455a;

    /* JADX INFO: renamed from: b */
    public IconCompat f4456b;

    /* JADX INFO: renamed from: c */
    public String f4457c;

    /* JADX INFO: renamed from: d */
    public String f4458d;

    /* JADX INFO: renamed from: e */
    public boolean f4459e;

    /* JADX INFO: renamed from: f */
    public boolean f4460f;

    /* JADX INFO: renamed from: a */
    public final Bundle m2153a() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("name", this.f4455a);
        IconCompat iconCompat = this.f4456b;
        if (iconCompat != null) {
            iconCompat.getClass();
            bundle = new Bundle();
            switch (iconCompat.f5848a) {
                case -1:
                    bundle.putParcelable("obj", (Parcelable) iconCompat.f5849b);
                    break;
                case 0:
                default:
                    throw new IllegalArgumentException("Invalid icon");
                case 1:
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    bundle.putParcelable("obj", (Bitmap) iconCompat.f5849b);
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    bundle.putString("obj", (String) iconCompat.f5849b);
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    bundle.putByteArray("obj", (byte[]) iconCompat.f5849b);
                    break;
            }
            bundle.putInt("type", iconCompat.f5848a);
            bundle.putInt("int1", iconCompat.f5852e);
            bundle.putInt("int2", iconCompat.f5853f);
            bundle.putString("string1", iconCompat.f5857j);
            ColorStateList colorStateList = iconCompat.f5854g;
            if (colorStateList != null) {
                bundle.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f5855h;
            if (mode != IconCompat.f5847k) {
                bundle.putString("tint_mode", mode.name());
            }
        } else {
            bundle = null;
        }
        bundle2.putBundle("icon", bundle);
        bundle2.putString("uri", this.f4457c);
        bundle2.putString("key", this.f4458d);
        bundle2.putBoolean("isBot", this.f4459e);
        bundle2.putBoolean("isImportant", this.f4460f);
        return bundle2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1203F)) {
            return false;
        }
        C1203F c1203f = (C1203F) obj;
        String str = this.f4458d;
        String str2 = c1203f.f4458d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.f4455a), Objects.toString(c1203f.f4455a)) && Objects.equals(this.f4457c, c1203f.f4457c) && Boolean.valueOf(this.f4459e).equals(Boolean.valueOf(c1203f.f4459e)) && Boolean.valueOf(this.f4460f).equals(Boolean.valueOf(c1203f.f4460f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f4458d;
        return str != null ? str.hashCode() : Objects.hash(this.f4455a, this.f4457c, Boolean.valueOf(this.f4459e), Boolean.valueOf(this.f4460f));
    }
}
