package io.flutter.view;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.accessibility.AccessibilityRecord;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class AccessibilityViewEmbedder {
    private static final String TAG = "AccessibilityBridge";
    private int nextFlutterId;
    private final View rootAccessibilityView;
    private final C2298m reflectionAccessors = new C2298m();
    private final SparseArray<C2299n> flutterIdToOrigin = new SparseArray<>();
    private final Map<C2299n, Integer> originToFlutterId = new HashMap();
    private final Map<View, Rect> embeddedViewToDisplayBounds = new HashMap();

    public AccessibilityViewEmbedder(View view, int i4) {
        this.rootAccessibilityView = view;
        this.nextFlutterId = i4;
    }

    private void addChildrenToFlutterNode(AccessibilityNodeInfo accessibilityNodeInfo, View view, AccessibilityNodeInfo accessibilityNodeInfo2) {
        Long l4;
        int iIntValue;
        for (int i4 = 0; i4 < accessibilityNodeInfo.getChildCount(); i4++) {
            C2298m c2298m = this.reflectionAccessors;
            Method method = c2298m.f7975f;
            Field field = c2298m.f7974e;
            Method method2 = c2298m.f7973d;
            if (method2 == null && (field == null || method == null)) {
                l4 = null;
            } else if (method2 != null) {
                try {
                    l4 = (Long) method2.invoke(accessibilityNodeInfo, Integer.valueOf(i4));
                } catch (IllegalAccessException e2) {
                    Log.w(TAG, "Failed to access getChildId method.", e2);
                    l4 = null;
                } catch (InvocationTargetException e4) {
                    Log.w(TAG, "The getChildId method threw an exception when invoked.", e4);
                    l4 = null;
                }
            } else {
                try {
                    l4 = (Long) method.invoke(field.get(accessibilityNodeInfo), Integer.valueOf(i4));
                    l4.getClass();
                } catch (ArrayIndexOutOfBoundsException e5) {
                    e = e5;
                    Log.w(TAG, "The longArrayGetIndex method threw an exception when invoked.", e);
                    l4 = null;
                } catch (IllegalAccessException e6) {
                    Log.w(TAG, "Failed to access longArrayGetIndex method or the childNodeId field.", e6);
                    l4 = null;
                } catch (InvocationTargetException e7) {
                    e = e7;
                    Log.w(TAG, "The longArrayGetIndex method threw an exception when invoked.", e);
                    l4 = null;
                }
            }
            if (l4 != null) {
                int iLongValue = (int) (l4.longValue() >> 32);
                C2299n c2299n = new C2299n(view, iLongValue);
                if (this.originToFlutterId.containsKey(c2299n)) {
                    iIntValue = this.originToFlutterId.get(c2299n).intValue();
                } else {
                    int i5 = this.nextFlutterId;
                    this.nextFlutterId = i5 + 1;
                    cacheVirtualIdMappings(view, iLongValue, i5);
                    iIntValue = i5;
                }
                accessibilityNodeInfo2.addChild(this.rootAccessibilityView, iIntValue);
            }
        }
    }

    private void cacheVirtualIdMappings(View view, int i4, int i5) {
        C2299n c2299n = new C2299n(view, i4);
        this.originToFlutterId.put(c2299n, Integer.valueOf(i5));
        this.flutterIdToOrigin.put(i5, c2299n);
    }

    private AccessibilityNodeInfo convertToFlutterNode(AccessibilityNodeInfo accessibilityNodeInfo, int i4, View view) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.rootAccessibilityView, i4);
        accessibilityNodeInfoObtain.setPackageName(this.rootAccessibilityView.getContext().getPackageName());
        accessibilityNodeInfoObtain.setSource(this.rootAccessibilityView, i4);
        accessibilityNodeInfoObtain.setClassName(accessibilityNodeInfo.getClassName());
        Rect rect = this.embeddedViewToDisplayBounds.get(view);
        copyAccessibilityFields(accessibilityNodeInfo, accessibilityNodeInfoObtain);
        setFlutterNodesTranslateBounds(accessibilityNodeInfo, rect, accessibilityNodeInfoObtain);
        addChildrenToFlutterNode(accessibilityNodeInfo, view, accessibilityNodeInfoObtain);
        setFlutterNodeParent(accessibilityNodeInfo, view, accessibilityNodeInfoObtain);
        return accessibilityNodeInfoObtain;
    }

    private void copyAccessibilityFields(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2) {
        accessibilityNodeInfo2.setAccessibilityFocused(accessibilityNodeInfo.isAccessibilityFocused());
        accessibilityNodeInfo2.setCheckable(accessibilityNodeInfo.isCheckable());
        accessibilityNodeInfo2.setChecked(accessibilityNodeInfo.isChecked());
        accessibilityNodeInfo2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityNodeInfo2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityNodeInfo2.setClickable(accessibilityNodeInfo.isClickable());
        accessibilityNodeInfo2.setFocusable(accessibilityNodeInfo.isFocusable());
        accessibilityNodeInfo2.setFocused(accessibilityNodeInfo.isFocused());
        accessibilityNodeInfo2.setLongClickable(accessibilityNodeInfo.isLongClickable());
        accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo.getMovementGranularities());
        accessibilityNodeInfo2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityNodeInfo2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityNodeInfo2.setSelected(accessibilityNodeInfo.isSelected());
        accessibilityNodeInfo2.setText(accessibilityNodeInfo.getText());
        accessibilityNodeInfo2.setVisibleToUser(accessibilityNodeInfo.isVisibleToUser());
        accessibilityNodeInfo2.setEditable(accessibilityNodeInfo.isEditable());
        accessibilityNodeInfo2.setCanOpenPopup(accessibilityNodeInfo.canOpenPopup());
        accessibilityNodeInfo2.setCollectionInfo(accessibilityNodeInfo.getCollectionInfo());
        accessibilityNodeInfo2.setCollectionItemInfo(accessibilityNodeInfo.getCollectionItemInfo());
        accessibilityNodeInfo2.setContentInvalid(accessibilityNodeInfo.isContentInvalid());
        accessibilityNodeInfo2.setDismissable(accessibilityNodeInfo.isDismissable());
        accessibilityNodeInfo2.setInputType(accessibilityNodeInfo.getInputType());
        accessibilityNodeInfo2.setLiveRegion(accessibilityNodeInfo.getLiveRegion());
        accessibilityNodeInfo2.setMultiLine(accessibilityNodeInfo.isMultiLine());
        accessibilityNodeInfo2.setRangeInfo(accessibilityNodeInfo.getRangeInfo());
        accessibilityNodeInfo2.setError(accessibilityNodeInfo.getError());
        accessibilityNodeInfo2.setMaxTextLength(accessibilityNodeInfo.getMaxTextLength());
        accessibilityNodeInfo2.setContextClickable(accessibilityNodeInfo.isContextClickable());
        accessibilityNodeInfo2.setDrawingOrder(accessibilityNodeInfo.getDrawingOrder());
        accessibilityNodeInfo2.setImportantForAccessibility(accessibilityNodeInfo.isImportantForAccessibility());
        accessibilityNodeInfo2.setAvailableExtraData(accessibilityNodeInfo.getAvailableExtraData());
        accessibilityNodeInfo2.setHintText(accessibilityNodeInfo.getHintText());
        accessibilityNodeInfo2.setShowingHintText(accessibilityNodeInfo.isShowingHintText());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    private void setFlutterNodeParent(AccessibilityNodeInfo accessibilityNodeInfo, View view, AccessibilityNodeInfo accessibilityNodeInfo2) {
        Long l4;
        Parcel parcelObtain;
        long j4;
        Method method = this.reflectionAccessors.f7971b;
        if (method != null) {
            try {
                l4 = (Long) method.invoke(accessibilityNodeInfo, null);
                l4.getClass();
            } catch (IllegalAccessException e2) {
                Log.w(TAG, "Failed to access getParentNodeId method.", e2);
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                parcelObtain = Parcel.obtain();
                parcelObtain.setDataPosition(0);
                accessibilityNodeInfoObtain.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                j4 = parcelObtain.readLong();
                if (C2298m.m4476b(j4, 0)) {
                    parcelObtain.readInt();
                }
                if (C2298m.m4476b(j4, 1)) {
                    parcelObtain.readLong();
                }
                if (C2298m.m4476b(j4, 2)) {
                    parcelObtain.readInt();
                }
                Long lValueOf = C2298m.m4476b(j4, 3) ? Long.valueOf(parcelObtain.readLong()) : null;
                parcelObtain.recycle();
                l4 = lValueOf;
            } catch (InvocationTargetException e4) {
                Log.w(TAG, "The getParentNodeId method threw an exception when invoked.", e4);
                AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                parcelObtain = Parcel.obtain();
                parcelObtain.setDataPosition(0);
                accessibilityNodeInfoObtain2.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                j4 = parcelObtain.readLong();
                if (C2298m.m4476b(j4, 0)) {
                    parcelObtain.readInt();
                }
                if (C2298m.m4476b(j4, 1)) {
                    parcelObtain.readLong();
                }
                if (C2298m.m4476b(j4, 2)) {
                    parcelObtain.readInt();
                }
                if (C2298m.m4476b(j4, 3)) {
                }
                parcelObtain.recycle();
                l4 = lValueOf;
            }
        } else {
            AccessibilityNodeInfo accessibilityNodeInfoObtain3 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            parcelObtain = Parcel.obtain();
            parcelObtain.setDataPosition(0);
            accessibilityNodeInfoObtain3.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            j4 = parcelObtain.readLong();
            if (C2298m.m4476b(j4, 0)) {
                parcelObtain.readInt();
            }
            if (C2298m.m4476b(j4, 1)) {
                parcelObtain.readLong();
            }
            if (C2298m.m4476b(j4, 2)) {
                parcelObtain.readInt();
            }
            if (C2298m.m4476b(j4, 3)) {
            }
            parcelObtain.recycle();
            l4 = lValueOf;
        }
        if (l4 == null) {
            return;
        }
        Integer num = this.originToFlutterId.get(new C2299n(view, (int) (l4.longValue() >> 32)));
        if (num != null) {
            accessibilityNodeInfo2.setParent(this.rootAccessibilityView, num.intValue());
        }
    }

    private void setFlutterNodesTranslateBounds(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect, AccessibilityNodeInfo accessibilityNodeInfo2) {
        Rect rect2 = new Rect();
        accessibilityNodeInfo.getBoundsInParent(rect2);
        accessibilityNodeInfo2.setBoundsInParent(rect2);
        Rect rect3 = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect3);
        rect3.offset(rect.left, rect.top);
        accessibilityNodeInfo2.setBoundsInScreen(rect3);
    }

    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo;
        C2299n c2299n = this.flutterIdToOrigin.get(i4);
        if (c2299n == null) {
            return null;
        }
        View view = c2299n.f7976a;
        if (!this.embeddedViewToDisplayBounds.containsKey(view) || view.getAccessibilityNodeProvider() == null || (accessibilityNodeInfoCreateAccessibilityNodeInfo = view.getAccessibilityNodeProvider().createAccessibilityNodeInfo(c2299n.f7977b)) == null) {
            return null;
        }
        return convertToFlutterNode(accessibilityNodeInfoCreateAccessibilityNodeInfo, i4, view);
    }

    public Integer getRecordFlutterId(View view, AccessibilityRecord accessibilityRecord) {
        Long lM4475a = C2298m.m4475a(this.reflectionAccessors, accessibilityRecord);
        if (lM4475a == null) {
            return null;
        }
        return this.originToFlutterId.get(new C2299n(view, (int) (lM4475a.longValue() >> 32)));
    }

    public AccessibilityNodeInfo getRootNode(View view, int i4, Rect rect) {
        Long l4;
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = view.createAccessibilityNodeInfo();
        Method method = this.reflectionAccessors.f7970a;
        if (method == null) {
            l4 = null;
        } else {
            try {
                l4 = (Long) method.invoke(accessibilityNodeInfoCreateAccessibilityNodeInfo, null);
            } catch (IllegalAccessException e2) {
                Log.w(TAG, "Failed to access getSourceNodeId method.", e2);
                l4 = null;
            } catch (InvocationTargetException e4) {
                Log.w(TAG, "The getSourceNodeId method threw an exception when invoked.", e4);
                l4 = null;
            }
        }
        if (l4 == null) {
            return null;
        }
        this.embeddedViewToDisplayBounds.put(view, rect);
        cacheVirtualIdMappings(view, (int) (l4.longValue() >> 32), i4);
        return convertToFlutterNode(accessibilityNodeInfoCreateAccessibilityNodeInfo, i4, view);
    }

    public boolean onAccessibilityHoverEvent(int i4, MotionEvent motionEvent) {
        C2299n c2299n = this.flutterIdToOrigin.get(i4);
        if (c2299n == null) {
            return false;
        }
        View view = c2299n.f7976a;
        Rect rect = this.embeddedViewToDisplayBounds.get(view);
        int pointerCount = motionEvent.getPointerCount();
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i5 = 0; i5 < motionEvent.getPointerCount(); i5++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerPropertiesArr[i5] = pointerProperties;
            motionEvent.getPointerProperties(i5, pointerProperties);
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            motionEvent.getPointerCoords(i5, pointerCoords);
            MotionEvent.PointerCoords pointerCoords2 = new MotionEvent.PointerCoords(pointerCoords);
            pointerCoordsArr[i5] = pointerCoords2;
            pointerCoords2.x -= rect.left;
            pointerCoords2.y -= rect.top;
        }
        return view.dispatchGenericMotionEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getPointerCount(), pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags()));
    }

    public boolean performAction(int i4, int i5, Bundle bundle) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        C2299n c2299n = this.flutterIdToOrigin.get(i4);
        if (c2299n == null || (accessibilityNodeProvider = c2299n.f7976a.getAccessibilityNodeProvider()) == null) {
            return false;
        }
        return accessibilityNodeProvider.performAction(c2299n.f7977b, i5, bundle);
    }

    public View platformViewOfNode(int i4) {
        C2299n c2299n = this.flutterIdToOrigin.get(i4);
        if (c2299n == null) {
            return null;
        }
        return c2299n.f7976a;
    }

    public boolean requestSendAccessibilityEvent(View view, View view2, AccessibilityEvent accessibilityEvent) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(accessibilityEvent);
        Long lM4475a = C2298m.m4475a(this.reflectionAccessors, accessibilityEvent);
        if (lM4475a != null) {
            int iLongValue = (int) (lM4475a.longValue() >> 32);
            Integer num = this.originToFlutterId.get(new C2299n(view, iLongValue));
            if (num == null) {
                int i4 = this.nextFlutterId;
                this.nextFlutterId = i4 + 1;
                Integer numValueOf = Integer.valueOf(i4);
                cacheVirtualIdMappings(view, iLongValue, i4);
                num = numValueOf;
            }
            accessibilityEventObtain.setSource(this.rootAccessibilityView, num.intValue());
            accessibilityEventObtain.setClassName(accessibilityEvent.getClassName());
            accessibilityEventObtain.setPackageName(accessibilityEvent.getPackageName());
            for (int i5 = 0; i5 < accessibilityEventObtain.getRecordCount(); i5++) {
                AccessibilityRecord record = accessibilityEventObtain.getRecord(i5);
                Long lM4475a2 = C2298m.m4475a(this.reflectionAccessors, record);
                if (lM4475a2 != null) {
                    C2299n c2299n = new C2299n(view, (int) (lM4475a2.longValue() >> 32));
                    if (this.originToFlutterId.containsKey(c2299n)) {
                        record.setSource(this.rootAccessibilityView, this.originToFlutterId.get(c2299n).intValue());
                    }
                }
            }
            return this.rootAccessibilityView.getParent().requestSendAccessibilityEvent(view2, accessibilityEventObtain);
        }
        return false;
    }
}
