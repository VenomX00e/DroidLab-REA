package p157k;

import p106Y2.C1496k;

/* JADX INFO: renamed from: k.d */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2366d implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2367e f8156i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ MenuItemC2372j f8157j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ MenuC2371i f8158k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1496k f8159l;

    public RunnableC2366d(C1496k c1496k, C2367e c2367e, MenuItemC2372j menuItemC2372j, MenuC2371i menuC2371i) {
        this.f8159l = c1496k;
        this.f8156i = c2367e;
        this.f8157j = menuItemC2372j;
        this.f8158k = menuC2371i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewOnKeyListenerC2368f viewOnKeyListenerC2368f = (ViewOnKeyListenerC2368f) this.f8159l.f5212j;
        C2367e c2367e = this.f8156i;
        if (c2367e != null) {
            viewOnKeyListenerC2368f.f8170H = true;
            c2367e.f8161b.m4668c(false);
            viewOnKeyListenerC2368f.f8170H = false;
        }
        MenuItemC2372j menuItemC2372j = this.f8157j;
        if (menuItemC2372j.isEnabled() && menuItemC2372j.hasSubMenu()) {
            this.f8158k.m4681p(menuItemC2372j, null, 4);
        }
    }
}
