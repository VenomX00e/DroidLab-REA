package p018D2;

import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Handler;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import com.lightsourcelabs.droidlab.ambient.SnapTextRefineActivity;
import p047J2.C0924e;
import p080R0.AbstractC1312d;
import p106Y2.AbstractC1489d;
import p159k1.C2412i;
import p216w3.AbstractC3284h;
import p216w3.C3292p;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.B */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC0161B implements View.OnTouchListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f436i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f437j;

    public /* synthetic */ ViewOnTouchListenerC0161B(int i4, Object obj) {
        this.f436i = i4;
        this.f437j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0139  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        PointF pointF;
        int i4 = this.f436i;
        int i5 = 0;
        Object obj = this.f437j;
        switch (i4) {
            case 0:
                return ((GestureDetector) obj).onTouchEvent(motionEvent);
            case 1:
                C0249X0 c0249x0 = (C0249X0) obj;
                if (motionEvent.getAction() == 0) {
                    C0245W0 c0245w0 = c0249x0.f978l;
                    ViewGroup.LayoutParams layoutParams = c0245w0 != null ? c0245w0.getLayoutParams() : null;
                    WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        int i6 = layoutParams2.flags;
                        if ((i6 & 8) != 0) {
                            layoutParams2.flags = i6 & (-9);
                            WindowManager windowManager = AbstractC0262a1.f1031a;
                            if (windowManager != null) {
                                windowManager.updateViewLayout(c0245w0, layoutParams2);
                            }
                        }
                    }
                    view.requestFocus();
                }
                return false;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0246W1 c0246w1 = (C0246W1) obj;
                if (motionEvent.getAction() != 4) {
                    return false;
                }
                c0246w1.m597b();
                return true;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C0343q2 c0343q2 = (C0343q2) obj;
                if (motionEvent.getAction() == 0 && !c0343q2.m812d()) {
                    c0343q2.m810b(false);
                }
                return true;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                SnapTextRefineActivity snapTextRefineActivity = (SnapTextRefineActivity) obj;
                int i7 = SnapTextRefineActivity.f6899B;
                if (motionEvent.getAction() == 1) {
                    snapTextRefineActivity.finish();
                }
                return true;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                final ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = (ComponentCallbacks2C0314k3) obj;
                AbstractC3284h.m5895b(motionEvent);
                Handler handler = componentCallbacks2C0314k3.f1369N;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (motionEvent.getPointerCount() < 2 || motionEvent.getActionMasked() != 2) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0) {
                        componentCallbacks2C0314k3.f1359D = motionEvent.getRawX();
                        componentCallbacks2C0314k3.f1360E = motionEvent.getRawY();
                        componentCallbacks2C0314k3.f1361F = jCurrentTimeMillis;
                        componentCallbacks2C0314k3.f1363H = false;
                        int iM678a = componentCallbacks2C0314k3.m678a(componentCallbacks2C0314k3.f1383p);
                        float x4 = motionEvent.getX();
                        boolean z4 = componentCallbacks2C0314k3.f1389v && (!componentCallbacks2C0314k3.f1382o.equals("right") ? x4 <= ((float) (iM678a - componentCallbacks2C0314k3.m678a(48.0f))) : x4 >= ((float) componentCallbacks2C0314k3.m678a(48.0f)));
                        componentCallbacks2C0314k3.f1374S = z4;
                        if (z4) {
                            RunnableC0294g3 runnableC0294g3 = componentCallbacks2C0314k3.f1367L;
                            if (runnableC0294g3 != null) {
                                handler.removeCallbacks(runnableC0294g3);
                            }
                            componentCallbacks2C0314k3.f1364I = false;
                        } else {
                            long j4 = componentCallbacks2C0314k3.f1362G;
                            if (j4 <= 0 || jCurrentTimeMillis - j4 >= 160) {
                                componentCallbacks2C0314k3.f1364I = false;
                                RunnableC0294g3 runnableC0294g4 = componentCallbacks2C0314k3.f1367L;
                                if (runnableC0294g4 != null) {
                                    handler.removeCallbacks(runnableC0294g4);
                                }
                                RunnableC0294g3 runnableC0294g5 = new RunnableC0294g3(componentCallbacks2C0314k3, i5);
                                handler.postDelayed(runnableC0294g5, 260L);
                                componentCallbacks2C0314k3.f1367L = runnableC0294g5;
                            } else {
                                componentCallbacks2C0314k3.f1364I = true;
                                componentCallbacks2C0314k3.f1365J = componentCallbacks2C0314k3.f1357B;
                                componentCallbacks2C0314k3.f1366K = componentCallbacks2C0314k3.f1358C;
                                componentCallbacks2C0314k3.f1362G = 0L;
                                componentCallbacks2C0314k3.m688l();
                            }
                        }
                    } else if (actionMasked == 1) {
                        RunnableC0294g3 runnableC0294g6 = componentCallbacks2C0314k3.f1367L;
                        if (runnableC0294g6 != null) {
                            handler.removeCallbacks(runnableC0294g6);
                        }
                        long j5 = jCurrentTimeMillis - componentCallbacks2C0314k3.f1361F;
                        if (componentCallbacks2C0314k3.f1374S) {
                            componentCallbacks2C0314k3.f1374S = false;
                            componentCallbacks2C0314k3.f1362G = 0L;
                        } else if (componentCallbacks2C0314k3.f1364I) {
                            final float f = componentCallbacks2C0314k3.f1365J;
                            final float f4 = componentCallbacks2C0314k3.f1366K;
                            final float f5 = componentCallbacks2C0314k3.f1357B;
                            final float f6 = componentCallbacks2C0314k3.f1358C;
                            final WindowManager windowManager2 = componentCallbacks2C0314k3.f1378k;
                            final FrameLayout frameLayout = componentCallbacks2C0314k3.f1379l;
                            if (windowManager2 != null && frameLayout != null) {
                                ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
                                WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                                if (layoutParams4 != null) {
                                    layoutParams4.flags |= 16;
                                    try {
                                        windowManager2.updateViewLayout(frameLayout, layoutParams4);
                                        break;
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            handler.postDelayed(new Runnable() { // from class: D2.h3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                                    if (tapAccessibilityService != null) {
                                        Path path = new Path();
                                        path.moveTo(f, f4);
                                        path.lineTo(f5, f6);
                                        tapAccessibilityService.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 200L)).build(), null, null);
                                    }
                                    componentCallbacks2C0314k3.f1369N.postDelayed(new RunnableC0309j3(windowManager2, frameLayout, 0), 220L);
                                }
                            }, 25L);
                            componentCallbacks2C0314k3.f1364I = false;
                            componentCallbacks2C0314k3.f1362G = 0L;
                            componentCallbacks2C0314k3.m688l();
                        } else if (componentCallbacks2C0314k3.f1363H || j5 >= 180) {
                            componentCallbacks2C0314k3.f1362G = 0L;
                        } else {
                            componentCallbacks2C0314k3.m688l();
                            final float f7 = componentCallbacks2C0314k3.f1357B;
                            final float f8 = componentCallbacks2C0314k3.f1358C;
                            final WindowManager windowManager3 = componentCallbacks2C0314k3.f1378k;
                            final FrameLayout frameLayout2 = componentCallbacks2C0314k3.f1379l;
                            if (windowManager3 != null && frameLayout2 != null) {
                                ViewGroup.LayoutParams layoutParams5 = frameLayout2.getLayoutParams();
                                WindowManager.LayoutParams layoutParams6 = layoutParams5 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams5 : null;
                                if (layoutParams6 != null) {
                                    layoutParams6.flags |= 16;
                                    try {
                                        windowManager3.updateViewLayout(frameLayout2, layoutParams6);
                                        break;
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                            handler.postDelayed(new Runnable() { // from class: D2.i3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                                    if (tapAccessibilityService != null) {
                                        Path path = new Path();
                                        path.moveTo(f7, f8);
                                        tapAccessibilityService.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 50L)).build(), null, null);
                                    }
                                    componentCallbacks2C0314k3.f1369N.postDelayed(new RunnableC0309j3(windowManager3, frameLayout2, 1), 80L);
                                }
                            }, 25L);
                            componentCallbacks2C0314k3.f1362G = jCurrentTimeMillis;
                        }
                    } else if (actionMasked == 2) {
                        float rawY = motionEvent.getRawY() - componentCallbacks2C0314k3.f1360E;
                        if (componentCallbacks2C0314k3.f1374S) {
                            long j6 = jCurrentTimeMillis - componentCallbacks2C0314k3.f1368M;
                            if (Math.abs(rawY) > 6.0f && j6 > 50) {
                                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                                if (tapAccessibilityService != null) {
                                    tapAccessibilityService.m4155F(componentCallbacks2C0314k3.f1357B, componentCallbacks2C0314k3.f1358C, rawY * 3.8f, AbstractC3457a.m6060q(j6, 60L, 220L));
                                }
                                componentCallbacks2C0314k3.m688l();
                                componentCallbacks2C0314k3.f1368M = jCurrentTimeMillis;
                            }
                            componentCallbacks2C0314k3.f1360E = motionEvent.getRawY();
                        } else {
                            float rawX = motionEvent.getRawX() - componentCallbacks2C0314k3.f1359D;
                            float f9 = componentCallbacks2C0314k3.f1386s;
                            float f10 = rawX * f9;
                            float f11 = rawY * f9;
                            float fHypot = (float) Math.hypot(f10, f11);
                            if (fHypot > 3.0f) {
                                componentCallbacks2C0314k3.f1363H = true;
                                componentCallbacks2C0314k3.f1362G = 0L;
                                RunnableC0294g3 runnableC0294g7 = componentCallbacks2C0314k3.f1367L;
                                if (runnableC0294g7 != null) {
                                    handler.removeCallbacks(runnableC0294g7);
                                }
                            }
                            float fM6058o = AbstractC3457a.m6058o(componentCallbacks2C0314k3.f1357B + f10, 0.0f, componentCallbacks2C0314k3.f1392y);
                            float fM6058o2 = AbstractC3457a.m6058o(componentCallbacks2C0314k3.f1358C + f11, 0.0f, componentCallbacks2C0314k3.f1393z);
                            if (componentCallbacks2C0314k3.f1387t) {
                                TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                                if (tapAccessibilityService2 != null) {
                                    float fM678a = componentCallbacks2C0314k3.m678a(48.0f);
                                    AccessibilityNodeInfo accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService2);
                                    if (accessibilityNodeInfoM2366L == null) {
                                        pointF = null;
                                    } else {
                                        C3295s c3295s = new C3295s();
                                        C3292p c3292p = new C3292p();
                                        c3292p.f11161i = fM678a;
                                        try {
                                            TapAccessibilityService.m4147s(fM6058o, fM6058o2, c3292p, c3295s, accessibilityNodeInfoM2366L);
                                            try {
                                                accessibilityNodeInfoM2366L.recycle();
                                                break;
                                            } catch (Throwable unused3) {
                                            }
                                            pointF = (PointF) c3295s.f11164i;
                                        } catch (Throwable th) {
                                            try {
                                                accessibilityNodeInfoM2366L.recycle();
                                                break;
                                            } catch (Throwable unused4) {
                                            }
                                            throw th;
                                        }
                                    }
                                } else {
                                    pointF = null;
                                }
                                if (pointF != null) {
                                    float fHypot2 = (float) Math.hypot(pointF.x - fM6058o, pointF.y - fM6058o2);
                                    if (fHypot < 10.0f && fHypot2 < componentCallbacks2C0314k3.m678a(48.0f)) {
                                        fM6058o = AbstractC1489d.m2672v(pointF.x, fM6058o, 0.15f, fM6058o);
                                        fM6058o2 = AbstractC1489d.m2672v(pointF.y, fM6058o2, 0.15f, fM6058o2);
                                    }
                                }
                            }
                            componentCallbacks2C0314k3.f1357B = fM6058o;
                            componentCallbacks2C0314k3.f1358C = fM6058o2;
                            componentCallbacks2C0314k3.f1359D = motionEvent.getRawX();
                            componentCallbacks2C0314k3.f1360E = motionEvent.getRawY();
                            componentCallbacks2C0314k3.m689m();
                        }
                    }
                } else {
                    float rawY2 = motionEvent.getRawY() - componentCallbacks2C0314k3.f1360E;
                    long j7 = jCurrentTimeMillis - componentCallbacks2C0314k3.f1368M;
                    if (Math.abs(rawY2) > 5.0f && j7 > 45) {
                        TapAccessibilityService tapAccessibilityService3 = TapAccessibilityService.f6868F;
                        if (tapAccessibilityService3 != null) {
                            tapAccessibilityService3.m4155F(componentCallbacks2C0314k3.f1357B, componentCallbacks2C0314k3.f1358C, rawY2 * 4.8f, AbstractC3457a.m6060q(j7, 50L, 180L));
                        }
                        componentCallbacks2C0314k3.m688l();
                        componentCallbacks2C0314k3.f1368M = jCurrentTimeMillis;
                    }
                    componentCallbacks2C0314k3.f1360E = motionEvent.getRawY();
                }
                return true;
            default:
                ((C0924e) obj).getClass();
                Log.d("DroidLab.PocketShield", "Touch blocked by Pocket Shield.");
                return true;
        }
    }
}
