package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Aw implements InterfaceC0756hw {

    /* renamed from: a, reason: collision with root package name */
    public final Bt f7251a;

    public Aw(Bt bt) {
        this.f7251a = bt;
        if (!((Lx) bt.f7416d).f9266a.isEmpty()) {
            Px px = (Px) Qx.f9921b.f9923a.get();
            px = px == null ? Qx.f9922c : px;
            Ct.m(bt);
            px.getClass();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0756hw
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        HashMap hashMap = (HashMap) this.f7251a.f7414b;
        if (length > 5) {
            List list = (List) hashMap.get(C0857kA.a(Arrays.copyOf(bArr, 5)));
            if (list == null) {
                list = Collections.EMPTY_LIST;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    return ((InterfaceC0756hw) ((C0670fy) it.next()).f12203a).a(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
        }
        List list2 = (List) hashMap.get(C0857kA.a(GA.f8287Q));
        if (list2 == null) {
            list2 = Collections.EMPTY_LIST;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            try {
                return ((InterfaceC0756hw) ((C0670fy) it2.next()).f12203a).a(bArr, bArr2);
            } catch (GeneralSecurityException unused2) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
