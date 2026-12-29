package p013C2;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import p005B.AbstractC0025a;
import p018D2.C0207M1;
import p018D2.C0246W1;
import p018D2.C0260a;
import p018D2.EnumC0336p0;
import p018D2.ViewOnTouchListenerC0345r0;
import p033G2.C0643l;
import p033G2.C0646o;
import p033G2.RunnableC0642k;
import p106Y2.C1497l;
import p156j3.AbstractC2350m;
import p167m.C2528a;
import p183p2.AbstractC2686a;
import p203t3.AbstractC3159b;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.E */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0079E implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f217i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f218j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f219k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f220l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f221m;

    public /* synthetic */ RunnableC0079E(C0643l c0643l, C0646o c0646o, C3291o c3291o, boolean z4) {
        this.f217i = 2;
        this.f218j = z4;
        this.f219k = c3291o;
        this.f220l = c0643l;
        this.f221m = c0646o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0181  */
    /* JADX WARN: Code duplicated, block: B:114:0x0191  */
    /* JADX WARN: Code duplicated, block: B:116:0x019f A[Catch: Exception -> 0x0075, TryCatch #7 {Exception -> 0x0075, blocks: (B:18:0x004b, B:23:0x005f, B:25:0x0067, B:27:0x0071, B:32:0x007a, B:36:0x0082, B:37:0x0087, B:39:0x008f, B:43:0x0099, B:48:0x00a9, B:50:0x00b7, B:57:0x00c7, B:58:0x00cc, B:60:0x00de, B:63:0x00e8, B:67:0x00f2, B:72:0x010b, B:74:0x0127, B:92:0x0167, B:198:0x0328, B:116:0x019f, B:120:0x01a6, B:122:0x01b0, B:126:0x01bb, B:132:0x01cc, B:134:0x01d2, B:137:0x01d9, B:139:0x01e4, B:144:0x01f2, B:146:0x0224, B:151:0x0235, B:153:0x023b, B:156:0x0242, B:158:0x024e, B:160:0x0267, B:164:0x0272, B:166:0x0281, B:169:0x0288, B:171:0x028f, B:172:0x0291, B:177:0x02a1, B:187:0x02c1, B:189:0x02d6, B:191:0x02e8, B:193:0x0316, B:194:0x031e, B:196:0x0322, B:197:0x0325, B:175:0x0296, B:176:0x029c, B:178:0x02a4, B:180:0x02ac, B:181:0x02ae, B:186:0x02bf, B:184:0x02b4, B:185:0x02ba, B:163:0x026f, B:150:0x022e, B:78:0x013f, B:83:0x014a, B:86:0x0151, B:89:0x015c, B:199:0x0342, B:200:0x0360), top: B:291:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:222:0x03c7 A[LOOP:1: B:220:0x03ba->B:222:0x03c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:285:0x03d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0148 A[PHI: r26
      0x0148: PHI (r26v2 D2.p0[]) = (r26v0 D2.p0[]), (r26v1 D2.p0[]), (r26v3 D2.p0[]) binds: [B:90:0x0164, B:87:0x0159, B:81:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x0139. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z4;
        Bitmap bitmap;
        int i4;
        int i5;
        InputStream inputStreamOpenInputStream;
        EnumC0336p0[] enumC0336p0Arr;
        int i6;
        int i7;
        boolean z5;
        boolean z6;
        C0207M1 c0207m1M593h;
        int i8;
        int i9;
        int i10;
        float f;
        Context context;
        int i11;
        int i12;
        float f4;
        int callState;
        int i13 = this.f217i;
        Bitmap bitmapDecodeBitmap = null;
        bitmapDecodeBitmap = null;
        Object obj = this.f221m;
        Object obj2 = this.f220l;
        Object obj3 = this.f219k;
        boolean z7 = this.f218j;
        switch (i13) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj3;
                Uri uri = (Uri) obj2;
                C1497l c1497l = (C1497l) obj;
                MainActivity mainActivity2 = MainActivity.f6823T;
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(mainActivity.getContentResolver(), uri);
                        AbstractC3284h.m5897d(sourceCreateSource, "createSource(...)");
                        bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, new C0260a(2));
                    } else {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        InputStream inputStreamOpenInputStream2 = mainActivity.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream2 != null) {
                            try {
                                BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                                inputStreamOpenInputStream2.close();
                                i4 = 1;
                                while (true) {
                                    i5 = i4 * 2;
                                    if (Math.max(options.outWidth, options.outHeight) / i5 >= 2560) {
                                        i4 = i5;
                                    } else {
                                        inputStreamOpenInputStream = mainActivity.getContentResolver().openInputStream(uri);
                                        if (inputStreamOpenInputStream != null) {
                                            try {
                                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                                options2.inSampleSize = i4;
                                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options2);
                                                inputStreamOpenInputStream.close();
                                                bitmapDecodeBitmap = bitmapDecodeStream;
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    C2528a.m4937f(inputStreamOpenInputStream, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    C2528a.m4937f(inputStreamOpenInputStream2, th3);
                                    throw th4;
                                }
                            }
                        } else {
                            i4 = 1;
                            while (true) {
                                i5 = i4 * 2;
                                if (Math.max(options.outWidth, options.outHeight) / i5 >= 2560) {
                                    i4 = i5;
                                } else {
                                    inputStreamOpenInputStream = mainActivity.getContentResolver().openInputStream(uri);
                                    if (inputStreamOpenInputStream != null) {
                                        BitmapFactory.Options options3 = new BitmapFactory.Options();
                                        options3.inSampleSize = i4;
                                        options3.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                        Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options3);
                                        inputStreamOpenInputStream.close();
                                        bitmapDecodeBitmap = bitmapDecodeStream2;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                if (bitmapDecodeBitmap != null) {
                    int width = bitmapDecodeBitmap.getWidth();
                    int height = bitmapDecodeBitmap.getHeight();
                    int iMax = Math.max(width, height);
                    if (iMax <= 2560) {
                        bitmap = bitmapDecodeBitmap;
                        z4 = true;
                    } else {
                        float f5 = 2560 / iMax;
                        int i14 = (int) (width * f5);
                        z4 = true;
                        if (i14 < 1) {
                            i14 = 1;
                        }
                        int i15 = (int) (height * f5);
                        if (i15 < 1) {
                            i15 = 1;
                        }
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeBitmap, i14, i15, true);
                        AbstractC3284h.m5897d(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    String str = z7 ? "nightstand_wallpaper_portrait.jpg" : "nightstand_wallpaper_landscape.jpg";
                    try {
                        File file = new File(mainActivity.getFilesDir(), str);
                        File file2 = new File(mainActivity.getCacheDir(), str + ".tmp");
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 94, fileOutputStream);
                            fileOutputStream.close();
                            if (!file.exists() || file.delete()) {
                                AbstractC3159b.m5799s(file2, file);
                                file2.delete();
                                if (bitmap != bitmapDecodeBitmap) {
                                    bitmap.recycle();
                                }
                                bitmapDecodeBitmap.recycle();
                            } else {
                                if (bitmap != bitmapDecodeBitmap) {
                                    bitmap.recycle();
                                }
                                bitmapDecodeBitmap.recycle();
                                z4 = false;
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                C2528a.m4937f(fileOutputStream, th5);
                                throw th6;
                            }
                        }
                    } catch (Throwable th7) {
                        if (bitmap != bitmapDecodeBitmap) {
                            bitmap.recycle();
                        }
                        bitmapDecodeBitmap.recycle();
                        throw th7;
                    }
                } else {
                    z4 = false;
                }
                mainActivity.runOnUiThread(new RunnableC0081G(z4, c1497l, 3));
                return;
            case 1:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                final C0246W1 c0246w1 = (C0246W1) obj2;
                ArrayList arrayList = c0246w1.f951e;
                GestureDetectionService gestureDetectionService = c0246w1.f947a;
                TapAccessibilityService tapAccessibilityService = (TapAccessibilityService) obj;
                try {
                    boolean z8 = sharedPreferences.getBoolean("service_active", false);
                    boolean z9 = sharedPreferences.getBoolean("feature_side_sense", false);
                    if (z8 && z9) {
                        if (z7 && AbstractC2686a.m5197l(gestureDetectionService, "android.permission.READ_PHONE_STATE") == 0) {
                            Object systemService = gestureDetectionService.getSystemService("phone");
                            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
                            if (telephonyManager != null) {
                                try {
                                    callState = telephonyManager.getCallState();
                                } catch (SecurityException unused2) {
                                    callState = 0;
                                }
                            } else {
                                callState = 0;
                            }
                            if (callState != 0) {
                                c0246w1.m602j();
                                return;
                            }
                            break;
                        }
                        boolean z10 = sharedPreferences.getBoolean("feature_config_side_sense_lock_orientation", false);
                        int iM601g = z10 ? c0246w1.m601g() : 0;
                        Object[] objArr = iM601g == 1 || iM601g == 3 || gestureDetectionService.getResources().getConfiguration().orientation == 2;
                        if ((sharedPreferences.getBoolean("feature_config_side_sense_disable_in_landscape", false) || gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_side_sense_disable_in_landscape", false)) == true && objArr == true) {
                            c0246w1.m602j();
                            return;
                        }
                        TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                        boolean zM6011F = AbstractC3457a.m6011F();
                        String strM596a = c0246w1.m596a(sharedPreferences, zM6011F, iM601g, c0246w1.f949c);
                        if (arrayList.isEmpty() || !strM596a.equals(c0246w1.f956j)) {
                            c0246w1.m602j();
                            c0246w1.f956j = strM596a;
                            Context context2 = tapAccessibilityService != null ? tapAccessibilityService : gestureDetectionService;
                            Object systemService2 = context2.getSystemService("window");
                            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                            c0246w1.f950d = (WindowManager) systemService2;
                            int i16 = tapAccessibilityService != null ? 2032 : 2038;
                            boolean z11 = sharedPreferences.getBoolean("feature_config_side_sense_hide_sides_on_keyboard", true);
                            DisplayMetrics displayMetrics = gestureDetectionService.getResources().getDisplayMetrics();
                            int i17 = displayMetrics.widthPixels;
                            int i18 = displayMetrics.heightPixels;
                            int i19 = displayMetrics.densityDpi;
                            EnumC0336p0[] enumC0336p0ArrValues = EnumC0336p0.values();
                            int length = enumC0336p0ArrValues.length;
                            int i20 = 0;
                            while (i20 < length) {
                                EnumC0336p0 enumC0336p0 = enumC0336p0ArrValues[i20];
                                boolean z12 = zM6011F;
                                String str2 = enumC0336p0.f1579j;
                                boolean z13 = z10;
                                boolean z14 = z11;
                                switch (str2.hashCode()) {
                                    case -1383228885:
                                        enumC0336p0Arr = enumC0336p0ArrValues;
                                        if (!str2.equals("bottom")) {
                                            i6 = 1;
                                        } else {
                                            i6 = 3;
                                        }
                                        break;
                                    case 115029:
                                        enumC0336p0Arr = enumC0336p0ArrValues;
                                        if (!str2.equals("top")) {
                                            i6 = 1;
                                        } else {
                                            i6 = 3;
                                        }
                                        break;
                                    case 3317767:
                                        if (!str2.equals("left")) {
                                            enumC0336p0Arr = enumC0336p0ArrValues;
                                            i6 = 1;
                                        }
                                        enumC0336p0Arr = enumC0336p0ArrValues;
                                        i6 = 3;
                                        break;
                                    case 108511772:
                                        if (!str2.equals("right")) {
                                            enumC0336p0Arr = enumC0336p0ArrValues;
                                            i6 = 1;
                                        }
                                        enumC0336p0Arr = enumC0336p0ArrValues;
                                        i6 = 3;
                                        break;
                                    default:
                                        enumC0336p0Arr = enumC0336p0ArrValues;
                                        i6 = 1;
                                        break;
                                }
                                int iOrdinal = enumC0336p0.ordinal();
                                int i21 = length;
                                int i22 = 1;
                                if (iOrdinal == 1) {
                                    i7 = 3;
                                } else if (iOrdinal == 4 || iOrdinal == 7 || iOrdinal == 10) {
                                    i7 = 3;
                                    i22 = 1;
                                } else {
                                    if (i6 == 2 || i6 == 3) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        if (enumC0336p0 == EnumC0336p0.RIGHT_TOP) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        c0207m1M593h = C0246W1.m593h(sharedPreferences, enumC0336p0.f1578i, z6);
                                        if (c0207m1M593h.f689a || c0246w1.m603k(enumC0336p0.f1578i)) {
                                            i8 = i20;
                                        } else {
                                            EnumC0336p0 enumC0336p0M595l = z13 ? C0246W1.m595l(enumC0336p0, iM601g) : enumC0336p0;
                                            i8 = i20;
                                            int i23 = enumC0336p0M595l.f1580k;
                                            String str3 = enumC0336p0M595l.f1579j;
                                            if (!z12 || !z14 || (!str3.equals("left") && !str3.equals("right"))) {
                                                int i24 = (int) (((str3.equals("left") || str3.equals("right")) ? i18 : i17) * (1.0f / i6));
                                                int i25 = i19;
                                                int iM6059p = (int) (i24 * (AbstractC3457a.m6059p(c0207m1M593h.f712x, 20, 100) / 100.0f));
                                                int i26 = i24 - iM6059p;
                                                float fM6059p = AbstractC3457a.m6059p(c0207m1M593h.f713y, 0, 100) / 100.0f;
                                                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((str3.equals("left") || str3.equals("right")) ? c0246w1.m599d(c0207m1M593h.f690b) : iM6059p, (str3.equals("left") || str3.equals("right")) ? iM6059p : c0246w1.m599d(c0207m1M593h.f690b), i16, 296, -3);
                                                layoutParams.gravity = i23;
                                                int i27 = Build.VERSION.SDK_INT;
                                                i9 = i16;
                                                if (i27 >= 30) {
                                                    layoutParams.layoutInDisplayCutoutMode = 3;
                                                } else if (i27 >= 28) {
                                                    layoutParams.layoutInDisplayCutoutMode = 1;
                                                }
                                                int iM599d = c0246w1.m599d(c0207m1M593h.f711w);
                                                if (str3.equals("left") || str3.equals("right")) {
                                                    layoutParams.x = iM599d;
                                                    int i28 = i23 & 112;
                                                    if (i28 == 48) {
                                                        f = i26 * fM6059p;
                                                    } else {
                                                        if (i28 == 80) {
                                                            f = i26 * (1.0f - fM6059p);
                                                        } else {
                                                            i10 = (int) ((fM6059p - 0.5f) * i26);
                                                        }
                                                        layoutParams.y = i10;
                                                    }
                                                    i10 = (int) f;
                                                    layoutParams.y = i10;
                                                } else {
                                                    layoutParams.y = iM599d;
                                                    int i29 = i23 & 7;
                                                    if (i29 == 3) {
                                                        f4 = i26 * fM6059p;
                                                    } else {
                                                        if (i29 == 5) {
                                                            f4 = i26 * (1.0f - fM6059p);
                                                        } else {
                                                            i12 = (int) ((fM6059p - 0.5f) * i26);
                                                        }
                                                        layoutParams.x = i12;
                                                    }
                                                    i12 = (int) f4;
                                                    layoutParams.x = i12;
                                                }
                                                final View view = new View(context2);
                                                view.setClickable(true);
                                                view.setFocusable(true);
                                                GradientDrawable gradientDrawable = new GradientDrawable();
                                                gradientDrawable.setColor(c0246w1.f949c ? Color.argb(50, 173, 198, 255) : 0);
                                                gradientDrawable.setCornerRadius(c0246w1.m599d(4.0f));
                                                view.setBackground(gradientDrawable);
                                                context = context2;
                                                ViewOnTouchListenerC0345r0 viewOnTouchListenerC0345r0 = new ViewOnTouchListenerC0345r0(context, c0246w1.f948b, str3, enumC0336p0.f1578i, c0207m1M593h, i25);
                                                i11 = i25;
                                                view.setOnTouchListener(viewOnTouchListenerC0345r0);
                                                if (i27 >= 29) {
                                                    view.addOnLayoutChangeListener(new View.OnLayoutChangeListener(view, c0246w1) { // from class: D2.U1

                                                        /* JADX INFO: renamed from: a */
                                                        public final /* synthetic */ View f900a;

                                                        @Override // android.view.View.OnLayoutChangeListener
                                                        public final void onLayoutChange(View view2, int i30, int i31, int i32, int i33, int i34, int i35, int i36, int i37) {
                                                            View view3 = this.f900a;
                                                            int i38 = i32 - i30;
                                                            int i39 = i33 - i31;
                                                            if (i38 <= 0 || i39 <= 0) {
                                                                return;
                                                            }
                                                            try {
                                                                view3.setSystemGestureExclusionRects(AbstractC2350m.m4591t(new Rect(0, 0, i38, i39)));
                                                            } catch (Exception e2) {
                                                                Log.e("DroidLab.SideSense", "Failed to set system gesture exclusion rects", e2);
                                                            }
                                                        }
                                                    });
                                                }
                                                WindowManager windowManager = c0246w1.f950d;
                                                if (windowManager != null) {
                                                    windowManager.addView(view, layoutParams);
                                                }
                                                arrayList.add(view);
                                            }
                                        }
                                        i11 = i19;
                                        context = context2;
                                        i9 = i16;
                                    } else {
                                        i8 = i20;
                                        i11 = i19;
                                        context = context2;
                                        i9 = i16;
                                    }
                                    i20 = i8 + 1;
                                    context2 = context;
                                    zM6011F = z12;
                                    z10 = z13;
                                    z11 = z14;
                                    enumC0336p0ArrValues = enumC0336p0Arr;
                                    length = i21;
                                    i19 = i11;
                                    sharedPreferences = sharedPreferences;
                                    iM601g = iM601g;
                                    i16 = i9;
                                }
                                if (i6 == i22 || i6 == i7) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    if (enumC0336p0 == EnumC0336p0.RIGHT_TOP) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    c0207m1M593h = C0246W1.m593h(sharedPreferences, enumC0336p0.f1578i, z6);
                                    if (c0207m1M593h.f689a) {
                                        i8 = i20;
                                        i11 = i19;
                                        context = context2;
                                        i9 = i16;
                                    } else {
                                        i8 = i20;
                                        i11 = i19;
                                        context = context2;
                                        i9 = i16;
                                    }
                                } else {
                                    i8 = i20;
                                    i11 = i19;
                                    context = context2;
                                    i9 = i16;
                                }
                                i20 = i8 + 1;
                                context2 = context;
                                zM6011F = z12;
                                z10 = z13;
                                z11 = z14;
                                enumC0336p0ArrValues = enumC0336p0Arr;
                                length = i21;
                                i19 = i11;
                                sharedPreferences = sharedPreferences;
                                iM601g = iM601g;
                                i16 = i9;
                            }
                            Log.d("DroidLab.SideSense", "Side Sense multi-edge registered: " + arrayList.size() + " active segments.");
                            return;
                        }
                        return;
                    }
                    c0246w1.m602j();
                    return;
                } catch (Exception e2) {
                    AbstractC0025a.m54p("Failed to register Side Sense overlays: ", e2.getMessage(), "DroidLab.SideSense", e2);
                    return;
                }
            default:
                C3291o c3291o = (C3291o) obj3;
                C0643l c0643l = (C0643l) obj2;
                C0646o c0646o = (C0646o) obj;
                if (z7 && !c3291o.f11160i) {
                    c0643l.mo135a();
                }
                Handler handler = c0646o.f2691b;
                if (!z7) {
                    c0646o.m1245a();
                    return;
                }
                Runnable runnable = c0646o.f2698i;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                RunnableC0642k runnableC0642k = new RunnableC0642k(c0646o, 1);
                c0646o.f2698i = runnableC0642k;
                handler.postDelayed(runnableC0642k, 1200L);
                return;
        }
    }

    public /* synthetic */ RunnableC0079E(Object obj, Object obj2, boolean z4, Object obj3, int i4) {
        this.f217i = i4;
        this.f219k = obj;
        this.f220l = obj2;
        this.f218j = z4;
        this.f221m = obj3;
    }
}
