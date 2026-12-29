package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p092U0.AbstractC1405b;
import p159k1.C2412i;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f5847k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f5848a;

    /* JADX INFO: renamed from: b */
    public Object f5849b;

    /* JADX INFO: renamed from: c */
    public byte[] f5850c;

    /* JADX INFO: renamed from: d */
    public Parcelable f5851d;

    /* JADX INFO: renamed from: e */
    public int f5852e;

    /* JADX INFO: renamed from: f */
    public int f5853f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f5854g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f5855h;

    /* JADX INFO: renamed from: i */
    public String f5856i;

    /* JADX INFO: renamed from: j */
    public String f5857j;

    public IconCompat() {
        this.f5848a = -1;
        this.f5850c = null;
        this.f5851d = null;
        this.f5852e = 0;
        this.f5853f = 0;
        this.f5854g = null;
        this.f5855h = f5847k;
        this.f5856i = null;
    }

    /* JADX INFO: renamed from: a */
    public static IconCompat m3305a(int i4, String str) {
        str.getClass();
        if (i4 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f5852e = i4;
        iconCompat.f5849b = str;
        iconCompat.f5857j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: b */
    public final int m3306b() {
        int i4 = this.f5848a;
        if (i4 == -1) {
            return AbstractC1405b.m2495a(this.f5849b);
        }
        if (i4 == 2) {
            return this.f5852e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* JADX INFO: renamed from: c */
    public final Uri m3307c() {
        int i4 = this.f5848a;
        if (i4 == -1) {
            return AbstractC1405b.m2498d(this.f5849b);
        }
        if (i4 == 4 || i4 == 6) {
            return Uri.parse((String) this.f5849b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX INFO: renamed from: d */
    public final InputStream m3308d(Context context) {
        Uri uriM3307c = m3307c();
        String scheme = uriM3307c.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM3307c);
            } catch (Exception e2) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriM3307c, e2);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f5849b));
        } catch (FileNotFoundException e4) {
            Log.w("IconCompat", "Unable to load image from path: " + uriM3307c, e4);
            return null;
        }
    }

    public final String toString() {
        String str;
        if (this.f5848a == -1) {
            return String.valueOf(this.f5849b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f5848a) {
            case 1:
                str = "BITMAP";
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                str = "RESOURCE";
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                str = "DATA";
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                str = "URI";
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                str = "BITMAP_MASKABLE";
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f5848a) {
            case 1:
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                sb.append(" size=");
                sb.append(((Bitmap) this.f5849b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f5849b).getHeight());
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                sb.append(" pkg=");
                sb.append(this.f5857j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m3306b())));
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                sb.append(" len=");
                sb.append(this.f5852e);
                if (this.f5853f != 0) {
                    sb.append(" off=");
                    sb.append(this.f5853f);
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                sb.append(" uri=");
                sb.append(this.f5849b);
                break;
        }
        if (this.f5854g != null) {
            sb.append(" tint=");
            sb.append(this.f5854g);
        }
        if (this.f5855h != f5847k) {
            sb.append(" mode=");
            sb.append(this.f5855h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i4) {
        this.f5850c = null;
        this.f5851d = null;
        this.f5852e = 0;
        this.f5853f = 0;
        this.f5854g = null;
        this.f5855h = f5847k;
        this.f5856i = null;
        this.f5848a = i4;
    }
}
