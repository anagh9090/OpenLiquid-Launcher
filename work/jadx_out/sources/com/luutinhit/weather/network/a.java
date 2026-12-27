package com.luutinhit.weather.network;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class a implements X509TrustManager {

    /* renamed from: a, reason: collision with root package name */
    public final X509TrustManager f20902a;

    /* renamed from: b, reason: collision with root package name */
    public final X509TrustManager f20903b;

    /* renamed from: c, reason: collision with root package name */
    public final List f20904c;

    public a(X509TrustManager x509TrustManager, X509TrustManager x509TrustManager2, ArrayList arrayList) {
        this.f20902a = x509TrustManager;
        this.f20903b = x509TrustManager2;
        this.f20904c = arrayList;
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        X509TrustManager x509TrustManager = this.f20902a;
        if (x509TrustManager != null) {
            x509TrustManager.checkClientTrusted(x509CertificateArr, str);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        boolean z5;
        X509TrustManager x509TrustManager = this.f20902a;
        if (x509TrustManager != null) {
            try {
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException unused) {
            }
        }
        X509TrustManager x509TrustManager2 = this.f20903b;
        if (x509TrustManager2 != null) {
            try {
                x509TrustManager2.checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException unused2) {
            }
        }
        if (x509CertificateArr != null && x509CertificateArr.length != 0) {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                x509Certificate.checkValidity();
            }
            int i6 = 0;
            while (i6 < x509CertificateArr.length - 1) {
                int i7 = i6 + 1;
                try {
                    x509CertificateArr[i6].verify(x509CertificateArr[i7].getPublicKey());
                    i6 = i7;
                } catch (Exception e) {
                    throw new CertificateException("Signature validation failed at index " + i6 + ": " + e.getMessage(), e);
                }
            }
            X509Certificate x509Certificate2 = x509CertificateArr[x509CertificateArr.length - 1];
            List<X509Certificate> list = this.f20904c;
            for (X509Certificate x509Certificate3 : list) {
                if (!x509Certificate2.equals(x509Certificate3) && !Arrays.equals(x509Certificate2.getPublicKey().getEncoded(), x509Certificate3.getPublicKey().getEncoded())) {
                    try {
                        x509Certificate2.verify(x509Certificate3.getPublicKey());
                    } catch (Exception unused3) {
                    }
                }
                z5 = true;
            }
            z5 = false;
            if (!z5) {
                for (X509Certificate x509Certificate4 : x509CertificateArr) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        try {
                            x509Certificate4.verify(((X509Certificate) it.next()).getPublicKey());
                            z5 = true;
                            break;
                        } catch (Exception unused4) {
                        }
                    }
                    if (z5) {
                        break;
                    }
                }
            }
            if (z5) {
                return;
            } else {
                throw new CertificateException("Trust anchor for certification path not found in trusted roots");
            }
        }
        throw new CertificateException("Certificate chain is null or empty");
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        ArrayList arrayList = new ArrayList();
        X509TrustManager x509TrustManager = this.f20902a;
        if (x509TrustManager != null) {
            arrayList.addAll(Arrays.asList(x509TrustManager.getAcceptedIssuers()));
        }
        X509TrustManager x509TrustManager2 = this.f20903b;
        if (x509TrustManager2 != null) {
            arrayList.addAll(Arrays.asList(x509TrustManager2.getAcceptedIssuers()));
        }
        arrayList.addAll(this.f20904c);
        return (X509Certificate[]) arrayList.toArray(new X509Certificate[0]);
    }
}
