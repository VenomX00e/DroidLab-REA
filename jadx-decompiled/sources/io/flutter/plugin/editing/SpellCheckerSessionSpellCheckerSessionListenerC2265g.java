package io.flutter.plugin.editing;

import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import android.view.textservice.TextServicesManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import p106Y2.C1496k;
import p106Y2.C1497l;
import p115a3.C1644a;

/* JADX INFO: renamed from: io.flutter.plugin.editing.g */
/* JADX INFO: loaded from: classes.dex */
public final class SpellCheckerSessionSpellCheckerSessionListenerC2265g implements SpellCheckerSession.SpellCheckerSessionListener {

    /* JADX INFO: renamed from: a */
    public final C1496k f7770a;

    /* JADX INFO: renamed from: b */
    public final TextServicesManager f7771b;

    /* JADX INFO: renamed from: c */
    public SpellCheckerSession f7772c;

    /* JADX INFO: renamed from: d */
    public C1497l f7773d;

    public SpellCheckerSessionSpellCheckerSessionListenerC2265g(TextServicesManager textServicesManager, C1496k c1496k) {
        this.f7771b = textServicesManager;
        this.f7770a = c1496k;
        c1496k.f5212j = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m4423a(String str, String str2, C1497l c1497l) {
        if (this.f7773d != null) {
            c1497l.m2707a("error", "Previous spell check request still pending.", null);
            return;
        }
        this.f7773d = c1497l;
        Locale localeM3211a = C1644a.m3211a(str);
        if (this.f7772c == null) {
            this.f7772c = this.f7771b.newSpellCheckerSession(null, localeM3211a, this, true);
        }
        this.f7772c.getSentenceSuggestions(new TextInfo[]{new TextInfo(str2)}, 5);
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSentenceSuggestions(SentenceSuggestionsInfo[] sentenceSuggestionsInfoArr) {
        if (sentenceSuggestionsInfoArr.length == 0) {
            this.f7773d.m2709d(new ArrayList());
            this.f7773d = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        SentenceSuggestionsInfo sentenceSuggestionsInfo = sentenceSuggestionsInfoArr[0];
        if (sentenceSuggestionsInfo == null) {
            this.f7773d.m2709d(new ArrayList());
            this.f7773d = null;
            return;
        }
        for (int i4 = 0; i4 < sentenceSuggestionsInfo.getSuggestionsCount(); i4++) {
            SuggestionsInfo suggestionsInfoAt = sentenceSuggestionsInfo.getSuggestionsInfoAt(i4);
            int suggestionsCount = suggestionsInfoAt.getSuggestionsCount();
            if (suggestionsCount > 0) {
                HashMap map = new HashMap();
                int offsetAt = sentenceSuggestionsInfo.getOffsetAt(i4);
                int lengthAt = sentenceSuggestionsInfo.getLengthAt(i4) + offsetAt;
                map.put("startIndex", Integer.valueOf(offsetAt));
                map.put("endIndex", Integer.valueOf(lengthAt));
                ArrayList arrayList2 = new ArrayList();
                boolean z4 = false;
                for (int i5 = 0; i5 < suggestionsCount; i5++) {
                    String suggestionAt = suggestionsInfoAt.getSuggestionAt(i5);
                    if (!suggestionAt.isEmpty()) {
                        arrayList2.add(suggestionAt);
                        z4 = true;
                    }
                }
                if (z4) {
                    map.put("suggestions", arrayList2);
                    arrayList.add(map);
                }
            }
        }
        this.f7773d.m2709d(arrayList);
        this.f7773d = null;
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSuggestions(SuggestionsInfo[] suggestionsInfoArr) {
    }
}
