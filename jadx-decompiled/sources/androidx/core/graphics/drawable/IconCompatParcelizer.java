package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p017D1.AbstractC0154b;
import p017D1.C0155c;
import p159k1.C2412i;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC0154b abstractC0154b) {
        IconCompat iconCompat = new IconCompat();
        int i4 = iconCompat.f5848a;
        if (abstractC0154b.mo434e(1)) {
            i4 = ((C0155c) abstractC0154b).f422e.readInt();
        }
        iconCompat.f5848a = i4;
        byte[] bArr = iconCompat.f5850c;
        if (abstractC0154b.mo434e(2)) {
            Parcel parcel = ((C0155c) abstractC0154b).f422e;
            int i5 = parcel.readInt();
            if (i5 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i5];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f5850c = bArr;
        iconCompat.f5851d = abstractC0154b.m435f(iconCompat.f5851d, 3);
        int i6 = iconCompat.f5852e;
        if (abstractC0154b.mo434e(4)) {
            i6 = ((C0155c) abstractC0154b).f422e.readInt();
        }
        iconCompat.f5852e = i6;
        int i7 = iconCompat.f5853f;
        if (abstractC0154b.mo434e(5)) {
            i7 = ((C0155c) abstractC0154b).f422e.readInt();
        }
        iconCompat.f5853f = i7;
        iconCompat.f5854g = (ColorStateList) abstractC0154b.m435f(iconCompat.f5854g, 6);
        String string = iconCompat.f5856i;
        if (abstractC0154b.mo434e(7)) {
            string = ((C0155c) abstractC0154b).f422e.readString();
        }
        iconCompat.f5856i = string;
        String string2 = iconCompat.f5857j;
        if (abstractC0154b.mo434e(8)) {
            string2 = ((C0155c) abstractC0154b).f422e.readString();
        }
        iconCompat.f5857j = string2;
        iconCompat.f5855h = PorterDuff.Mode.valueOf(iconCompat.f5856i);
        switch (iconCompat.f5848a) {
            case -1:
                Parcelable parcelable = iconCompat.f5851d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f5849b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                Parcelable parcelable2 = iconCompat.f5851d;
                if (parcelable2 != null) {
                    iconCompat.f5849b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f5850c;
                iconCompat.f5849b = bArr3;
                iconCompat.f5848a = 3;
                iconCompat.f5852e = 0;
                iconCompat.f5853f = bArr3.length;
                return iconCompat;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = new String(iconCompat.f5850c, Charset.forName("UTF-16"));
                iconCompat.f5849b = str;
                if (iconCompat.f5848a == 2 && iconCompat.f5857j == null) {
                    iconCompat.f5857j = str.split(":", -1)[0];
                }
                return iconCompat;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                iconCompat.f5849b = iconCompat.f5850c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC0154b abstractC0154b) {
        abstractC0154b.getClass();
        iconCompat.f5856i = iconCompat.f5855h.name();
        switch (iconCompat.f5848a) {
            case -1:
                iconCompat.f5851d = (Parcelable) iconCompat.f5849b;
                break;
            case 1:
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                iconCompat.f5851d = (Parcelable) iconCompat.f5849b;
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                iconCompat.f5850c = ((String) iconCompat.f5849b).getBytes(Charset.forName("UTF-16"));
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                iconCompat.f5850c = (byte[]) iconCompat.f5849b;
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                iconCompat.f5850c = iconCompat.f5849b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i4 = iconCompat.f5848a;
        if (-1 != i4) {
            abstractC0154b.mo437h(1);
            ((C0155c) abstractC0154b).f422e.writeInt(i4);
        }
        byte[] bArr = iconCompat.f5850c;
        if (bArr != null) {
            abstractC0154b.mo437h(2);
            Parcel parcel = ((C0155c) abstractC0154b).f422e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f5851d;
        if (parcelable != null) {
            abstractC0154b.mo437h(3);
            ((C0155c) abstractC0154b).f422e.writeParcelable(parcelable, 0);
        }
        int i5 = iconCompat.f5852e;
        if (i5 != 0) {
            abstractC0154b.mo437h(4);
            ((C0155c) abstractC0154b).f422e.writeInt(i5);
        }
        int i6 = iconCompat.f5853f;
        if (i6 != 0) {
            abstractC0154b.mo437h(5);
            ((C0155c) abstractC0154b).f422e.writeInt(i6);
        }
        ColorStateList colorStateList = iconCompat.f5854g;
        if (colorStateList != null) {
            abstractC0154b.mo437h(6);
            ((C0155c) abstractC0154b).f422e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f5856i;
        if (str != null) {
            abstractC0154b.mo437h(7);
            ((C0155c) abstractC0154b).f422e.writeString(str);
        }
        String str2 = iconCompat.f5857j;
        if (str2 != null) {
            abstractC0154b.mo437h(8);
            ((C0155c) abstractC0154b).f422e.writeString(str2);
        }
    }
}
