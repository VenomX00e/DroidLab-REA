package p113a1;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: renamed from: a1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1613g {

    /* JADX INFO: renamed from: a */
    public ViewParent f5465a;

    /* JADX INFO: renamed from: b */
    public ViewParent f5466b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f5467c;

    /* JADX INFO: renamed from: d */
    public boolean f5468d;

    /* JADX INFO: renamed from: e */
    public int[] f5469e;

    public C1613g(ViewGroup viewGroup) {
        this.f5467c = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3114a(float f, float f4, boolean z4) {
        ViewParent viewParentM3118e;
        if (this.f5468d && (viewParentM3118e = m3118e(0)) != null) {
            try {
                return AbstractC1588F.m3003a(viewParentM3118e, this.f5467c, f, f4, z4);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM3118e + " does not implement interface method onNestedFling", e2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3115b(float f, float f4) {
        ViewParent viewParentM3118e;
        if (this.f5468d && (viewParentM3118e = m3118e(0)) != null) {
            try {
                return AbstractC1588F.m3004b(viewParentM3118e, this.f5467c, f, f4);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM3118e + " does not implement interface method onNestedPreFling", e2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3116c(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        ViewParent viewParentM3118e;
        int i7;
        int i8;
        if (!this.f5468d || (viewParentM3118e = m3118e(i6)) == null) {
            return false;
        }
        if (i4 == 0 && i5 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f5467c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i7 = iArr2[0];
            i8 = iArr2[1];
        } else {
            i7 = 0;
            i8 = 0;
        }
        if (iArr == null) {
            if (this.f5469e == null) {
                this.f5469e = new int[2];
            }
            iArr = this.f5469e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (viewParentM3118e instanceof InterfaceC1614h) {
            ((InterfaceC1614h) viewParentM3118e).mo3125d(i4, i5, iArr, i6);
        } else if (i6 == 0) {
            try {
                AbstractC1588F.m3005c(viewParentM3118e, viewGroup, i4, i5, iArr);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM3118e + " does not implement interface method onNestedPreScroll", e2);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i7;
            iArr2[1] = iArr2[1] - i8;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3117d(int i4, int i5, int i6, int i7, int[] iArr, int i8, int[] iArr2) {
        ViewParent viewParentM3118e;
        int i9;
        int i10;
        int[] iArr3;
        if (this.f5468d && (viewParentM3118e = m3118e(i8)) != null) {
            if (i4 != 0 || i5 != 0 || i6 != 0 || i7 != 0) {
                ViewGroup viewGroup = this.f5467c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i9 = iArr[0];
                    i10 = iArr[1];
                } else {
                    i9 = 0;
                    i10 = 0;
                }
                if (iArr2 == null) {
                    if (this.f5469e == null) {
                        this.f5469e = new int[2];
                    }
                    int[] iArr4 = this.f5469e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentM3118e instanceof InterfaceC1615i) {
                    ((InterfaceC1615i) viewParentM3118e).mo3127e(viewGroup, i4, i5, i6, i7, i8, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i6;
                    iArr3[1] = iArr3[1] + i7;
                    if (viewParentM3118e instanceof InterfaceC1614h) {
                        ((InterfaceC1614h) viewParentM3118e).mo3123b(viewGroup, i4, i5, i6, i7, i8);
                    } else if (i8 == 0) {
                        try {
                            AbstractC1588F.m3006d(viewParentM3118e, viewGroup, i4, i5, i6, i7);
                        } catch (AbstractMethodError e2) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentM3118e + " does not implement interface method onNestedScroll", e2);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i9;
                    iArr[1] = iArr[1] - i10;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final ViewParent m3118e(int i4) {
        if (i4 == 0) {
            return this.f5465a;
        }
        if (i4 != 1) {
            return null;
        }
        return this.f5466b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3119f(int i4) {
        return m3118e(i4) != null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3120g(int i4, int i5) {
        boolean zM3008f;
        if (!m3119f(i5)) {
            if (this.f5468d) {
                ViewGroup viewGroup = this.f5467c;
                View view = viewGroup;
                for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z4 = parent instanceof InterfaceC1614h;
                    if (z4) {
                        zM3008f = ((InterfaceC1614h) parent).mo3126f(view, viewGroup, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            zM3008f = AbstractC1588F.m3008f(parent, view, viewGroup, i4);
                        } catch (AbstractMethodError e2) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e2);
                            zM3008f = false;
                        }
                    } else {
                        zM3008f = false;
                    }
                    if (zM3008f) {
                        if (i5 == 0) {
                            this.f5465a = parent;
                        } else if (i5 == 1) {
                            this.f5466b = parent;
                        }
                        if (z4) {
                            ((InterfaceC1614h) parent).mo3122a(view, viewGroup, i4, i5);
                        } else if (i5 == 0) {
                            try {
                                AbstractC1588F.m3007e(parent, view, viewGroup, i4);
                            } catch (AbstractMethodError e4) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e4);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m3121h(int i4) {
        ViewParent viewParentM3118e = m3118e(i4);
        if (viewParentM3118e != null) {
            boolean z4 = viewParentM3118e instanceof InterfaceC1614h;
            ViewGroup viewGroup = this.f5467c;
            if (z4) {
                ((InterfaceC1614h) viewParentM3118e).mo3124c(viewGroup, i4);
            } else if (i4 == 0) {
                try {
                    AbstractC1588F.m3009g(viewParentM3118e, viewGroup);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentM3118e + " does not implement interface method onStopNestedScroll", e2);
                }
            }
            if (i4 == 0) {
                this.f5465a = null;
            } else {
                if (i4 != 1) {
                    return;
                }
                this.f5466b = null;
            }
        }
    }
}
