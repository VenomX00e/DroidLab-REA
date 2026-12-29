package p042I2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import android.os.SystemClock;
import com.lightsourcelabs.droidlab.kineticglass.KineticGlassWallpaperService;
import java.io.File;
import java.nio.Buffer;
import p156j3.AbstractC2360w;
import p159k1.C2412i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I2.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0849c implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3291i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC0851e f3292j;

    public /* synthetic */ RunnableC0849c(SharedPreferencesOnSharedPreferenceChangeListenerC0851e sharedPreferencesOnSharedPreferenceChangeListenerC0851e, int i4) {
        this.f3291i = i4;
        this.f3292j = sharedPreferencesOnSharedPreferenceChangeListenerC0851e;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x035f  */
    @Override // java.lang.Runnable
    public final void run() {
        C0853g c0853g;
        boolean z4;
        Bitmap bitmapDecodeFile;
        switch (this.f3291i) {
            case 0:
                SharedPreferencesOnSharedPreferenceChangeListenerC0851e sharedPreferencesOnSharedPreferenceChangeListenerC0851e = this.f3292j;
                sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3308L = false;
                KineticGlassWallpaperService kineticGlassWallpaperService = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3312P;
                if (sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3326v && (c0853g = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3321q) != null) {
                    int i4 = c0853g.f3355b;
                    int i5 = c0853g.f3354a;
                    if (sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3328x) {
                        Bitmap bitmap = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3322r;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        int i6 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3324t;
                        int i7 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3325u;
                        File file = new File(kineticGlassWallpaperService.getFilesDir(), "kinetic_glass_source.jpg");
                        if (file.isFile()) {
                            int iMax = Math.max(i6, i7);
                            if (iMax > 2048) {
                                iMax = 2048;
                            }
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                            int i8 = 1;
                            while (true) {
                                int i9 = i8 * 2;
                                if (Math.max(options.outWidth, options.outHeight) / i9 >= iMax) {
                                    i8 = i9;
                                } else {
                                    String absolutePath = file.getAbsolutePath();
                                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                                    options2.inSampleSize = i8;
                                    options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath, options2);
                                }
                            }
                        } else {
                            bitmapDecodeFile = null;
                        }
                        sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3322r = bitmapDecodeFile;
                        if (bitmapDecodeFile != null) {
                            c0853g.m1639b();
                            int i10 = c0853g.f3360g;
                            if (i10 != 0) {
                                GLES20.glDeleteTextures(1, new int[]{i10}, 0);
                            }
                            int[] iArr = new int[1];
                            GLES20.glGenTextures(1, iArr, 0);
                            int i11 = iArr[0];
                            c0853g.f3360g = i11;
                            GLES20.glBindTexture(3553, i11);
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            GLUtils.texImage2D(3553, 0, bitmapDecodeFile, 0);
                            float width = bitmapDecodeFile.getWidth() / bitmapDecodeFile.getHeight();
                            float f = i5 / i4;
                            if (width > f) {
                                c0853g.f3363j = f / width;
                                c0853g.f3364k = 1.0f;
                            } else {
                                c0853g.f3363j = 1.0f;
                                c0853g.f3364k = width / f;
                            }
                        }
                        sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3328x = false;
                        if (Build.VERSION.SDK_INT >= 27) {
                            sharedPreferencesOnSharedPreferenceChangeListenerC0851e.notifyColorsChanged();
                        }
                    }
                    if (sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3329y) {
                        Bitmap bitmap2 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3323s;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        Bitmap bitmapDecodeFile2 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.m1633f("kinetic_glass_dock_surface", "glass").equals("image") ? BitmapFactory.decodeFile(new File(kineticGlassWallpaperService.getFilesDir(), "kinetic_glass_dock.jpg").getAbsolutePath()) : null;
                        sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3323s = bitmapDecodeFile2;
                        c0853g.m1639b();
                        int i12 = c0853g.f3361h;
                        if (i12 != 0) {
                            GLES20.glDeleteTextures(1, new int[]{i12}, 0);
                        }
                        c0853g.f3361h = 0;
                        if (bitmapDecodeFile2 != null) {
                            int[] iArr2 = new int[1];
                            GLES20.glGenTextures(1, iArr2, 0);
                            int i13 = iArr2[0];
                            c0853g.f3361h = i13;
                            GLES20.glBindTexture(3553, i13);
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            GLUtils.texImage2D(3553, 0, bitmapDecodeFile2, 0);
                            float width2 = bitmapDecodeFile2.getWidth();
                            int height = bitmapDecodeFile2.getHeight();
                            if (height < 1) {
                                height = 1;
                            }
                            c0853g.f3362i = width2 / height;
                        }
                        sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3329y = false;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    long j4 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3304H;
                    float fM6058o = j4 == 0 ? 1.0f : AbstractC3457a.m6058o((jUptimeMillis - j4) / 16.67f, 0.5f, 4.0f);
                    sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3304H = jUptimeMillis;
                    float f4 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3300D;
                    float f5 = fM6058o * 0.14f;
                    sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3300D = (Math.min(1.0f, f5) * (sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3298B - f4)) + f4;
                    float f6 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3301E;
                    sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3301E = (Math.min(1.0f, f5) * (sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3299C - f6)) + f6;
                    long j5 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3303G;
                    long j6 = jUptimeMillis - j5;
                    float f7 = (j5 <= 0 || j6 >= 1000) ? -1.0f : j6 / 1000.0f;
                    float f8 = (jUptimeMillis % 120000) / 1000.0f;
                    C0852f c0852fM1628a = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.m1628a();
                    int i14 = c0852fM1628a.f3349s;
                    float f9 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3300D;
                    float f10 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3301E;
                    float f11 = sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3302F;
                    int i15 = c0853g.f3365l;
                    if (c0853g.f3360g != 0 && c0853g.m1639b()) {
                        GLES20.glUseProgram(c0853g.f3359f);
                        GLES20.glEnableVertexAttribArray(i15);
                        GLES20.glVertexAttribPointer(c0853g.f3365l, 2, 5126, false, 0, (Buffer) c0853g.f3367n);
                        c0853g.m1641d(0, "uTexture");
                        c0853g.m1641d(1, "uDockTexture");
                        GLES20.glUniform2f(((Number) AbstractC2360w.m4610i(c0853g.f3366m, "uResolution")).intValue(), i5, i4);
                        GLES20.glUniform2f(((Number) AbstractC2360w.m4610i(c0853g.f3366m, "uTextureScale")).intValue(), c0853g.f3363j, c0853g.f3364k);
                        c0853g.m1640c("uTime", f8);
                        GLES20.glUniform2f(((Number) AbstractC2360w.m4610i(c0853g.f3366m, "uTilt")).intValue(), f9, f10);
                        c0853g.m1640c("uPageOffset", f11 - 0.5f);
                        c0853g.m1640c("uDockEnabled", c0852fM1628a.f3331a ? 1.0f : 0.0f);
                        GLES20.glUniform4f(((Number) AbstractC2360w.m4610i(c0853g.f3366m, "uDock")).intValue(), c0852fM1628a.f3332b, c0852fM1628a.f3333c, c0852fM1628a.f3334d, c0852fM1628a.f3335e);
                        c0853g.m1640c("uDockImageEnabled", (!c0852fM1628a.f3336f || c0853g.f3361h == 0) ? 0.0f : 1.0f);
                        GLES20.glUniform4f(((Number) AbstractC2360w.m4610i(c0853g.f3366m, "uDockImage")).intValue(), c0852fM1628a.f3337g, c0852fM1628a.f3338h, c0852fM1628a.f3339i, c0852fM1628a.f3340j);
                        c0853g.m1640c("uDockTextureAspect", c0853g.f3362i);
                        c0853g.m1641d(c0852fM1628a.f3341k, "uDockImageEffect");
                        c0853g.m1640c("uDockImageEffectIntensity", c0852fM1628a.f3342l);
                        GLES20.glUniform4f(((Number) AbstractC2360w.m4610i(c0853g.f3366m, "uGlass")).intValue(), c0852fM1628a.f3343m, c0852fM1628a.f3344n, c0852fM1628a.f3346p, c0852fM1628a.f3347q);
                        c0853g.m1640c("uGrain", c0852fM1628a.f3345o);
                        c0853g.m1640c("uHighlight", c0852fM1628a.f3348r);
                        c0853g.m1641d(i14, "uHomeEffect");
                        c0853g.m1640c("uHomeIntensity", c0852fM1628a.f3350t);
                        c0853g.m1641d(c0852fM1628a.f3351u, "uQuality");
                        c0853g.m1640c("uReaction", f7);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, c0853g.f3360g);
                        GLES20.glActiveTexture(33985);
                        int i16 = c0853g.f3361h;
                        if (i16 == 0) {
                            i16 = c0853g.f3360g;
                        }
                        GLES20.glBindTexture(3553, i16);
                        GLES20.glDrawArrays(5, 0, 4);
                        GLES20.glDisableVertexAttribArray(i15);
                        EGL14.eglSwapBuffers(c0853g.f3356c, c0853g.f3358e);
                    }
                    boolean z5 = Math.abs(sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3299C - sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3301E) + Math.abs(sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3298B - sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3300D) > 0.006f;
                    if (c0852fM1628a.f3353w) {
                        z4 = true;
                        if (i14 != 1 && i14 != 2) {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                    if (f7 >= 0.0f || z5 || z4) {
                        sharedPreferencesOnSharedPreferenceChangeListenerC0851e.m1636i(false);
                    }
                }
                break;
            case 1:
                SharedPreferencesOnSharedPreferenceChangeListenerC0851e sharedPreferencesOnSharedPreferenceChangeListenerC0851e2 = this.f3292j;
                sharedPreferencesOnSharedPreferenceChangeListenerC0851e2.m1635h();
                sharedPreferencesOnSharedPreferenceChangeListenerC0851e2.f3313i.quitSafely();
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                this.f3292j.m1635h();
                break;
            default:
                SharedPreferencesOnSharedPreferenceChangeListenerC0851e sharedPreferencesOnSharedPreferenceChangeListenerC0851e3 = this.f3292j;
                sharedPreferencesOnSharedPreferenceChangeListenerC0851e3.m1637j();
                if (sharedPreferencesOnSharedPreferenceChangeListenerC0851e3.f3326v) {
                    sharedPreferencesOnSharedPreferenceChangeListenerC0851e3.m1634g();
                }
                break;
        }
    }
}
