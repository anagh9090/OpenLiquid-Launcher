package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.dA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0552dA implements InterfaceC0595eA {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11759k;

    /* renamed from: l, reason: collision with root package name */
    public final Gy f11760l;

    public /* synthetic */ C0552dA(Gy gy, int i6) {
        this.f11759k = i6;
        this.f11760l = gy;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0595eA
    public final Object e(String str) {
        switch (this.f11759k) {
            case 0:
                String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
                ArrayList arrayList = new ArrayList();
                int i6 = 0;
                for (int i7 = 0; i7 < 2; i7++) {
                    Provider provider = Security.getProvider(strArr[i7]);
                    if (provider != null) {
                        arrayList.add(provider);
                    }
                }
                int size = arrayList.size();
                while (true) {
                    Gy gy = this.f11760l;
                    if (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        try {
                            return gy.d(str, (Provider) obj);
                        } catch (Exception unused) {
                        }
                    } else {
                        return gy.d(str, null);
                    }
                }
            default:
                String[] strArr2 = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
                ArrayList arrayList2 = new ArrayList();
                int i8 = 0;
                for (int i9 = 0; i9 < 3; i9++) {
                    Provider provider2 = Security.getProvider(strArr2[i9]);
                    if (provider2 != null) {
                        arrayList2.add(provider2);
                    }
                }
                int size2 = arrayList2.size();
                Exception exc = null;
                while (i8 < size2) {
                    Object obj2 = arrayList2.get(i8);
                    i8++;
                    try {
                        return this.f11760l.d(str, (Provider) obj2);
                    } catch (Exception e) {
                        if (exc == null) {
                            exc = e;
                        }
                    }
                }
                throw new GeneralSecurityException("No good Provider found.", exc);
        }
    }
}
