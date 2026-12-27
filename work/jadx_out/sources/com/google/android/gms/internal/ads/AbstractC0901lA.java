package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.lA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0901lA {
    protected int zzq;

    public static void c(AbstractCollection abstractCollection, List list) {
        Charset charset = RA.f9955a;
        abstractCollection.getClass();
        if (abstractCollection instanceof InterfaceC0728hB) {
            list.addAll(abstractCollection);
            return;
        }
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(abstractCollection.size() + list.size());
        }
        int size = list.size();
        for (Object obj : abstractCollection) {
            if (obj == null) {
                String n2 = AbstractC1854a.n(list.size() - size, "Element at index ", " is null.");
                int size2 = list.size();
                while (true) {
                    size2--;
                    if (size2 < size) {
                        break;
                    } else {
                        list.remove(size2);
                    }
                }
                throw new NullPointerException(n2);
            }
            list.add(obj);
        }
    }

    public abstract int a(InterfaceC1122qB interfaceC1122qB);

    public final C1208sA b() {
        try {
            int a6 = ((JA) this).a(null);
            C1208sA c1208sA = AbstractC1296uA.f14710l;
            byte[] bArr = new byte[a6];
            Logger logger = AA.f7166m;
            C1472yA c1472yA = new C1472yA(a6, bArr);
            ((JA) this).t(c1472yA);
            if (a6 - c1472yA.f15516q == 0) {
                return new C1208sA(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(e("ByteString"), e);
        }
    }

    public final byte[] d() {
        try {
            int a6 = ((JA) this).a(null);
            byte[] bArr = new byte[a6];
            Logger logger = AA.f7166m;
            C1472yA c1472yA = new C1472yA(a6, bArr);
            ((JA) this).t(c1472yA);
            if (a6 - c1472yA.f15516q == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(e("byte array"), e);
        }
    }

    public final String e(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }
}
