package p133e3;

import java.util.List;
import p005B.AbstractC0025a;
import p013C2.C0128o;
import p110Z2.InterfaceC1525d;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: e3.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2060f implements InterfaceC1525d {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f7134i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0128o f7135j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f7136k;

    public /* synthetic */ C2060f(C0128o c0128o, String str, int i4) {
        this.f7134i = i4;
        this.f7135j = c0128o;
        this.f7136k = str;
    }

    @Override // p110Z2.InterfaceC1525d
    /* JADX INFO: renamed from: d */
    public final void mo157d(Object obj) {
        switch (this.f7134i) {
            case 0:
                InterfaceC3204c interfaceC3204c = (InterfaceC3204c) this.f7135j.f381j;
                if (!(obj instanceof List)) {
                    String str = this.f7136k;
                    AbstractC3284h.m5898e(str, "channelName");
                    interfaceC3204c.mo64h(new C2054N(AbstractC3457a.m6062s(new C2055a("channel-error", AbstractC0025a.m48j("Unable to establish connection on channel: '", str, "'."), ""))));
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        interfaceC3204c.mo64h(new C2054N(C2246m.f7694a));
                    } else {
                        Object obj2 = list.get(0);
                        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.String");
                        interfaceC3204c.mo64h(new C2054N(AbstractC3457a.m6062s(new C2055a((String) obj2, (String) obj3, (String) list.get(2)))));
                    }
                }
                break;
            case 1:
                InterfaceC3204c interfaceC3204c2 = (InterfaceC3204c) this.f7135j.f381j;
                if (!(obj instanceof List)) {
                    String str2 = this.f7136k;
                    AbstractC3284h.m5898e(str2, "channelName");
                    interfaceC3204c2.mo64h(new C2054N(AbstractC3457a.m6062s(new C2055a("channel-error", AbstractC0025a.m48j("Unable to establish connection on channel: '", str2, "'."), ""))));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        interfaceC3204c2.mo64h(new C2054N(C2246m.f7694a));
                    } else {
                        Object obj4 = list2.get(0);
                        AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type kotlin.String");
                        interfaceC3204c2.mo64h(new C2054N(AbstractC3457a.m6062s(new C2055a((String) obj4, (String) obj5, (String) list2.get(2)))));
                    }
                }
                break;
            default:
                InterfaceC3204c interfaceC3204c3 = (InterfaceC3204c) this.f7135j.f381j;
                if (!(obj instanceof List)) {
                    String str3 = this.f7136k;
                    AbstractC3284h.m5898e(str3, "channelName");
                    interfaceC3204c3.mo64h(new C2054N(AbstractC3457a.m6062s(new C2055a("channel-error", AbstractC0025a.m48j("Unable to establish connection on channel: '", str3, "'."), ""))));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        interfaceC3204c3.mo64h(new C2054N(C2246m.f7694a));
                    } else {
                        Object obj6 = list3.get(0);
                        AbstractC3284h.m5896c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type kotlin.String");
                        interfaceC3204c3.mo64h(new C2054N(AbstractC3457a.m6062s(new C2055a((String) obj6, (String) obj7, (String) list3.get(2)))));
                    }
                }
                break;
        }
    }
}
