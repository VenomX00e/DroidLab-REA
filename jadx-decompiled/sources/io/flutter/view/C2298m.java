package io.flutter.view;

import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityRecord;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: io.flutter.view.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2298m {

    /* JADX INFO: renamed from: a */
    public final Method f7970a;

    /* JADX INFO: renamed from: b */
    public final Method f7971b;

    /* JADX INFO: renamed from: c */
    public final Method f7972c;

    /* JADX INFO: renamed from: d */
    public final Method f7973d;

    /* JADX INFO: renamed from: e */
    public final Field f7974e;

    /* JADX INFO: renamed from: f */
    public final Method f7975f;

    /* JADX WARN: Multi-variable type inference failed */
    public C2298m() throws NoSuchMethodException {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Field field;
        Method method5;
        Method method6 = null;
        try {
            method = AccessibilityNodeInfo.class.getMethod("getSourceNodeId", null);
        } catch (NoSuchMethodException unused) {
            Log.w("AccessibilityBridge", "can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection");
            method = null;
        }
        try {
            method2 = AccessibilityRecord.class.getMethod("getSourceNodeId", null);
        } catch (NoSuchMethodException unused2) {
            Log.w("AccessibilityBridge", "can't invoke AccessibiiltyRecord#getSourceNodeId with reflection");
            method2 = null;
        }
        int i4 = Build.VERSION.SDK_INT;
        Class cls = Integer.TYPE;
        if (i4 > 26) {
            try {
                Field declaredField = AccessibilityNodeInfo.class.getDeclaredField("mChildNodeIds");
                declaredField.setAccessible(true);
                method5 = Class.forName("android.util.LongArray").getMethod("get", cls);
                field = declaredField;
                method4 = null;
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException | NullPointerException unused3) {
                Log.w("AccessibilityBridge", "can't access childNodeIdsField with reflection");
                method4 = null;
                field = null;
                method5 = field;
            }
            this.f7970a = method;
            this.f7971b = method6;
            this.f7972c = method2;
            this.f7973d = method4;
            this.f7974e = field;
            this.f7975f = method5;
        }
        try {
            method3 = AccessibilityNodeInfo.class.getMethod("getParentNodeId", null);
        } catch (NoSuchMethodException unused4) {
            Log.w("AccessibilityBridge", "can't invoke getParentNodeId with reflection");
            method3 = null;
        }
        try {
            method4 = AccessibilityNodeInfo.class.getMethod("getChildId", cls);
            field = null;
        } catch (NoSuchMethodException unused5) {
            Log.w("AccessibilityBridge", "can't invoke getChildId with reflection");
            method4 = null;
            field = null;
        }
        method6 = method3;
        method5 = field;
        this.f7970a = method;
        this.f7971b = method6;
        this.f7972c = method2;
        this.f7973d = method4;
        this.f7974e = field;
        this.f7975f = method5;
    }

    /* JADX INFO: renamed from: a */
    public static Long m4475a(C2298m c2298m, AccessibilityRecord accessibilityRecord) {
        Method method = c2298m.f7972c;
        if (method != null) {
            try {
                return (Long) method.invoke(accessibilityRecord, null);
            } catch (IllegalAccessException e2) {
                Log.w("AccessibilityBridge", "Failed to access the getRecordSourceNodeId method.", e2);
            } catch (InvocationTargetException e4) {
                Log.w("AccessibilityBridge", "The getRecordSourceNodeId method threw an exception when invoked.", e4);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4476b(long j4, int i4) {
        return (j4 & (1 << i4)) != 0;
    }
}
