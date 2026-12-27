package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class Mq {
    public static final String a(byte[] bArr, byte[] bArr2, String str, C0788il c0788il) {
        Bt bt;
        try {
            bt = Ct.d(new C1103pt(2, new ByteArrayInputStream(Base64.decode(str, 11))));
        } catch (IOException | GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.E.k("Failed to get keysethandle".concat(e.toString()));
            A1.r.f67A.g.i("CryptoUtils.getHandle", e);
            bt = null;
        }
        if (bt == null) {
            return null;
        }
        try {
            byte[] a6 = ((InterfaceC0756hw) bt.k()).a(bArr, bArr2);
            c0788il.f12534a.put("ds", "1");
            return new String(a6, "UTF-8");
        } catch (UnsupportedEncodingException | UnsupportedOperationException | GeneralSecurityException e4) {
            com.google.android.gms.ads.internal.util.E.k("Failed to decrypt ".concat(e4.toString()));
            A1.r.f67A.g.i("CryptoUtils.decrypt", e4);
            c0788il.f12534a.put("dsf", e4.toString());
            return null;
        }
    }
}
