package p173n1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.InterfaceC1765e;
import androidx.lifecycle.InterfaceC1783w;
import p018D2.RunnableC0193J;

/* JADX INFO: renamed from: n1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2565j implements InterfaceC1765e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractC1776p f8817i;

    public C2565j(EmojiCompatInitializer emojiCompatInitializer, AbstractC1776p abstractC1776p) {
        this.f8817i = abstractC1776p;
    }

    @Override // androidx.lifecycle.InterfaceC1765e
    /* JADX INFO: renamed from: a */
    public final void mo3594a(InterfaceC1783w interfaceC1783w) {
        (Build.VERSION.SDK_INT >= 28 ? AbstractC2557b.m4962a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0193J(3), 500L);
        this.f8817i.mo3598b(this);
    }
}
