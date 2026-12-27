package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;

/* loaded from: classes.dex */
public final class Ls extends Jr {

    /* renamed from: o, reason: collision with root package name */
    public C1455xu f9254o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f9255p;

    /* renamed from: q, reason: collision with root package name */
    public int f9256q;

    /* renamed from: r, reason: collision with root package name */
    public int f9257r;

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        h(c1455xu);
        this.f9254o = c1455xu;
        Uri normalizeScheme = c1455xu.f15463a.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        K.S("Unsupported scheme: ".concat(String.valueOf(scheme)), "data".equals(scheme));
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        int i6 = AbstractC1230sp.f14158a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length == 2) {
            String str = split[1];
            if (split[0].contains(";base64")) {
                try {
                    this.f9255p = Base64.decode(str, 0);
                } catch (IllegalArgumentException e) {
                    throw new C1303ua("Error while parsing Base64 encoded string: ".concat(String.valueOf(str)), e, true, 0);
                }
            } else {
                this.f9255p = URLDecoder.decode(str, AbstractC1498yt.f15668a.name()).getBytes(AbstractC1498yt.f15670c);
            }
            int length = this.f9255p.length;
            long j6 = length;
            long j7 = c1455xu.f15465c;
            if (j7 <= j6) {
                int i7 = (int) j7;
                this.f9256q = i7;
                int i8 = length - i7;
                this.f9257r = i8;
                long j8 = c1455xu.f15466d;
                if (j8 != -1) {
                    this.f9257r = (int) Math.min(i8, j8);
                }
                k(c1455xu);
                if (j8 != -1) {
                    return j8;
                }
                return this.f9257r;
            }
            this.f9255p = null;
            throw new C1059ot();
        }
        throw new C1303ua("Unexpected URI format: ".concat(String.valueOf(normalizeScheme)), null, true, 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        int i8 = this.f9257r;
        if (i8 == 0) {
            return -1;
        }
        int min = Math.min(i7, i8);
        byte[] bArr2 = this.f9255p;
        int i9 = AbstractC1230sp.f14158a;
        System.arraycopy(bArr2, this.f9256q, bArr, i6, min);
        this.f9256q += min;
        this.f9257r -= min;
        y(min);
        return min;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        C1455xu c1455xu = this.f9254o;
        if (c1455xu != null) {
            return c1455xu.f15463a;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        if (this.f9255p != null) {
            this.f9255p = null;
            g();
        }
        this.f9254o = null;
    }
}
