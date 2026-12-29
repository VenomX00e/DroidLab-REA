package p047J2;

import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p002A1.C0017c;
import p013C2.C0128o;
import p106Y2.AbstractC1489d;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0937r implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f3643i;

    /* JADX INFO: renamed from: j */
    public final C0128o f3644j;

    /* JADX INFO: renamed from: k */
    public long f3645k;

    /* JADX INFO: renamed from: l */
    public float f3646l;

    /* JADX INFO: renamed from: n */
    public long f3648n;

    /* JADX INFO: renamed from: o */
    public long f3649o;

    /* JADX INFO: renamed from: p */
    public long f3650p;

    /* JADX INFO: renamed from: q */
    public float f3651q;

    /* JADX INFO: renamed from: m */
    public EnumC0936q f3647m = EnumC0936q.f3633i;

    /* JADX INFO: renamed from: r */
    public final C0935p f3652r = new C0935p();

    /* JADX INFO: renamed from: s */
    public final C0935p f3653s = new C0935p();

    public C0937r(GestureDetectionService gestureDetectionService, C0128o c0128o) {
        this.f3643i = gestureDetectionService;
        this.f3644j = c0128o;
    }

    /* JADX INFO: renamed from: a */
    public final void m1754a() {
        this.f3647m = EnumC0936q.f3633i;
        this.f3648n = 0L;
        this.f3649o = 0L;
        this.f3650p = 0L;
        this.f3651q = 0.0f;
        C0935p c0935p = this.f3652r;
        c0935p.f3629a = 0;
        c0935p.f3630b = 0L;
        c0935p.f3631c = 0;
        c0935p.f3632d = 0L;
        C0935p c0935p2 = this.f3653s;
        c0935p2.f3629a = 0;
        c0935p2.f3630b = 0L;
        c0935p2.f3631c = 0;
        c0935p2.f3632d = 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m1755b(SensorManager sensorManager) {
        AbstractC3284h.m5898e(sensorManager, "sensorManager");
        m1754a();
        this.f3646l = 0.0f;
        Sensor defaultSensor = sensorManager.getDefaultSensor(4);
        if (defaultSensor != null) {
            sensorManager.registerListener(this, defaultSensor, 0);
            Log.d("DroidLab.WristTwist", "WristTwist registered with Gyroscope");
        } else {
            Log.w("DroidLab.WristTwist", "Gyroscope not available for WristTwist");
        }
        Sensor defaultSensor2 = sensorManager.getDefaultSensor(10);
        if (defaultSensor2 != null) {
            sensorManager.registerListener(this, defaultSensor2, 0);
            Log.d("DroidLab.WristTwist", "WristTwist registered with Linear Accelerometer");
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float f;
        float f4;
        float f5;
        if (sensorEvent == null) {
            return;
        }
        if (sensorEvent.sensor.getType() == 10) {
            float[] fArr = sensorEvent.values;
            float f6 = fArr[0];
            float f7 = fArr[1];
            float f8 = fArr[2];
            this.f3646l = (float) Math.sqrt((f8 * f8) + (f7 * f7) + (f6 * f6));
            return;
        }
        if (sensorEvent.sensor.getType() == 4) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f3645k < 400) {
                return;
            }
            if (this.f3646l > 15.0f) {
                m1754a();
                return;
            }
            float[] fArr2 = sensorEvent.values;
            float f9 = fArr2[0];
            float f10 = fArr2[1];
            float f11 = fArr2[2];
            SharedPreferences sharedPreferences = this.f3643i.getSharedPreferences("droidlab_prefs", 0);
            AbstractC3284h.m5895b(sharedPreferences);
            float f12 = 50.0f;
            try {
                f12 = sharedPreferences.getFloat("feature_config_wrist_twist_sensitivity", 50.0f);
            } catch (ClassCastException unused) {
                try {
                    f12 = sharedPreferences.getInt("feature_config_wrist_twist_sensitivity", (int) 50.0f);
                } catch (ClassCastException unused2) {
                    try {
                        f12 = sharedPreferences.getLong("feature_config_wrist_twist_sensitivity", (long) 50.0f);
                    } catch (ClassCastException unused3) {
                    }
                }
            }
            float f13 = 4.2f - (0.03f * f12);
            float fM2657g = AbstractC1489d.m2657g(f12, 0.3f, 45.0f, 0.017453292f);
            EnumC0936q enumC0936q = this.f3647m;
            EnumC0936q enumC0936q2 = EnumC0936q.f3633i;
            if (enumC0936q != enumC0936q2 && jCurrentTimeMillis - this.f3648n > 1800) {
                this.f3647m = enumC0936q2;
            }
            if (this.f3647m != enumC0936q2) {
                long j4 = this.f3650p;
                if (j4 != 0) {
                    f = 0.0f;
                    float f14 = (sensorEvent.timestamp - j4) / 1.0E9f;
                    if (f14 > 0.0f && f14 < 0.1f) {
                        this.f3651q = (f14 * f10) + this.f3651q;
                    }
                } else {
                    f = 0.0f;
                }
                this.f3650p = sensorEvent.timestamp;
            } else {
                f = 0.0f;
            }
            boolean z4 = Math.abs(f10) > f13 && Math.abs(f10) > Math.abs(f9) * 1.2f && Math.abs(f10) > Math.abs(f11) * 1.2f;
            float f15 = 0.35f * f13;
            EnumC0936q enumC0936q3 = this.f3647m;
            EnumC0936q enumC0936q4 = EnumC0936q.f3640p;
            EnumC0936q enumC0936q5 = EnumC0936q.f3638n;
            EnumC0936q enumC0936q6 = EnumC0936q.f3636l;
            EnumC0936q enumC0936q7 = EnumC0936q.f3634j;
            if (enumC0936q3 == enumC0936q7 || enumC0936q3 == enumC0936q6 || enumC0936q3 == enumC0936q5 || enumC0936q3 == enumC0936q4) {
                f4 = fM2657g;
                f5 = f9;
                if (jCurrentTimeMillis - this.f3649o > 400) {
                    this.f3647m = enumC0936q2;
                }
            } else {
                f4 = fM2657g;
                f5 = f9;
            }
            int iOrdinal = this.f3647m.ordinal();
            C0128o c0128o = this.f3644j;
            boolean z5 = z4;
            switch (iOrdinal) {
                case 0:
                    if (z5) {
                        if (f10 < (-f13)) {
                            this.f3647m = enumC0936q7;
                            this.f3648n = jCurrentTimeMillis;
                            this.f3649o = jCurrentTimeMillis;
                            this.f3651q = 0.0f;
                            this.f3650p = sensorEvent.timestamp;
                        } else if (f10 > f13) {
                            this.f3647m = enumC0936q5;
                            this.f3648n = jCurrentTimeMillis;
                            this.f3649o = jCurrentTimeMillis;
                            this.f3651q = 0.0f;
                            this.f3650p = sensorEvent.timestamp;
                        }
                    }
                    break;
                case 1:
                    if (z5 && f10 > f13) {
                        if (Math.abs(this.f3651q) < f4) {
                            this.f3647m = enumC0936q2;
                        } else {
                            this.f3647m = EnumC0936q.f3635k;
                            this.f3649o = jCurrentTimeMillis;
                            this.f3651q = 0.0f;
                            this.f3650p = sensorEvent.timestamp;
                        }
                    }
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    if (z5 && f10 < (-f13)) {
                        if (Math.abs(this.f3651q) < f4) {
                            this.f3647m = enumC0936q2;
                        } else {
                            this.f3647m = enumC0936q6;
                            this.f3649o = jCurrentTimeMillis;
                            this.f3651q = 0.0f;
                            this.f3650p = sensorEvent.timestamp;
                        }
                    }
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    if (z5 && f10 > f13) {
                        if (Math.abs(this.f3651q) < f4) {
                            this.f3647m = enumC0936q2;
                        } else {
                            this.f3647m = EnumC0936q.f3637m;
                            this.f3649o = jCurrentTimeMillis;
                            this.f3651q = 0.0f;
                            this.f3650p = sensorEvent.timestamp;
                        }
                    }
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    if (Math.abs(this.f3651q) >= f4 && Math.abs(f10) < f15) {
                        Log.d("DroidLab.WristTwist", "Inward Twist Confirmed!");
                        c0128o.mo64h("inward");
                        this.f3645k = jCurrentTimeMillis;
                        m1754a();
                    }
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    if (z5 && f10 < (-f13)) {
                        if (Math.abs(this.f3651q) < f4) {
                            this.f3647m = enumC0936q2;
                        } else {
                            this.f3647m = EnumC0936q.f3639o;
                            this.f3649o = jCurrentTimeMillis;
                            this.f3651q = 0.0f;
                            this.f3650p = sensorEvent.timestamp;
                        }
                    }
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (z5 && f10 > f13) {
                        if (Math.abs(this.f3651q) < f4) {
                            this.f3647m = enumC0936q2;
                        } else {
                            this.f3647m = enumC0936q4;
                            this.f3649o = jCurrentTimeMillis;
                            this.f3651q = 0.0f;
                            this.f3650p = sensorEvent.timestamp;
                        }
                    }
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (z5 && f10 < (-f13)) {
                        if (Math.abs(this.f3651q) < f4) {
                            this.f3647m = enumC0936q2;
                        } else {
                            this.f3647m = EnumC0936q.f3641q;
                            this.f3649o = jCurrentTimeMillis;
                            this.f3651q = f;
                            this.f3650p = sensorEvent.timestamp;
                        }
                    }
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    if (Math.abs(this.f3651q) >= f4 && Math.abs(f10) < f15) {
                        Log.d("DroidLab.WristTwist", "Outward Twist Confirmed!");
                        c0128o.mo64h("outward");
                        this.f3645k = jCurrentTimeMillis;
                        m1754a();
                    }
                    break;
                default:
                    throw new C0017c();
            }
            if (Math.abs(f5) <= Math.abs(f10) * 1.2f || Math.abs(f5) <= Math.abs(f11) * 1.2f) {
                return;
            }
            C0935p c0935p = this.f3653s;
            C0935p c0935p2 = this.f3652r;
            if (f5 > f13) {
                if (c0935p2.f3629a != -1 || jCurrentTimeMillis - c0935p2.f3630b >= 400) {
                    final int i4 = 1;
                    c0935p.m1753a(jCurrentTimeMillis, 1, new InterfaceC3202a(this) { // from class: J2.o

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ C0937r f3627j;

                        {
                            this.f3627j = this;
                        }

                        @Override // p211v3.InterfaceC3202a
                        /* JADX INFO: renamed from: a */
                        public final Object mo135a() {
                            switch (i4) {
                                case 0:
                                    Log.d("DroidLab.WristTwist", "Upward Twist Confirmed!");
                                    C0937r c0937r = this.f3627j;
                                    c0937r.f3644j.mo64h("upward");
                                    c0937r.f3645k = jCurrentTimeMillis;
                                    c0937r.m1754a();
                                    break;
                                case 1:
                                    Log.d("DroidLab.WristTwist", "Downward Twist Confirmed!");
                                    C0937r c0937r2 = this.f3627j;
                                    c0937r2.f3644j.mo64h("downward");
                                    c0937r2.f3645k = jCurrentTimeMillis;
                                    c0937r2.m1754a();
                                    break;
                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                    Log.d("DroidLab.WristTwist", "Downward Twist Confirmed!");
                                    C0937r c0937r3 = this.f3627j;
                                    c0937r3.f3644j.mo64h("downward");
                                    c0937r3.f3645k = jCurrentTimeMillis;
                                    c0937r3.m1754a();
                                    break;
                                default:
                                    Log.d("DroidLab.WristTwist", "Upward Twist Confirmed!");
                                    C0937r c0937r4 = this.f3627j;
                                    c0937r4.f3644j.mo64h("upward");
                                    c0937r4.f3645k = jCurrentTimeMillis;
                                    c0937r4.m1754a();
                                    break;
                            }
                            return C2246m.f7694a;
                        }
                    });
                    return;
                } else {
                    final int i5 = 0;
                    c0935p2.m1753a(jCurrentTimeMillis, 1, new InterfaceC3202a(this) { // from class: J2.o

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ C0937r f3627j;

                        {
                            this.f3627j = this;
                        }

                        @Override // p211v3.InterfaceC3202a
                        /* JADX INFO: renamed from: a */
                        public final Object mo135a() {
                            switch (i5) {
                                case 0:
                                    Log.d("DroidLab.WristTwist", "Upward Twist Confirmed!");
                                    C0937r c0937r = this.f3627j;
                                    c0937r.f3644j.mo64h("upward");
                                    c0937r.f3645k = jCurrentTimeMillis;
                                    c0937r.m1754a();
                                    break;
                                case 1:
                                    Log.d("DroidLab.WristTwist", "Downward Twist Confirmed!");
                                    C0937r c0937r2 = this.f3627j;
                                    c0937r2.f3644j.mo64h("downward");
                                    c0937r2.f3645k = jCurrentTimeMillis;
                                    c0937r2.m1754a();
                                    break;
                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                    Log.d("DroidLab.WristTwist", "Downward Twist Confirmed!");
                                    C0937r c0937r3 = this.f3627j;
                                    c0937r3.f3644j.mo64h("downward");
                                    c0937r3.f3645k = jCurrentTimeMillis;
                                    c0937r3.m1754a();
                                    break;
                                default:
                                    Log.d("DroidLab.WristTwist", "Upward Twist Confirmed!");
                                    C0937r c0937r4 = this.f3627j;
                                    c0937r4.f3644j.mo64h("upward");
                                    c0937r4.f3645k = jCurrentTimeMillis;
                                    c0937r4.m1754a();
                                    break;
                            }
                            return C2246m.f7694a;
                        }
                    });
                    return;
                }
            }
            if (f5 < (-f13)) {
                if (c0935p.f3629a != 1 || jCurrentTimeMillis - c0935p.f3630b >= 400) {
                    final int i6 = 3;
                    c0935p2.m1753a(jCurrentTimeMillis, -1, new InterfaceC3202a(this) { // from class: J2.o

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ C0937r f3627j;

                        {
                            this.f3627j = this;
                        }

                        @Override // p211v3.InterfaceC3202a
                        /* JADX INFO: renamed from: a */
                        public final Object mo135a() {
                            switch (i6) {
                                case 0:
                                    Log.d("DroidLab.WristTwist", "Upward Twist Confirmed!");
                                    C0937r c0937r = this.f3627j;
                                    c0937r.f3644j.mo64h("upward");
                                    c0937r.f3645k = jCurrentTimeMillis;
                                    c0937r.m1754a();
                                    break;
                                case 1:
                                    Log.d("DroidLab.WristTwist", "Downward Twist Confirmed!");
                                    C0937r c0937r2 = this.f3627j;
                                    c0937r2.f3644j.mo64h("downward");
                                    c0937r2.f3645k = jCurrentTimeMillis;
                                    c0937r2.m1754a();
                                    break;
                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                    Log.d("DroidLab.WristTwist", "Downward Twist Confirmed!");
                                    C0937r c0937r3 = this.f3627j;
                                    c0937r3.f3644j.mo64h("downward");
                                    c0937r3.f3645k = jCurrentTimeMillis;
                                    c0937r3.m1754a();
                                    break;
                                default:
                                    Log.d("DroidLab.WristTwist", "Upward Twist Confirmed!");
                                    C0937r c0937r4 = this.f3627j;
                                    c0937r4.f3644j.mo64h("upward");
                                    c0937r4.f3645k = jCurrentTimeMillis;
                                    c0937r4.m1754a();
                                    break;
                            }
                            return C2246m.f7694a;
                        }
                    });
                } else {
                    final int i7 = 2;
                    c0935p.m1753a(jCurrentTimeMillis, -1, new InterfaceC3202a(this) { // from class: J2.o

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ C0937r f3627j;

                        {
                            this.f3627j = this;
                        }

                        @Override // p211v3.InterfaceC3202a
                        /* JADX INFO: renamed from: a */
                        public final Object mo135a() {
                            switch (i7) {
                                case 0:
                                    Log.d("DroidLab.WristTwist", "Upward Twist Confirmed!");
                                    C0937r c0937r = this.f3627j;
                                    c0937r.f3644j.mo64h("upward");
                                    c0937r.f3645k = jCurrentTimeMillis;
                                    c0937r.m1754a();
                                    break;
                                case 1:
                                    Log.d("DroidLab.WristTwist", "Downward Twist Confirmed!");
                                    C0937r c0937r2 = this.f3627j;
                                    c0937r2.f3644j.mo64h("downward");
                                    c0937r2.f3645k = jCurrentTimeMillis;
                                    c0937r2.m1754a();
                                    break;
                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                    Log.d("DroidLab.WristTwist", "Downward Twist Confirmed!");
                                    C0937r c0937r3 = this.f3627j;
                                    c0937r3.f3644j.mo64h("downward");
                                    c0937r3.f3645k = jCurrentTimeMillis;
                                    c0937r3.m1754a();
                                    break;
                                default:
                                    Log.d("DroidLab.WristTwist", "Upward Twist Confirmed!");
                                    C0937r c0937r4 = this.f3627j;
                                    c0937r4.f3644j.mo64h("upward");
                                    c0937r4.f3645k = jCurrentTimeMillis;
                                    c0937r4.m1754a();
                                    break;
                            }
                            return C2246m.f7694a;
                        }
                    });
                }
            }
        }
    }
}
