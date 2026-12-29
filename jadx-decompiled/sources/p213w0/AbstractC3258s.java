package p213w0;

import p014C3.InterfaceC0144e;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3296t;
import p216w3.C3286j;

/* JADX INFO: renamed from: w0.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3258s {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ InterfaceC0144e[] f11091a;

    static {
        C3286j c3286j = new C3286j("stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;");
        AbstractC3296t.f11165a.getClass();
        f11091a = new InterfaceC0144e[]{c3286j, new C3286j("progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;"), new C3286j("paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"), new C3286j("liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3286j("focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3286j("isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3286j("isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3286j("contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;"), new C3286j("contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3286j("traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F"), new C3286j("horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"), new C3286j("verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"), new C3286j("role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3286j("testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"), new C3286j("textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"), new C3286j("isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3286j("editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"), new C3286j("textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J"), new C3286j("imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3286j("selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3286j("collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;"), new C3286j("collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;"), new C3286j("toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;"), new C3286j("isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3286j("maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3286j("customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;")};
        C3259t c3259t = C3255p.f11062a;
        C3259t c3259t2 = AbstractC3247h.f11005a;
    }

    /* JADX INFO: renamed from: a */
    public static final C3259t m5853a(String str) {
        C3259t c3259t = new C3259t(str);
        c3259t.f11094c = true;
        return c3259t;
    }

    /* JADX INFO: renamed from: b */
    public static final C3259t m5854b(String str, InterfaceC3206e interfaceC3206e) {
        return new C3259t(str, true, interfaceC3206e);
    }

    /* JADX INFO: renamed from: c */
    public static final void m5855c(C3248i c3248i) {
        C3259t c3259t = C3255p.f11079r;
        InterfaceC0144e interfaceC0144e = f11091a[12];
        c3259t.m5856a(c3248i, new C3245f());
    }
}
