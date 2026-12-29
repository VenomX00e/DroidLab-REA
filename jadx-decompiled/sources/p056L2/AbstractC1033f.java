package p056L2;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p002A1.C0017c;
import p005B.AbstractC0025a;
import p018D2.C0346r1;
import p024E3.AbstractC0437g;
import p076Q0.AbstractC1259a;
import p080R0.AbstractC1312d;
import p088T0.C1372f;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: L2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1033f {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f3881a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static void m1895a() {
        f3881a.clear();
    }

    /* JADX WARN: Code duplicated, block: B:91:0x03b6  */
    /* JADX INFO: renamed from: b */
    public static Bitmap m1896b(Context context, int i4, int i5, String str) {
        JSONObject jSONObject;
        EnumC1030c enumC1030cValueOf;
        EnumC1028a enumC1028aValueOf;
        int iM1902h;
        EnumC1029b enumC1029bValueOf;
        int i6;
        String str2;
        int i7;
        float f;
        String str3;
        EnumC1030c enumC1030c;
        boolean z4;
        JSONObject jSONObjectOptJSONObject;
        int iArgb;
        String str4;
        int i8;
        boolean z5;
        int i9;
        int i10;
        float f4;
        boolean z6;
        String str5;
        boolean z7;
        EnumC1030c enumC1030c2 = EnumC1030c.f3871i;
        AbstractC3284h.m5898e(context, "ctx");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4 < 2 ? 2 : i4, i5 < 2 ? 2 : i5, Bitmap.Config.ARGB_8888);
        AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("shape", "SQUIRCLE");
        AbstractC3284h.m5897d(strOptString, "optString(...)");
        String upperCase = strOptString.toUpperCase(Locale.ROOT);
        AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
        try {
            enumC1030cValueOf = EnumC1030c.valueOf(upperCase);
        } catch (Exception unused2) {
            enumC1030cValueOf = enumC1030c2;
        }
        String strOptString2 = jSONObject.optString("bgStyle", "ACCENT");
        AbstractC3284h.m5897d(strOptString2, "optString(...)");
        String upperCase2 = strOptString2.toUpperCase(Locale.ROOT);
        AbstractC3284h.m5897d(upperCase2, "toUpperCase(...)");
        try {
            enumC1028aValueOf = EnumC1028a.valueOf(upperCase2);
        } catch (Exception unused3) {
            enumC1028aValueOf = EnumC1028a.f3866j;
        }
        String strOptString3 = jSONObject.optString("accentColor", "#FF0033");
        AbstractC3284h.m5897d(strOptString3, "optString(...)");
        int iM1902h2 = m1902h(-65485, strOptString3);
        boolean zOptBoolean = jSONObject.optBoolean("showSlotBg", true);
        String strOptString4 = jSONObject.optString("slotBgColor", "#22FFFFFF");
        if (zOptBoolean) {
            AbstractC3284h.m5895b(strOptString4);
            iM1902h = m1902h(872415231, strOptString4);
        } else {
            iM1902h = 0;
        }
        float fOptDouble = (float) jSONObject.optDouble("bgAlpha", 0.92d);
        EnumC1030c enumC1030cValueOf2 = enumC1030c2;
        float fM6058o = AbstractC3457a.m6058o((float) jSONObject.optDouble("iconScale", 1.0d), 0.5f, 1.4f);
        String str6 = "";
        String strOptString5 = jSONObject.optString("iconPack", "");
        boolean zOptBoolean2 = jSONObject.optBoolean("mono", false);
        String strOptString6 = jSONObject.optString("layoutType", "regularGrid");
        String strOptString7 = jSONObject.optString("mode", "GRID");
        AbstractC3284h.m5897d(strOptString7, "optString(...)");
        String upperCase3 = strOptString7.toUpperCase(Locale.ROOT);
        AbstractC3284h.m5897d(upperCase3, "toUpperCase(...)");
        try {
            enumC1029bValueOf = EnumC1029b.valueOf(upperCase3);
        } catch (Exception unused4) {
            enumC1029bValueOf = EnumC1029b.f3868i;
        }
        String strOptString8 = jSONObject.optString("tileShape", "SQUIRCLE");
        AbstractC3284h.m5897d(strOptString8, "optString(...)");
        String upperCase4 = strOptString8.toUpperCase(Locale.ROOT);
        AbstractC3284h.m5897d(upperCase4, "toUpperCase(...)");
        try {
            enumC1030cValueOf2 = EnumC1030c.valueOf(upperCase4);
        } catch (Exception unused5) {
        }
        float fMin = Math.min(i4, i5) * 0.015f;
        float f5 = i4;
        float f6 = 2;
        float f7 = fMin * f6;
        float f8 = f5 - f7;
        float f9 = i5;
        Path pathM2359E = AbstractC1312d.m2359E(enumC1030cValueOf, f8, f9 - f7);
        pathM2359E.offset(fMin, fMin);
        Paint paint = new Paint(1);
        paint.setColor(m1901g(context, enumC1028aValueOf, iM1902h2, fOptDouble));
        canvas.drawPath(pathM2359E, paint);
        boolean zM1900f = m1900f(context, enumC1028aValueOf, iM1902h2, fOptDouble);
        canvas.save();
        canvas.clipPath(pathM2359E);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONArray jSONArray = jSONArrayOptJSONArray;
        boolean z8 = zM1900f;
        if (enumC1029bValueOf == EnumC1029b.f3869j) {
            AbstractC3284h.m5895b(strOptString5);
            int iMin = Math.min(jSONArray.length(), 9);
            if (iMin != 0) {
                float fMin2 = Math.min(i4, i5) * 0.52f;
                float f10 = fMin2 / 3;
                int i11 = (int) (0.75f * f10 * fM6058o);
                int i12 = (int) f10;
                if (i12 < 12) {
                    i12 = 12;
                }
                int iM6059p = AbstractC3457a.m6059p(i11, 12, i12);
                float f11 = (f5 - fMin2) / 2.0f;
                float f12 = (f9 - fMin2) / 2.0f;
                int i13 = 0;
                while (i13 < iMin) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i13);
                    if (jSONObjectOptJSONObject2 == null) {
                        i9 = i13;
                        i10 = iMin;
                        f4 = f12;
                        z6 = zOptBoolean2;
                        str5 = str6;
                        z7 = z8;
                    } else {
                        String strOptString9 = jSONObjectOptJSONObject2.optString("type", "app");
                        String strOptString10 = jSONObjectOptJSONObject2.optString("value", str6);
                        String strOptString11 = jSONObjectOptJSONObject2.optString("label", str6);
                        AbstractC3284h.m5895b(strOptString9);
                        AbstractC3284h.m5895b(strOptString10);
                        AbstractC3284h.m5895b(strOptString11);
                        i9 = i13;
                        i10 = iMin;
                        f4 = f12;
                        z6 = zOptBoolean2;
                        str5 = str6;
                        z7 = z8;
                        Drawable drawableM1899e = m1899e(context, strOptString9, strOptString10, strOptString11, z7, strOptString5);
                        if (drawableM1899e != null) {
                            float f13 = (f10 - iM6059p) / 2.0f;
                            canvas.drawBitmap(m1898d(drawableM1899e, iM6059p, z6, z7), ((i9 % 3) * f10) + f11 + f13, ((i9 / 3) * f10) + f4 + f13, (Paint) null);
                        }
                    }
                    i13 = i9 + 1;
                    z8 = z7;
                    zOptBoolean2 = z6;
                    str6 = str5;
                    f12 = f4;
                    iMin = i10;
                }
            }
        } else {
            boolean z9 = zOptBoolean2;
            boolean z10 = z8;
            boolean zM5894a = AbstractC3284h.m5894a(strOptString6, "radial");
            String str7 = "action";
            int i14 = iM1902h;
            if (zM5894a) {
                AbstractC3284h.m5895b(strOptString5);
                if (jSONArray.length() != 0) {
                    float f14 = f5 / 2.0f;
                    float f15 = f9 / 2.0f;
                    float fMin3 = Math.min(i4, i5) * 0.3f;
                    int iMin2 = Math.min(jSONArray.length(), 6);
                    float fMin4 = Math.min(i4, i5) * 0.22f;
                    int i15 = (int) (0.72f * fMin4 * fM6058o);
                    int i16 = (int) fMin4;
                    if (i16 < 12) {
                        i16 = 12;
                    }
                    int iM6059p2 = AbstractC3457a.m6059p(i15, 12, i16);
                    int i17 = 0;
                    while (i17 < iMin2) {
                        boolean z11 = z10;
                        double d3 = ((6.283185307179586d / ((double) iMin2)) * ((double) i17)) - 1.5707963267948966d;
                        double d4 = fMin3;
                        float f16 = fMin3;
                        int i18 = iMin2;
                        float fCos = f14 + ((float) (Math.cos(d3) * d4));
                        float fSin = f15 + ((float) (Math.sin(d3) * d4));
                        if (i14 != 0) {
                            int iArgb2 = z11 ? Color.argb(46, 255, 255, 255) : Color.argb(46, 0, 0, 0);
                            Paint paint2 = new Paint(1);
                            paint2.setColor(iArgb2);
                            paint2.setStyle(Paint.Style.FILL);
                            float f17 = fMin4 / 2.0f;
                            RectF rectF = new RectF(fCos - f17, fSin - f17, fCos + f17, fSin + f17);
                            Path pathM2359E2 = AbstractC1312d.m2359E(enumC1030cValueOf2, rectF.width(), rectF.height());
                            pathM2359E2.offset(rectF.left, rectF.top);
                            canvas.drawPath(pathM2359E2, paint2);
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i17);
                        if (jSONObjectOptJSONObject3 == null) {
                            i8 = i17;
                            str4 = str7;
                            z10 = z11;
                        } else {
                            String strOptString12 = jSONObjectOptJSONObject3.optString("type", str7);
                            int i19 = i17;
                            String strOptString13 = jSONObjectOptJSONObject3.optString("value", "");
                            String strOptString14 = jSONObjectOptJSONObject3.optString("label", "");
                            AbstractC3284h.m5895b(strOptString12);
                            AbstractC3284h.m5895b(strOptString13);
                            AbstractC3284h.m5895b(strOptString14);
                            str4 = str7;
                            i8 = i19;
                            z10 = z11;
                            Drawable drawableM1899e2 = m1899e(context, strOptString12, strOptString13, strOptString14, z10, strOptString5);
                            if (drawableM1899e2 != null) {
                                z5 = z9;
                                float f18 = iM6059p2 / 2.0f;
                                canvas.drawBitmap(m1898d(drawableM1899e2, iM6059p2, z5, z10), fCos - f18, fSin - f18, (Paint) null);
                            }
                            i17 = i8 + 1;
                            str7 = str4;
                            f14 = f14;
                            iMin2 = i18;
                            z9 = z5;
                            fMin3 = f16;
                        }
                        z5 = z9;
                        i17 = i8 + 1;
                        str7 = str4;
                        f14 = f14;
                        iMin2 = i18;
                        z9 = z5;
                        fMin3 = f16;
                    }
                }
            } else {
                String str8 = "action";
                boolean z12 = z9;
                int iM6059p3 = AbstractC3457a.m6059p(jSONObject.optInt("rows", 2), 1, 3);
                int iM6059p4 = AbstractC3457a.m6059p(jSONObject.optInt("cols", 2), 1, 3);
                AbstractC3284h.m5895b(strOptString5);
                float f19 = f5 * 0.11f;
                float f20 = f9 * 0.11f;
                float fMin5 = Math.min(i4, i5) * 0.04f;
                float f21 = f9 - (f6 * f20);
                float f22 = ((f5 - (f19 * f6)) - ((iM6059p4 - 1) * fMin5)) / iM6059p4;
                float f23 = (f21 - ((iM6059p3 - 1) * fMin5)) / iM6059p3;
                int i20 = 0;
                int i21 = 0;
                while (i20 < iM6059p3) {
                    int i22 = i21;
                    int i23 = 0;
                    while (i23 < iM6059p4) {
                        int i24 = iM6059p3;
                        float f24 = ((f22 + fMin5) * i23) + f19;
                        int i25 = i23;
                        float f25 = ((f23 + fMin5) * i20) + f20;
                        int i26 = iM6059p4;
                        int i27 = i20;
                        boolean z13 = z10;
                        RectF rectF2 = new RectF(f24, f25, f24 + f22, f25 + f23);
                        boolean z14 = i22 < jSONArray.length();
                        if (i14 != 0) {
                            if (z13) {
                                iArgb = z14 ? Color.argb(46, 255, 255, 255) : i14;
                            } else if (z14) {
                                iArgb = Color.argb(46, 0, 0, 0);
                            }
                            Paint paint3 = new Paint(1);
                            paint3.setColor(iArgb);
                            paint3.setStyle(Paint.Style.FILL);
                            Path pathM2359E3 = AbstractC1312d.m2359E(enumC1030cValueOf2, rectF2.width(), rectF2.height());
                            pathM2359E3.offset(rectF2.left, rectF2.top);
                            canvas.drawPath(pathM2359E3, paint3);
                        }
                        if (i22 >= jSONArray.length() || (jSONObjectOptJSONObject = jSONArray.optJSONObject(i22)) == null) {
                            String str9 = strOptString5;
                            i6 = i22;
                            str2 = str9;
                            i7 = i27;
                            f = f23;
                            str3 = str8;
                            enumC1030c = enumC1030cValueOf2;
                            z4 = z12;
                            z10 = z13;
                        } else {
                            String strOptString15 = jSONObjectOptJSONObject.optString("type", str8);
                            String strOptString16 = jSONObjectOptJSONObject.optString("value", "");
                            String strOptString17 = jSONObjectOptJSONObject.optString("label", "");
                            int iMin3 = (int) (Math.min(f22, f23) * 0.68f * fM6058o);
                            int iMin4 = (int) Math.min(f22, f23);
                            f = f23;
                            if (iMin4 < 12) {
                                iMin4 = 12;
                            }
                            int iM6059p5 = AbstractC3457a.m6059p(iMin3, 12, iMin4);
                            AbstractC3284h.m5895b(strOptString15);
                            AbstractC3284h.m5895b(strOptString16);
                            AbstractC3284h.m5895b(strOptString17);
                            String str10 = strOptString5;
                            i6 = i22;
                            str2 = str10;
                            i7 = i27;
                            str3 = str8;
                            enumC1030c = enumC1030cValueOf2;
                            z4 = z12;
                            z10 = z13;
                            Drawable drawableM1899e3 = m1899e(context, strOptString15, strOptString16, strOptString17, z10, str2);
                            if (drawableM1899e3 != null) {
                                float f26 = iM6059p5 / 2.0f;
                                canvas.drawBitmap(m1898d(drawableM1899e3, iM6059p5, z4, z10), rectF2.centerX() - f26, rectF2.centerY() - f26, (Paint) null);
                            }
                        }
                        int i28 = i6 + 1;
                        i23 = i25 + 1;
                        strOptString5 = str2;
                        z12 = z4;
                        str8 = str3;
                        i20 = i7;
                        iM6059p3 = i24;
                        enumC1030cValueOf2 = enumC1030c;
                        iM6059p4 = i26;
                        i22 = i28;
                        f23 = f;
                    }
                    i20++;
                    z12 = z12;
                    str8 = str8;
                    i21 = i22;
                    strOptString5 = strOptString5;
                }
            }
        }
        canvas.restore();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    public static BitmapDrawable m1897c(Context context, int i4, boolean z4) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
            AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint(1);
            paint.setColor(z4 ? -1 : -16777216);
            float f = 128;
            paint.setTextSize(0.78f * f);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.createFromAsset(context.getAssets(), "flutter_assets/fonts/MaterialIcons-Regular.otf"));
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float f4 = f / 2.0f;
            float f5 = f4 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f);
            char[] chars = Character.toChars(i4);
            AbstractC3284h.m5897d(chars, "toChars(...)");
            canvas.drawText(new String(chars), f4, f5, paint);
            return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m1898d(Drawable drawable, int i4, boolean z4, boolean z5) {
        int iM6059p = AbstractC3457a.m6059p(i4, 16, 256);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM6059p, iM6059p, Bitmap.Config.ARGB_8888);
        AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, iM6059p, iM6059p);
        if (!z4) {
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        if (z5) {
            colorMatrix.postConcat(new ColorMatrix(new float[]{1.4f, 0.0f, 0.0f, 0.0f, 40.0f, 0.0f, 1.4f, 0.0f, 0.0f, 40.0f, 0.0f, 0.0f, 1.4f, 0.0f, 40.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        }
        Paint paint = new Paint(1);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        int iSaveLayer = canvas.saveLayer(null, paint);
        drawable.draw(canvas);
        canvas.restoreToCount(iSaveLayer);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:212:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:305:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:349:0x0590  */
    /* JADX WARN: Code duplicated, block: B:410:0x065c  */
    /* JADX WARN: Code duplicated, block: B:413:0x0667  */
    /* JADX INFO: renamed from: e */
    public static Drawable m1899e(Context context, String str, String str2, String str3, boolean z4, String str4) {
        Drawable drawableM2254b;
        Integer num;
        String str5;
        BitmapDrawable bitmapDrawableM1897c;
        BitmapDrawable bitmapDrawableM1897c2;
        InputStream inputStreamOpen;
        List listM4591t;
        String upperCase;
        String strValueOf;
        String strValueOf2;
        Drawable drawableM2254b2;
        AbstractC3284h.m5898e(context, "context");
        if (str.equals("app")) {
            if (str2.length() == 0) {
                return AbstractC1259a.m2254b(context, R.drawable.sym_def_app_icon);
            }
            String strM59u = (str4.length() <= 0 || str4.equals("default")) ? str2 : AbstractC0025a.m59u(str4, ":", str2);
            ConcurrentHashMap concurrentHashMap = f3881a;
            Object obj = concurrentHashMap.get(strM59u);
            if (obj == null) {
                if (str4.length() <= 0 || str4.equals("default")) {
                    try {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
                        drawableM2254b2 = componentNameUnflattenFromString != null ? context.getPackageManager().getActivityIcon(componentNameUnflattenFromString) : context.getPackageManager().getApplicationIcon(str2);
                    } catch (Exception unused) {
                        drawableM2254b2 = AbstractC1259a.m2254b(context, R.drawable.sym_def_app_icon);
                        if (drawableM2254b2 == null) {
                            return null;
                        }
                    }
                    AbstractC3284h.m5895b(drawableM2254b2);
                } else {
                    if (AbstractC0437g.m1009h0(str2, "#user_", false)) {
                        str2 = AbstractC0437g.m1006C0(str2, "#user_");
                    }
                    drawableM2254b2 = C0346r1.f1742d.m4369x(context).m838c(str2, str4);
                }
                Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strM59u, drawableM2254b2);
                obj = objPutIfAbsent == null ? drawableM2254b2 : objPutIfAbsent;
            }
            return (Drawable) obj;
        }
        int i4 = -1;
        if (str.equals("contact")) {
            String string = AbstractC0437g.m1008E0(str3).toString();
            if (string.length() == 0) {
                upperCase = "?";
            } else {
                Pattern patternCompile = Pattern.compile("\\s+");
                AbstractC3284h.m5897d(patternCompile, "compile(...)");
                AbstractC0437g.m1024w0(0);
                Matcher matcher = patternCompile.matcher(string);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(string.subSequence(iEnd, string.length()).toString());
                    listM4591t = arrayList;
                } else {
                    listM4591t = AbstractC2350m.m4591t(string.toString());
                }
                if (listM4591t.size() >= 2) {
                    Character chM1012k0 = AbstractC0437g.m1012k0((CharSequence) listM4591t.get(0));
                    String str6 = "";
                    if (chM1012k0 == null || (strValueOf = String.valueOf(chM1012k0.charValue())) == null) {
                        strValueOf = "";
                    }
                    Character chM1012k1 = AbstractC0437g.m1012k0((CharSequence) listM4591t.get(1));
                    if (chM1012k1 != null && (strValueOf2 = String.valueOf(chM1012k1.charValue())) != null) {
                        str6 = strValueOf2;
                    }
                    upperCase = strValueOf.concat(str6).toUpperCase(Locale.ROOT);
                    AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                } else {
                    upperCase = AbstractC0437g.m1007D0(1, string).toUpperCase(Locale.ROOT);
                    AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
            AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint(1);
            int i5 = z4 ? 255 : 0;
            paint.setColor(Color.argb(46, i5, i5, i5));
            paint.setStyle(Paint.Style.FILL);
            float f = 128;
            float f4 = f / 2.0f;
            canvas.drawCircle(f4, f4, f4, paint);
            Paint paint2 = new Paint(1);
            paint2.setColor(z4 ? -1 : -16777216);
            paint2.setTextSize(f * 0.42f);
            paint2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
            paint2.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(upperCase, f4, f4 - ((paint2.ascent() + paint2.descent()) / 2.0f), paint2);
            return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        }
        try {
            try {
                if (str2.equals("CALMSCREEN_FILTER")) {
                    try {
                        inputStreamOpen = context.getAssets().open("flutter_assets/assets/calmscreen_logo.png");
                    } catch (Exception unused2) {
                        inputStreamOpen = context.getAssets().open("assets/calmscreen_logo.png");
                    }
                    AbstractC3284h.m5895b(inputStreamOpen);
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                    inputStreamOpen.close();
                    if (bitmapDecodeStream != null) {
                        return new BitmapDrawable(context.getResources(), bitmapDecodeStream);
                    }
                    BitmapDrawable bitmapDrawableM1897c3 = m1897c(context, 58796, z4);
                    if (bitmapDrawableM1897c3 != null) {
                        return bitmapDrawableM1897c3;
                    }
                }
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
            int identifier = context.getResources().getIdentifier("ic_calmscreen", "drawable", context.getPackageName());
            if (identifier != 0 && (drawableM2254b = AbstractC1259a.m2254b(context, identifier)) != null) {
                return drawableM2254b;
            }
        }
        if ((str2.equals("TRIGGER_CLIPBOARD") && (bitmapDrawableM1897c2 = m1897c(context, 63087, z4)) != null) || (str2.equals("CALMSCREEN_FILTER") && (bitmapDrawableM1897c2 = m1897c(context, 58796, z4)) != null)) {
            return bitmapDrawableM1897c2;
        }
        switch (str2) {
            case "CALMSCREEN_FILTER":
                num = 58796;
                break;
            case "SWITCH_AUDIO_OUTPUT":
                num = 983706;
                break;
            case "OPEN_MOST_USED_APPS":
                num = 63428;
                break;
            case "CREATE_ALARM":
                num = 62800;
                break;
            case "STROBE_FLASHLIGHT":
                num = 983713;
                break;
            case "CREATE_CALENDAR_EVENT":
                num = 62921;
                break;
            default:
                num = null;
                break;
        }
        if (num != null && (bitmapDrawableM1897c = m1897c(context, num.intValue(), z4)) != null) {
            return bitmapDrawableM1897c;
        }
        switch (str2.hashCode()) {
            case -2100835548:
                if (!str2.equals("QUICK_NOTE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M14 2H6c-1.1 0-1.99.9-1.99 2L4 20c0 1.1.89 2 1.99 2H18c1.1 0 2-.9 2-2V8l-6-6zm2 16H8v-2h8v2zm0-4H8v-2h8v2zm-3-5V3.5L18.5 9H13z";
                }
                break;
            case -1979405184:
                if (!str2.equals("TRIGGER_FLOATPIN")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 2C8.13 2 5 5.13 5 9c0 5.25 7 13 7 13s7-7.75 7-13c0-3.87-3.13-7-7-7zm0 9.5c-1.38 0-2.5-1.12-2.5-2.5s1.12-2.5 2.5-2.5 2.5 1.12 2.5 2.5-1.12 2.5-2.5 2.5z";
                }
                break;
            case -1877875145:
                if (!str2.equals("SWIPE_DOWN_OR_NEXT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M20 12l-1.41-1.41L13 16.17V4h-2v12.17l-5.58-5.59L4 12l8 8 8-8z";
                }
                break;
            case -1840644466:
                if (!str2.equals("MEDIA_NEXT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M6 18l8.5-6L6 6v12zM16 6v12h2V6h-2z";
                }
                break;
            case -1840572978:
                if (!str2.equals("MEDIA_PREV")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M6 6h2v12H6zm3.5 6l8.5 6V6z";
                }
                break;
            case -1757701583:
                if (!str2.equals("TRIGGER_MULTI_FINGER_SWIPE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M20.5,2v2.02C18.18,2.13 15.22,1 12,1S5.82,2.13 3.5,4.02V2H2v3.5V7h1.5H7V5.5H4.09c2.11,-1.86 4.88,-3 7.91,-3s5.79,1.14 7.91,3H17V7h3.5H22V5.5V2H20.5z M18.89,13.77l-3.8,-1.67C14.96,12.04 14.81,12 14.65,12H14l0,-4.37c0,-1.32 -0.96,-2.5 -2.27,-2.62C10.25,4.88 9,6.05 9,7.5v8.15l-1.87,-0.4c-0.19,-0.03 -1.02,-0.15 -1.73,0.56L4,17.22l5.12,5.19C9.49,22.79 10,23 10.53,23h6.55c0.98,0 1.81,-0.7 1.97,-1.67l0.92,-5.44C20.12,15.03 19.68,14.17 18.89,13.77zM18,15.56L17.08,21h-6.55l-3.7,-3.78L11,18.11V7.5C11,7.22 11.22,7 11.5,7S12,7.22 12,7.5v6.18h1.76L18,15.56z";
                }
                break;
            case -1710428988:
                if (!str2.equals("TOGGLE_HOTSPOT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 11c-1.1 0-2 .9-2 2s.9 2 2 2 2-.9 2-2-.9-2-2-2zm6 2c0-3.31-2.69-6-6-6s-6 2.69-6 6c0 2.22 1.21 4.15 3 5.19l1-1.73c-1.19-.69-2-1.97-2-3.46 0-2.21 1.79-4 4-4s4 1.79 4 4c0 1.49-.81 2.77-2 3.46l1 1.73c1.79-1.04 3-2.97 3-5.19z";
                }
                break;
            case -1658244879:
                str2.equals("TOGGLE_FLASHLIGHT");
                str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                break;
            case -1624202410:
                if (!str2.equals("COPY_SCREEN_TEXT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M18 2H9c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h9c1.1 0 2-.9 2-2V4c0-1.1-.9-2-2-2zm0 14H9V4h9v12zM3 15v-2h2v2H3zm0-5.5h2v2H3v-2zM3 6h2v2H3V6zm0 13c0 1.1.9 2 2 2h2v-2H5v-2H3v2z";
                }
                break;
            case -1572859090:
                if (!str2.equals("TRIGGER_BACK")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M20 11H7.83l5.59-5.59L12 4l-8 8 8 8 1.41-1.41L7.83 13H20v-2z";
                }
                break;
            case -1572666586:
                if (!str2.equals("TRIGGER_HOME")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z";
                }
                break;
            case -1558931222:
                if (!str2.equals("OPEN_QUICK_SETTINGS")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19.43 12.98c.04-.32.07-.64.07-.98s-.03-.66-.07-.98l2.11-1.65c.19-.15.24-.42.12-.64l-2-3.46c-.12-.22-.39-.3-.61-.22l-2.49 1c-.52-.4-1.08-.73-1.69-.98l-.38-2.65C14.46 2.18 14.25 2 14 2h-4c-.25 0-.46.18-.49.42l-.38 2.65c-.61.25-1.17.59-1.69.98l-2.49-1c-.23-.09-.49 0-.61.22l-2 3.46c-.13.22-.07.49.12.64l2.11 1.65c-.04.32-.07.65-.07.98s.03.66.07.98l-2.11 1.65c-.19.15-.24.42-.12.64l2 3.46c.12.22.39.3.61.22l2.49-1c.52.4 1.08.73 1.69.98l.38 2.65c.03.24.24.42.49.42h4c.25 0 .46-.18.49-.42l.38-2.65c.61-.25 1.17-.59 1.69-.98l2.49 1c.23.09.49 0 .61-.22l2-3.46c.12-.22.07-.49-.12-.64l-2.11-1.65zM12 15.5c-1.93 0-3.5-1.57-3.5-3.5s1.57-3.5 3.5-3.5 3.5 1.57 3.5 3.5-1.57 3.5-3.5 3.5z";
                }
                break;
            case -1356651095:
                if (!str2.equals("EMERGENCY_SOS")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 1L3 5v6c0 5.55 3.84 10.74 9 12 5.16-1.26 9-6.45 9-12V5l-9-4zm1 15h-2v-2h2v2zm0-4h-2V7h2v6z";
                }
                break;
            case -1251966967:
                if (!str2.equals("TOGGLE_ROTATION")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M10.25 1.75c-4.42 0-8 3.58-8 8s3.58 8 8 8v-3l4 4-4 4v-3c-5.52 0-10-4.48-10-10s4.48-10 10-10h4v2h-4z";
                }
                break;
            case -1233034397:
                if (!str2.equals("TOGGLE_BLUETOOTH")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M17.71 7.71L12 2h-1v7.59L6.41 5 5 6.41 10.59 12 5 17.59 6.41 19 11 14.41V22h1l5.71-5.71-4.3-4.29 4.3-4.29zM13 5.83l1.88 1.88L13 9.59V5.83zm1.88 10.46L13 18.17v-3.76l1.88 1.88z";
                }
                break;
            case -1162275248:
                if (!str2.equals("LAUNCH_SELFIE_CAMERA")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 7c-2.76 0-5 2.24-5 5s2.24 5 5 5 5-2.24 5-5-2.24-5-5-5zm0 8c-1.65 0-3-1.35-3-3s1.35-3 3-3 3 1.35 3 3-1.35 3-3 3zM9 2L7.17 4H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2h-3.17L15 2H9z";
                }
                break;
            case -1106567887:
                if (!str2.equals("LAUNCH_CAMERA")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M9 2L7.17 4H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2h-3.17L15 2H9zm3 15c-2.76 0-5-2.24-5-5s2.24-5 5-5 5 2.24 5 5-2.24 5-5 5z";
                }
                break;
            case -1085067351:
                if (!str2.equals("PREV_RECENT_APP")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19 4H5c-1.11 0-2 .9-2 2v12c0 1.1.89 2 2 2h14c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm0 14H5V8h14v10z";
                }
                break;
            case -1038388132:
                if (!str2.equals("TRIGGER_AUDIO_SCREEN")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M17 1H7C5.9 1 5 1.9 5 3v18c0 1.1.9 2 2 2h10c1.1 0 2-.9 2-2V3c0-1.1-.9-2-2-2zm0 18H7V5h10v14z";
                }
                break;
            case -1000385793:
                if (!str2.equals("VOICE_NOTE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 14c1.66 0 2.99-1.34 2.99-3L15 5c0-1.66-1.34-3-3-3S9 3.34 9 5v6c0 1.66 1.34 3 3 3zm5.3-3c0 3-2.54 5.1-5.3 5.1S6.7 14 6.7 11H5c0 3.41 2.72 6.23 6 6.72V21h2v-3.28c3.28-.49 6-3.31 6-6.72h-1.7z";
                }
                break;
            case -721900657:
                if (!str2.equals("TRIGGER_CLIPBOARD")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19 3h-4.18C14.4 1.84 13.3 1 12 1S9.6 1.84 9.18 3H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2zm-7 0c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1zm7 16H5V5h2v3h10V5h2v14z";
                }
                break;
            case -668172075:
                if (!str2.equals("SWITCH_AUDIO_OUTPUT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 3v9.28c-.47-.17-.97-.28-1.5-.28C8.01 12 6 14.01 6 16.5S8.01 21 10.5 21c2.31 0 4.2-1.75 4.45-4H15V6h4V3h-7z";
                }
                break;
            case -452591987:
                if (!str2.equals("OPEN_MOST_USED_APPS")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M4 11h5V5H4v6zm0 7h5v-6H4v6zm6 0h5v-6h-5v6zm6 0h5v-6h-5v6zm-6-7h5V5h-5v6zm6-6v6h5V5h-5z";
                }
                break;
            case -438784096:
                if (!str2.equals("TOGGLE_SILENT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M16.5 12c0-1.77-1.02-3.29-2.5-4.03v2.21l2.45 2.45c.03-.2.05-.41.05-.63zm2.5 0c0 .94-.2 1.82-.54 2.64l1.51 1.51C20.63 14.91 21 13.5 21 12c0-4.28-2.99-7.86-7-8.77v2.06c2.89.86 5 3.54 5 6.71zM4.27 3L3 4.27 7.73 9H3v6h4l5 5v-6.73l4.25 4.25c-.67.52-1.42.93-2.25 1.18v2.06c1.38-.31 2.63-.95 3.69-1.81L19.73 21 21 19.73 4.27 3zM12 4L9.91 6.09 12 8.18V4z";
                }
                break;
            case -366076529:
                if (!str2.equals("TOGGLE_DND")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm5 11H7v-2h10v2z";
                }
                break;
            case -366068036:
                if (!str2.equals("TOGGLE_MIC")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19 11h-1.7c0 .74-.16 1.43-.43 2.05l1.23 1.23c.56-.98.9-2.09.9-3.28zm-4.02.17c0-.06.02-.11.02-.17V5c0-1.66-1.34-3-3-3S9 3.34 9 5v.18l5.98 5.99zM4.27 3L3 4.27l6.01 6.01V11c0 1.66 1.33 3 2.99 3 .22 0 .44-.03.65-.08l1.66 1.66c-.71.27-1.48.42-2.31.42-3.06 0-5.54-2.33-5.93-5.3H4.7c.45 4.24 3.77 7.5 7.97 7.93V21h2v-2.07c.88-.1 1.73-.37 2.5-.78l2.56 2.56L21 19.43 4.27 3z";
                }
                break;
            case -366067168:
                if (!str2.equals("TOGGLE_NFC")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M20 2H4c-1.1 0-2 .9-2 2v16c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V4c0-1.1-.9-2-2-2zm0 18H4V4h16v16zM18 6h-5c-1.1 0-2 .9-2 2v2.28c-.6.35-1 .98-1 1.72 0 1.1.9 2 2 2h3v2h-4v-2.28c.6-.35 1-.98 1-1.72 0-1.1-.9-2-2-2H7v-2h5V6H7V4h11v2z";
                }
                break;
            case -177475113:
                if (!str2.equals("AI_TRANSLATE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12.87 15.07l-2.54-2.51.03-.03c1.74-1.94 2.98-4.17 3.71-6.53H17V4h-7V2H8v2H1v1.99h11.17C11.5 7.92 10.44 9.75 9 11.35 8.07 10.32 7.3 9.19 6.69 8h-2c.73 1.63 1.73 3.17 2.98 4.56l-5.09 5.02L4 19l5-5 3.11 3.11.76-2.04zM18.5 10h-2L12 22h2l1.12-3h4.75L21 22h2l-4.5-12zm-2.62 7l1.62-4.33L19.12 17h-3.24z";
                }
                break;
            case -114980043:
                if (!str2.equals("READ_SCREEN")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M9 13c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0-6c1.1 0 .9 2 2 2s-.9 2-2 2-2-.9-2-2 .9-2 2-2zm0 8c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4zm-6 4c.22-.72 3.31-2 6-2 2.7 0 5.79 1.28 6 2H3zm13.08-9.45c.44 1.07.67 2.23.67 3.45 0 1.22-.23 2.38-.67 3.45l1.63 1.09c.63-1.39.96-2.93.96-4.54 0-1.61-.33-3.15-.96-4.54l-1.63 1.09z";
                }
                break;
            case -68272634:
                if (!str2.equals("SWIPE_TO_TOP_OR_PREV")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M4 12l1.41 1.41L11 7.83V20h2V7.83l5.58 5.59L20 12l-8-8-8 8z";
                }
                break;
            case -41460915:
                if (!str2.equals("TRIGGER_SPOTLIGHT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M15.5 14h-.79l-.28-.27C15.41 12.59 16 11.11 16 9.5 16 5.91 13.09 3 9.5 3S3 5.91 3 9.5 5.91 16 9.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79l5 4.99L20.49 19l-4.99-5zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14z";
                }
                break;
            case -4880828:
                if (!str2.equals("TOGGLE_POWER_MENU")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M13 3h-2v10h2V3zm4.83 2.17l-1.42 1.42C17.99 7.86 19 9.81 19 12c0 3.87-3.13 7-7 7s-7-3.13-7-7c0-2.19 1.01-4.14 2.58-5.42L6.17 5.17C4.23 6.82 3 9.26 3 12c0 4.97 4.03 9 9 9s9-4.03 9-9c0-2.74-1.23-5.18-3.17-6.83z";
                }
                break;
            case 2402104:
                if (!str2.equals("NONE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 18c-4.42 0-8-3.58-8-8 0-1.85.63-3.55 1.69-4.9L16.9 18.31C15.55 19.37 13.85 20 12 20zm5.31-3.1L6.1 5.69C7.45 4.63 9.15 4 12 4c4.42 0 8 3.58 8 8 0 1.85-.63 3.55-1.69 4.9z";
                }
                break;
            case 2511358:
                if (!str2.equals("REDO")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M18.4 10.6C16.55 8.99 14.15 8 11.5 8c-4.65 0-8.58 3.03-9.96 7.22L3.9 16c1.05-3.19 4.06-5.5 7.6-5.5 1.96 0 3.73.72 5.12 1.88L13 16h9V7l-3.6 3.6z";
                }
                break;
            case 2609380:
                if (!str2.equals("UNDO")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12.5 8c-2.65 0-5.05.99-6.9 2.6L2 7v9h9l-3.62-3.62c1.39-1.16 3.16-1.88 5.12-1.88 3.54 0 6.55 2.31 7.6 5.5l2.37-.78C21.08 11.03 17.15 8 12.5 8z";
                }
                break;
            case 67303276:
                if (!str2.equals("OPEN_MAPS")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M20.5 3l-6 2.25L9 3 3.5 5.25v15.75l6-2.25L15 21l5.5-2.25V3zM15 18.75l-6-2.25v-12l6 2.25v12z";
                }
                break;
            case 106487296:
                if (!str2.equals("LOCK_SCREEN")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M18 8h-1V6c0-2.76-2.24-5-5-5S7 3.24 7 6v2H6c-1.1 0-2 .9-2 2v10c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V10c0-1.1-.9-2-2-2zm-6 9c-1.1 0-2-.9-2-2s.9-2 2-2 2 .9 2 2-.9 2-2 2zm3.1-9H8.9V6c0-1.71 1.39-3.1 3.1-3.1 1.71 0 3.1 1.39 3.1 3.1v2z";
                }
                break;
            case 190161534:
                if (!str2.equals("TIMER_TRIGGER")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M15 1H9v2h6V1zm-4 13h2V8h-2v6zm8.03-6.61l1.42-1.42c-.43-.51-.9-.99-1.41-1.41l-1.42 1.42C16.07 4.74 14.12 4 12 4c-4.97 0-9 4.03-9 9s4.03 9 9 9 9-4.03 9-9c0-2.12-.74-4.07-1.97-5.61zM12 20c-3.87 0-7-3.13-7-7s3.13-7 7-7 7 3.13 7 7-3.13 7-7 7z";
                }
                break;
            case 190946327:
                if (!str2.equals("OPEN_CALCULATOR")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19 3H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2zm-6 14H7v-2h6v2zm0-4H7v-2h6v2zm0-4H7V7h6v2zm4 8h-2v-2h2v2zm0-4h-2v-2h2v2zm0-4h-2V7h2v2z";
                }
                break;
            case 227102750:
                if (!str2.equals("TAKE_SCREENSHOT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M17 1.01L7 1c-1.1 0-2 .9-2 2v18c0 1.1.9 2 2 2h10c1.1 0 2-.9 2-2V3c0-1.1-.9-1.99-2-1.99zM17 19H7V5h10v14zm-1-6h-3v3h-2v-3H8v-2h3V8h2v3h3v2z";
                }
                break;
            case 241236070:
                if (!str2.equals("MEDIA_PLAY_PAUSE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 14.5v-9l6 4.5-6 4.5z";
                }
                break;
            case 288011789:
                if (!str2.equals("READ_CLIPBOARD")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M9 13c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0-6c1.1 0 .9 2 2 2s-.9 2-2 2-2-.9-2-2 .9-2 2-2zm0 8c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4zm-6 4c.22-.72 3.31-2 6-2 2.7 0 5.79 1.28 6 2H3zm13.08-9.45c.44 1.07.67 2.23.67 3.45 0 1.22-.23 2.38-.67 3.45l1.63 1.09c.63-1.39.96-2.93.96-4.54 0-1.61-.33-3.15-.96-4.54l-1.63 1.09z";
                }
                break;
            case 335962614:
                if (!str2.equals("TOGGLE_AUTO_BRIGHTNESS")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M20 8.69V4h-4.69L12 .69 8.69 4H4v4.69L.69 12 4 15.31V20h4.69L12 23.31 15.31 20H20v-4.69L23.31 12 20 8.69zM12 18c-3.31 0-6-2.69-6-6s2.69-6 6-6 6 2.69 6 6-2.69 6-6 6z";
                }
                break;
            case 540106638:
                if (!str2.equals("OPEN_WALLET")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M21 18v1c0 1.1-.9 2-2 2H5c-1.11 0-2-.9-2-2V5c0-1.1.89-2 2-2h14c1.1 0 2 .9 2 2v1h-9c-1.11 0-2 .9-2 2v8c0 1.1.89 2 2 2h9zm-9-2h10V8H12v8zm4-2.5c-.83 0-1.5-.67-1.5-1.5s.67-1.5 1.5-1.5 1.5.67 1.5 1.5-.67 1.5-1.5 1.5z";
                }
                break;
            case 565305185:
                if (!str2.equals("OPEN_RECENT_APPS")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19 4H5c-1.11 0-2 .9-2 2v12c0 1.1.89 2 2 2h14c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm0 14H5V8h14v10z";
                }
                break;
            case 602029253:
                if (!str2.equals("TOGGLE_AIRPLANE_MODE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M21 16v-2l-8-5V3.5c0-.83-.67-1.5-1.5-1.5S10 2.67 10 3.5V9l-8 5v2l8-2.5V19l-2 1.5V22l3.5-1 3.5 1v-1.5L13 19v-5.5l8 2.5z";
                }
                break;
            case 616482517:
                if (!str2.equals("OPEN_QR_SCANNER")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M3 5v4h2V5h4V3H5c-1.1 0-2 .9-2 2zm2 10H3v4c0 1.1.9 2 2 2h4v-2H5v-4zm14 4h-4v2h4c1.1 0 2-.9 2-2v-4h-2v4zm0-14h-4V3h4c1.1 0 2 .9 2 2v4h-2V5z";
                }
                break;
            case 658343392:
                if (!str2.equals("VOLUME_UP")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M3 9v6h4l5 5V4L7 9H3zm13.5 3c0-1.77-1.02-3.29-2.5-4.03v8.05c1.48-.73 2.5-2.25 2.5-4.02zM14 3.23v2.06c2.89.86 5 3.54 5 6.71s-2.11 5.85-5 6.71v2.06c4.01-.91 7-4.49 7-8.77s-2.99-7.86-7-8.77z";
                }
                break;
            case 689377344:
                if (!str2.equals("TOGGLE_LOCATION")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 2C8.13 2 5 5.13 5 9c0 5.25 7 13 7 13s7-7.75 7-13c0-3.87-3.13-7-7-7zm0 9.5c-1.38 0-2.5-1.12-2.5-2.5s1.12-2.5 2.5-2.5 2.5 1.12 2.5 2.5-1.12 2.5-2.5 2.5z";
                }
                break;
            case 776109644:
                if (!str2.equals("KEEP_SCREEN_AWAKE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M10 16h4c.55 0 1-.45 1-1v-5c0-.55-.45-1-1-1h-4c-.55 0-1 .45-1 1v5c0 .55.45 1 1 1zm1-5h2v3h-2v-3zM17 1H7c-1.1 0-2 .9-2 2v18c0 1.1.9 2 2 2h10c1.1 0 2-.9 2-2V3c0-1.1-.9-2-2-2zm0 18H7V5h10v14z";
                }
                break;
            case 781672854:
                if (!str2.equals("MEDIA_REWIND")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M11 18V6l-8.5 6 8.5 6zm.5-6l8.5 6V6l-8.5 6z";
                }
                break;
            case 800050478:
                if (!str2.equals("CREATE_ALARM")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M22 5.72l-4.6-3.86-1.29 1.53 4.6 3.86L22 5.72zM7.88 3.39L6.6 1.86 2 5.71l1.29 1.53 4.59-3.85zM12.5 8H11v6l4.75 2.85.75-1.23-4-2.37V8zM12 4c-4.97 0-9 4.03-9 9s4.02 9 9 9c4.97 0 9-4.03 9-9s-4.03-9-9-9zm0 16c-3.87 0-7-3.13-7-7s3.13-7 7-7 7 3.13 7 7-3.13 7-7 7z";
                }
                break;
            case 909493426:
                if (!str2.equals("TASKER_TASK")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M9.19 6.35c-2.04 2.29-3.44 5.58-3.57 9.15l2.09-2.09c.64-.64 1.51-.95 2.37-.87 1.83.17 3.44.88 4.7 2.01l-1.41 1.41c-.88-.79-2.01-1.29-3.26-1.41l-2.48 2.48c.12 1.25.62 2.38 1.41 3.26l-1.41 1.41c-1.13-1.26-1.84-2.87-2.01-4.7-.08-.86.23-1.73.87-2.37l2.09-2.09C4.54 11.9 3 8.78 3 5.37L9.19 6.35z";
                }
                break;
            case 934235881:
                if (!str2.equals("NEXT_RECENT_APP")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19 4H5c-1.11 0-2 .9-2 2v12c0 1.1.89 2 2 2h14c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm0 14H5V8h14v10z";
                }
                break;
            case 978991402:
                if (!str2.equals("MEDIA_FORWARD")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M4 18l8.5-6L4 6v12zm9-12v12l8.5-6L13 6z";
                }
                break;
            case 1011192647:
                if (!str2.equals("TOGGLE_VIBRATION")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M0 15h2V9H0v6zm3 2h2V7H3v10zm19-8v6h2V9h-2zm-3 8h2V7h-2v10zM7 19h10V5H7v14zm2-12h6v10H9V7z";
                }
                break;
            case 1032794997:
                if (!str2.equals("LAUNCH_APP")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M9.19 6.35c-2.04 2.29-3.44 5.58-3.57 9.15l2.09-2.09c.64-.64 1.51-.95 2.37-.87 1.83.17 3.44.88 4.7 2.01l-1.41 1.41c-.88-.79-2.01-1.29-3.26-1.41l-2.48 2.48c.12 1.25.62 2.38 1.41 3.26l-1.41 1.41c-1.13-1.26-1.84-2.87-2.01-4.7-.08-.86.23-1.73.87-2.37l2.09-2.09C4.54 11.9 3 8.78 3 5.37L9.19 6.35z";
                }
                break;
            case 1077240924:
                if (!str2.equals("TOGGLE_SPLIT_SCREEN")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19 4H5c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm-2 6H7V6h10v4zm0 8H7v-4h10v4z";
                }
                break;
            case 1126473453:
                if (!str2.equals("RECORD_VIDEO")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M17 10.5V7c0-.55-.45-1-1-1H4c-.55 0-1 .45-1 1v10c0 .55.45 1 1 1h12c.55 0 1-.45 1-1v-3.5l4 4v-11l-4 4z";
                }
                break;
            case 1164861628:
                if (!str2.equals("TOGGLE_MOBILE_DATA")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm1 14h-2v-2h2v2zm0-4h-2V7h2v5z";
                }
                break;
            case 1270909727:
                if (!str2.equals("CALL_CONTACT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M6.62 10.79c1.44 2.83 3.76 5.14 6.59 6.59l2.2-2.2c.27-.27.67-.36 1.02-.24 1.12.37 2.33.57 3.57.57.55 0 1 .45 1 1V20c0 .55-.45 1-1 1-9.39 0-17-7.61-17-17 0-.55.45-1 1-1h3.5c.55 0 1 .45 1 1 0 1.25.2 2.45.57 3.57.11.35.03.74-.25 1.02l-2.2 2.2z";
                }
                break;
            case 1307302567:
                if (!str2.equals("VOLUME_DOWN")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M18.5 12c0-1.77-1.02-3.29-2.5-4.03v8.05c1.48-.73 2.5-2.25 2.5-4.02zM5 9v6h4l5 5V4L9 9H5z";
                }
                break;
            case 1318470916:
                str2.equals("STROBE_FLASHLIGHT");
                str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                break;
            case 1334167305:
                if (!str2.equals("OPEN_ASSISTANT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 14c1.66 0 3-1.34 3-3V5c0-1.66-1.34-3-3-3S9 3.34 9 5v6c0 1.66 1.34 3 3 3zm5.3-3c0 3-2.54 5.1-5.3 5.1S6.7 14 6.7 11H5c0 3.41 2.72 6.23 6 6.72V21h2v-3.28c3.28-.49 6-3.31 6-6.72h-1.7z";
                }
                break;
            case 1368105948:
                if (!str2.equals("CREATE_CALENDAR_EVENT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M19 4h-1V2h-2v2H8V2H6v2H5c-1.11 0-1.99.9-1.99 2L3 20c0 1.1.89 2 2 2h14c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm0 16H5V10h14v10zm0-12H5V6h14v2zm-5 7h-2v-2h-2v2H8v2h2v2h2v-2h2v-2z";
                }
                break;
            case 1494044543:
                if (!str2.equals("TOGGLE_MEDIA_MUTE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M7 9v6h4l5 5V4L11 9H7zM3 3l18 18";
                }
                break;
            case 1537090848:
                if (!str2.equals("TOGGLE_WIFI")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 3C7.95 0 3.84 1.34.02 4.02L12 18 23.98 4.02C20.16 1.34 16.05 0 12 3z";
                }
                break;
            case 1547167617:
                if (!str2.equals("MAGNIFY")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M15.5 14h-.79l-.28-.27C15.41 12.59 16 11.11 16 9.5 16 5.91 13.09 3 9.5 3S3 5.91 3 9.5 5.91 16 9.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79l5 4.99L20.49 19l-4.99-5zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14zm2.5-4h-2v2H9v-2H7V9h2V7h2v2h2v2z";
                }
                break;
            case 1547231058:
                if (!str2.equals("LAUNCH_SHORTCUT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M9.19 6.35c-2.04 2.29-3.44 5.58-3.57 9.15l2.09-2.09c.64-.64 1.51-.95 2.37-.87 1.83.17 3.44.88 4.7 2.01l-1.41 1.41c-.88-.79-2.01-1.29-3.26-1.41l-2.48 2.48c.12 1.25.62 2.38 1.41 3.26l-1.41 1.41c-1.13-1.26-1.84-2.87-2.01-4.7-.08-.86.23-1.73.87-2.37l2.09-2.09C4.54 11.9 3 8.78 3 5.37L9.19 6.35z";
                }
                break;
            case 1894100785:
                if (!str2.equals("TOGGLE_OUTDOOR_MODE")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 7c-2.76 0-5 2.24-5 5s2.24 5 5 5 5-2.24 5-5-2.24-5-5-5zm0-5V0h0v2zm0 22v-2h0v2zM4.22 5.64 2.81 4.22 4.22 2.81l1.42 1.41-1.42 1.42zm15.56 15.55-1.42-1.41 1.42-1.42 1.41 1.42-1.41 1.41zM2 13H0v-2h2v2zm22 0h-2v-2h2v2zM4.22 21.19l-1.41-1.41 1.41-1.42 1.42 1.42-1.42 1.41zM19.78 5.64l-1.42-1.42 1.42-1.41 1.41 1.41-1.41 1.42z";
                }
                break;
            case 1917042361:
                if (!str2.equals("TRIGGER_LIVE_TEXT")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M2.5 4v3h5v12h3V7h5V4h-13zm19 5h-9v3h3v7h3v-7h3V9z";
                }
                break;
            case 1917104181:
                if (!str2.equals("SHARE_LOCATION")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 2C8.13 2 5 5.13 5 9c0 5.25 7 13 7 13s7-7.75 7-13c0-3.87-3.13-7-7-7zm0 9.5c-1.38 0-2.5-1.12-2.5-2.5s1.12-2.5 2.5-2.5 2.5 1.12 2.5 2.5-1.12 2.5-2.5 2.5z";
                }
                break;
            case 2038741987:
                if (!str2.equals("EXPAND_NOTIFICATIONS")) {
                    str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                } else {
                    str5 = "M12 22c1.1 0 2-.9 2-2h-4c0 1.1.89 2 2 2zm6-6v-5c0-3.07-1.64-5.64-4.5-6.32V4c0-.83-.67-1.5-1.5-1.5s-1.5.67-1.5 1.5v.68C7.63 5.36 6 7.92 6 11v5l-2 2v1h16v-1l-2-2z";
                }
                break;
            default:
                str5 = "M6 2h12v3l-3 3v12c0 1.1-.9 2-2 2h-2c-1.1 0-2-.9-2-2V8L6 5V2zm2 1.5h8v1H8v-1zm4 8.5c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1z";
                break;
        }
        try {
            Path path = new Path();
            try {
                C1372f.m2439b(AbstractC3457a.m6064u(str5), path);
                path.setFillType(Path.FillType.WINDING);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888);
                AbstractC3284h.m5897d(bitmapCreateBitmap2, "createBitmap(...)");
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                Matrix matrix = new Matrix();
                matrix.postScale(2.333f, 2.333f);
                matrix.postTranslate(4.0f, 4.0f);
                path.transform(matrix);
                Paint paint3 = new Paint(1);
                if (!z4) {
                    i4 = -14935009;
                }
                paint3.setColor(i4);
                paint3.setStyle(Paint.Style.FILL);
                canvas2.drawPath(path, paint3);
                return new BitmapDrawable((Resources) null, bitmapCreateBitmap2);
            } catch (RuntimeException e2) {
                throw new RuntimeException("Error in parsing ".concat(str5), e2);
            }
        } catch (Exception unused5) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m1900f(Context context, EnumC1028a enumC1028a, int i4, float f) {
        AbstractC3284h.m5898e(context, "ctx");
        AbstractC3284h.m5898e(enumC1028a, "bgStyle");
        int iM1901g = m1901g(context, enumC1028a, i4, f);
        return (((double) Color.blue(iM1901g)) * 0.114d) + ((((double) Color.green(iM1901g)) * 0.587d) + (((double) Color.red(iM1901g)) * 0.299d)) < 140.0d;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX INFO: renamed from: g */
    public static int m1901g(Context context, EnumC1028a enumC1028a, int i4, float f) {
        AbstractC3284h.m5898e(context, "ctx");
        AbstractC3284h.m5898e(enumC1028a, "bgStyle");
        boolean z4 = (context.getResources().getConfiguration().uiMode & 48) == 32;
        int iOrdinal = enumC1028a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                i4 = -14935007;
            } else if (iOrdinal == 2) {
                i4 = -922140;
            } else if (iOrdinal != 3) {
                throw new C0017c();
            }
        } else if (Build.VERSION.SDK_INT >= 31) {
            i4 = z4 ? context.getColor(R.color.system_neutral1_800) : context.getColor(R.color.system_accent1_100);
        } else if (z4) {
            i4 = -14935007;
        } else {
            i4 = -1251362;
        }
        return Color.argb((int) (AbstractC3457a.m6058o(f, 0.1f, 1.0f) * 255), Color.red(i4), Color.green(i4), Color.blue(i4));
    }

    /* JADX INFO: renamed from: h */
    public static int m1902h(int i4, String str) {
        try {
            String strM1021t0 = AbstractC0437g.m1021t0(AbstractC0437g.m1008E0(str).toString(), "#");
            int length = strM1021t0.length();
            if (length == 6) {
                strM1021t0 = "FF".concat(strM1021t0);
            } else if (length != 8) {
                return i4;
            }
            return Color.parseColor("#" + strM1021t0);
        } catch (Exception unused) {
            return i4;
        }
    }
}
