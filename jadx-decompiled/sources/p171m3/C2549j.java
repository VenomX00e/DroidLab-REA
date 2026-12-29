package p171m3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p152i3.C2241h;
import p175n3.EnumC2577a;
import p179o3.InterfaceC2667d;

/* JADX INFO: renamed from: m3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2549j implements InterfaceC2542c, InterfaceC2667d {

    /* JADX INFO: renamed from: j */
    public static final AtomicReferenceFieldUpdater f8782j = AtomicReferenceFieldUpdater.newUpdater(C2549j.class, Object.class, "result");

    /* JADX INFO: renamed from: i */
    public final InterfaceC2542c f8783i;
    private volatile Object result;

    public C2549j(InterfaceC2542c interfaceC2542c, EnumC2577a enumC2577a) {
        this.f8783i = interfaceC2542c;
        this.result = enumC2577a;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4957a() throws Throwable {
        Object obj = this.result;
        EnumC2577a enumC2577a = EnumC2577a.f8848j;
        if (obj == enumC2577a) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8782j;
            EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC2577a, enumC2577a2)) {
                if (atomicReferenceFieldUpdater.get(this) != enumC2577a) {
                    obj = this.result;
                }
            }
            return EnumC2577a.f8847i;
        }
        if (obj == EnumC2577a.f8849k) {
            return EnumC2577a.f8847i;
        }
        if (obj instanceof C2241h) {
            throw ((C2241h) obj).f7685i;
        }
        return obj;
    }

    @Override // p179o3.InterfaceC2667d
    /* JADX INFO: renamed from: d */
    public final InterfaceC2667d mo1174d() {
        InterfaceC2542c interfaceC2542c = this.f8783i;
        if (interfaceC2542c instanceof InterfaceC2667d) {
            return (InterfaceC2667d) interfaceC2542c;
        }
        return null;
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return this.f8783i.getContext();
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC2577a enumC2577a = EnumC2577a.f8848j;
            if (obj2 == enumC2577a) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8782j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC2577a, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != enumC2577a) {
                    }
                }
                return;
            }
            EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
            if (obj2 != enumC2577a2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f8782j;
            EnumC2577a enumC2577a3 = EnumC2577a.f8849k;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, enumC2577a2, enumC2577a3)) {
                    this.f8783i.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == enumC2577a2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f8783i;
    }
}
