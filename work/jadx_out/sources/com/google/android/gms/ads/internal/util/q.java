package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.G3;
import com.google.android.gms.internal.ads.I3;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class q extends I3 {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ E1.j f7060A;

    /* renamed from: w, reason: collision with root package name */
    public final Object f7061w;

    /* renamed from: x, reason: collision with root package name */
    public final r f7062x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ byte[] f7063y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ HashMap f7064z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(int i6, String str, r rVar, m2.h hVar, byte[] bArr, HashMap hashMap, E1.j jVar) {
        super(i6, str, hVar);
        this.f7063y = bArr;
        this.f7064z = hashMap;
        this.f7060A = jVar;
        this.f7061w = new Object();
        this.f7062x = rVar;
    }

    @Override // com.google.android.gms.internal.ads.I3
    public final V0.b a(G3 g32) {
        String str;
        String str2;
        byte[] bArr = g32.f8264b;
        try {
            Map map = g32.f8265c;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] split = str2.split(";", 0);
                int i6 = 1;
                while (true) {
                    if (i6 >= split.length) {
                        break;
                    }
                    String[] split2 = split[i6].trim().split("=", 0);
                    if (split2.length == 2 && split2[0].equals("charset")) {
                        str3 = split2[1];
                        break;
                    }
                    i6++;
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(bArr);
        }
        return new V0.b(str, com.google.android.gms.internal.ads.L.A(g32));
    }

    @Override // com.google.android.gms.internal.ads.I3
    public final Map c() {
        HashMap hashMap = this.f7064z;
        if (hashMap == null) {
            return Collections.EMPTY_MAP;
        }
        return hashMap;
    }

    @Override // com.google.android.gms.internal.ads.I3
    public final void e(Object obj) {
        r rVar;
        String str = (String) obj;
        E1.j jVar = this.f7060A;
        if (E1.j.c() && str != null) {
            jVar.d("onNetworkResponseBody", new R0.f(3, str.getBytes()));
        }
        synchronized (this.f7061w) {
            rVar = this.f7062x;
        }
        rVar.b(str);
    }

    @Override // com.google.android.gms.internal.ads.I3
    public final byte[] m() {
        byte[] bArr = this.f7063y;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }
}
