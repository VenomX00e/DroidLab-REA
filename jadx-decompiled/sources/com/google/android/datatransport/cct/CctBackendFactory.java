package com.google.android.datatransport.cct;

import p081R1.C1315c;
import p093U1.AbstractC1413c;
import p093U1.C1412b;
import p093U1.InterfaceC1416f;

/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public InterfaceC1416f create(AbstractC1413c abstractC1413c) {
        C1412b c1412b = (C1412b) abstractC1413c;
        return new C1315c(c1412b.f5013a, c1412b.f5014b, c1412b.f5015c);
    }
}
