package p018D2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p152i3.C2239f;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0360v extends View {

    /* JADX INFO: renamed from: i */
    public final float f1799i;

    /* JADX INFO: renamed from: j */
    public final Path f1800j;

    /* JADX INFO: renamed from: k */
    public final Path f1801k;

    /* JADX INFO: renamed from: l */
    public final RectF f1802l;

    /* JADX INFO: renamed from: m */
    public final Paint f1803m;

    /* JADX INFO: renamed from: n */
    public final Paint f1804n;

    /* JADX INFO: renamed from: o */
    public final Paint f1805o;

    /* JADX INFO: renamed from: p */
    public final Paint f1806p;

    /* JADX INFO: renamed from: q */
    public final Paint f1807q;

    /* JADX INFO: renamed from: r */
    public final Paint f1808r;

    /* JADX INFO: renamed from: s */
    public final Paint f1809s;

    /* JADX INFO: renamed from: t */
    public float f1810t;

    /* JADX INFO: renamed from: u */
    public String f1811u;

    /* JADX INFO: renamed from: v */
    public boolean f1812v;

    /* JADX INFO: renamed from: w */
    public float f1813w;

    public C0360v(Context context) {
        super(context);
        this.f1799i = context.getResources().getDisplayMetrics().density;
        this.f1800j = new Path();
        this.f1801k = new Path();
        this.f1802l = new RectF();
        new RectF();
        this.f1803m = new Paint(1);
        this.f1804n = new Paint(1);
        this.f1805o = new Paint(1);
        this.f1806p = new Paint(1);
        this.f1807q = new Paint(1);
        this.f1808r = new Paint(1);
        this.f1809s = new Paint(1);
        this.f1811u = "assistant_uplight";
        this.f1812v = true;
        this.f1813w = 54.0f;
        setWillNotDraw(false);
    }

    /* JADX INFO: renamed from: c */
    public static final C2239f m846c(float f, float f4, float f5, C0360v c0360v, float f6, float f7, boolean z4) {
        float f8 = c0360v.f1799i;
        float f9 = (f - f4) - f5;
        if (f7 <= f9) {
            return new C2239f(Float.valueOf(z4 ? 3.0f * f8 : f6 - (3.0f * f8)), Float.valueOf(f4 + f7));
        }
        if (f7 > f9 + f5) {
            float f10 = (f7 - f9) - f5;
            return new C2239f(Float.valueOf(z4 ? (3.0f * f8) + f5 + f10 : ((f6 - f5) - (3.0f * f8)) - f10), Float.valueOf(f));
        }
        float f11 = (f7 - f9) / f5;
        float f12 = z4 ? 3.1415927f - (f11 * 1.5707964f) : f11 * 1.5707964f;
        float f13 = z4 ? (3.0f * f8) + f5 : (f6 - f5) - (3.0f * f8);
        double d3 = f12;
        return new C2239f(Float.valueOf((((float) Math.cos(d3)) * f5) + f13), Float.valueOf((f5 * ((float) Math.sin(d3))) + (f - f5)));
    }

    /* JADX INFO: renamed from: a */
    public final void m847a(Canvas canvas, float f, float f4, float f5, float f6) {
        float fM2674x = AbstractC1489d.m2674x((float) Math.sin(f5 * 3.1415927f), 0.06f, 0.34f, f4);
        float f7 = 255;
        int iM6059p = AbstractC3457a.m6059p((int) (f6 * 0.85f * f7), 0, 255);
        int iM6059p2 = AbstractC3457a.m6059p((int) (f6 * 0.5f * f7), 0, 255);
        int iM6059p3 = AbstractC3457a.m6059p((int) (0.2f * f6 * f7), 0, 255);
        float f8 = 0.5f * f;
        float f9 = f4 - fM2674x;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(f8, f4, f8, f9, new int[]{Color.argb(iM6059p, 66, 133, 244), Color.argb(iM6059p2, 168, 85, 247), Color.argb(iM6059p3, 234, 67, 53), 0}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, tileMode);
        Paint paint = this.f1803m;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, f9, f, f4, paint);
        float f10 = iM6059p;
        RadialGradient radialGradient = new RadialGradient(AbstractC0025a.m39a(f, 0.18f, (float) Math.sin(1.5f * f5 * 3.1415927f), f8), f4, f * 0.75f, new int[]{Color.argb((int) (0.7f * f10), 0, 242, 254), Color.argb((int) (f10 * 0.35f), 251, 188, 5), 0}, new float[]{0.0f, 0.55f, 1.0f}, tileMode);
        Paint paint2 = this.f1804n;
        paint2.setShader(radialGradient);
        canvas.drawRect(0.0f, f4 - (fM2674x * 0.85f), f, f4, paint2);
    }

    /* JADX INFO: renamed from: b */
    public final void m848b(Canvas canvas, float f, float f4, float f5, float f6) {
        float f7;
        float f8;
        Shader shader;
        Paint paint;
        float f9;
        Canvas canvas2 = canvas;
        float f10 = f4 * 0.48f;
        float f11 = 255;
        int iM6059p = AbstractC3457a.m6059p((int) (f6 * f11), 0, 255);
        Path path = this.f1800j;
        path.reset();
        path.moveTo(0.0f, f4);
        path.lineTo(0.0f, f10);
        path.lineTo(f, f10);
        path.lineTo(f, f4);
        path.close();
        float f12 = 0.5f * f;
        int i4 = 229;
        LinearGradient linearGradient = new LinearGradient(f12, f4, f12, f10, new int[]{Color.argb(AbstractC3457a.m6059p((int) (0.3f * f6 * f11), 0, 255), 0, 229, 255), Color.argb(AbstractC3457a.m6059p((int) (0.12f * f6 * f11), 0, 255), 147, 51, 234), 0}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint2 = this.f1803m;
        paint2.setShader(linearGradient);
        canvas2.drawPath(path, paint2);
        int i5 = 0;
        while (true) {
            f7 = 3.1415927f;
            f8 = 2.0f;
            shader = null;
            paint = this.f1807q;
            f9 = this.f1799i;
            if (i5 >= 6) {
                break;
            }
            float f13 = i5;
            float f14 = f4 - ((f4 - f10) * (f13 / 6));
            int iM6059p2 = AbstractC3457a.m6059p((int) (((((float) Math.sin((f13 * 0.8f) + (2.0f * f5 * 3.1415927f))) * 0.4f) + 0.6f) * 0.28f * f6 * f11), 0, 255);
            paint.setStrokeWidth(1.0f * f9);
            paint.setShader(null);
            paint.setColor(Color.argb(iM6059p2, 0, 229, 255));
            canvas2.drawLine(0.0f, f14, f, f14, paint);
            i5++;
            i4 = 229;
            canvas2 = canvas;
        }
        float f15 = f;
        float f16 = f15 / 24;
        int i6 = 0;
        while (true) {
            float fM6058o = AbstractC3457a.m6058o(i6 * f16, 0.0f, f15);
            boolean z4 = i6 % 4 == 0;
            float f17 = z4 ? 8.0f * f9 : 4.0f * f9;
            float f18 = f7;
            float f19 = iM6059p;
            int iM6059p3 = AbstractC3457a.m6059p((int) (f19 * (z4 ? 0.85f : 0.45f)), 0, 255);
            float f20 = f8;
            float f21 = (z4 ? 1.5f : 1.0f) * f9;
            Paint paint3 = paint;
            Paint paint4 = this.f1808r;
            paint4.setStrokeWidth(f21);
            paint4.setShader(shader);
            paint4.setColor(Color.argb(iM6059p3, 0, i4, 255));
            int i7 = i4;
            int i8 = i6;
            canvas.drawLine(fM6058o, f4 - f17, fM6058o, f4, paint4);
            if (i8 == 24) {
                float f22 = ((f5 * 1.2f) % 1.0f) * f;
                float f23 = 36.0f * f9;
                float f24 = f22 - f23;
                float f25 = f23 + f22;
                LinearGradient linearGradient2 = new LinearGradient(f24, 0.0f, f25, 0.0f, new int[]{0, Color.argb(iM6059p, 0, i7, 255), Color.argb(iM6059p, 255, 255, 255), Color.argb(iM6059p, 236, 72, 153), 0}, new float[]{0.0f, 0.35f, 0.5f, 0.65f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint5 = this.f1804n;
                paint5.setShader(linearGradient2);
                canvas.drawRect(f24, f4 - (12.0f * f9), f25, f4, paint5);
                float fSin = 24.0f * f9 * ((float) Math.sin(f5 * f18));
                paint3.setStrokeWidth(1.2f * f9);
                paint3.setShader(null);
                paint3.setColor(Color.argb((int) (0.65f * f19), 0, i7, 255));
                canvas.drawCircle(f22, f4, fSin, paint3);
                float f26 = 16.0f * f9;
                Paint paint6 = this.f1809s;
                paint6.setStrokeWidth(f20 * f9);
                paint6.setShader(null);
                paint6.setColor(Color.argb(iM6059p, 0, i7, 255));
                float f27 = 4.0f * f9;
                float f28 = f4 - (18.0f * f9);
                canvas.drawLine(f27, f28, f27, f4, paint6);
                float f29 = f27 + f26;
                canvas.drawLine(f27, f28, f29, f28, paint6);
                canvas.drawLine(f27, f4, f29, f4, paint6);
                float f30 = f - f27;
                canvas.drawLine(f30, f28, f30, f4, paint6);
                float f31 = f30 - f26;
                canvas.drawLine(f30, f28, f31, f28, paint6);
                canvas.drawLine(f30, f4, f31, f4, paint6);
                return;
            }
            i6 = i8 + 1;
            f15 = f;
            i4 = i7;
            paint = paint3;
            f7 = f18;
            f8 = f20;
            shader = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m849d(Canvas canvas, float f, float f4, float f5, float f6) {
        float f7 = this.f1799i;
        float f8 = f4 - (20.0f * f7);
        float f9 = 255;
        int iM6059p = AbstractC3457a.m6059p((int) (f6 * f9), 0, 255);
        float f10 = f * 0.5f;
        float f11 = f8 - (90.0f * f7);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(f10, f8, f10, f11, new int[]{Color.argb(AbstractC3457a.m6059p((int) (0.35f * f6 * f9), 0, 255), 0, 229, 255), Color.argb(AbstractC3457a.m6059p((int) (0.15f * f6 * f9), 0, 255), 124, 58, 237), 0}, new float[]{0.0f, 0.55f, 1.0f}, tileMode);
        Paint paint = this.f1803m;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, f11, f, f8, paint);
        LinearGradient linearGradient2 = new LinearGradient(f10, f8, f10, f4, new int[]{Color.argb(AbstractC3457a.m6059p((int) (0.28f * f6 * f9), 0, 255), 0, 229, 255), 0}, (float[]) null, tileMode);
        Paint paint2 = this.f1804n;
        paint2.setShader(linearGradient2);
        canvas.drawRect(0.0f, f8, f, f4, paint2);
        Path path = this.f1800j;
        path.reset();
        path.moveTo(0.0f, f8);
        float f12 = 8.0f * f7;
        path.quadTo(f10, f8 - (((float) Math.sin(3.1415927f * f5)) * f12), f, f8);
        Paint paint3 = this.f1807q;
        paint3.setStrokeWidth(28.0f * f7);
        paint3.setShader(new LinearGradient(0.0f, 0.0f, f, 0.0f, new int[]{Color.argb(iM6059p, 124, 58, 237), Color.argb(iM6059p, 0, 229, 255), Color.argb(iM6059p, 236, 72, 153)}, (float[]) null, tileMode));
        paint3.setAlpha(AbstractC3457a.m6059p((int) (0.32f * f6 * f9), 0, 255));
        canvas.drawPath(path, paint3);
        Paint paint4 = this.f1808r;
        paint4.setStrokeWidth(11.0f * f7);
        paint4.setShader(new LinearGradient(0.0f, 0.0f, f, 0.0f, new int[]{Color.argb(iM6059p, 0, 229, 255), Color.argb(iM6059p, 56, 189, 248), Color.argb(iM6059p, 0, 229, 255)}, (float[]) null, tileMode));
        paint4.setAlpha(AbstractC3457a.m6059p((int) (0.85f * f6 * f9), 0, 255));
        canvas.drawPath(path, paint4);
        Paint paint5 = this.f1809s;
        paint5.setStrokeWidth(2.5f * f7);
        paint5.setShader(null);
        paint5.setColor(Color.argb(iM6059p, 255, 255, 255));
        canvas.drawPath(path, paint5);
        Paint paint6 = this.f1805o;
        paint6.setShader(null);
        paint6.setColor(Color.argb(iM6059p, 45, 50, 65));
        float f13 = 7.0f * f7;
        float f14 = f8 - f13;
        float f15 = f13 + f8;
        float f16 = 2.0f * f7;
        canvas.drawRoundRect(new RectF(0.0f, f14, f12, f15), f16, f16, paint6);
        canvas.drawRoundRect(new RectF(f - f12, f14, f, f15), f16, f16, paint6);
    }

    /* JADX INFO: renamed from: e */
    public final void m850e(float f) {
        this.f1810t = AbstractC3457a.m6058o(f, 0.0f, 1.0f);
        invalidate();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0366  */
    /* JADX WARN: Code duplicated, block: B:108:0x04df  */
    /* JADX WARN: Code duplicated, block: B:111:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:125:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:128:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:129:0x05de  */
    /* JADX WARN: Code duplicated, block: B:132:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:133:0x0604  */
    /* JADX WARN: Code duplicated, block: B:136:0x0612  */
    /* JADX WARN: Code duplicated, block: B:157:0x0876  */
    /* JADX WARN: Code duplicated, block: B:162:0x089a  */
    /* JADX WARN: Code duplicated, block: B:165:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:166:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:172:0x0903  */
    /* JADX WARN: Code duplicated, block: B:174:0x090c A[LOOP:7: B:173:0x090a->B:174:0x090c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x097e  */
    /* JADX WARN: Code duplicated, block: B:179:0x098e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0994  */
    /* JADX WARN: Code duplicated, block: B:185:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:186:0x09be  */
    /* JADX WARN: Code duplicated, block: B:190:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:192:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:195:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:200:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:202:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:208:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:214:0x0ca6 A[LOOP:9: B:212:0x0ca2->B:214:0x0ca6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x0d78  */
    /* JADX WARN: Code duplicated, block: B:219:0x0d97  */
    /* JADX WARN: Code duplicated, block: B:220:0x0d9b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0de0 A[LOOP:12: B:222:0x0ddc->B:224:0x0de0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x0e46 A[LOOP:13: B:226:0x0e42->B:228:0x0e46, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x0e9c  */
    /* JADX WARN: Code duplicated, block: B:234:0x0f0d A[LOOP:14: B:232:0x0f09->B:234:0x0f0d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:237:0x0fa8  */
    /* JADX WARN: Code duplicated, block: B:238:0x0fab  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:240:0x0fcb  */
    /* JADX WARN: Code duplicated, block: B:244:0x1065  */
    /* JADX WARN: Code duplicated, block: B:246:0x108d  */
    /* JADX WARN: Code duplicated, block: B:247:0x1091  */
    /* JADX WARN: Code duplicated, block: B:251:0x1127  */
    /* JADX WARN: Code duplicated, block: B:253:0x1137  */
    /* JADX WARN: Code duplicated, block: B:254:0x113c  */
    /* JADX WARN: Code duplicated, block: B:257:0x1147  */
    /* JADX WARN: Code duplicated, block: B:25:0x012a  */
    /* JADX WARN: Code duplicated, block: B:260:0x1154  */
    /* JADX WARN: Code duplicated, block: B:263:0x115e  */
    /* JADX WARN: Code duplicated, block: B:266:0x116a  */
    /* JADX WARN: Code duplicated, block: B:269:0x1174  */
    /* JADX WARN: Code duplicated, block: B:26:0x012f  */
    /* JADX WARN: Code duplicated, block: B:276:0x11bc A[LOOP:8: B:275:0x11ba->B:276:0x11bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0142  */
    /* JADX WARN: Code duplicated, block: B:33:0x014b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0150  */
    /* JADX WARN: Code duplicated, block: B:37:0x0159  */
    /* JADX WARN: Code duplicated, block: B:40:0x0162  */
    /* JADX WARN: Code duplicated, block: B:41:0x0177  */
    /* JADX WARN: Code duplicated, block: B:44:0x0180  */
    /* JADX WARN: Code duplicated, block: B:47:0x0189  */
    /* JADX WARN: Code duplicated, block: B:50:0x0192  */
    /* JADX WARN: Code duplicated, block: B:56:0x0247  */
    /* JADX WARN: Code duplicated, block: B:61:0x025d  */
    /* JADX WARN: Code duplicated, block: B:65:0x027c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0287  */
    /* JADX WARN: Code duplicated, block: B:72:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:75:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:81:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x030f  */
    /* JADX WARN: Code duplicated, block: B:90:0x031b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0338  */
    /* JADX WARN: Code duplicated, block: B:96:0x034a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0358  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0362, code lost:
    
        if (r8.equals("glassmorphism_frost") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0370, code lost:
    
        if (r8.equals("soundwave_pulse") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0374, code lost:
    
        r1 = r0.f1810t;
        r3 = 32;
        r4 = r7 / r3;
        r5 = (120.0f * r9) * ((float) java.lang.Math.sin(r1 * r19));
        r13 = 255;
        r14 = p226y3.AbstractC3457a.m6059p((int) (r19 * r13), 0, 255);
        r20 = r10 - (1.15f * r5);
        r11.setShader(new android.graphics.LinearGradient(0.0f, r10, 0.0f, r20, new int[]{android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p((int) (r13 * (r19 * 0.22f)), 0, 255), 34, 211, 238), 0}, (float[]) null, android.graphics.Shader.TileMode.CLAMP));
        r10 = r5;
        r14 = 1.0f;
        r9 = 0.72f * r4;
        r13 = 254;
        r15 = 32;
        r8 = r4;
        r12 = 6.0f;
        r71.drawRect(0.0f, r20, r7, r10, r11);
        r3 = r10;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x040c, code lost:
    
        if (r1 >= r15) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x040e, code lost:
    
        r4 = r1;
        r5 = p106Y2.AbstractC1489d.m2673w(r8, r9, 2.0f, (r4 * r8) + 0.0f);
        r18 = r3 / 2.0f;
        r6 = java.lang.Math.abs((r4 - r18) / r18);
        r12 = r3 - java.lang.Math.max(r12 * r9, java.lang.Math.abs((float) java.lang.Math.sin((r4 * 0.22f) + ((r1 * 1.8f) * 3.1415927f))) * p106Y2.AbstractC1489d.m2657g(r6, 0.45f, r14, r10));
        r4 = r5 + r9;
        r26.set(r5, r12, r4, r3);
        r11 = r8;
        r20 = r3;
        r20 = r9;
        r6.setShader(new android.graphics.LinearGradient(r5, r20, r5, r12, new int[]{android.graphics.Color.argb(r14, 0, 242, r13), android.graphics.Color.argb(r14, 59, 130, 246), android.graphics.Color.argb(r14, 236, 72, 153), android.graphics.Color.argb(r14, 255, 255, 255)}, new float[]{0.0f, 0.45f, 0.85f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        r8 = r20 / 2.0f;
        r71.drawRoundRect(r26, r8, r8, r6);
        r12 = r12 - (3.0f * r9);
        r12.setShader(null);
        r12.setColor(android.graphics.Color.argb(r14, 255, 255, 255));
        r8 = new android.graphics.RectF(r5, r12 - (2.0f * r9), r4, r12);
        r4 = 1.0f * r9;
        r71.drawRoundRect(r8, r4, r4, r12);
        r14 = 1.0f;
        r1 = r1 + 1;
        r3 = r20;
        r10 = r10;
        r9 = r20;
        r8 = r11;
        r15 = 32;
        r12 = 6.0f;
        r13 = 254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x04f5, code lost:
    
        if (r8.equals("segmented_pulse") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x050f, code lost:
    
        if (r8.equals("segmented_orbit") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0513, code lost:
    
        r4 = r0.f1810t;
        r44 = 4.0f * r9;
        r11 = 16;
        r8 = ((r7 - (8.0f * r9)) / r11) - r44;
        r9 = 14.0f * r9;
        r10 = r10 - (24.0f * r9);
        r15 = p226y3.AbstractC3457a.m6059p((int) (255 * r19), 0, 255);
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0538, code lost:
    
        if (r12 >= 16) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x053a, code lost:
    
        r14 = r12;
        r13 = ((r44 + r8) * r14) + r44;
        r14 = p226y3.AbstractC3457a.m6058o(r1 - (java.lang.Math.abs((r14 / r11) - r4) * 2.8f), r3, r1);
        r17 = r1;
        r26.set(r13, r10, r13 + r8, r10 + r9);
        r6.setShader(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0561, code lost:
    
        if (r14 <= 0.7f) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0563, code lost:
    
        r3 = android.graphics.Color.argb((int) (r15 * r14), 255, 255, 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0571, code lost:
    
        r3 = android.graphics.Color.argb((int) p106Y2.AbstractC1489d.m2674x(r14, 0.75f, 0.25f, r15), 0, 242, 254);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0589, code lost:
    
        r6.setColor(r3);
        r1 = 3.0f * r9;
        r71.drawRoundRect(r26, r1, r1, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0596, code lost:
    
        if (r14 <= 0.4f) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0598, code lost:
    
        r11.setColor(-1);
        r71.drawCircle((r8 / r28) + r13, (r9 / r28) + r10, r28 * r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x05a7, code lost:
    
        r12 = r12 + 1;
        r4 = r4;
        r1 = r17;
        r8 = r8;
        r3 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x060e, code lost:
    
        if (r8.equals("hologram_matrix") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x062a, code lost:
    
        if (r8.equals("liquid_glass") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x062e, code lost:
    
        r1 = r0.f1810t;
        r6 = 255;
        r9 = p226y3.AbstractC3457a.m6059p((int) (r19 * r6), 0, 255);
        r14 = r1 * r19;
        r17 = (38.0f * r9) * ((float) java.lang.Math.sin(r14));
        r1 = r10 - r17;
        r2 = (5.5f * r9) * ((float) java.lang.Math.sin(r14));
        r8 = (r1 * 1.8f) * r19;
        r9 = r7 * 0.5f;
        r15 = r10 - (70.0f * r9);
        r26 = r5;
        r1 = r5;
        r12.setShader(new android.graphics.LinearGradient(r9, r10, r9, r15, new int[]{android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p((int) ((0.32f * r19) * r6), 0, 255), 0, 242, 254), android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p((int) (r6 * (r19 * 0.12f)), 0, 255), 59, 130, 246), 0}, (float[]) null, android.graphics.Shader.TileMode.CLAMP));
        r8 = 2.5f;
        r71.drawRect(0.0f, r15, r7, r10, r12);
        r3.reset();
        r3.moveTo(0.0f, r10);
        r3.lineTo(0.0f, r1);
        r18 = 4.0f * r9;
        r5 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x06f6, code lost:
    
        if (r5 > r7) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x06f8, code lost:
    
        r6 = r5 / r7;
        r9 = r57;
        r3.lineTo(r5, p005B.AbstractC0025a.m39a(r2, 0.35f, (float) java.lang.Math.cos(((r6 * 4.0f) * r9) - (r8 * 0.5f)), (((float) java.lang.Math.sin(p005B.AbstractC0025a.m39a(r6, r8, r9, r8))) * r2) + r1));
        r5 = r5 + r18;
        r57 = r9;
        r8 = 2.5f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x072a, code lost:
    
        r3.lineTo(r7, r10);
        r3.close();
        r6 = r9;
        r13 = (int) (r6 * 0.75f);
        r11.setShader(new android.graphics.LinearGradient(0.0f, r1, r7, r10, new int[]{android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p((int) (r6 * 0.85f), 0, 255), 0, 242, 254), android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p(r13, 0, 255), 16, 185, 129), android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p((int) (0.8f * r6), 0, 255), 59, 130, 246)}, (float[]) null, android.graphics.Shader.TileMode.CLAMP));
        r71.drawPath(r3, r11);
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x079c, code lost:
    
        if (r7 >= 9) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x079e, code lost:
    
        r0 = r7;
        r2 = p005B.AbstractC0025a.m39a(6.0f, r9, (float) java.lang.Math.sin((r0 * 1.2f) + (r1 * 3.5f)), p106Y2.AbstractC1489d.m2674x(r0, 0.11f, 0.08f, r7));
        r3 = (r10 - r18) - (((r0 * 3.0f) + (r1 * 6.0f)) % java.lang.Math.max(10.0f * r9, r17 * 0.85f));
        r0 = p005B.AbstractC0025a.m39a(0.7f, r9, r7 % 2, 1.5f * r9);
        r13.setShader(null);
        r13.setColor(android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p(r13, 0, 255), 255, 255, 255));
        r71.drawCircle(r2, r3, r0, r13);
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x07f2, code lost:
    
        r26.reset();
        r2 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x07f8, code lost:
    
        if (r2 > r7) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x07fa, code lost:
    
        r0 = r2 / r7;
        r0 = p005B.AbstractC0025a.m39a(r2, 0.35f, (float) java.lang.Math.cos(((r0 * 4.0f) * 3.1415927f) - (r8 * 0.5f)), (((float) java.lang.Math.sin(p005B.AbstractC0025a.m39a(r0, 2.5f, 3.1415927f, r8))) * r2) + r1);
        r13 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0828, code lost:
    
        if (r2 != 0.0f) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x082a, code lost:
    
        r13.moveTo(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x082e, code lost:
    
        r13.lineTo(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0831, code lost:
    
        r2 = r2 + r18;
        r26 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0836, code lost:
    
        r1.setStrokeWidth(2.0f * r9);
        r0 = (int) (r6 * 0.35f);
        r1.setShader(new android.graphics.LinearGradient(0.0f, 0.0f, r7, 0.0f, new int[]{android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p(r0, 0, 255), 255, 255, 255), android.graphics.Color.argb(r9, 255, 255, 255), android.graphics.Color.argb(p226y3.AbstractC3457a.m6059p(r0, 0, 255), 255, 255, 255)}, (float[]) null, android.graphics.Shader.TileMode.CLAMP));
        r71.drawPath(r26, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0890, code lost:
    
        if (r8.equals("led_dot_matrix") == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0897, code lost:
    
        r0 = r70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x08e0, code lost:
    
        if (r8.equals("nothing_dot_matrix") == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x09ad, code lost:
    
        if (r8.equals("laser_runners") == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0bb8, code lost:
    
        if (r8.equals("comet_tail") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x118f, code lost:
    
        if (r8.equals("spectrum") == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0135, code lost:
    
        if (r8.equals("neon_horizon") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0138, code lost:
    
        r11 = r0;
        r19 = r2;
        r3 = r10;
        r2 = r7;
        r0 = r71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0156, code lost:
    
        if (r8.equals("neon_rail") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x017d, code lost:
    
        if (r8.equals("aurora_veil") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0186, code lost:
    
        if (r8.equals("aurora_glow") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x018f, code lost:
    
        if (r8.equals("aurora_beam") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0198, code lost:
    
        if (r8.equals("aurora_curtain") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x019b, code lost:
    
        r1 = r0.f1810t;
        r16 = p106Y2.AbstractC1489d.m2674x((float) java.lang.Math.sin(r1 * 3.1415927f), 0.06f, 0.36f, r10);
        r3 = 10;
        r17 = (r7 / 10) * 1.6f;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ba, code lost:
    
        if (r4 >= r3) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01bc, code lost:
    
        r5 = r4;
        r9 = (r5 / 9) * r7;
        r5 = (((float) java.lang.Math.sin((r5 * 0.65f) + ((r1 * 1.8f) * r19))) * 0.32f) + 0.68f;
        r8 = r16 * r5;
        r5 = p226y3.AbstractC3457a.m6059p((int) (p106Y2.AbstractC1489d.m2674x(r5, 0.4f, 0.45f, r2) * r7), 0, r7);
        r12 = r5;
        r14 = r10 - r8;
        r6.setShader(new android.graphics.LinearGradient(r9, r10, r9, r14, new int[]{android.graphics.Color.argb(r5, 0, r7, 157), android.graphics.Color.argb((int) (r12 * 0.7f), 0, 240, r7), android.graphics.Color.argb((int) (r12 * 0.35f), 168, 85, 247), 0}, new float[]{0.0f, 0.38f, 0.72f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        r3 = r17 * 0.5f;
        r71.drawRect(r9 - r3, r14, r9 + r3, r10, r6);
        r4 = r4 + 1;
        r1 = r1;
        r2 = r2;
        r3 = 10;
        r19 = r19;
        r7 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x024f, code lost:
    
        if (r8.equals("assistant") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0257, code lost:
    
        r2 = r7;
        r5 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0267, code lost:
    
        if (r8.equals("prism_liquid_glass") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x026a, code lost:
    
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0284, code lost:
    
        if (r8.equals("assistant_lightbar") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0291, code lost:
    
        if (r8.equals("plasma_crest") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0294, code lost:
    
        r14 = r0;
        r30 = 5.0f;
        r39 = 2.5f;
        r45 = 0.4f;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02b5, code lost:
    
        if (r8.equals("plasma_wave") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02c0, code lost:
    
        if (r8.equals("lightbar") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0340, code lost:
    
        if (r8.equals("quantum_orbital") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0344, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0354, code lost:
    
        if (r8.equals("acoustic_soundwave") == false) goto L58;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Paint paint;
        double dCos;
        float f;
        float f4;
        float fM6058o;
        String str;
        int iHashCode;
        float f5;
        RectF rectF;
        float f6;
        float f7;
        float f8;
        int i4;
        float f9;
        int i5;
        float f10;
        float f11;
        float f12;
        int i6;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        C0360v c0360v;
        float f18;
        float f19;
        Canvas canvas2;
        float f20;
        C0360v c0360v2;
        float f21;
        float f22;
        float f23;
        Canvas canvas3;
        Path path;
        float f24;
        float f25;
        float f26;
        Path path2;
        float f27;
        float f28;
        C0360v c0360v3;
        C0360v c0360v4;
        Paint paint2;
        float f29;
        float f30;
        float f31;
        float f32;
        float f33;
        Paint paint3;
        float f34;
        Paint paint4;
        float f35;
        float f36;
        float f37;
        float f38;
        float f39;
        C0360v c0360v5;
        Canvas canvas4;
        Paint paint5;
        float f40;
        float f41;
        float fSin;
        float f42;
        float f43;
        float f44;
        float f45;
        float fM6058o2;
        float f46;
        float f47;
        float f48;
        float f49;
        float f50;
        float f51;
        Shader.TileMode tileMode;
        float fM6058o3;
        float f52;
        float fSin2;
        float f53;
        int i7;
        float f54;
        float f55;
        float f56;
        float f57;
        float f58;
        float f59;
        float f60;
        float f61;
        int i8;
        float f62;
        int i9;
        float f63;
        float f64;
        float fSin3;
        int iM6059p;
        int i10;
        float f65;
        float f66;
        int i11;
        float f67;
        float f68;
        float f69;
        int iM6059p2;
        int i12;
        float f70;
        float f71;
        float f72;
        int i13;
        float f73;
        Paint paint6;
        float f74;
        float f75;
        float f76;
        float fSin4;
        float f77;
        float f78;
        float fM39a;
        float f79;
        float f80;
        float f81;
        float f82;
        float f83;
        float f84;
        float f85;
        float fM6058o4;
        float f86;
        int i14;
        float f87;
        float f88;
        Paint paint7;
        float f89;
        float f90;
        float f91;
        float f92;
        C2239f c2239fM846c;
        C2239f c2239fM846c2;
        Paint paint8;
        C0360v c0360v6 = this;
        AbstractC3284h.m5898e(canvas, "canvas");
        super.onDraw(canvas);
        float width = c0360v6.getWidth();
        float height = c0360v6.getHeight();
        if (width > 0.0f && height > 0.0f) {
            float f93 = c0360v6.f1810t;
            if (f93 > 0.0f && f93 < 1.0f) {
                Path path3 = c0360v6.f1800j;
                path3.reset();
                Path path4 = c0360v6.f1801k;
                path4.reset();
                Paint paint9 = c0360v6.f1803m;
                paint9.reset();
                paint9.setAntiAlias(true);
                Paint.Style style = Paint.Style.FILL;
                paint9.setStyle(style);
                Paint paint10 = c0360v6.f1804n;
                paint10.reset();
                paint10.setAntiAlias(true);
                paint10.setStyle(style);
                Paint paint11 = c0360v6.f1805o;
                paint11.reset();
                paint11.setAntiAlias(true);
                paint11.setStyle(style);
                Paint paint12 = c0360v6.f1806p;
                paint12.reset();
                paint12.setAntiAlias(true);
                paint12.setStyle(style);
                Paint paint13 = c0360v6.f1807q;
                paint13.reset();
                paint13.setAntiAlias(true);
                Paint.Style style2 = Paint.Style.STROKE;
                paint13.setStyle(style2);
                Paint.Cap cap = Paint.Cap.ROUND;
                paint13.setStrokeCap(cap);
                Paint.Join join = Paint.Join.ROUND;
                paint13.setStrokeJoin(join);
                Paint paint14 = c0360v6.f1808r;
                paint14.reset();
                paint14.setAntiAlias(true);
                paint14.setStyle(style2);
                paint14.setStrokeCap(cap);
                paint14.setStrokeJoin(join);
                Paint paint15 = c0360v6.f1809s;
                paint15.reset();
                paint15.setAntiAlias(true);
                paint15.setStyle(style2);
                paint15.setStrokeCap(cap);
                paint15.setStrokeJoin(join);
                float f94 = c0360v6.f1810t;
                if (f94 >= 0.14f) {
                    paint = paint13;
                    if (f94 < 0.76f) {
                        f = 1.0f;
                        f4 = 1.0f;
                    } else {
                        dCos = Math.cos((((f94 - 0.76f) / 0.24f) * 3.1415927f) / 2.0f);
                    }
                    fM6058o = AbstractC3457a.m6058o(f, 0.0f, f4);
                    if (fM6058o > 0.001f) {
                        str = c0360v6.f1811u;
                        iHashCode = str.hashCode();
                        f5 = 3.1415927f;
                        rectF = c0360v6.f1802l;
                        f6 = 0.6f;
                        f7 = 0.35f;
                        f8 = c0360v6.f1799i;
                        i4 = 255;
                        switch (iHashCode) {
                            case -2132535343:
                                f9 = fM6058o;
                                i5 = 255;
                                f10 = width;
                                f11 = 3.1415927f;
                                f12 = 0.3f;
                                i6 = 0;
                                f13 = 2.0f;
                                f14 = 0.0f;
                                f15 = 6.0f;
                                break;
                            case -1780271198:
                                f9 = fM6058o;
                                f10 = width;
                                if (str.equals("cyber_wireframe")) {
                                    f16 = f10;
                                    c0360v6.m848b(canvas, f16, height, c0360v6.f1810t, f9);
                                }
                                f17 = f10;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case -1744147718:
                                f9 = fM6058o;
                                f10 = width;
                                if (str.equals("assistant_uplight")) {
                                    float f95 = f10;
                                    c0360v6.m847a(canvas, f95, height, c0360v6.f1810t, f9);
                                }
                                f17 = f10;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case -1706769820:
                                c0360v = c0360v6;
                                f18 = fM6058o;
                                f19 = height;
                                canvas2 = canvas;
                                if (str.equals("ambient_laser")) {
                                    f20 = width;
                                    c0360v.m849d(canvas2, f20, f19, c0360v.f1810t, f18);
                                } else {
                                    height = f19;
                                    f17 = width;
                                    c0360v6 = c0360v;
                                    f9 = f18;
                                    c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                }
                                break;
                            case -1638071970:
                                c0360v2 = c0360v6;
                                f21 = 5.0f;
                                f22 = 2.5f;
                                float f96 = 0.4f;
                                f18 = fM6058o;
                                f23 = width;
                                if (!str.equals("plasma_matrix")) {
                                    f17 = f23;
                                    c0360v6 = c0360v2;
                                    f9 = f18;
                                    c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                }
                                float f97 = c0360v2.f1810t;
                                float f98 = 255;
                                int iM6059p3 = AbstractC3457a.m6059p((int) (f18 * f96 * f98), 0, 255);
                                float f99 = f23 * 0.5f;
                                float f100 = height - (height * 0.22f);
                                paint9.setShader(new LinearGradient(f99, height, f99, f100, new int[]{Color.argb(iM6059p3, 102, 217, 255), Color.argb((int) (iM6059p3 * 0.45f), 183, 156, 255), 0}, (float[]) null, Shader.TileMode.CLAMP));
                                f73 = f23;
                                paint6 = paint14;
                                f74 = 3.1415927f;
                                canvas.drawRect(0.0f, f100, f73, height, paint9);
                                path3.reset();
                                f75 = 1.8f * f97 * 3.1415927f;
                                f76 = height - (20.0f * f8);
                                fSin4 = 14.0f * f8 * ((float) Math.sin(f97 * 3.1415927f));
                                f77 = 4.0f * f8;
                                f78 = 0.0f;
                                while (f78 <= f73 + f77) {
                                    float f101 = f78 / f73;
                                    float f102 = f74;
                                    Paint paint16 = paint6;
                                    fM39a = AbstractC0025a.m39a(fSin4, 0.3f, (float) Math.sin(((f101 * f21) * f74) - (f75 * 0.5f)), (((float) Math.sin(AbstractC0025a.m39a(f101, f22, f74, f75))) * fSin4) + f76);
                                    if (f78 == 0.0f) {
                                        path3.moveTo(f78, fM39a);
                                    } else {
                                        path3.lineTo(f78, fM39a);
                                    }
                                    f78 += f77;
                                    paint6 = paint16;
                                    f74 = f102;
                                    f22 = 2.5f;
                                }
                                Paint paint17 = paint6;
                                int iM6059p4 = AbstractC3457a.m6059p((int) (f18 * f98), 0, 255);
                                paint.setStrokeWidth(24.0f * f8);
                                Paint paint18 = paint;
                                paint18.setShader(new LinearGradient(0.0f, 0.0f, f73, 0.0f, new int[]{Color.argb(iM6059p4, 102, 217, 255), Color.argb(iM6059p4, 114, 241, 184), Color.argb(iM6059p4, 183, 156, 255)}, (float[]) null, Shader.TileMode.CLAMP));
                                paint18.setAlpha(AbstractC3457a.m6059p((int) (f18 * 0.35f * f98), 0, 255));
                                canvas.drawPath(path3, paint18);
                                paint17.setStrokeWidth(8.0f * f8);
                                paint17.setShader(paint18.getShader());
                                paint17.setAlpha(AbstractC3457a.m6059p((int) (f18 * 0.85f * f98), 0, 255));
                                canvas.drawPath(path3, paint17);
                                Paint paint19 = this.f1809s;
                                paint19.setStrokeWidth(2.5f * f8);
                                paint19.setShader(null);
                                paint19.setColor(Color.argb(iM6059p4, 255, 255, 255));
                                canvas.drawPath(path3, paint19);
                                break;
                            case -1534351358:
                                canvas3 = canvas;
                                path = path4;
                                f24 = width;
                                f25 = 2.0f;
                                f26 = 1.0f;
                                f18 = fM6058o;
                                path2 = path3;
                                f27 = f8;
                                f28 = 0.0f;
                                if (str.equals("twin_particle_stream")) {
                                    c0360v3 = this;
                                    f40 = c0360v3.f1810t;
                                    f41 = height - (22.0f * f27);
                                    fSin = 10.0f * f27 * ((float) Math.sin(f40 * f5));
                                    f42 = f40 * f25 * f5;
                                    f43 = 255;
                                    f44 = f25;
                                    int iM6059p5 = AbstractC3457a.m6059p((int) (f18 * f43), 0, 255);
                                    f45 = f24 * 0.5f;
                                    fM6058o2 = f45 * AbstractC3457a.m6058o(1.3f * f40, f28, f26);
                                    f46 = f24 - fM6058o2;
                                    path2.reset();
                                    f47 = 4.0f * f27;
                                    path2.moveTo(f28, f41);
                                    f48 = f28;
                                    while (f48 <= fM6058o2) {
                                        float f103 = fSin;
                                        path2.lineTo(f48, (((float) Math.sin((((f48 / f24) * 3.0f) * f5) - f42)) * f103) + f41);
                                        f48 += f47;
                                        fSin = f103;
                                        f46 = f46;
                                    }
                                    f49 = fSin;
                                    f50 = f46;
                                    float f104 = 5.0f * f27;
                                    Paint paint20 = c0360v3.f1807q;
                                    paint20.setStrokeWidth(f104);
                                    paint20.setShader(new LinearGradient(0.0f, 0.0f, fM6058o2, 0.0f, new int[]{0, Color.argb(iM6059p5, 0, 242, 254), Color.argb(iM6059p5, 255, 255, 255)}, (float[]) null, Shader.TileMode.CLAMP));
                                    canvas3.drawPath(path2, paint20);
                                    path.reset();
                                    path.moveTo(f24, f41);
                                    for (f51 = f24; f51 >= f50; f51 -= f47) {
                                        path.lineTo(f51, f41 - (((float) Math.sin((((f51 / f24) * 3.0f) * f5) + f42)) * f49));
                                    }
                                    paint14.setStrokeWidth(f104);
                                    int[] iArr = {0, Color.argb(iM6059p5, 236, 72, 153), Color.argb(iM6059p5, 255, 255, 255)};
                                    tileMode = Shader.TileMode.CLAMP;
                                    paint14.setShader(new LinearGradient(f24, 0.0f, f50, 0.0f, iArr, (float[]) null, tileMode));
                                    canvas3.drawPath(path, paint14);
                                    if (f40 > 0.42f) {
                                        fM6058o3 = AbstractC3457a.m6058o((f40 - 0.42f) / 0.58f, 0.0f, 1.0f);
                                        f52 = fM6058o3 * 3.1415927f;
                                        double d3 = f52;
                                        fSin2 = 44.0f * f27 * ((float) Math.sin(d3));
                                        int iM6059p6 = AbstractC3457a.m6059p((int) (((float) Math.sin(d3)) * f18 * f43), 0, 255);
                                        float f105 = fSin2 * 1.4f;
                                        f53 = iM6059p6;
                                        RadialGradient radialGradient = new RadialGradient(f45, f41, f105, new int[]{Color.argb(iM6059p6, 255, 255, 255), Color.argb((int) (f53 * 0.7f), 0, 242, 254), Color.argb((int) (0.35f * f53), 236, 72, 153), 0}, (float[]) null, tileMode);
                                        Paint paint21 = c0360v3.f1803m;
                                        paint21.setShader(radialGradient);
                                        canvas3.drawCircle(f45, f41, f105, paint21);
                                        i7 = 0;
                                        while (i7 < 12) {
                                            float f106 = i7;
                                            int i15 = i7;
                                            float f107 = fM6058o3;
                                            float fM2674x = AbstractC1489d.m2674x((float) Math.sin(f106 + f52), 0.4f, f6, 1.25f * fSin2);
                                            double d4 = 0.5235988f * f106;
                                            float f108 = f52;
                                            float fCos = (((float) Math.cos(d4)) * fM2674x) + f45;
                                            float fM39a2 = AbstractC0025a.m39a(fM2674x, 0.55f, (float) Math.sin(d4), f41);
                                            Paint paint22 = c0360v3.f1804n;
                                            paint22.setShader(null);
                                            paint22.setColor(Color.argb(AbstractC3457a.m6059p((int) ((1.0f - f107) * f53), 0, 255), 255, 255, 255));
                                            canvas3.drawCircle(fCos, fM39a2, f44 * f27, paint22);
                                            i7 = i15 + 1;
                                            f52 = f108;
                                            fM6058o3 = f107;
                                            f6 = 0.6f;
                                        }
                                        float fSin5 = f45 * ((float) Math.sin(d3));
                                        float f109 = f45 - fSin5;
                                        float f110 = f45 + fSin5;
                                        LinearGradient linearGradient = new LinearGradient(f109, f41, f110, f41, new int[]{0, Color.argb(iM6059p6, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                                        Paint paint23 = c0360v3.f1805o;
                                        paint23.setShader(linearGradient);
                                        float f111 = f44 * f27;
                                        canvas3.drawRect(f109, f41 - f111, f110, f111 + f41, paint23);
                                    }
                                } else {
                                    c0360v6 = this;
                                    f17 = f24;
                                    f9 = f18;
                                    c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                }
                                break;
                            case -1490325185:
                                c0360v4 = c0360v6;
                                paint2 = paint10;
                                f18 = fM6058o;
                                f29 = 1.0f;
                                f30 = 0.75f;
                                f31 = 2.5f;
                                f32 = 6.0f;
                                f24 = width;
                                break;
                            case -1408196133:
                                c0360v4 = c0360v6;
                                f18 = fM6058o;
                                f24 = width;
                                if (str.equals("hologram_scan")) {
                                    c0360v6 = c0360v4;
                                    f16 = f24;
                                    f9 = f18;
                                    c0360v6.m848b(canvas, f16, height, c0360v6.f1810t, f9);
                                }
                                c0360v6 = c0360v4;
                                f17 = f24;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case -1127976497:
                                f33 = f8;
                                paint3 = paint11;
                                f34 = 0.6f;
                                paint4 = paint;
                                f10 = width;
                                f35 = 0.0f;
                                f36 = 2.5f;
                                f18 = fM6058o;
                                break;
                            case -967997138:
                                f18 = fM6058o;
                                f10 = width;
                                if (str.equals("neon_topography")) {
                                    c0360v = c0360v6;
                                    canvas2 = canvas;
                                    f20 = f10;
                                    f19 = height;
                                    c0360v.m849d(canvas2, f20, f19, c0360v.f1810t, f18);
                                }
                                f17 = f10;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case -896485591:
                                f10 = width;
                                f37 = 1.0f;
                                f38 = 2.0f;
                                f39 = 0.75f;
                                f18 = fM6058o;
                                break;
                            case -847690341:
                                f10 = width;
                                f11 = 3.1415927f;
                                rectF = rectF;
                                f13 = 2.0f;
                                f15 = 6.0f;
                                f18 = fM6058o;
                                if (str.equals("spectrum_meter")) {
                                    c0360v5 = this;
                                    canvas4 = canvas;
                                    f14 = 0.0f;
                                    i5 = 255;
                                    f8 = f8;
                                    f9 = f18;
                                    f12 = 0.3f;
                                    i6 = 0;
                                    f62 = c0360v5.f1810t;
                                    i9 = 28;
                                    f63 = f10 / 28;
                                    f64 = f63 * 0.72f;
                                    fSin3 = 120.0f * f8 * ((float) Math.sin(f62 * f11));
                                    iM6059p = AbstractC3457a.m6059p((int) (f9 * i5), i6, i5);
                                    i10 = i6;
                                    while (i10 < i9) {
                                        float f112 = i10;
                                        float fM2673w = AbstractC1489d.m2673w(f63, f64, f13, (f112 * f63) + f14);
                                        float f113 = f12;
                                        float f114 = f11;
                                        float f115 = height;
                                        float fMax = f115 - Math.max(f15 * f8, ((Math.abs((float) Math.cos((f112 * 0.9f) - ((f62 * 1.2f) * f114))) * f113) + (Math.abs((float) Math.sin(AbstractC0025a.m39a(f62, 1.8f, f114, f112 * 0.45f))) * 0.7f)) * fSin3);
                                        height = f115;
                                        float f116 = fM2673w + f64;
                                        rectF.set(fM2673w, fMax, f116, height);
                                        float f117 = f64;
                                        int i16 = i10;
                                        f13 = 2.0f;
                                        f11 = 3.1415927f;
                                        LinearGradient linearGradient2 = new LinearGradient(fM2673w, height, fM2673w, fMax, new int[]{Color.argb(iM6059p, 34, 211, 238), Color.argb(iM6059p, 251, 191, 36), Color.argb(iM6059p, 239, 68, 68)}, new float[]{0.0f, 0.65f, 1.0f}, Shader.TileMode.CLAMP);
                                        Paint paint24 = c0360v5.f1803m;
                                        paint24.setShader(linearGradient2);
                                        float f118 = 2.0f * f8;
                                        canvas4.drawRoundRect(rectF, f118, f118, paint24);
                                        Paint paint25 = c0360v5.f1804n;
                                        paint25.setShader(null);
                                        paint25.setColor(Color.argb(iM6059p, 255, 255, 255));
                                        canvas4.drawRect(fM2673w, fMax - (3.5f * f8), f116, fMax - (1.5f * f8), paint25);
                                        f62 = f62;
                                        f63 = f63;
                                        iM6059p = iM6059p;
                                        i9 = 28;
                                        f64 = f117;
                                        f12 = f113;
                                        i10 = i16 + 1;
                                        canvas4 = canvas;
                                    }
                                }
                                c0360v6 = this;
                                f17 = f10;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case -823670229:
                                f10 = width;
                                f37 = 1.0f;
                                f38 = 2.0f;
                                f39 = 0.75f;
                                f18 = fM6058o;
                                break;
                            case -709511495:
                                Paint paint26 = paint;
                                f18 = fM6058o;
                                break;
                            case -534834273:
                                f18 = fM6058o;
                                break;
                            case -470348095:
                                paint5 = paint;
                                f18 = fM6058o;
                                if (str.equals("edge_runners")) {
                                    paint3 = paint11;
                                    f34 = 0.6f;
                                    f10 = width;
                                    f33 = f8;
                                    f35 = 0.0f;
                                    f36 = 2.5f;
                                    paint4 = paint5;
                                    f79 = c0360v6.f1810t;
                                    if (c0360v6.f1812v) {
                                        f80 = (26.0f * f33) + (c0360v6.f1813w * f33);
                                    } else {
                                        f80 = (height - (c0360v6.f1813w * f33)) - (26.0f * f33);
                                    }
                                    f81 = 32.0f * f33;
                                    f82 = height - (18.0f * f33);
                                    f83 = f10 * 0.5f;
                                    f84 = f36;
                                    f85 = f34;
                                    fM6058o4 = AbstractC3457a.m6058o(f79 * 1.25f, f35, 1.0f) * ((f82 - f80) + f83);
                                    f86 = 3.8f * f33;
                                    i14 = 0;
                                    while (i14 < 16) {
                                        f89 = f35;
                                        float f119 = i14;
                                        f90 = fM6058o4 - (f119 * f86);
                                        if (f90 < f89) {
                                            f90 = f89;
                                        }
                                        float f120 = f119 / 16;
                                        int iM6059p7 = AbstractC3457a.m6059p((int) (255 * (1.0f - f120) * f18), 0, 255);
                                        float fM2657g = AbstractC1489d.m2657g(f120, 0.55f, 1.0f, 4.5f * f33);
                                        Paint paint27 = paint12;
                                        float f121 = fM6058o4;
                                        f91 = f80;
                                        float f122 = f83;
                                        f92 = f90;
                                        f82 = f82;
                                        float f123 = f79;
                                        c2239fM846c = m846c(f82, f91, f81, this, f10, f92, true);
                                        c2239fM846c2 = m846c(f82, f91, f81, this, f10, f92, false);
                                        paint4.setStrokeWidth(fM2657g);
                                        paint4.setColor(Color.argb(iM6059p7, 0, 242, 254));
                                        if (i14 > 0) {
                                            float f124 = f92 + f86;
                                            C2239f c2239fM846c3 = m846c(f82, f91, f81, this, f10, f124, true);
                                            C2239f c2239fM846c4 = m846c(f82, f91, f81, this, f10, f124, false);
                                            Paint paint28 = paint4;
                                            canvas.drawLine(((Number) c2239fM846c3.f7683i).floatValue(), ((Number) c2239fM846c3.f7684j).floatValue(), ((Number) c2239fM846c.f7683i).floatValue(), ((Number) c2239fM846c.f7684j).floatValue(), paint28);
                                            canvas.drawLine(((Number) c2239fM846c4.f7683i).floatValue(), ((Number) c2239fM846c4.f7684j).floatValue(), ((Number) c2239fM846c2.f7683i).floatValue(), ((Number) c2239fM846c2.f7684j).floatValue(), paint28);
                                            paint8 = paint28;
                                        } else {
                                            paint8 = paint4;
                                        }
                                        i14++;
                                        paint12 = paint27;
                                        c0360v6 = this;
                                        f10 = f10;
                                        fM6058o4 = f121;
                                        f79 = f123;
                                        f83 = f122;
                                        f80 = f91;
                                        f81 = f81;
                                        f35 = 0.0f;
                                        paint4 = paint8;
                                    }
                                    f87 = f79;
                                    f88 = f83;
                                    paint7 = paint12;
                                    if (f87 > 0.52f) {
                                        double dM6058o = AbstractC3457a.m6058o((f87 - 0.52f) / 0.48f, 0.0f, 1.0f) * 3.1415927f;
                                        float fSin6 = 48.0f * f33 * ((float) Math.sin(dM6058o));
                                        int iM6059p8 = AbstractC3457a.m6059p((int) (((float) Math.sin(dM6058o)) * f18 * 255), 0, 255);
                                        float fSin7 = ((float) Math.sin(dM6058o)) * f88;
                                        float f125 = f88 - fSin7;
                                        float f126 = f88 + fSin7;
                                        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                                        paint7.setShader(new LinearGradient(f125, f82, f126, f82, new int[]{0, Color.argb(iM6059p8, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, tileMode2));
                                        float f127 = f84 * f33;
                                        canvas.drawRect(f125, f82 - f127, f126, f127 + f82, paint7);
                                        float f128 = fSin6 * 1.5f;
                                        paint3.setShader(new RadialGradient(f88, f82, f128, new int[]{Color.argb(iM6059p8, 255, 255, 255), Color.argb((int) (iM6059p8 * f85), 0, 242, 254), 0}, (float[]) null, tileMode2));
                                        canvas.drawCircle(f88, f82, f128, paint3);
                                    }
                                }
                                f17 = width;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case -455298889:
                                f26 = 1.0f;
                                f18 = fM6058o;
                                if (str.equals("twin_stream")) {
                                    c0360v3 = c0360v6;
                                    canvas3 = canvas;
                                    path = path4;
                                    path2 = path3;
                                    f24 = width;
                                    f25 = 2.0f;
                                    f27 = f8;
                                    f28 = 0.0f;
                                    f40 = c0360v3.f1810t;
                                    f41 = height - (22.0f * f27);
                                    fSin = 10.0f * f27 * ((float) Math.sin(f40 * f5));
                                    f42 = f40 * f25 * f5;
                                    f43 = 255;
                                    f44 = f25;
                                    int iM6059p9 = AbstractC3457a.m6059p((int) (f18 * f43), 0, 255);
                                    f45 = f24 * 0.5f;
                                    fM6058o2 = f45 * AbstractC3457a.m6058o(1.3f * f40, f28, f26);
                                    f46 = f24 - fM6058o2;
                                    path2.reset();
                                    f47 = 4.0f * f27;
                                    path2.moveTo(f28, f41);
                                    f48 = f28;
                                    while (f48 <= fM6058o2) {
                                        float f1010 = fSin;
                                        path2.lineTo(f48, (((float) Math.sin((((f48 / f24) * 3.0f) * f5) - f42)) * f1010) + f41);
                                        f48 += f47;
                                        fSin = f1010;
                                        f46 = f46;
                                    }
                                    f49 = fSin;
                                    f50 = f46;
                                    float f1011 = 5.0f * f27;
                                    Paint paint29 = c0360v3.f1807q;
                                    paint29.setStrokeWidth(f1011);
                                    paint29.setShader(new LinearGradient(0.0f, 0.0f, fM6058o2, 0.0f, new int[]{0, Color.argb(iM6059p9, 0, 242, 254), Color.argb(iM6059p9, 255, 255, 255)}, (float[]) null, Shader.TileMode.CLAMP));
                                    canvas3.drawPath(path2, paint29);
                                    path.reset();
                                    path.moveTo(f24, f41);
                                    while (f51 >= f50) {
                                        path.lineTo(f51, f41 - (((float) Math.sin((((f51 / f24) * 3.0f) * f5) + f42)) * f49));
                                    }
                                    paint14.setStrokeWidth(f1011);
                                    int[] iArr2 = {0, Color.argb(iM6059p9, 236, 72, 153), Color.argb(iM6059p9, 255, 255, 255)};
                                    tileMode = Shader.TileMode.CLAMP;
                                    paint14.setShader(new LinearGradient(f24, 0.0f, f50, 0.0f, iArr2, (float[]) null, tileMode));
                                    canvas3.drawPath(path, paint14);
                                    if (f40 > 0.42f) {
                                        fM6058o3 = AbstractC3457a.m6058o((f40 - 0.42f) / 0.58f, 0.0f, 1.0f);
                                        f52 = fM6058o3 * 3.1415927f;
                                        double d5 = f52;
                                        fSin2 = 44.0f * f27 * ((float) Math.sin(d5));
                                        int iM6059p10 = AbstractC3457a.m6059p((int) (((float) Math.sin(d5)) * f18 * f43), 0, 255);
                                        float f1012 = fSin2 * 1.4f;
                                        f53 = iM6059p10;
                                        RadialGradient radialGradient2 = new RadialGradient(f45, f41, f1012, new int[]{Color.argb(iM6059p10, 255, 255, 255), Color.argb((int) (f53 * 0.7f), 0, 242, 254), Color.argb((int) (0.35f * f53), 236, 72, 153), 0}, (float[]) null, tileMode);
                                        Paint paint210 = c0360v3.f1803m;
                                        paint210.setShader(radialGradient2);
                                        canvas3.drawCircle(f45, f41, f1012, paint210);
                                        i7 = 0;
                                        while (i7 < 12) {
                                            float f1013 = i7;
                                            int i17 = i7;
                                            float f1014 = fM6058o3;
                                            float fM2674x2 = AbstractC1489d.m2674x((float) Math.sin(f1013 + f52), 0.4f, f6, 1.25f * fSin2);
                                            double d6 = 0.5235988f * f1013;
                                            float f1015 = f52;
                                            float fCos2 = (((float) Math.cos(d6)) * fM2674x2) + f45;
                                            float fM39a3 = AbstractC0025a.m39a(fM2674x2, 0.55f, (float) Math.sin(d6), f41);
                                            Paint paint211 = c0360v3.f1804n;
                                            paint211.setShader(null);
                                            paint211.setColor(Color.argb(AbstractC3457a.m6059p((int) ((1.0f - f1014) * f53), 0, 255), 255, 255, 255));
                                            canvas3.drawCircle(fCos2, fM39a3, f44 * f27, paint211);
                                            i7 = i17 + 1;
                                            f52 = f1015;
                                            fM6058o3 = f1014;
                                            f6 = 0.6f;
                                        }
                                        float fSin8 = f45 * ((float) Math.sin(d5));
                                        float f1016 = f45 - fSin8;
                                        float f1110 = f45 + fSin8;
                                        LinearGradient linearGradient3 = new LinearGradient(f1016, f41, f1110, f41, new int[]{0, Color.argb(iM6059p10, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                                        Paint paint212 = c0360v3.f1805o;
                                        paint212.setShader(linearGradient3);
                                        float f1111 = f44 * f27;
                                        canvas3.drawRect(f1016, f41 - f1111, f1110, f1111 + f41, paint212);
                                    }
                                }
                                f17 = width;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case -362055459:
                                f18 = fM6058o;
                                f54 = 1.0f;
                                f55 = 0.0f;
                                f56 = 2.0f;
                                break;
                            case -361032660:
                                f18 = fM6058o;
                                f54 = 1.0f;
                                f55 = 0.0f;
                                f56 = 2.0f;
                                break;
                            case -344509150:
                                f18 = fM6058o;
                                break;
                            case -50666884:
                                f18 = fM6058o;
                                break;
                            case 236256268:
                                f18 = fM6058o;
                                break;
                            case 352899281:
                                f18 = fM6058o;
                                break;
                            case 453586698:
                                f18 = fM6058o;
                                if (str.equals("kinetic_comet")) {
                                    c0360v4 = c0360v6;
                                    paint2 = paint10;
                                    f29 = 1.0f;
                                    f30 = 0.75f;
                                    f31 = 2.5f;
                                    f32 = 6.0f;
                                    f24 = width;
                                    f57 = c0360v4.f1810t;
                                    f58 = f24 * f30;
                                    f59 = ((f24 + f58) * f57) + ((-f58) * 0.5f);
                                    f60 = height - (22.0f * f8);
                                    int iM6059p11 = AbstractC3457a.m6059p((int) (255 * f18), 0, 255);
                                    path4.reset();
                                    float f129 = f59 - f58;
                                    path4.moveTo(f129, f60);
                                    float f130 = f59 - (f58 * 0.4f);
                                    float f131 = 16.0f * f8;
                                    float f132 = 4.5f * f8;
                                    path4.quadTo(f130, f60 - f131, f59, f60 - f132);
                                    path4.lineTo(f59, f132 + f60);
                                    path4.quadTo(f130, f131 + f60, f129, f60);
                                    path4.close();
                                    f61 = iM6059p11;
                                    Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
                                    paint11.setShader(new LinearGradient(f129, 0.0f, f59, 0.0f, new int[]{0, Color.argb((int) (f61 * 0.25f), 236, 72, 153), Color.argb((int) (f61 * f6), 245, 158, 11), Color.argb(iM6059p11, 255, 255, 255)}, new float[]{0.0f, 0.35f, 0.8f, 1.0f}, tileMode3));
                                    canvas.drawPath(path4, paint11);
                                    path3.reset();
                                    float f133 = f59 - (f58 * f30);
                                    path3.moveTo(f133, f60);
                                    float f134 = 3.5f * f8;
                                    path3.lineTo(f59, f60 - f134);
                                    path3.lineTo(f59, f134 + f60);
                                    path3.close();
                                    paint9.setShader(new LinearGradient(f133, 0.0f, f59, 0.0f, new int[]{0, Color.argb((int) (f61 * 0.45f), 59, 130, 246), Color.argb(iM6059p11, 0, 242, 254), Color.argb(iM6059p11, 255, 255, 255)}, new float[]{0.0f, 0.4f, 0.85f, 1.0f}, tileMode3));
                                    canvas.drawPath(path3, paint9);
                                    i8 = 0;
                                    while (i8 < 14) {
                                        int i18 = i8 + 1;
                                        float f135 = (f58 / 15.0f) * i18;
                                        double d7 = (i8 * 0.9f) + (f57 * f32);
                                        float fM39a4 = AbstractC0025a.m39a(5.0f, f8, (float) Math.sin(d7), f59 - f135);
                                        float f136 = f135 / f58;
                                        float fCos3 = (((8.0f * f8 * f136) + (f31 * f8)) * ((float) Math.cos(d7))) + f60;
                                        float f137 = f29 - f136;
                                        int iM6059p12 = AbstractC3457a.m6059p((int) (((Math.abs((float) Math.sin(d7)) * 0.6f) + 0.4f) * f61 * f137), 0, 255);
                                        float fM39a5 = AbstractC0025a.m39a(1.6f, f8, f137, 1.2f * f8);
                                        paint12.setShader(null);
                                        paint12.setColor(Color.argb(iM6059p12, 255, 230, 160));
                                        canvas.drawCircle(fM39a4, fCos3, fM39a5, paint12);
                                        i8 = i18;
                                    }
                                    float f138 = 28.0f * f8;
                                    float f139 = 18.0f * f8;
                                    paint2.setShader(new RadialGradient(f59, f60, f139, new int[]{Color.argb(iM6059p11, 255, 255, 255), Color.argb((int) (f61 * 0.7f), 0, 242, 254), 0}, (float[]) null, Shader.TileMode.CLAMP));
                                    canvas.drawCircle(f59, f60, f139, paint2);
                                    paint.setStrokeWidth(2.0f * f8);
                                    paint.setShader(null);
                                    paint.setColor(Color.argb(iM6059p11, 255, 255, 255));
                                    Paint paint30 = paint;
                                    canvas.drawLine(f59 - f138, f60, f59 + f138, f60, paint30);
                                    float f140 = f138 * 0.65f;
                                    canvas.drawLine(f59, f60 - f140, f59, f60 + f140, paint30);
                                }
                                f17 = width;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case 562468510:
                                f18 = fM6058o;
                                if (str.equals("equalizer_spectrum")) {
                                    f11 = 3.1415927f;
                                    f10 = width;
                                    f9 = f18;
                                    i5 = 255;
                                    f12 = 0.3f;
                                    i6 = 0;
                                    f13 = 2.0f;
                                    f14 = 0.0f;
                                    f15 = 6.0f;
                                    c0360v5 = c0360v6;
                                    canvas4 = canvas;
                                    f62 = c0360v5.f1810t;
                                    i9 = 28;
                                    f63 = f10 / 28;
                                    f64 = f63 * 0.72f;
                                    fSin3 = 120.0f * f8 * ((float) Math.sin(f62 * f11));
                                    iM6059p = AbstractC3457a.m6059p((int) (f9 * i5), i6, i5);
                                    i10 = i6;
                                    while (i10 < i9) {
                                        float f1112 = i10;
                                        float fM2673w2 = AbstractC1489d.m2673w(f63, f64, f13, (f1112 * f63) + f14);
                                        float f1113 = f12;
                                        float f1114 = f11;
                                        float f1115 = height;
                                        float fMax2 = f1115 - Math.max(f15 * f8, ((Math.abs((float) Math.cos((f1112 * 0.9f) - ((f62 * 1.2f) * f1114))) * f1113) + (Math.abs((float) Math.sin(AbstractC0025a.m39a(f62, 1.8f, f1114, f1112 * 0.45f))) * 0.7f)) * fSin3);
                                        height = f1115;
                                        float f1116 = fM2673w2 + f64;
                                        rectF.set(fM2673w2, fMax2, f1116, height);
                                        float f1117 = f64;
                                        int i19 = i10;
                                        f13 = 2.0f;
                                        f11 = 3.1415927f;
                                        LinearGradient linearGradient4 = new LinearGradient(fM2673w2, height, fM2673w2, fMax2, new int[]{Color.argb(iM6059p, 34, 211, 238), Color.argb(iM6059p, 251, 191, 36), Color.argb(iM6059p, 239, 68, 68)}, new float[]{0.0f, 0.65f, 1.0f}, Shader.TileMode.CLAMP);
                                        Paint paint213 = c0360v5.f1803m;
                                        paint213.setShader(linearGradient4);
                                        float f1118 = 2.0f * f8;
                                        canvas4.drawRoundRect(rectF, f1118, f1118, paint213);
                                        Paint paint214 = c0360v5.f1804n;
                                        paint214.setShader(null);
                                        paint214.setColor(Color.argb(iM6059p, 255, 255, 255));
                                        canvas4.drawRect(fM2673w2, fMax2 - (3.5f * f8), f1116, fMax2 - (1.5f * f8), paint214);
                                        f62 = f62;
                                        f63 = f63;
                                        iM6059p = iM6059p;
                                        i9 = 28;
                                        f64 = f1117;
                                        f12 = f1113;
                                        i10 = i19 + 1;
                                        canvas4 = canvas;
                                    }
                                }
                                f17 = width;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case 694303607:
                                f18 = fM6058o;
                                if (str.equals("dot_matrix")) {
                                    canvas = canvas;
                                    paint9 = paint9;
                                    f5 = 3.1415927f;
                                    f8 = f8;
                                    f10 = width;
                                    f7 = 0.35f;
                                    i4 = 255;
                                    f37 = 1.0f;
                                    f38 = 2.0f;
                                    f39 = 0.75f;
                                    f65 = c0360v6.f1810t;
                                    f66 = 4.0f * f8;
                                    i11 = 30;
                                    f67 = (f10 - (8.0f * f8)) / 30;
                                    f68 = 9.0f * f8;
                                    f69 = height - (35.0f * f8);
                                    iM6059p2 = AbstractC3457a.m6059p((int) (i4 * f18), 0, i4);
                                    i12 = 0;
                                    while (i12 < 4) {
                                        f70 = i12;
                                        f71 = (f70 * f68) + f69;
                                        f72 = f7;
                                        i13 = 0;
                                        while (i13 < i11) {
                                            float f141 = i13;
                                            float f142 = (f67 / f38) + (f141 * f67) + f66;
                                            float fM6058o5 = AbstractC3457a.m6058o((((((float) Math.sin((f70 * f72) + (((f65 * 1.8f) * f5) - (f141 * 0.22f)))) + f37) / f38) * f39) + 0.25f, 0.1f, f37);
                                            float fM2674x3 = AbstractC1489d.m2674x(fM6058o5, 0.3f, 0.7f, 3.2f * f8);
                                            paint9.setShader(null);
                                            paint9.setColor(Color.argb((int) (iM6059p2 * fM6058o5), 255, 255, 255));
                                            canvas.drawCircle(f142, f71, fM2674x3, paint9);
                                            i13++;
                                            f70 = f70;
                                            f65 = f65;
                                            i11 = 30;
                                            f37 = 1.0f;
                                        }
                                        i12++;
                                        f7 = f72;
                                        i11 = 30;
                                        f37 = 1.0f;
                                    }
                                }
                                f17 = width;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case 991962941:
                                f18 = fM6058o;
                                break;
                            case 1008648150:
                                f18 = fM6058o;
                                break;
                            case 1185341818:
                                f18 = fM6058o;
                                break;
                            case 1199325054:
                                f18 = fM6058o;
                                break;
                            case 1369472759:
                                f18 = fM6058o;
                                break;
                            case 1429828318:
                                f18 = fM6058o;
                                break;
                            case 1502556339:
                                break;
                            case 1523160366:
                                break;
                            case 1523316492:
                                break;
                            case 1523756433:
                                break;
                            case 1550780227:
                                if (str.equals("runners")) {
                                    f33 = f8;
                                    paint3 = paint11;
                                    f34 = 0.6f;
                                    paint4 = paint;
                                    f10 = width;
                                    f35 = 0.0f;
                                    f36 = 2.5f;
                                    f18 = fM6058o;
                                    f79 = c0360v6.f1810t;
                                    if (c0360v6.f1812v) {
                                        f80 = (26.0f * f33) + (c0360v6.f1813w * f33);
                                    } else {
                                        f80 = (height - (c0360v6.f1813w * f33)) - (26.0f * f33);
                                    }
                                    f81 = 32.0f * f33;
                                    f82 = height - (18.0f * f33);
                                    f83 = f10 * 0.5f;
                                    f84 = f36;
                                    f85 = f34;
                                    fM6058o4 = AbstractC3457a.m6058o(f79 * 1.25f, f35, 1.0f) * ((f82 - f80) + f83);
                                    f86 = 3.8f * f33;
                                    i14 = 0;
                                    while (i14 < 16) {
                                        f89 = f35;
                                        float f1119 = i14;
                                        f90 = fM6058o4 - (f1119 * f86);
                                        if (f90 < f89) {
                                            f90 = f89;
                                        }
                                        float f1210 = f1119 / 16;
                                        int iM6059p13 = AbstractC3457a.m6059p((int) (255 * (1.0f - f1210) * f18), 0, 255);
                                        float fM2657g2 = AbstractC1489d.m2657g(f1210, 0.55f, 1.0f, 4.5f * f33);
                                        Paint paint215 = paint12;
                                        float f1211 = fM6058o4;
                                        f91 = f80;
                                        float f1212 = f83;
                                        f92 = f90;
                                        f82 = f82;
                                        float f1213 = f79;
                                        c2239fM846c = m846c(f82, f91, f81, this, f10, f92, true);
                                        c2239fM846c2 = m846c(f82, f91, f81, this, f10, f92, false);
                                        paint4.setStrokeWidth(fM2657g2);
                                        paint4.setColor(Color.argb(iM6059p13, 0, 242, 254));
                                        if (i14 > 0) {
                                            float f1214 = f92 + f86;
                                            C2239f c2239fM846c5 = m846c(f82, f91, f81, this, f10, f1214, true);
                                            C2239f c2239fM846c6 = m846c(f82, f91, f81, this, f10, f1214, false);
                                            Paint paint216 = paint4;
                                            canvas.drawLine(((Number) c2239fM846c5.f7683i).floatValue(), ((Number) c2239fM846c5.f7684j).floatValue(), ((Number) c2239fM846c.f7683i).floatValue(), ((Number) c2239fM846c.f7684j).floatValue(), paint216);
                                            canvas.drawLine(((Number) c2239fM846c6.f7683i).floatValue(), ((Number) c2239fM846c6.f7684j).floatValue(), ((Number) c2239fM846c2.f7683i).floatValue(), ((Number) c2239fM846c2.f7684j).floatValue(), paint216);
                                            paint8 = paint216;
                                        } else {
                                            paint8 = paint4;
                                        }
                                        i14++;
                                        paint12 = paint215;
                                        c0360v6 = this;
                                        f10 = f10;
                                        fM6058o4 = f1211;
                                        f79 = f1213;
                                        f83 = f1212;
                                        f80 = f91;
                                        f81 = f81;
                                        f35 = 0.0f;
                                        paint4 = paint8;
                                    }
                                    f87 = f79;
                                    f88 = f83;
                                    paint7 = paint12;
                                    if (f87 > 0.52f) {
                                        double dM6058o2 = AbstractC3457a.m6058o((f87 - 0.52f) / 0.48f, 0.0f, 1.0f) * 3.1415927f;
                                        float fSin9 = 48.0f * f33 * ((float) Math.sin(dM6058o2));
                                        int iM6059p14 = AbstractC3457a.m6059p((int) (((float) Math.sin(dM6058o2)) * f18 * 255), 0, 255);
                                        float fSin10 = ((float) Math.sin(dM6058o2)) * f88;
                                        float f1215 = f88 - fSin10;
                                        float f1216 = f88 + fSin10;
                                        Shader.TileMode tileMode4 = Shader.TileMode.CLAMP;
                                        paint7.setShader(new LinearGradient(f1215, f82, f1216, f82, new int[]{0, Color.argb(iM6059p14, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, tileMode4));
                                        float f1217 = f84 * f33;
                                        canvas.drawRect(f1215, f82 - f1217, f1216, f1217 + f82, paint7);
                                        float f1218 = fSin9 * 1.5f;
                                        paint3.setShader(new RadialGradient(f88, f82, f1218, new int[]{Color.argb(iM6059p14, 255, 255, 255), Color.argb((int) (iM6059p14 * f85), 0, 242, 254), 0}, (float[]) null, tileMode4));
                                        canvas.drawCircle(f88, f82, f1218, paint3);
                                    }
                                }
                                f9 = fM6058o;
                                f17 = width;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case 1647784027:
                                break;
                            case 1802992504:
                                if (str.equals("cyberpunk_monolith")) {
                                    f9 = fM6058o;
                                    f16 = width;
                                    c0360v6.m848b(canvas, f16, height, c0360v6.f1810t, f9);
                                }
                                f9 = fM6058o;
                                f17 = width;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                            case 2076771378:
                                break;
                            default:
                                f9 = fM6058o;
                                f17 = width;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                                break;
                        }
                    }
                } else {
                    paint = paint13;
                    dCos = Math.sin(((f94 / 0.14f) * 3.1415927f) / 2.0f);
                }
                f = ((float) dCos) * 1.0f;
                f4 = 1.0f;
                fM6058o = AbstractC3457a.m6058o(f, 0.0f, f4);
                if (fM6058o > 0.001f) {
                    str = c0360v6.f1811u;
                    iHashCode = str.hashCode();
                    f5 = 3.1415927f;
                    rectF = c0360v6.f1802l;
                    f6 = 0.6f;
                    f7 = 0.35f;
                    f8 = c0360v6.f1799i;
                    i4 = 255;
                    switch (iHashCode) {
                        case -2132535343:
                            f9 = fM6058o;
                            i5 = 255;
                            f10 = width;
                            f11 = 3.1415927f;
                            f12 = 0.3f;
                            i6 = 0;
                            f13 = 2.0f;
                            f14 = 0.0f;
                            f15 = 6.0f;
                            break;
                        case -1780271198:
                            f9 = fM6058o;
                            f10 = width;
                            if (str.equals("cyber_wireframe")) {
                                f16 = f10;
                                c0360v6.m848b(canvas, f16, height, c0360v6.f1810t, f9);
                            }
                            f17 = f10;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case -1744147718:
                            f9 = fM6058o;
                            f10 = width;
                            if (str.equals("assistant_uplight")) {
                                float f910 = f10;
                                c0360v6.m847a(canvas, f910, height, c0360v6.f1810t, f9);
                            }
                            f17 = f10;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case -1706769820:
                            c0360v = c0360v6;
                            f18 = fM6058o;
                            f19 = height;
                            canvas2 = canvas;
                            if (str.equals("ambient_laser")) {
                                height = f19;
                                f17 = width;
                                c0360v6 = c0360v;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            } else {
                                f20 = width;
                                c0360v.m849d(canvas2, f20, f19, c0360v.f1810t, f18);
                            }
                            break;
                        case -1638071970:
                            c0360v2 = c0360v6;
                            f21 = 5.0f;
                            f22 = 2.5f;
                            float f911 = 0.4f;
                            f18 = fM6058o;
                            f23 = width;
                            if (!str.equals("plasma_matrix")) {
                                f17 = f23;
                                c0360v6 = c0360v2;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            }
                            float f912 = c0360v2.f1810t;
                            float f913 = 255;
                            int iM6059p15 = AbstractC3457a.m6059p((int) (f18 * f911 * f913), 0, 255);
                            float f914 = f23 * 0.5f;
                            float f1017 = height - (height * 0.22f);
                            paint9.setShader(new LinearGradient(f914, height, f914, f1017, new int[]{Color.argb(iM6059p15, 102, 217, 255), Color.argb((int) (iM6059p15 * 0.45f), 183, 156, 255), 0}, (float[]) null, Shader.TileMode.CLAMP));
                            f73 = f23;
                            paint6 = paint14;
                            f74 = 3.1415927f;
                            canvas.drawRect(0.0f, f1017, f73, height, paint9);
                            path3.reset();
                            f75 = 1.8f * f912 * 3.1415927f;
                            f76 = height - (20.0f * f8);
                            fSin4 = 14.0f * f8 * ((float) Math.sin(f912 * 3.1415927f));
                            f77 = 4.0f * f8;
                            f78 = 0.0f;
                            while (f78 <= f73 + f77) {
                                float f1018 = f78 / f73;
                                float f1019 = f74;
                                Paint paint110 = paint6;
                                fM39a = AbstractC0025a.m39a(fSin4, 0.3f, (float) Math.sin(((f1018 * f21) * f74) - (f75 * 0.5f)), (((float) Math.sin(AbstractC0025a.m39a(f1018, f22, f74, f75))) * fSin4) + f76);
                                if (f78 == 0.0f) {
                                    path3.moveTo(f78, fM39a);
                                } else {
                                    path3.lineTo(f78, fM39a);
                                }
                                f78 += f77;
                                paint6 = paint110;
                                f74 = f1019;
                                f22 = 2.5f;
                            }
                            Paint paint111 = paint6;
                            int iM6059p16 = AbstractC3457a.m6059p((int) (f18 * f913), 0, 255);
                            paint.setStrokeWidth(24.0f * f8);
                            Paint paint112 = paint;
                            paint112.setShader(new LinearGradient(0.0f, 0.0f, f73, 0.0f, new int[]{Color.argb(iM6059p16, 102, 217, 255), Color.argb(iM6059p16, 114, 241, 184), Color.argb(iM6059p16, 183, 156, 255)}, (float[]) null, Shader.TileMode.CLAMP));
                            paint112.setAlpha(AbstractC3457a.m6059p((int) (f18 * 0.35f * f913), 0, 255));
                            canvas.drawPath(path3, paint112);
                            paint111.setStrokeWidth(8.0f * f8);
                            paint111.setShader(paint112.getShader());
                            paint111.setAlpha(AbstractC3457a.m6059p((int) (f18 * 0.85f * f913), 0, 255));
                            canvas.drawPath(path3, paint111);
                            Paint paint113 = this.f1809s;
                            paint113.setStrokeWidth(2.5f * f8);
                            paint113.setShader(null);
                            paint113.setColor(Color.argb(iM6059p16, 255, 255, 255));
                            canvas.drawPath(path3, paint113);
                            break;
                        case -1534351358:
                            canvas3 = canvas;
                            path = path4;
                            f24 = width;
                            f25 = 2.0f;
                            f26 = 1.0f;
                            f18 = fM6058o;
                            path2 = path3;
                            f27 = f8;
                            f28 = 0.0f;
                            if (str.equals("twin_particle_stream")) {
                                c0360v6 = this;
                                f17 = f24;
                                f9 = f18;
                                c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            } else {
                                c0360v3 = this;
                                f40 = c0360v3.f1810t;
                                f41 = height - (22.0f * f27);
                                fSin = 10.0f * f27 * ((float) Math.sin(f40 * f5));
                                f42 = f40 * f25 * f5;
                                f43 = 255;
                                f44 = f25;
                                int iM6059p17 = AbstractC3457a.m6059p((int) (f18 * f43), 0, 255);
                                f45 = f24 * 0.5f;
                                fM6058o2 = f45 * AbstractC3457a.m6058o(1.3f * f40, f28, f26);
                                f46 = f24 - fM6058o2;
                                path2.reset();
                                f47 = 4.0f * f27;
                                path2.moveTo(f28, f41);
                                f48 = f28;
                                while (f48 <= fM6058o2) {
                                    float f10110 = fSin;
                                    path2.lineTo(f48, (((float) Math.sin((((f48 / f24) * 3.0f) * f5) - f42)) * f10110) + f41);
                                    f48 += f47;
                                    fSin = f10110;
                                    f46 = f46;
                                }
                                f49 = fSin;
                                f50 = f46;
                                float f10111 = 5.0f * f27;
                                Paint paint217 = c0360v3.f1807q;
                                paint217.setStrokeWidth(f10111);
                                paint217.setShader(new LinearGradient(0.0f, 0.0f, fM6058o2, 0.0f, new int[]{0, Color.argb(iM6059p17, 0, 242, 254), Color.argb(iM6059p17, 255, 255, 255)}, (float[]) null, Shader.TileMode.CLAMP));
                                canvas3.drawPath(path2, paint217);
                                path.reset();
                                path.moveTo(f24, f41);
                                while (f51 >= f50) {
                                    path.lineTo(f51, f41 - (((float) Math.sin((((f51 / f24) * 3.0f) * f5) + f42)) * f49));
                                }
                                paint14.setStrokeWidth(f10111);
                                int[] iArr3 = {0, Color.argb(iM6059p17, 236, 72, 153), Color.argb(iM6059p17, 255, 255, 255)};
                                tileMode = Shader.TileMode.CLAMP;
                                paint14.setShader(new LinearGradient(f24, 0.0f, f50, 0.0f, iArr3, (float[]) null, tileMode));
                                canvas3.drawPath(path, paint14);
                                if (f40 > 0.42f) {
                                    fM6058o3 = AbstractC3457a.m6058o((f40 - 0.42f) / 0.58f, 0.0f, 1.0f);
                                    f52 = fM6058o3 * 3.1415927f;
                                    double d8 = f52;
                                    fSin2 = 44.0f * f27 * ((float) Math.sin(d8));
                                    int iM6059p18 = AbstractC3457a.m6059p((int) (((float) Math.sin(d8)) * f18 * f43), 0, 255);
                                    float f10112 = fSin2 * 1.4f;
                                    f53 = iM6059p18;
                                    RadialGradient radialGradient3 = new RadialGradient(f45, f41, f10112, new int[]{Color.argb(iM6059p18, 255, 255, 255), Color.argb((int) (f53 * 0.7f), 0, 242, 254), Color.argb((int) (0.35f * f53), 236, 72, 153), 0}, (float[]) null, tileMode);
                                    Paint paint218 = c0360v3.f1803m;
                                    paint218.setShader(radialGradient3);
                                    canvas3.drawCircle(f45, f41, f10112, paint218);
                                    i7 = 0;
                                    while (i7 < 12) {
                                        float f10113 = i7;
                                        int i110 = i7;
                                        float f10114 = fM6058o3;
                                        float fM2674x4 = AbstractC1489d.m2674x((float) Math.sin(f10113 + f52), 0.4f, f6, 1.25f * fSin2);
                                        double d9 = 0.5235988f * f10113;
                                        float f10115 = f52;
                                        float fCos4 = (((float) Math.cos(d9)) * fM2674x4) + f45;
                                        float fM39a6 = AbstractC0025a.m39a(fM2674x4, 0.55f, (float) Math.sin(d9), f41);
                                        Paint paint219 = c0360v3.f1804n;
                                        paint219.setShader(null);
                                        paint219.setColor(Color.argb(AbstractC3457a.m6059p((int) ((1.0f - f10114) * f53), 0, 255), 255, 255, 255));
                                        canvas3.drawCircle(fCos4, fM39a6, f44 * f27, paint219);
                                        i7 = i110 + 1;
                                        f52 = f10115;
                                        fM6058o3 = f10114;
                                        f6 = 0.6f;
                                    }
                                    float fSin11 = f45 * ((float) Math.sin(d8));
                                    float f10116 = f45 - fSin11;
                                    float f11110 = f45 + fSin11;
                                    LinearGradient linearGradient5 = new LinearGradient(f10116, f41, f11110, f41, new int[]{0, Color.argb(iM6059p18, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                                    Paint paint2110 = c0360v3.f1805o;
                                    paint2110.setShader(linearGradient5);
                                    float f11111 = f44 * f27;
                                    canvas3.drawRect(f10116, f41 - f11111, f11110, f11111 + f41, paint2110);
                                }
                            }
                            break;
                        case -1490325185:
                            c0360v4 = c0360v6;
                            paint2 = paint10;
                            f18 = fM6058o;
                            f29 = 1.0f;
                            f30 = 0.75f;
                            f31 = 2.5f;
                            f32 = 6.0f;
                            f24 = width;
                            break;
                        case -1408196133:
                            c0360v4 = c0360v6;
                            f18 = fM6058o;
                            f24 = width;
                            if (str.equals("hologram_scan")) {
                                c0360v6 = c0360v4;
                                f16 = f24;
                                f9 = f18;
                                c0360v6.m848b(canvas, f16, height, c0360v6.f1810t, f9);
                            }
                            c0360v6 = c0360v4;
                            f17 = f24;
                            f9 = f18;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case -1127976497:
                            f33 = f8;
                            paint3 = paint11;
                            f34 = 0.6f;
                            paint4 = paint;
                            f10 = width;
                            f35 = 0.0f;
                            f36 = 2.5f;
                            f18 = fM6058o;
                            break;
                        case -967997138:
                            f18 = fM6058o;
                            f10 = width;
                            if (str.equals("neon_topography")) {
                                c0360v = c0360v6;
                                canvas2 = canvas;
                                f20 = f10;
                                f19 = height;
                                c0360v.m849d(canvas2, f20, f19, c0360v.f1810t, f18);
                            }
                            f17 = f10;
                            f9 = f18;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case -896485591:
                            f10 = width;
                            f37 = 1.0f;
                            f38 = 2.0f;
                            f39 = 0.75f;
                            f18 = fM6058o;
                            break;
                        case -847690341:
                            f10 = width;
                            f11 = 3.1415927f;
                            rectF = rectF;
                            f13 = 2.0f;
                            f15 = 6.0f;
                            f18 = fM6058o;
                            if (str.equals("spectrum_meter")) {
                                c0360v5 = this;
                                canvas4 = canvas;
                                f14 = 0.0f;
                                i5 = 255;
                                f8 = f8;
                                f9 = f18;
                                f12 = 0.3f;
                                i6 = 0;
                                f62 = c0360v5.f1810t;
                                i9 = 28;
                                f63 = f10 / 28;
                                f64 = f63 * 0.72f;
                                fSin3 = 120.0f * f8 * ((float) Math.sin(f62 * f11));
                                iM6059p = AbstractC3457a.m6059p((int) (f9 * i5), i6, i5);
                                i10 = i6;
                                while (i10 < i9) {
                                    float f11112 = i10;
                                    float fM2673w3 = AbstractC1489d.m2673w(f63, f64, f13, (f11112 * f63) + f14);
                                    float f11113 = f12;
                                    float f11114 = f11;
                                    float f11115 = height;
                                    float fMax3 = f11115 - Math.max(f15 * f8, ((Math.abs((float) Math.cos((f11112 * 0.9f) - ((f62 * 1.2f) * f11114))) * f11113) + (Math.abs((float) Math.sin(AbstractC0025a.m39a(f62, 1.8f, f11114, f11112 * 0.45f))) * 0.7f)) * fSin3);
                                    height = f11115;
                                    float f11116 = fM2673w3 + f64;
                                    rectF.set(fM2673w3, fMax3, f11116, height);
                                    float f11117 = f64;
                                    int i111 = i10;
                                    f13 = 2.0f;
                                    f11 = 3.1415927f;
                                    LinearGradient linearGradient6 = new LinearGradient(fM2673w3, height, fM2673w3, fMax3, new int[]{Color.argb(iM6059p, 34, 211, 238), Color.argb(iM6059p, 251, 191, 36), Color.argb(iM6059p, 239, 68, 68)}, new float[]{0.0f, 0.65f, 1.0f}, Shader.TileMode.CLAMP);
                                    Paint paint2111 = c0360v5.f1803m;
                                    paint2111.setShader(linearGradient6);
                                    float f11118 = 2.0f * f8;
                                    canvas4.drawRoundRect(rectF, f11118, f11118, paint2111);
                                    Paint paint2112 = c0360v5.f1804n;
                                    paint2112.setShader(null);
                                    paint2112.setColor(Color.argb(iM6059p, 255, 255, 255));
                                    canvas4.drawRect(fM2673w3, fMax3 - (3.5f * f8), f11116, fMax3 - (1.5f * f8), paint2112);
                                    f62 = f62;
                                    f63 = f63;
                                    iM6059p = iM6059p;
                                    i9 = 28;
                                    f64 = f11117;
                                    f12 = f11113;
                                    i10 = i111 + 1;
                                    canvas4 = canvas;
                                }
                            }
                            c0360v6 = this;
                            f17 = f10;
                            f9 = f18;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case -823670229:
                            f10 = width;
                            f37 = 1.0f;
                            f38 = 2.0f;
                            f39 = 0.75f;
                            f18 = fM6058o;
                            break;
                        case -709511495:
                            Paint paint220 = paint;
                            f18 = fM6058o;
                            break;
                        case -534834273:
                            f18 = fM6058o;
                            break;
                        case -470348095:
                            paint5 = paint;
                            f18 = fM6058o;
                            if (str.equals("edge_runners")) {
                                paint3 = paint11;
                                f34 = 0.6f;
                                f10 = width;
                                f33 = f8;
                                f35 = 0.0f;
                                f36 = 2.5f;
                                paint4 = paint5;
                                f79 = c0360v6.f1810t;
                                if (c0360v6.f1812v) {
                                    f80 = (26.0f * f33) + (c0360v6.f1813w * f33);
                                } else {
                                    f80 = (height - (c0360v6.f1813w * f33)) - (26.0f * f33);
                                }
                                f81 = 32.0f * f33;
                                f82 = height - (18.0f * f33);
                                f83 = f10 * 0.5f;
                                f84 = f36;
                                f85 = f34;
                                fM6058o4 = AbstractC3457a.m6058o(f79 * 1.25f, f35, 1.0f) * ((f82 - f80) + f83);
                                f86 = 3.8f * f33;
                                i14 = 0;
                                while (i14 < 16) {
                                    f89 = f35;
                                    float f11119 = i14;
                                    f90 = fM6058o4 - (f11119 * f86);
                                    if (f90 < f89) {
                                        f90 = f89;
                                    }
                                    float f1219 = f11119 / 16;
                                    int iM6059p19 = AbstractC3457a.m6059p((int) (255 * (1.0f - f1219) * f18), 0, 255);
                                    float fM2657g3 = AbstractC1489d.m2657g(f1219, 0.55f, 1.0f, 4.5f * f33);
                                    Paint paint2113 = paint12;
                                    float f12110 = fM6058o4;
                                    f91 = f80;
                                    float f12111 = f83;
                                    f92 = f90;
                                    f82 = f82;
                                    float f12112 = f79;
                                    c2239fM846c = m846c(f82, f91, f81, this, f10, f92, true);
                                    c2239fM846c2 = m846c(f82, f91, f81, this, f10, f92, false);
                                    paint4.setStrokeWidth(fM2657g3);
                                    paint4.setColor(Color.argb(iM6059p19, 0, 242, 254));
                                    if (i14 > 0) {
                                        float f12113 = f92 + f86;
                                        C2239f c2239fM846c7 = m846c(f82, f91, f81, this, f10, f12113, true);
                                        C2239f c2239fM846c8 = m846c(f82, f91, f81, this, f10, f12113, false);
                                        Paint paint2114 = paint4;
                                        canvas.drawLine(((Number) c2239fM846c7.f7683i).floatValue(), ((Number) c2239fM846c7.f7684j).floatValue(), ((Number) c2239fM846c.f7683i).floatValue(), ((Number) c2239fM846c.f7684j).floatValue(), paint2114);
                                        canvas.drawLine(((Number) c2239fM846c8.f7683i).floatValue(), ((Number) c2239fM846c8.f7684j).floatValue(), ((Number) c2239fM846c2.f7683i).floatValue(), ((Number) c2239fM846c2.f7684j).floatValue(), paint2114);
                                        paint8 = paint2114;
                                    } else {
                                        paint8 = paint4;
                                    }
                                    i14++;
                                    paint12 = paint2113;
                                    c0360v6 = this;
                                    f10 = f10;
                                    fM6058o4 = f12110;
                                    f79 = f12112;
                                    f83 = f12111;
                                    f80 = f91;
                                    f81 = f81;
                                    f35 = 0.0f;
                                    paint4 = paint8;
                                }
                                f87 = f79;
                                f88 = f83;
                                paint7 = paint12;
                                if (f87 > 0.52f) {
                                    double dM6058o3 = AbstractC3457a.m6058o((f87 - 0.52f) / 0.48f, 0.0f, 1.0f) * 3.1415927f;
                                    float fSin12 = 48.0f * f33 * ((float) Math.sin(dM6058o3));
                                    int iM6059p110 = AbstractC3457a.m6059p((int) (((float) Math.sin(dM6058o3)) * f18 * 255), 0, 255);
                                    float fSin13 = ((float) Math.sin(dM6058o3)) * f88;
                                    float f12114 = f88 - fSin13;
                                    float f12115 = f88 + fSin13;
                                    Shader.TileMode tileMode5 = Shader.TileMode.CLAMP;
                                    paint7.setShader(new LinearGradient(f12114, f82, f12115, f82, new int[]{0, Color.argb(iM6059p110, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, tileMode5));
                                    float f12116 = f84 * f33;
                                    canvas.drawRect(f12114, f82 - f12116, f12115, f12116 + f82, paint7);
                                    float f12117 = fSin12 * 1.5f;
                                    paint3.setShader(new RadialGradient(f88, f82, f12117, new int[]{Color.argb(iM6059p110, 255, 255, 255), Color.argb((int) (iM6059p110 * f85), 0, 242, 254), 0}, (float[]) null, tileMode5));
                                    canvas.drawCircle(f88, f82, f12117, paint3);
                                }
                            }
                            f17 = width;
                            f9 = f18;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case -455298889:
                            f26 = 1.0f;
                            f18 = fM6058o;
                            if (str.equals("twin_stream")) {
                                c0360v3 = c0360v6;
                                canvas3 = canvas;
                                path = path4;
                                path2 = path3;
                                f24 = width;
                                f25 = 2.0f;
                                f27 = f8;
                                f28 = 0.0f;
                                f40 = c0360v3.f1810t;
                                f41 = height - (22.0f * f27);
                                fSin = 10.0f * f27 * ((float) Math.sin(f40 * f5));
                                f42 = f40 * f25 * f5;
                                f43 = 255;
                                f44 = f25;
                                int iM6059p111 = AbstractC3457a.m6059p((int) (f18 * f43), 0, 255);
                                f45 = f24 * 0.5f;
                                fM6058o2 = f45 * AbstractC3457a.m6058o(1.3f * f40, f28, f26);
                                f46 = f24 - fM6058o2;
                                path2.reset();
                                f47 = 4.0f * f27;
                                path2.moveTo(f28, f41);
                                f48 = f28;
                                while (f48 <= fM6058o2) {
                                    float f10117 = fSin;
                                    path2.lineTo(f48, (((float) Math.sin((((f48 / f24) * 3.0f) * f5) - f42)) * f10117) + f41);
                                    f48 += f47;
                                    fSin = f10117;
                                    f46 = f46;
                                }
                                f49 = fSin;
                                f50 = f46;
                                float f10118 = 5.0f * f27;
                                Paint paint2115 = c0360v3.f1807q;
                                paint2115.setStrokeWidth(f10118);
                                paint2115.setShader(new LinearGradient(0.0f, 0.0f, fM6058o2, 0.0f, new int[]{0, Color.argb(iM6059p111, 0, 242, 254), Color.argb(iM6059p111, 255, 255, 255)}, (float[]) null, Shader.TileMode.CLAMP));
                                canvas3.drawPath(path2, paint2115);
                                path.reset();
                                path.moveTo(f24, f41);
                                while (f51 >= f50) {
                                    path.lineTo(f51, f41 - (((float) Math.sin((((f51 / f24) * 3.0f) * f5) + f42)) * f49));
                                }
                                paint14.setStrokeWidth(f10118);
                                int[] iArr4 = {0, Color.argb(iM6059p111, 236, 72, 153), Color.argb(iM6059p111, 255, 255, 255)};
                                tileMode = Shader.TileMode.CLAMP;
                                paint14.setShader(new LinearGradient(f24, 0.0f, f50, 0.0f, iArr4, (float[]) null, tileMode));
                                canvas3.drawPath(path, paint14);
                                if (f40 > 0.42f) {
                                    fM6058o3 = AbstractC3457a.m6058o((f40 - 0.42f) / 0.58f, 0.0f, 1.0f);
                                    f52 = fM6058o3 * 3.1415927f;
                                    double d10 = f52;
                                    fSin2 = 44.0f * f27 * ((float) Math.sin(d10));
                                    int iM6059p112 = AbstractC3457a.m6059p((int) (((float) Math.sin(d10)) * f18 * f43), 0, 255);
                                    float f10119 = fSin2 * 1.4f;
                                    f53 = iM6059p112;
                                    RadialGradient radialGradient4 = new RadialGradient(f45, f41, f10119, new int[]{Color.argb(iM6059p112, 255, 255, 255), Color.argb((int) (f53 * 0.7f), 0, 242, 254), Color.argb((int) (0.35f * f53), 236, 72, 153), 0}, (float[]) null, tileMode);
                                    Paint paint2116 = c0360v3.f1803m;
                                    paint2116.setShader(radialGradient4);
                                    canvas3.drawCircle(f45, f41, f10119, paint2116);
                                    i7 = 0;
                                    while (i7 < 12) {
                                        float f101110 = i7;
                                        int i112 = i7;
                                        float f101111 = fM6058o3;
                                        float fM2674x5 = AbstractC1489d.m2674x((float) Math.sin(f101110 + f52), 0.4f, f6, 1.25f * fSin2);
                                        double d11 = 0.5235988f * f101110;
                                        float f101112 = f52;
                                        float fCos5 = (((float) Math.cos(d11)) * fM2674x5) + f45;
                                        float fM39a7 = AbstractC0025a.m39a(fM2674x5, 0.55f, (float) Math.sin(d11), f41);
                                        Paint paint2117 = c0360v3.f1804n;
                                        paint2117.setShader(null);
                                        paint2117.setColor(Color.argb(AbstractC3457a.m6059p((int) ((1.0f - f101111) * f53), 0, 255), 255, 255, 255));
                                        canvas3.drawCircle(fCos5, fM39a7, f44 * f27, paint2117);
                                        i7 = i112 + 1;
                                        f52 = f101112;
                                        fM6058o3 = f101111;
                                        f6 = 0.6f;
                                    }
                                    float fSin14 = f45 * ((float) Math.sin(d10));
                                    float f101113 = f45 - fSin14;
                                    float f111110 = f45 + fSin14;
                                    LinearGradient linearGradient7 = new LinearGradient(f101113, f41, f111110, f41, new int[]{0, Color.argb(iM6059p112, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                                    Paint paint2118 = c0360v3.f1805o;
                                    paint2118.setShader(linearGradient7);
                                    float f111111 = f44 * f27;
                                    canvas3.drawRect(f101113, f41 - f111111, f111110, f111111 + f41, paint2118);
                                }
                            }
                            f17 = width;
                            f9 = f18;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case -362055459:
                            f18 = fM6058o;
                            f54 = 1.0f;
                            f55 = 0.0f;
                            f56 = 2.0f;
                            break;
                        case -361032660:
                            f18 = fM6058o;
                            f54 = 1.0f;
                            f55 = 0.0f;
                            f56 = 2.0f;
                            break;
                        case -344509150:
                            f18 = fM6058o;
                            break;
                        case -50666884:
                            f18 = fM6058o;
                            break;
                        case 236256268:
                            f18 = fM6058o;
                            break;
                        case 352899281:
                            f18 = fM6058o;
                            break;
                        case 453586698:
                            f18 = fM6058o;
                            if (str.equals("kinetic_comet")) {
                                c0360v4 = c0360v6;
                                paint2 = paint10;
                                f29 = 1.0f;
                                f30 = 0.75f;
                                f31 = 2.5f;
                                f32 = 6.0f;
                                f24 = width;
                                f57 = c0360v4.f1810t;
                                f58 = f24 * f30;
                                f59 = ((f24 + f58) * f57) + ((-f58) * 0.5f);
                                f60 = height - (22.0f * f8);
                                int iM6059p113 = AbstractC3457a.m6059p((int) (255 * f18), 0, 255);
                                path4.reset();
                                float f1220 = f59 - f58;
                                path4.moveTo(f1220, f60);
                                float f1310 = f59 - (f58 * 0.4f);
                                float f1311 = 16.0f * f8;
                                float f1312 = 4.5f * f8;
                                path4.quadTo(f1310, f60 - f1311, f59, f60 - f1312);
                                path4.lineTo(f59, f1312 + f60);
                                path4.quadTo(f1310, f1311 + f60, f1220, f60);
                                path4.close();
                                f61 = iM6059p113;
                                Shader.TileMode tileMode6 = Shader.TileMode.CLAMP;
                                paint11.setShader(new LinearGradient(f1220, 0.0f, f59, 0.0f, new int[]{0, Color.argb((int) (f61 * 0.25f), 236, 72, 153), Color.argb((int) (f61 * f6), 245, 158, 11), Color.argb(iM6059p113, 255, 255, 255)}, new float[]{0.0f, 0.35f, 0.8f, 1.0f}, tileMode6));
                                canvas.drawPath(path4, paint11);
                                path3.reset();
                                float f1313 = f59 - (f58 * f30);
                                path3.moveTo(f1313, f60);
                                float f1314 = 3.5f * f8;
                                path3.lineTo(f59, f60 - f1314);
                                path3.lineTo(f59, f1314 + f60);
                                path3.close();
                                paint9.setShader(new LinearGradient(f1313, 0.0f, f59, 0.0f, new int[]{0, Color.argb((int) (f61 * 0.45f), 59, 130, 246), Color.argb(iM6059p113, 0, 242, 254), Color.argb(iM6059p113, 255, 255, 255)}, new float[]{0.0f, 0.4f, 0.85f, 1.0f}, tileMode6));
                                canvas.drawPath(path3, paint9);
                                i8 = 0;
                                while (i8 < 14) {
                                    int i113 = i8 + 1;
                                    float f1315 = (f58 / 15.0f) * i113;
                                    double d12 = (i8 * 0.9f) + (f57 * f32);
                                    float fM39a8 = AbstractC0025a.m39a(5.0f, f8, (float) Math.sin(d12), f59 - f1315);
                                    float f1316 = f1315 / f58;
                                    float fCos6 = (((8.0f * f8 * f1316) + (f31 * f8)) * ((float) Math.cos(d12))) + f60;
                                    float f1317 = f29 - f1316;
                                    int iM6059p114 = AbstractC3457a.m6059p((int) (((Math.abs((float) Math.sin(d12)) * 0.6f) + 0.4f) * f61 * f1317), 0, 255);
                                    float fM39a9 = AbstractC0025a.m39a(1.6f, f8, f1317, 1.2f * f8);
                                    paint12.setShader(null);
                                    paint12.setColor(Color.argb(iM6059p114, 255, 230, 160));
                                    canvas.drawCircle(fM39a8, fCos6, fM39a9, paint12);
                                    i8 = i113;
                                }
                                float f1318 = 28.0f * f8;
                                float f1319 = 18.0f * f8;
                                paint2.setShader(new RadialGradient(f59, f60, f1319, new int[]{Color.argb(iM6059p113, 255, 255, 255), Color.argb((int) (f61 * 0.7f), 0, 242, 254), 0}, (float[]) null, Shader.TileMode.CLAMP));
                                canvas.drawCircle(f59, f60, f1319, paint2);
                                paint.setStrokeWidth(2.0f * f8);
                                paint.setShader(null);
                                paint.setColor(Color.argb(iM6059p113, 255, 255, 255));
                                Paint paint31 = paint;
                                canvas.drawLine(f59 - f1318, f60, f59 + f1318, f60, paint31);
                                float f143 = f1318 * 0.65f;
                                canvas.drawLine(f59, f60 - f143, f59, f60 + f143, paint31);
                            }
                            f17 = width;
                            f9 = f18;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case 562468510:
                            f18 = fM6058o;
                            if (str.equals("equalizer_spectrum")) {
                                f11 = 3.1415927f;
                                f10 = width;
                                f9 = f18;
                                i5 = 255;
                                f12 = 0.3f;
                                i6 = 0;
                                f13 = 2.0f;
                                f14 = 0.0f;
                                f15 = 6.0f;
                                c0360v5 = c0360v6;
                                canvas4 = canvas;
                                f62 = c0360v5.f1810t;
                                i9 = 28;
                                f63 = f10 / 28;
                                f64 = f63 * 0.72f;
                                fSin3 = 120.0f * f8 * ((float) Math.sin(f62 * f11));
                                iM6059p = AbstractC3457a.m6059p((int) (f9 * i5), i6, i5);
                                i10 = i6;
                                while (i10 < i9) {
                                    float f111112 = i10;
                                    float fM2673w4 = AbstractC1489d.m2673w(f63, f64, f13, (f111112 * f63) + f14);
                                    float f111113 = f12;
                                    float f111114 = f11;
                                    float f111115 = height;
                                    float fMax4 = f111115 - Math.max(f15 * f8, ((Math.abs((float) Math.cos((f111112 * 0.9f) - ((f62 * 1.2f) * f111114))) * f111113) + (Math.abs((float) Math.sin(AbstractC0025a.m39a(f62, 1.8f, f111114, f111112 * 0.45f))) * 0.7f)) * fSin3);
                                    height = f111115;
                                    float f111116 = fM2673w4 + f64;
                                    rectF.set(fM2673w4, fMax4, f111116, height);
                                    float f111117 = f64;
                                    int i114 = i10;
                                    f13 = 2.0f;
                                    f11 = 3.1415927f;
                                    LinearGradient linearGradient8 = new LinearGradient(fM2673w4, height, fM2673w4, fMax4, new int[]{Color.argb(iM6059p, 34, 211, 238), Color.argb(iM6059p, 251, 191, 36), Color.argb(iM6059p, 239, 68, 68)}, new float[]{0.0f, 0.65f, 1.0f}, Shader.TileMode.CLAMP);
                                    Paint paint2119 = c0360v5.f1803m;
                                    paint2119.setShader(linearGradient8);
                                    float f111118 = 2.0f * f8;
                                    canvas4.drawRoundRect(rectF, f111118, f111118, paint2119);
                                    Paint paint21110 = c0360v5.f1804n;
                                    paint21110.setShader(null);
                                    paint21110.setColor(Color.argb(iM6059p, 255, 255, 255));
                                    canvas4.drawRect(fM2673w4, fMax4 - (3.5f * f8), f111116, fMax4 - (1.5f * f8), paint21110);
                                    f62 = f62;
                                    f63 = f63;
                                    iM6059p = iM6059p;
                                    i9 = 28;
                                    f64 = f111117;
                                    f12 = f111113;
                                    i10 = i114 + 1;
                                    canvas4 = canvas;
                                }
                            }
                            f17 = width;
                            f9 = f18;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case 694303607:
                            f18 = fM6058o;
                            if (str.equals("dot_matrix")) {
                                canvas = canvas;
                                paint9 = paint9;
                                f5 = 3.1415927f;
                                f8 = f8;
                                f10 = width;
                                f7 = 0.35f;
                                i4 = 255;
                                f37 = 1.0f;
                                f38 = 2.0f;
                                f39 = 0.75f;
                                f65 = c0360v6.f1810t;
                                f66 = 4.0f * f8;
                                i11 = 30;
                                f67 = (f10 - (8.0f * f8)) / 30;
                                f68 = 9.0f * f8;
                                f69 = height - (35.0f * f8);
                                iM6059p2 = AbstractC3457a.m6059p((int) (i4 * f18), 0, i4);
                                i12 = 0;
                                while (i12 < 4) {
                                    f70 = i12;
                                    f71 = (f70 * f68) + f69;
                                    f72 = f7;
                                    i13 = 0;
                                    while (i13 < i11) {
                                        float f144 = i13;
                                        float f145 = (f67 / f38) + (f144 * f67) + f66;
                                        float fM6058o6 = AbstractC3457a.m6058o((((((float) Math.sin((f70 * f72) + (((f65 * 1.8f) * f5) - (f144 * 0.22f)))) + f37) / f38) * f39) + 0.25f, 0.1f, f37);
                                        float fM2674x6 = AbstractC1489d.m2674x(fM6058o6, 0.3f, 0.7f, 3.2f * f8);
                                        paint9.setShader(null);
                                        paint9.setColor(Color.argb((int) (iM6059p2 * fM6058o6), 255, 255, 255));
                                        canvas.drawCircle(f145, f71, fM2674x6, paint9);
                                        i13++;
                                        f70 = f70;
                                        f65 = f65;
                                        i11 = 30;
                                        f37 = 1.0f;
                                    }
                                    i12++;
                                    f7 = f72;
                                    i11 = 30;
                                    f37 = 1.0f;
                                }
                            }
                            f17 = width;
                            f9 = f18;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case 991962941:
                            f18 = fM6058o;
                            break;
                        case 1008648150:
                            f18 = fM6058o;
                            break;
                        case 1185341818:
                            f18 = fM6058o;
                            break;
                        case 1199325054:
                            f18 = fM6058o;
                            break;
                        case 1369472759:
                            f18 = fM6058o;
                            break;
                        case 1429828318:
                            f18 = fM6058o;
                            break;
                        case 1502556339:
                            break;
                        case 1523160366:
                            break;
                        case 1523316492:
                            break;
                        case 1523756433:
                            break;
                        case 1550780227:
                            if (str.equals("runners")) {
                                f33 = f8;
                                paint3 = paint11;
                                f34 = 0.6f;
                                paint4 = paint;
                                f10 = width;
                                f35 = 0.0f;
                                f36 = 2.5f;
                                f18 = fM6058o;
                                f79 = c0360v6.f1810t;
                                if (c0360v6.f1812v) {
                                    f80 = (26.0f * f33) + (c0360v6.f1813w * f33);
                                } else {
                                    f80 = (height - (c0360v6.f1813w * f33)) - (26.0f * f33);
                                }
                                f81 = 32.0f * f33;
                                f82 = height - (18.0f * f33);
                                f83 = f10 * 0.5f;
                                f84 = f36;
                                f85 = f34;
                                fM6058o4 = AbstractC3457a.m6058o(f79 * 1.25f, f35, 1.0f) * ((f82 - f80) + f83);
                                f86 = 3.8f * f33;
                                i14 = 0;
                                while (i14 < 16) {
                                    f89 = f35;
                                    float f111119 = i14;
                                    f90 = fM6058o4 - (f111119 * f86);
                                    if (f90 < f89) {
                                        f90 = f89;
                                    }
                                    float f12118 = f111119 / 16;
                                    int iM6059p115 = AbstractC3457a.m6059p((int) (255 * (1.0f - f12118) * f18), 0, 255);
                                    float fM2657g4 = AbstractC1489d.m2657g(f12118, 0.55f, 1.0f, 4.5f * f33);
                                    Paint paint21111 = paint12;
                                    float f12119 = fM6058o4;
                                    f91 = f80;
                                    float f121110 = f83;
                                    f92 = f90;
                                    f82 = f82;
                                    float f121111 = f79;
                                    c2239fM846c = m846c(f82, f91, f81, this, f10, f92, true);
                                    c2239fM846c2 = m846c(f82, f91, f81, this, f10, f92, false);
                                    paint4.setStrokeWidth(fM2657g4);
                                    paint4.setColor(Color.argb(iM6059p115, 0, 242, 254));
                                    if (i14 > 0) {
                                        float f121112 = f92 + f86;
                                        C2239f c2239fM846c9 = m846c(f82, f91, f81, this, f10, f121112, true);
                                        C2239f c2239fM846c10 = m846c(f82, f91, f81, this, f10, f121112, false);
                                        Paint paint21112 = paint4;
                                        canvas.drawLine(((Number) c2239fM846c9.f7683i).floatValue(), ((Number) c2239fM846c9.f7684j).floatValue(), ((Number) c2239fM846c.f7683i).floatValue(), ((Number) c2239fM846c.f7684j).floatValue(), paint21112);
                                        canvas.drawLine(((Number) c2239fM846c10.f7683i).floatValue(), ((Number) c2239fM846c10.f7684j).floatValue(), ((Number) c2239fM846c2.f7683i).floatValue(), ((Number) c2239fM846c2.f7684j).floatValue(), paint21112);
                                        paint8 = paint21112;
                                    } else {
                                        paint8 = paint4;
                                    }
                                    i14++;
                                    paint12 = paint21111;
                                    c0360v6 = this;
                                    f10 = f10;
                                    fM6058o4 = f12119;
                                    f79 = f121111;
                                    f83 = f121110;
                                    f80 = f91;
                                    f81 = f81;
                                    f35 = 0.0f;
                                    paint4 = paint8;
                                }
                                f87 = f79;
                                f88 = f83;
                                paint7 = paint12;
                                if (f87 > 0.52f) {
                                    double dM6058o4 = AbstractC3457a.m6058o((f87 - 0.52f) / 0.48f, 0.0f, 1.0f) * 3.1415927f;
                                    float fSin15 = 48.0f * f33 * ((float) Math.sin(dM6058o4));
                                    int iM6059p116 = AbstractC3457a.m6059p((int) (((float) Math.sin(dM6058o4)) * f18 * 255), 0, 255);
                                    float fSin16 = ((float) Math.sin(dM6058o4)) * f88;
                                    float f121113 = f88 - fSin16;
                                    float f121114 = f88 + fSin16;
                                    Shader.TileMode tileMode7 = Shader.TileMode.CLAMP;
                                    paint7.setShader(new LinearGradient(f121113, f82, f121114, f82, new int[]{0, Color.argb(iM6059p116, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, tileMode7));
                                    float f121115 = f84 * f33;
                                    canvas.drawRect(f121113, f82 - f121115, f121114, f121115 + f82, paint7);
                                    float f121116 = fSin15 * 1.5f;
                                    paint3.setShader(new RadialGradient(f88, f82, f121116, new int[]{Color.argb(iM6059p116, 255, 255, 255), Color.argb((int) (iM6059p116 * f85), 0, 242, 254), 0}, (float[]) null, tileMode7));
                                    canvas.drawCircle(f88, f82, f121116, paint3);
                                }
                            }
                            f9 = fM6058o;
                            f17 = width;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case 1647784027:
                            break;
                        case 1802992504:
                            if (str.equals("cyberpunk_monolith")) {
                                f9 = fM6058o;
                                f16 = width;
                                c0360v6.m848b(canvas, f16, height, c0360v6.f1810t, f9);
                            }
                            f9 = fM6058o;
                            f17 = width;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                        case 2076771378:
                            break;
                        default:
                            f9 = fM6058o;
                            f17 = width;
                            c0360v6.m847a(canvas, f17, height, c0360v6.f1810t, f9);
                            break;
                    }
                }
            }
        }
    }
}
