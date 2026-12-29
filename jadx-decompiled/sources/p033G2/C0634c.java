package p033G2;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.util.Log;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p005B.AbstractC0025a;
import p013C2.AbstractC0100a;
import p013C2.RunnableC0104c;
import p146h2.C2148g;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: G2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0634c {

    /* JADX INFO: renamed from: d */
    public static final C2148g f2636d = new C2148g(14);

    /* JADX INFO: renamed from: e */
    public static volatile C0634c f2637e;

    /* JADX INFO: renamed from: a */
    public final Context f2638a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f2639b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f2640c;

    public C0634c(Context context) {
        this.f2638a = context;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f2639b = executorServiceNewSingleThreadExecutor;
        this.f2640c = new ConcurrentHashMap();
        executorServiceNewSingleThreadExecutor.execute(new RunnableC0104c(15, this));
    }

    /* JADX INFO: renamed from: a */
    public static short[] m1229a() {
        int i4 = (int) ((((double) 120) / 1000.0d) * ((double) 22050));
        short[] sArr = new short[i4];
        int i5 = i4 / 2;
        double d3 = 0.0d;
        double d4 = 0.0d;
        for (int i6 = 0; i6 < i4; i6++) {
            if (i6 < i5) {
                d4 += 0.6838841150671658d;
                sArr[i6] = (short) AbstractC3457a.m6059p((int) (Math.sin(d4) * Math.exp((-(((double) i6) / ((double) i5))) * 25.0d) * 26000.0d), -32767, 32767);
            } else {
                d3 += 0.45592274337811056d;
                sArr[i6] = (short) AbstractC3457a.m6059p((int) (Math.sin(d3) * Math.exp((-(((double) (i6 - i5)) / ((double) i5))) * 22.0d) * 28000.0d), -32767, 32767);
            }
        }
        return sArr;
    }

    /* JADX INFO: renamed from: b */
    public static short[] m1230b() {
        double d3 = 22050;
        int i4 = (int) ((((double) 380) / 1000.0d) * d3);
        short[] sArr = new short[i4];
        double d4 = 0.0d;
        for (int i5 = 0; i5 < i4; i5++) {
            double d5 = ((double) i5) / ((double) i4);
            double d6 = 1.0d - (0.96d * d5);
            d4 += ((((8000.0d * d6) * d6) + 60.0d) * 6.283185307179586d) / d3;
            sArr[i5] = (short) AbstractC3457a.m6059p((int) (Math.sin(d4) * (1.0d - (d5 * 0.8d)) * Math.exp((-d5) * 3.5d) * 24000.0d), -32767, 32767);
        }
        return sArr;
    }

    /* JADX INFO: renamed from: c */
    public static short[] m1231c() {
        double d3 = 22050;
        int i4 = (int) ((((double) 300) / 1000.0d) * d3);
        short[] sArr = new short[i4];
        double d4 = 0.0d;
        for (int i5 = 0; i5 < i4; i5++) {
            double d5 = ((double) i5) / ((double) i4);
            double d6 = 3.0d * d5;
            int i6 = (int) d6;
            d4 += ((i6 != 0 ? i6 != 1 ? 293.6d : 587.3d : 880.0d) * 6.283185307179586d) / d3;
            double d7 = d6 - ((double) i6);
            double d8 = 1.0d;
            double dExp = Math.exp((-d5) * 2.0d) * (1.0d - d7);
            if (Math.sin(d4) <= 0.0d) {
                d8 = -1.0d;
            }
            sArr[i5] = (short) AbstractC3457a.m6059p((int) (d8 * dExp * 0.5d * 22000.0d), -32767, 32767);
        }
        return sArr;
    }

    /* JADX INFO: renamed from: d */
    public static short[] m1232d() {
        double d3 = 22050;
        int i4 = (int) ((((double) 80) / 1000.0d) * d3);
        short[] sArr = new short[i4];
        double d4 = 0.0d;
        for (int i5 = 0; i5 < i4; i5++) {
            double d5 = ((double) i5) / ((double) i4);
            d4 += ((((1.0d - d5) * 1800.0d) + 200.0d) * 6.283185307179586d) / d3;
            sArr[i5] = (short) AbstractC3457a.m6059p((int) (Math.sin(d4) * Math.exp((-d5) * 22.0d) * 28000.0d), -32767, 32767);
        }
        return sArr;
    }

    /* JADX INFO: renamed from: e */
    public static short[] m1233e() {
        double d3 = 22050;
        int i4 = (int) ((((double) 380) / 1000.0d) * d3);
        short[] sArr = new short[i4];
        double d4 = 0.0d;
        double d5 = 0.0d;
        for (int i5 = 0; i5 < i4; i5++) {
            double d6 = ((double) i5) / ((double) i4);
            d4 += ((((1.0d - (d6 * d6)) * 1200.0d) + 80.0d) * 6.283185307179586d) / d3;
            d5 += ((((1.0d - d6) * 2400.0d) + 120.0d) * 6.283185307179586d) / d3;
            sArr[i5] = (short) AbstractC3457a.m6059p((int) (((Math.sin(d5) * 0.3d) + (Math.sin(d4) * 0.7d)) * Math.exp((-d6) * 2.8d) * 26000.0d), -32767, 32767);
        }
        return sArr;
    }

    /* JADX INFO: renamed from: f */
    public static short[] m1234f() {
        double d3 = 22050;
        int i4 = (int) ((((double) 360) / 1000.0d) * d3);
        short[] sArr = new short[i4];
        double dRandom = 0.0d;
        for (int i5 = 0; i5 < i4; i5++) {
            double d4 = ((double) i5) / ((double) i4);
            dRandom += ((((Math.random() * 40.0d) - 20.0d) + ((1.0d - (0.9d * d4)) * 420.0d)) * 6.283185307179586d) / d3;
            sArr[i5] = (short) AbstractC3457a.m6059p((int) (Math.sin(dRandom) * Math.exp((-d4) * 1.5d) * (1.0d - d4) * 23000.0d), -32767, 32767);
        }
        return sArr;
    }

    /* JADX INFO: renamed from: g */
    public static void m1235g(short[] sArr, float f) throws Throwable {
        Throwable th;
        Exception exc;
        AudioTrack audioTrack = null;
        try {
            try {
                try {
                    AudioTrack audioTrack2 = new AudioTrack(new AudioAttributes.Builder().setUsage(1).setContentType(4).build(), new AudioFormat.Builder().setSampleRate(22050).setChannelMask(4).setEncoding(2).build(), sArr.length * 2, 0, 0);
                    try {
                        audioTrack2.setVolume(AbstractC3457a.m6058o(f, 0.0f, 1.0f));
                        audioTrack2.write(sArr, 0, sArr.length);
                        audioTrack2.play();
                        long length = (((long) sArr.length) * 1000) / ((long) 22050);
                        if (length < 50) {
                            length = 50;
                        }
                        Thread.sleep(length);
                        audioTrack2.stop();
                        audioTrack2.release();
                    } catch (Exception e2) {
                        exc = e2;
                        audioTrack = audioTrack2;
                        Log.e("FxAudioHapticHelper", "Track playback failed: " + exc.getMessage());
                        if (audioTrack != null) {
                            audioTrack.stop();
                        }
                        if (audioTrack != null) {
                            audioTrack.release();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        audioTrack = audioTrack2;
                        if (audioTrack != null) {
                            try {
                                audioTrack.stop();
                            } catch (Exception unused) {
                                throw th;
                            }
                        }
                        if (audioTrack == null) {
                            throw th;
                        }
                        audioTrack.release();
                        throw th;
                    }
                } catch (Exception unused2) {
                }
            } catch (Exception e4) {
                exc = e4;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1236h(final String str, String str2, final float f) {
        AbstractC3284h.m5898e(str, "soundId");
        AbstractC3284h.m5898e(str2, "hapticId");
        if (!str2.equalsIgnoreCase("off")) {
            try {
                int i4 = Build.VERSION.SDK_INT;
                Context context = this.f2638a;
                Vibrator defaultVibrator = null;
                if (i4 >= 31) {
                    Object systemService = context.getSystemService("vibrator_manager");
                    VibratorManager vibratorManagerM187b = AbstractC0100a.m184C(systemService) ? AbstractC0100a.m187b(systemService) : null;
                    if (vibratorManagerM187b != null) {
                        defaultVibrator = vibratorManagerM187b.getDefaultVibrator();
                    }
                } else {
                    Object systemService2 = context.getSystemService("vibrator");
                    if (systemService2 instanceof Vibrator) {
                        defaultVibrator = (Vibrator) systemService2;
                    }
                }
                if (defaultVibrator != null && defaultVibrator.hasVibrator()) {
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                    if (lowerCase.equals("subtle")) {
                        defaultVibrator.vibrate(VibrationEffect.createOneShot(25L, 80));
                    } else if (lowerCase.equals("medium")) {
                        defaultVibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 30, 40, 30}, new int[]{0, 180, 0, 220}, -1));
                    } else {
                        defaultVibrator.vibrate(VibrationEffect.createOneShot(35L, 120));
                    }
                }
            } catch (Exception e2) {
                AbstractC0025a.m60v("Haptic error: ", e2.getMessage(), "FxAudioHapticHelper");
            }
        }
        if (!str.equalsIgnoreCase("none") && f > 0.001f) {
            this.f2639b.execute(new Runnable() { // from class: G2.b
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C0634c c0634c = this.f2633i;
                    String str3 = str;
                    float f4 = f;
                    try {
                        ConcurrentHashMap concurrentHashMap = c0634c.f2640c;
                        short[] sArrM1231c = (short[]) concurrentHashMap.get(str3);
                        if (sArrM1231c == null) {
                            switch (str3.hashCode()) {
                                case -1654479715:
                                    if (!str3.equals("digital_shutdown")) {
                                        sArrM1231c = null;
                                    } else {
                                        sArrM1231c = C0634c.m1231c();
                                        concurrentHashMap.put(str3, sArrM1231c);
                                    }
                                    break;
                                case -1140437805:
                                    if (!str3.equals("camera_shutter")) {
                                        sArrM1231c = null;
                                    } else {
                                        sArrM1231c = C0634c.m1229a();
                                        concurrentHashMap.put(str3, sArrM1231c);
                                    }
                                    break;
                                case -782081382:
                                    if (!str3.equals("vhs_power_down")) {
                                        sArrM1231c = null;
                                    } else {
                                        sArrM1231c = C0634c.m1234f();
                                        concurrentHashMap.put(str3, sArrM1231c);
                                    }
                                    break;
                                case 1538637977:
                                    if (!str3.equals("scifi_shutdown")) {
                                        sArrM1231c = null;
                                    } else {
                                        sArrM1231c = C0634c.m1233e();
                                        concurrentHashMap.put(str3, sArrM1231c);
                                    }
                                    break;
                                case 1723617846:
                                    if (!str3.equals("crt_power_down")) {
                                        sArrM1231c = null;
                                    } else {
                                        sArrM1231c = C0634c.m1230b();
                                        concurrentHashMap.put(str3, sArrM1231c);
                                    }
                                    break;
                                case 2131489784:
                                    if (!str3.equals("mechanical_click")) {
                                        sArrM1231c = null;
                                    } else {
                                        sArrM1231c = C0634c.m1232d();
                                        concurrentHashMap.put(str3, sArrM1231c);
                                    }
                                    break;
                                default:
                                    sArrM1231c = null;
                                    break;
                            }
                        }
                        if (sArrM1231c != null && sArrM1231c.length != 0) {
                            C0634c.m1235g(sArrM1231c, f4);
                        }
                    } catch (Exception e4) {
                        AbstractC0025a.m60v("Audio playback error: ", e4.getMessage(), "FxAudioHapticHelper");
                    }
                }
            });
        }
    }
}
