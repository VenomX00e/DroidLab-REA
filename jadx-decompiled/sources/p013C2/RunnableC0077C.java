package p013C2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import com.lightsourcelabs.droidlab.MainActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Objects;
import p005B.AbstractC0025a;
import p018D2.C0260a;
import p089T1.C1385i;
import p106Y2.C1497l;
import p109Z1.C1520j;
import p114a2.C1641i;
import p114a2.InterfaceC1636d;
import p120b2.C1842a;
import p120b2.InterfaceC1843b;
import p120b2.InterfaceC1844c;
import p167m.C2528a;
import p203t3.AbstractC3159b;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.C */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0077C implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f208i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f209j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f210k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f211l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f212m;

    public /* synthetic */ RunnableC0077C(int i4, int i5, Object obj, Object obj2, Object obj3) {
        this.f208i = i5;
        this.f209j = obj;
        this.f210k = obj2;
        this.f211l = i4;
        this.f212m = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01f8 A[LOOP:1: B:112:0x01eb->B:114:0x01f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:189:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[LOOP:0: B:35:0x00b1->B:37:0x00be, LOOP_END] */
    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        boolean z4;
        int i4;
        int i5;
        InputStream inputStreamOpenInputStream;
        Bitmap bitmap2;
        boolean z5;
        int i6;
        int i7;
        InputStream inputStreamOpenInputStream2;
        int i8 = this.f208i;
        Bitmap bitmapDecodeBitmap = null;
        Object obj = this.f212m;
        final int i9 = this.f211l;
        Object obj2 = this.f210k;
        Object obj3 = this.f209j;
        int i10 = 1;
        switch (i8) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj3;
                Uri uri = (Uri) obj2;
                C1497l c1497l = (C1497l) obj;
                MainActivity mainActivity2 = MainActivity.f6823T;
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(mainActivity.getContentResolver(), uri), new C0260a(0));
                    } else {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        InputStream inputStreamOpenInputStream3 = mainActivity.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream3 != null) {
                            try {
                                BitmapFactory.decodeStream(inputStreamOpenInputStream3, null, options);
                                inputStreamOpenInputStream3.close();
                                i4 = 1;
                                while (true) {
                                    i5 = i4 * 2;
                                    if (Math.max(options.outWidth, options.outHeight) / i5 >= 1536) {
                                        i4 = i5;
                                    } else {
                                        inputStreamOpenInputStream = mainActivity.getContentResolver().openInputStream(uri);
                                        if (inputStreamOpenInputStream != null) {
                                            try {
                                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                                options2.inSampleSize = i4;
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
                                    C2528a.m4937f(inputStreamOpenInputStream3, th3);
                                    throw th4;
                                }
                            }
                        } else {
                            i4 = 1;
                            while (true) {
                                i5 = i4 * 2;
                                if (Math.max(options.outWidth, options.outHeight) / i5 >= 1536) {
                                    i4 = i5;
                                } else {
                                    inputStreamOpenInputStream = mainActivity.getContentResolver().openInputStream(uri);
                                    if (inputStreamOpenInputStream != null) {
                                        BitmapFactory.Options options3 = new BitmapFactory.Options();
                                        options3.inSampleSize = i4;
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
                    int iMax = Math.max(bitmapDecodeBitmap.getWidth(), bitmapDecodeBitmap.getHeight());
                    if (iMax <= 1536) {
                        bitmap = bitmapDecodeBitmap;
                    } else {
                        float f = 1536 / iMax;
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeBitmap, (int) (bitmapDecodeBitmap.getWidth() * f), (int) (bitmapDecodeBitmap.getHeight() * f), true);
                        AbstractC3284h.m5897d(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    String str = "action_orb_background.jpg";
                    String strM46h = i9 <= 1 ? "action_orb_background.jpg" : AbstractC0025a.m46h(i9, "action_orb_background_profile_", ".jpg");
                    try {
                        File filesDir = mainActivity.getFilesDir();
                        if (i9 > 1) {
                            str = "action_orb_background_profile_" + i9 + ".jpg";
                        }
                        File file = new File(filesDir, str);
                        File file2 = new File(mainActivity.getCacheDir(), strM46h + ".tmp");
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
                                z4 = true;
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
                mainActivity.runOnUiThread(new RunnableC0081G(z4, c1497l, 4));
                return;
            case 1:
                MainActivity mainActivity3 = (MainActivity) obj3;
                Uri uri2 = (Uri) obj2;
                C1497l c1497l2 = (C1497l) obj;
                MainActivity mainActivity4 = MainActivity.f6823T;
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(mainActivity3.getContentResolver(), uri2);
                        AbstractC3284h.m5897d(sourceCreateSource, "createSource(...)");
                        bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, new C0260a(1));
                    } else {
                        BitmapFactory.Options options4 = new BitmapFactory.Options();
                        options4.inJustDecodeBounds = true;
                        InputStream inputStreamOpenInputStream4 = mainActivity3.getContentResolver().openInputStream(uri2);
                        if (inputStreamOpenInputStream4 != null) {
                            try {
                                BitmapFactory.decodeStream(inputStreamOpenInputStream4, null, options4);
                                inputStreamOpenInputStream4.close();
                                i6 = 1;
                                while (true) {
                                    i7 = i6 * 2;
                                    if (Math.max(options4.outWidth, options4.outHeight) / i7 >= 2048) {
                                        i6 = i7;
                                    } else {
                                        inputStreamOpenInputStream2 = mainActivity3.getContentResolver().openInputStream(uri2);
                                        if (inputStreamOpenInputStream2 != null) {
                                            try {
                                                BitmapFactory.Options options5 = new BitmapFactory.Options();
                                                options5.inSampleSize = i6;
                                                options5.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                                Bitmap bitmapDecodeStream3 = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options5);
                                                inputStreamOpenInputStream2.close();
                                                bitmapDecodeBitmap = bitmapDecodeStream3;
                                            } catch (Throwable th8) {
                                                try {
                                                    throw th8;
                                                } catch (Throwable th9) {
                                                    C2528a.m4937f(inputStreamOpenInputStream2, th8);
                                                    throw th9;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th10) {
                                try {
                                    throw th10;
                                } catch (Throwable th11) {
                                    C2528a.m4937f(inputStreamOpenInputStream4, th10);
                                    throw th11;
                                }
                            }
                        } else {
                            i6 = 1;
                            while (true) {
                                i7 = i6 * 2;
                                if (Math.max(options4.outWidth, options4.outHeight) / i7 >= 2048) {
                                    i6 = i7;
                                } else {
                                    inputStreamOpenInputStream2 = mainActivity3.getContentResolver().openInputStream(uri2);
                                    if (inputStreamOpenInputStream2 != null) {
                                        BitmapFactory.Options options6 = new BitmapFactory.Options();
                                        options6.inSampleSize = i6;
                                        options6.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                        Bitmap bitmapDecodeStream4 = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options6);
                                        inputStreamOpenInputStream2.close();
                                        bitmapDecodeBitmap = bitmapDecodeStream4;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
                if (bitmapDecodeBitmap != null) {
                    int iMax2 = Math.max(bitmapDecodeBitmap.getWidth(), bitmapDecodeBitmap.getHeight());
                    if (iMax2 <= 2048) {
                        bitmap2 = bitmapDecodeBitmap;
                    } else {
                        float f4 = 2048 / iMax2;
                        int width = (int) (bitmapDecodeBitmap.getWidth() * f4);
                        if (width < 1) {
                            width = 1;
                        }
                        int height = (int) (bitmapDecodeBitmap.getHeight() * f4);
                        if (height < 1) {
                            height = 1;
                        }
                        Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeBitmap, width, height, true);
                        AbstractC3284h.m5897d(bitmapCreateScaledBitmap2, "createScaledBitmap(...)");
                        bitmap2 = bitmapCreateScaledBitmap2;
                    }
                    String str2 = "side_deck_background.jpg";
                    String strM46h2 = i9 <= 1 ? "side_deck_background.jpg" : AbstractC0025a.m46h(i9, "side_deck_background_profile_", ".jpg");
                    try {
                        File filesDir2 = mainActivity3.getFilesDir();
                        if (i9 > 1) {
                            str2 = "side_deck_background_profile_" + i9 + ".jpg";
                        }
                        File file3 = new File(filesDir2, str2);
                        File file4 = new File(mainActivity3.getCacheDir(), strM46h2 + ".tmp");
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                        try {
                            bitmap2.compress(Bitmap.CompressFormat.JPEG, 94, fileOutputStream2);
                            fileOutputStream2.close();
                            if (!file3.exists() || file3.delete()) {
                                AbstractC3159b.m5799s(file4, file3);
                                file4.delete();
                                if (bitmap2 != bitmapDecodeBitmap) {
                                    bitmap2.recycle();
                                }
                                bitmapDecodeBitmap.recycle();
                                z5 = true;
                            } else {
                                if (bitmap2 != bitmapDecodeBitmap) {
                                    bitmap2.recycle();
                                }
                                bitmapDecodeBitmap.recycle();
                                z5 = false;
                            }
                        } catch (Throwable th12) {
                            try {
                                throw th12;
                            } catch (Throwable th13) {
                                C2528a.m4937f(fileOutputStream2, th12);
                                throw th13;
                            }
                        }
                    } catch (Throwable th14) {
                        if (bitmap2 != bitmapDecodeBitmap) {
                            bitmap2.recycle();
                        }
                        bitmapDecodeBitmap.recycle();
                        throw th14;
                    }
                } else {
                    z5 = false;
                }
                mainActivity3.runOnUiThread(new RunnableC0081G(z5, c1497l2, i10));
                return;
            default:
                final C1520j c1520j = (C1520j) obj3;
                final C1385i c1385i = (C1385i) obj2;
                Runnable runnable = (Runnable) obj;
                InterfaceC1844c interfaceC1844c = c1520j.f5302f;
                try {
                    try {
                        InterfaceC1636d interfaceC1636d = c1520j.f5299c;
                        Objects.requireNonNull(interfaceC1636d);
                        ((C1641i) interfaceC1844c).m3209f(new C0090P(7, interfaceC1636d));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) c1520j.f5297a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((C1641i) interfaceC1844c).m3209f(new InterfaceC1843b() { // from class: Z1.e
                                @Override // p120b2.InterfaceC1843b
                                /* JADX INFO: renamed from: a */
                                public final Object mo172a() {
                                    c1520j.f5300d.m2743a(c1385i, i9 + 1, false);
                                    return null;
                                }
                            });
                        } else {
                            c1520j.m2745a(c1385i, i9);
                        }
                        break;
                    } catch (C1842a unused3) {
                        c1520j.f5300d.m2743a(c1385i, i9 + 1, false);
                        break;
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }
}
