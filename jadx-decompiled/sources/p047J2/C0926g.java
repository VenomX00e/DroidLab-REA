package p047J2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import java.util.Locale;
import p005B.AbstractC0025a;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0104c;
import p013C2.RunnableC0130q;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0926g implements SensorEventListener, TextToSpeech.OnInitListener {

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f3584i;

    /* JADX INFO: renamed from: j */
    public TextToSpeech f3585j;

    /* JADX INFO: renamed from: k */
    public boolean f3586k;

    /* JADX INFO: renamed from: l */
    public float f3587l = -1.0f;

    /* JADX INFO: renamed from: m */
    public long f3588m;

    /* JADX INFO: renamed from: n */
    public final PowerManager f3589n;

    /* JADX INFO: renamed from: o */
    public PowerManager.WakeLock f3590o;

    /* JADX INFO: renamed from: p */
    public String f3591p;

    /* JADX INFO: renamed from: q */
    public String f3592q;

    /* JADX INFO: renamed from: r */
    public String f3593r;

    /* JADX INFO: renamed from: s */
    public long f3594s;

    /* JADX INFO: renamed from: t */
    public final Handler f3595t;

    /* JADX INFO: renamed from: u */
    public RunnableC0104c f3596u;

    public C0926g(GestureDetectionService gestureDetectionService) {
        this.f3584i = gestureDetectionService;
        Object systemService = gestureDetectionService.getSystemService("power");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.f3589n = (PowerManager) systemService;
        this.f3591p = "";
        this.f3592q = "";
        this.f3593r = "";
        this.f3595t = new Handler(Looper.getMainLooper());
        m1741b();
    }

    /* JADX INFO: renamed from: a */
    public final void m1740a() {
        RunnableC0104c runnableC0104c = this.f3596u;
        if (runnableC0104c != null) {
            this.f3595t.removeCallbacks(runnableC0104c);
        }
        this.f3596u = null;
        TextToSpeech textToSpeech = this.f3585j;
        this.f3585j = null;
        this.f3586k = false;
        if (textToSpeech != null) {
            new Thread(new RunnableC0095V(textToSpeech, 22, this), "TTS-Shutdown-Thread").start();
        }
        try {
            PowerManager.WakeLock wakeLock = this.f3590o;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
            this.f3590o = null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1741b() {
        try {
            this.f3585j = new TextToSpeech(this.f3584i.getApplicationContext(), this);
        } catch (Exception e2) {
            AbstractC0025a.m60v("Failed to instantiate TextToSpeech: ", e2.getMessage(), "DroidLab.ProximityReader");
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1742c() {
        long j4 = (long) (this.f3584i.getSharedPreferences("droidlab_prefs", 0).getFloat("feature_config_proximity_reader_window_seconds", 15.0f) * 1000);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j5 = this.f3594s;
        return j5 > 0 && jCurrentTimeMillis - j5 <= j4;
    }

    /* JADX INFO: renamed from: d */
    public final void m1743d(SensorManager sensorManager) {
        AbstractC3284h.m5898e(sensorManager, "sensorManager");
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        if (defaultSensor != null) {
            sensorManager.registerListener(this, defaultSensor, 3);
            Log.d("DroidLab.ProximityReader", "ProximityReader registered proximity sensor");
        }
        this.f3587l = -1.0f;
        this.f3588m = 0L;
        if (this.f3585j == null) {
            m1741b();
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i4) {
        if (i4 != 0) {
            Log.e("DroidLab.ProximityReader", "Failed to initialize TextToSpeech with status: " + i4);
            return;
        }
        TextToSpeech textToSpeech = this.f3585j;
        Integer numValueOf = textToSpeech != null ? Integer.valueOf(textToSpeech.setLanguage(Locale.getDefault())) : null;
        if ((numValueOf != null && numValueOf.intValue() == -1) || (numValueOf != null && numValueOf.intValue() == -2)) {
            Log.w("DroidLab.ProximityReader", "Default language not supported or missing data for TextToSpeech, falling back to US English");
            TextToSpeech textToSpeech2 = this.f3585j;
            numValueOf = textToSpeech2 != null ? Integer.valueOf(textToSpeech2.setLanguage(Locale.US)) : null;
        }
        if ((numValueOf != null && numValueOf.intValue() == -1) || (numValueOf != null && numValueOf.intValue() == -2)) {
            Log.e("DroidLab.ProximityReader", "Failed to set language for TextToSpeech");
        } else {
            this.f3586k = true;
            Log.d("DroidLab.ProximityReader", "TextToSpeech successfully initialized");
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        String strM58t;
        if (sensorEvent == null || sensorEvent.sensor.getType() != 8) {
            return;
        }
        float f = sensorEvent.values[0];
        float maximumRange = sensorEvent.sensor.getMaximumRange();
        boolean z4 = f < maximumRange && f < 5.0f;
        float f4 = this.f3587l;
        if (f4 != -1.0f) {
            boolean z5 = f4 < maximumRange && f4 < 5.0f;
            if (!z5 && z4) {
                this.f3588m = System.currentTimeMillis();
            } else if (z5 && !z4 && this.f3588m != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f3588m;
                this.f3588m = 0L;
                if (100 <= jCurrentTimeMillis && jCurrentTimeMillis < 651) {
                    Log.d("DroidLab.ProximityReader", "Wave gesture detected for notification readout! Duration: " + jCurrentTimeMillis + "ms");
                    long j4 = (long) (this.f3584i.getSharedPreferences("droidlab_prefs", 0).getFloat("feature_config_proximity_reader_window_seconds", 15.0f) * ((float) 1000));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j5 = this.f3594s;
                    if (j5 == 0 || jCurrentTimeMillis2 - j5 > j4) {
                        Log.d("DroidLab.ProximityReader", "No recent notification within the readout window.");
                    } else if (!this.f3586k || this.f3585j == null) {
                        Log.w("DroidLab.ProximityReader", "TTS not initialized or null, cannot speak");
                    } else {
                        try {
                            PowerManager.WakeLock wakeLock = this.f3590o;
                            if (wakeLock != null && wakeLock.isHeld()) {
                                wakeLock.release();
                                Log.d("DroidLab.ProximityReader", "Released screen wake lock early because gesture was detected");
                            }
                        } catch (Exception unused) {
                        }
                        String str = this.f3591p;
                        String str2 = this.f3592q;
                        String str3 = this.f3593r;
                        this.f3594s = 0L;
                        RunnableC0104c runnableC0104c = this.f3596u;
                        if (runnableC0104c != null) {
                            this.f3595t.removeCallbacks(runnableC0104c);
                        }
                        this.f3596u = null;
                        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                        if (gestureDetectionService != null) {
                            gestureDetectionService.f6758J0.post(new RunnableC0130q(gestureDetectionService, 1));
                        }
                        if (str2.length() > 0 && str3.length() > 0) {
                            StringBuilder sbM52n = AbstractC0025a.m52n("New notification from ", str, ". ", str2, ". ");
                            sbM52n.append(str3);
                            strM58t = sbM52n.toString();
                        } else if (str2.length() > 0) {
                            strM58t = "New notification from " + str + ". " + str2;
                        } else if (str3.length() > 0) {
                            strM58t = "New notification from " + str + ". " + str3;
                        } else {
                            strM58t = AbstractC0025a.m58t("New notification from ", str);
                        }
                        Log.d("DroidLab.ProximityReader", "Speaking: " + strM58t);
                        try {
                            TextToSpeech textToSpeech = this.f3585j;
                            if (textToSpeech != null) {
                                textToSpeech.speak(strM58t, 0, null, "DroidLabTTSReadout");
                            }
                        } catch (Exception e2) {
                            AbstractC0025a.m60v("Failed to speak: ", e2.getMessage(), "DroidLab.ProximityReader");
                        }
                    }
                }
            }
        }
        this.f3587l = f;
    }
}
